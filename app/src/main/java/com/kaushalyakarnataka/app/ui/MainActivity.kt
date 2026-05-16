package com.kaushalyakarnataka.app.ui

import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.addCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.snackbar.Snackbar
import com.kaushalyakarnataka.app.R
import com.kaushalyakarnataka.app.data.FirebaseRepository
import com.kaushalyakarnataka.app.model.AppUser
import com.kaushalyakarnataka.app.model.ServiceCard
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val repo = FirebaseRepository()
    private lateinit var root: FrameLayout

    private var backPressedTime: Long = 0
    private val viewBackStack = ArrayDeque<View>()
    private var restoringBackStack = false

    private var pickedProfileImage: Uri? = null
    private val pickedPortfolioImages = mutableListOf<Uri>()
    private var pickedServiceImage: Uri? = null

    private var profilePreviewImageView: ImageView? = null
    private var portfolioStatusTextView: TextView? = null
    private var serviceImageStatusTextView: TextView? = null

    private var pendingImageTarget: ImageTarget = ImageTarget.Profile

    private enum class ImageTarget {
        Profile,
        Portfolio,
        Service
    }

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri ?: return@registerForActivityResult

        when (pendingImageTarget) {
            ImageTarget.Profile -> {
                pickedProfileImage = uri
                profilePreviewImageView?.setImageURI(uri)
                toast("Profile photo selected")
            }

            ImageTarget.Portfolio -> {
                if (pickedPortfolioImages.size < 6) {
                    pickedPortfolioImages.add(uri)
                    portfolioStatusTextView?.text =
                        "Portfolio photos selected: ${pickedPortfolioImages.size}"
                    toast("Portfolio photo selected")
                } else {
                    toast("Maximum 6 portfolio photos allowed")
                }
            }

            ImageTarget.Service -> {
                pickedServiceImage = uri
                serviceImageStatusTextView?.text = "Service image selected"
                toast("Service image selected")
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        root = FrameLayout(this)
        setContentView(root)

        onBackPressedDispatcher.addCallback(this) {
            handleBackPressed()
        }

        showSplash()
    }

    private fun showSplash() {
        val layout = LinearLayout(this).vertical().apply {
            gravity = Gravity.CENTER
            setBackgroundResource(R.drawable.gradient_splash)
        }

        layout.addView(TextView(this).styled("KK", 60, Color.WHITE, true).center())
        layout.addView(TextView(this).styled("Kaushalya Karnataka", 26, Color.WHITE, true).center())
        layout.addView(TextView(this).styled("Your Skills, Your Identity", 15, Color.WHITE, false).center())

        layout.tag = "splash"
        set(layout, addToBackStack = false)

        root.postDelayed({
            lifecycleScope.launch {
                val user = repo.getCurrentUser()
                viewBackStack.clear()

                if (user == null) {
                    showRoleSelection()
                } else {
                    showHome(user)
                }
            }
        }, 1500)
    }

    private fun showRoleSelection() {
        var selectedRole = ""

        val content = screen(
            "Welcome to Kaushalya Karnataka",
            "Connect with skilled workers or showcase your skills"
        )

        val workerCard = roleCard(
            "I am a Worker",
            "Showcase your skills and get hired",
            R.color.trust_blue
        )

        val customerCard = roleCard(
            "I am a Customer",
            "Find and hire skilled workers near you",
            R.color.warm_amber
        )

        val continueButton = button("Continue", enabled = false)

        workerCard.setOnClickListener {
            selectedRole = "worker"
            continueButton.isEnabled = true
            toast("Worker selected")
        }

        customerCard.setOnClickListener {
            selectedRole = "customer"
            continueButton.isEnabled = true
            toast("Customer selected")
        }

        continueButton.setOnClickListener {
            showRegister(selectedRole)
        }

        content.addView(workerCard)
        content.addView(customerCard)
        content.addView(continueButton)

        set(scroll(content))
    }

    private fun showRegister(role: String) {
        val content = screen(
            "Create Account",
            "Registering as ${role.replaceFirstChar { it.uppercase() }}"
        )

        val name = input("Full Name")
        val phone = input("Phone Number", InputType.TYPE_CLASS_PHONE)
        val email = input("Email Address", InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS)
        val password = input("Password", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)
        val confirmPassword = input("Confirm Password", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)

        val categories = arrayOf(
            "Electrician",
            "Plumber",
            "Carpenter",
            "Painter",
            "Mason",
            "Mechanic",
            "Other"
        )

        val categorySpinner = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                categories
            )
        }

        content.addView(name)
        content.addView(phone)
        content.addView(email)
        content.addView(password)
        content.addView(confirmPassword)

        if (role == "worker") {
            content.addView(categorySpinner.margined())
        }

        content.addView(button("Create Account") {
            val error = validateAuth(name, phone, email, password, confirmPassword, role)

            if (error != null) {
                toast(error)
                return@button
            }

            runBusy {
                val user = repo.register(
                    name.textValue(),
                    phone.textValue(),
                    email.textValue(),
                    password.textValue(),
                    role,
                    categorySpinner.selectedItem?.toString().orEmpty()
                )

                viewBackStack.clear()

                if (user.role == "worker") {
                    showWorkerSetup()
                } else {
                    showHome(user)
                }
            }
        })

        content.addView(link("Already have an account? Login") {
            showLogin()
        })

        set(scroll(content))
    }

    private fun showLogin() {
        val content = screen(
            "Welcome Back!",
            "Login to Kaushalya Karnataka"
        )

        val email = input("Email Address", InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS)
        val password = input("Password", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)

        content.addView(email)
        content.addView(password)

        content.addView(link("Forgot Password?") {
            if (email.textValue().isBlank()) {
                toast("Enter your email first")
            } else {
                runBusy {
                    repo.sendPasswordReset(email.textValue())
                    toast("Reset email sent")
                }
            }
        })

        content.addView(button("Login") {
            if (email.textValue().isBlank() || password.textValue().isBlank()) {
                toast("Enter email and password")
                return@button
            }

            runBusy {
                val user = repo.login(email.textValue(), password.textValue())
                viewBackStack.clear()
                showHome(user)
            }
        })

        content.addView(link("Don't have an account? Register") {
            showRoleSelection()
        })

        set(scroll(content))
    }

    private fun showWorkerSetup() {
        pickedProfileImage = null
        pickedPortfolioImages.clear()

        val content = screen(
            "Worker Profile",
            "Add your work details and portfolio"
        )

        val profilePreview = ImageView(this).apply {
            setBackgroundColor(Color.LTGRAY)
            scaleType = ImageView.ScaleType.CENTER_CROP
            setImageResource(android.R.drawable.ic_menu_camera)
            layoutParams = LinearLayout.LayoutParams(220, 220).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                setMargins(12, 20, 12, 20)
            }
        }

        val portfolioStatus = TextView(this).styled(
            "No portfolio photos selected",
            14,
            color(R.color.text_secondary),
            false
        ).pad()

        profilePreviewImageView = profilePreview
        portfolioStatusTextView = portfolioStatus

        val bio = input("Bio / About You", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE)
        val location = input("Location / Area")
        val experience = input("Years of Experience", InputType.TYPE_CLASS_NUMBER)

        content.addView(profilePreview)

        content.addView(button("Add Profile Photo") {
            pendingImageTarget = ImageTarget.Profile
            pickImage.launch("image/*")
        })

        content.addView(bio)
        content.addView(location)
        content.addView(experience)

        content.addView(button("Add Portfolio Photo up to 6") {
            pendingImageTarget = ImageTarget.Portfolio
            pickImage.launch("image/*")
        })

        content.addView(portfolioStatus)

        content.addView(button("Save & Continue") {
            runBusy {
                repo.updateWorkerProfile(
                    bio.textValue(),
                    location.textValue(),
                    experience.textValue().toLongOrNull() ?: 0,
                    pickedProfileImage,
                    pickedPortfolioImages
                )

                viewBackStack.clear()
                showHome(repo.getCurrentUser()!!)
            }
        })

        set(scroll(content))
    }

    private fun showHome(user: AppUser) {
        val page = LinearLayout(this).vertical()
        val content = LinearLayout(this).vertical().pad()
        val feed = LinearLayout(this).vertical()

        val nav = BottomNavigationView(this).apply {
            menu.add(0, 1, 0, "Home").setIcon(android.R.drawable.ic_menu_view)
            menu.add(0, 2, 1, "Search").setIcon(android.R.drawable.ic_menu_search)
            menu.add(0, 3, 2, "Notifications").setIcon(android.R.drawable.ic_dialog_info)
            menu.add(0, 4, 3, "Profile").setIcon(android.R.drawable.ic_menu_myplaces)

            setOnItemSelectedListener {
                when (it.itemId) {
                    1 -> showHome(user)
                    2 -> showSearch()
                    3 -> showNotifications()
                    4 -> showMyProfile()
                }
                true
            }
        }

        content.addView(
            TextView(this).styled(
                "Hello, ${user.fullName}!",
                22,
                color(R.color.text_primary),
                true
            )
        )

        content.addView(button("Search electrician, plumber...") {
            showSearch()
        })

        val categoryRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val categories = listOf(
            "All",
            "Electrician",
            "Plumber",
            "Carpenter",
            "Painter",
            "Mason",
            "Mechanic"
        )

        categories.forEach { category ->
            categoryRow.addView(button(category) {
                loadFeed(feed, category)
            })
        }

        content.addView(HorizontalScrollView(this).apply {
            addView(categoryRow)
        })

        if (user.role == "worker") {
            content.addView(button("+ Create Service Card") {
                showServiceEditor(null)
            })
        }

        content.addView(feed)

        page.addView(scroll(content), LinearLayout.LayoutParams(-1, 0, 1f))
        page.addView(nav)

        set(page)
        loadFeed(feed, "All")
    }

    private fun loadFeed(feed: LinearLayout, category: String) {
        runBusy {
            feed.removeAllViews()

            val workers = repo.allWorkers().filter {
                category == "All" || it.primaryCategory == category
            }

            val services = repo.allServices().filter {
                category == "All" || it.category == category
            }

            feed.addView(section("Top Rated Workers"))

            workers.take(10).forEach { worker ->
                feed.addView(workerCard(worker))
            }

            feed.addView(section("Available Services"))

            services.forEach { service ->
                feed.addView(serviceCard(service))
            }

            if (workers.isEmpty() && services.isEmpty()) {
                feed.addView(
                    TextView(this).styled(
                        "No workers or services found yet.",
                        15,
                        color(R.color.text_secondary),
                        false
                    ).pad()
                )
            }
        }
    }

    private fun showSearch() {
        val content = screen(
            "Search Workers",
            "Filter by name, category, or location"
        )

        val query = input("Search")
        val results = LinearLayout(this).vertical()

        fun render() {
            lifecycleScope.launch {
                results.removeAllViews()

                val q = query.textValue().lowercase()

                val workers = repo.allWorkers().filter {
                    it.fullName.lowercase().contains(q) ||
                            it.primaryCategory.lowercase().contains(q) ||
                            it.location.lowercase().contains(q)
                }

                if (workers.isEmpty()) {
                    results.addView(
                        TextView(this@MainActivity).styled(
                            "No matching workers found.",
                            15,
                            color(R.color.text_secondary),
                            false
                        ).pad()
                    )
                } else {
                    workers.forEach {
                        results.addView(workerCard(it))
                    }
                }
            }
        }

        content.addView(query)
        content.addView(button("Search") {
            render()
        })
        content.addView(results)

        set(scroll(content))
        render()
    }

    private fun showServiceEditor(service: ServiceCard?) {
        pickedServiceImage = null
        serviceImageStatusTextView = null

        val content = screen(
            if (service == null) "Create Service" else "Edit Service",
            "Publish fixed prices customers can trust"
        )

        val title = input("Service Title").setTextAndReturn(service?.title)
        val description = input("Description").setTextAndReturn(service?.description)
        val category = input("Category").setTextAndReturn(service?.category)
        val price = input("Price", InputType.TYPE_CLASS_NUMBER).setTextAndReturn(service?.price?.toString())

        val imageStatus = TextView(this).styled(
            "No service image selected",
            14,
            color(R.color.text_secondary),
            false
        ).pad()

        serviceImageStatusTextView = imageStatus

        content.addView(title)
        content.addView(description)
        content.addView(category)
        content.addView(price)

        content.addView(button("Add Service Image") {
            pendingImageTarget = ImageTarget.Service
            pickImage.launch("image/*")
        })

        content.addView(imageStatus)

        content.addView(button("Save Service") {
            if (title.textValue().isBlank() || category.textValue().isBlank() || price.textValue().isBlank()) {
                toast("Fill title, category, and price")
                return@button
            }

            runBusy {
                repo.saveService(
                    service?.id,
                    title.textValue(),
                    description.textValue(),
                    category.textValue(),
                    price.textValue().toLong(),
                    pickedServiceImage
                )

                viewBackStack.clear()
                showHome(repo.getCurrentUser()!!)
            }
        })

        if (service != null) {
            content.addView(button("Delete Service") {
                confirm("Delete this service?") {
                    runBusy {
                        repo.deleteService(service.id)
                        viewBackStack.clear()
                        showHome(repo.getCurrentUser()!!)
                    }
                }
            })
        }

        set(scroll(content))
    }

    private fun showWorkerDetail(workerId: String) {
        runBusy {
            val worker = repo.getUser(workerId)

            if (worker == null) {
                toast("Worker not found")
                return@runBusy
            }

            val content = screen(
                worker.fullName,
                "${worker.primaryCategory} - ${worker.location}"
            )

            if (worker.profileImageUrl.isNotBlank()) {
                val profileImage = ImageView(this).apply {
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    layoutParams = LinearLayout.LayoutParams(240, 240).apply {
                        gravity = Gravity.CENTER_HORIZONTAL
                        setMargins(12, 20, 12, 20)
                    }
                }

                Glide.with(this)
                    .load(worker.profileImageUrl)
                    .into(profileImage)

                content.addView(profileImage)
            }

            content.addView(
                TextView(this).styled(
                    "Rating: %.1f (%d reviews)".format(worker.averageRating, worker.totalRatings),
                    16,
                    color(R.color.warm_amber),
                    true
                ).pad()
            )

            content.addView(
                TextView(this).styled(
                    worker.bio.ifBlank { "No bio added yet." },
                    15,
                    color(R.color.text_primary),
                    false
                ).pad()
            )

            if (worker.portfolioImages.isNotEmpty()) {
                content.addView(section("Portfolio"))

                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                }

                worker.portfolioImages.take(6).forEach { imageUrl ->
                    val imageView = ImageView(this).apply {
                        scaleType = ImageView.ScaleType.CENTER_CROP
                        layoutParams = LinearLayout.LayoutParams(220, 220).apply {
                            setMargins(12, 12, 12, 12)
                        }
                    }

                    Glide.with(this)
                        .load(imageUrl)
                        .into(imageView)

                    row.addView(imageView)
                }

                content.addView(HorizontalScrollView(this).apply {
                    addView(row)
                })
            }

            content.addView(button("Hire Me") {
                runBusy {
                    repo.sendHireRequest(worker)
                    toast("Request sent. Phone: ${worker.phone}")
                }
            })

            content.addView(button("Write Review") {
                showReview(worker)
            })

            content.addView(section("Services"))

            repo.workerServices(worker.uid).forEach { service ->
                content.addView(serviceCard(service, clickable = false))
            }

            content.addView(section("Reviews"))

            repo.workerReviews(worker.uid).forEach { review ->
                content.addView(
                    TextView(this).styled(
                        "${review.rating} star - ${review.comment}\nby ${review.customerName}",
                        15,
                        color(R.color.text_primary),
                        false
                    ).pad()
                )
            }

            set(scroll(content))
        }
    }

    private fun showReview(worker: AppUser) {
        val content = screen(
            "Review ${worker.fullName}",
            "Help the community choose with confidence"
        )

        val rating = input("Rating 1 to 5", InputType.TYPE_CLASS_NUMBER)
        val comment = input("Write a review")

        content.addView(rating)
        content.addView(comment)

        content.addView(button("Submit Review") {
            val r = rating.textValue().toLongOrNull() ?: 0

            if (r !in 1..5) {
                toast("Rating must be 1 to 5")
                return@button
            }

            runBusy {
                repo.submitReview(worker, r, comment.textValue())
                showWorkerDetail(worker.uid)
            }
        })

        set(scroll(content))
    }

    private fun showNotifications() {
        runBusy {
            val content = screen(
                "Notifications",
                "Hire requests and reviews"
            )

            val notifications = repo.notifications()

            if (notifications.isEmpty()) {
                content.addView(
                    TextView(this).styled(
                        "No notifications yet.",
                        15,
                        color(R.color.text_secondary),
                        false
                    ).pad()
                )
            }

            notifications.forEach { note ->
                val notificationText = if (note.isRead) {
                    note.message
                } else {
                    "NEW ${note.message}"
                }

                content.addView(card(notificationText) {
                    runBusy {
                        repo.markNotificationRead(note.id)
                        showNotifications()
                    }
                })
            }

            set(scroll(content))
        }
    }

    private fun showMyProfile() {
        runBusy {
            val user = repo.getCurrentUser()

            if (user == null) {
                showLogin()
                return@runBusy
            }

            val content = screen(
                user.fullName,
                "${user.role.replaceFirstChar { it.uppercase() }} dashboard"
            )

            if (user.profileImageUrl.isNotBlank()) {
                val profileImage = ImageView(this).apply {
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    layoutParams = LinearLayout.LayoutParams(220, 220).apply {
                        gravity = Gravity.CENTER_HORIZONTAL
                        setMargins(12, 20, 12, 20)
                    }
                }

                Glide.with(this)
                    .load(user.profileImageUrl)
                    .into(profileImage)

                content.addView(profileImage)
            }

            content.addView(
                TextView(this).styled(
                    "Phone: ${user.phone}\nEmail: ${user.email}\nRating: %.1f".format(user.averageRating),
                    15,
                    color(R.color.text_primary),
                    false
                ).pad()
            )

            if (user.role == "worker") {
                content.addView(button("Edit Worker Profile") {
                    showWorkerSetup()
                })

                content.addView(button("Add New Service") {
                    showServiceEditor(null)
                })

                content.addView(button("My Services") {
                    showMyServices(user.uid)
                })
            }

            content.addView(button("Logout") {
                repo.logout()
                viewBackStack.clear()
                showLogin()
            })

            set(scroll(content))
        }
    }

    private fun showMyServices(workerId: String) {
        runBusy {
            val content = screen(
                "My Services",
                "Edit or delete your service cards anytime"
            )

            val services = repo.workerServices(workerId)

            if (services.isEmpty()) {
                content.addView(
                    TextView(this).styled(
                        "No services added yet.",
                        15,
                        color(R.color.text_secondary),
                        false
                    ).pad()
                )

                content.addView(button("Create Service") {
                    showServiceEditor(null)
                })
            } else {
                services.forEach { service ->
                    content.addView(
                        card(
                            "${service.title}\n${service.category} - Rs ${service.price}\nTap to edit"
                        ) {
                            showServiceEditor(service)
                        }
                    )
                }
            }

            set(scroll(content))
        }
    }

    private fun serviceCard(service: ServiceCard, clickable: Boolean = true): View {
        return MaterialCardView(this).apply {
            radius = 18f
            cardElevation = 5f
            useCompatPadding = true
            setCardBackgroundColor(Color.WHITE)

            val box = LinearLayout(this@MainActivity).vertical().pad()

            if (service.imageUrl.isNotBlank()) {
                val imageView = ImageView(this@MainActivity).apply {
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    layoutParams = LinearLayout.LayoutParams(-1, 260).apply {
                        setMargins(0, 0, 0, 16)
                    }
                }

                Glide.with(this@MainActivity)
                    .load(service.imageUrl)
                    .into(imageView)

                box.addView(imageView)
            }

            box.addView(
                TextView(this@MainActivity).styled(
                    service.title.ifBlank { "Service" },
                    18,
                    color(R.color.text_primary),
                    true
                )
            )

            box.addView(
                TextView(this@MainActivity).styled(
                    "${service.workerName} - ${service.category}",
                    14,
                    color(R.color.text_secondary),
                    false
                )
            )

            box.addView(
                TextView(this@MainActivity).styled(
                    "Rs ${service.price} - %.1f star".format(service.averageRating),
                    16,
                    color(R.color.success_green),
                    true
                )
            )

            if (service.description.isNotBlank()) {
                box.addView(
                    TextView(this@MainActivity).styled(
                        service.description,
                        14,
                        color(R.color.text_secondary),
                        false
                    )
                )
            }

            addView(box)

            if (clickable) {
                setOnClickListener {
                    showWorkerDetail(service.workerId)
                }
            }
        }.margined()
    }

    private fun workerCard(worker: AppUser): View {
        return MaterialCardView(this).apply {
            radius = 18f
            cardElevation = 5f
            useCompatPadding = true
            setCardBackgroundColor(Color.WHITE)

            val box = LinearLayout(this@MainActivity).vertical().pad()

            if (worker.profileImageUrl.isNotBlank()) {
                val imageView = ImageView(this@MainActivity).apply {
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    layoutParams = LinearLayout.LayoutParams(180, 180).apply {
                        gravity = Gravity.CENTER_HORIZONTAL
                        setMargins(0, 0, 0, 16)
                    }
                }

                Glide.with(this@MainActivity)
                    .load(worker.profileImageUrl)
                    .into(imageView)

                box.addView(imageView)
            }

            box.addView(
                TextView(this@MainActivity).styled(
                    worker.fullName.ifBlank { "Worker" },
                    18,
                    color(R.color.text_primary),
                    true
                )
            )

            box.addView(
                TextView(this@MainActivity).styled(
                    "${worker.primaryCategory} - ${worker.location}",
                    14,
                    color(R.color.text_secondary),
                    false
                )
            )

            box.addView(
                TextView(this@MainActivity).styled(
                    "%.1f star (%d reviews)".format(worker.averageRating, worker.totalRatings),
                    15,
                    color(R.color.warm_amber),
                    true
                )
            )

            addView(box)

            setOnClickListener {
                showWorkerDetail(worker.uid)
            }
        }.margined()
    }

    private fun roleCard(title: String, sub: String, colorRes: Int): View {
        return MaterialCardView(this).apply {
            radius = 20f
            cardElevation = 6f
            strokeWidth = 3
            strokeColor = color(colorRes)
            useCompatPadding = true
            setCardBackgroundColor(Color.WHITE)

            val box = LinearLayout(this@MainActivity).vertical().pad()

            box.addView(
                TextView(this@MainActivity).styled(
                    title,
                    20,
                    color(colorRes),
                    true
                )
            )

            box.addView(
                TextView(this@MainActivity).styled(
                    sub,
                    15,
                    color(R.color.text_secondary),
                    false
                )
            )

            addView(box)
        }.margined()
    }

    private fun card(text: String, click: () -> Unit): View {
        return MaterialCardView(this).apply {
            radius = 18f
            cardElevation = 4f
            useCompatPadding = true
            setCardBackgroundColor(Color.WHITE)

            addView(
                TextView(this@MainActivity).styled(
                    text,
                    16,
                    color(R.color.text_primary),
                    false
                ).pad()
            )

            setOnClickListener {
                click()
            }
        }.margined()
    }

    private fun screen(title: String, subtitle: String): LinearLayout {
        return LinearLayout(this).vertical().pad().apply {
            setBackgroundColor(color(R.color.page_bg))

            addView(
                TextView(this@MainActivity).styled(
                    title,
                    26,
                    color(R.color.text_primary),
                    true
                )
            )

            addView(
                TextView(this@MainActivity).styled(
                    subtitle,
                    15,
                    color(R.color.text_secondary),
                    false
                )
            )
        }
    }

    private fun section(text: String): TextView {
        return TextView(this).styled(
            text,
            19,
            color(R.color.text_primary),
            true
        ).pad()
    }

    private fun input(hint: String, type: Int = InputType.TYPE_CLASS_TEXT): EditText {
        return EditText(this).apply {
            this.hint = hint
            inputType = type
            setTextColor(Color.BLACK)
            setHintTextColor(Color.GRAY)
            setTextSize(16f)
            setSingleLine(type and InputType.TYPE_TEXT_FLAG_MULTI_LINE == 0)
            setBackgroundResource(R.drawable.input_bg)
            setPadding(28, 18, 28, 18)
        }.margined()
    }

    private fun button(text: String, enabled: Boolean = true, click: (() -> Unit)? = null): MaterialButton {
        return MaterialButton(this).apply {
            this.text = text
            isEnabled = enabled
            textSize = 15f
            isAllCaps = false
            cornerRadius = 18
            setTextColor(Color.WHITE)
            setBackgroundColor(color(R.color.trust_blue))
            setPadding(20, 14, 20, 14)

            setOnClickListener {
                click?.invoke()
            }
        }.margined()
    }

    private fun link(text: String, click: () -> Unit): TextView {
        return TextView(this).styled(
            text,
            15,
            color(R.color.trust_blue),
            true
        ).pad().apply {
            gravity = Gravity.CENTER
            setOnClickListener {
                click()
            }
        }
    }

    private fun scroll(view: View): ScrollView {
        return ScrollView(this).apply {
            addView(view)
        }
    }

    private fun set(view: View, addToBackStack: Boolean = true) {
        if (addToBackStack && !restoringBackStack && root.childCount > 0) {
            val current = root.getChildAt(0)

            if (current.tag != "splash") {
                viewBackStack.addLast(current)

                while (viewBackStack.size > 25) {
                    viewBackStack.removeFirst()
                }
            }
        }

        root.removeAllViews()
        root.addView(view)
        restoringBackStack = false
    }

    private fun handleBackPressed() {
        if (viewBackStack.isNotEmpty()) {
            restoringBackStack = true
            set(viewBackStack.removeLast(), addToBackStack = false)
            return
        }

        val now = System.currentTimeMillis()

        if (now - backPressedTime < 2000) {
            finish()
        } else {
            backPressedTime = now
            toast("Press back again to exit")
        }
    }

    private fun color(res: Int): Int {
        return getColor(res)
    }

    private fun toast(msg: String) {
        Snackbar.make(root, msg, Snackbar.LENGTH_LONG).show()
    }

    private fun confirm(msg: String, yes: () -> Unit) {
        AlertDialog.Builder(this)
            .setMessage(msg)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Yes") { _, _ -> yes() }
            .show()
    }

    private fun runBusy(block: suspend () -> Unit) {
        lifecycleScope.launch {
            try {
                block()
            } catch (e: Exception) {
                toast(e.localizedMessage ?: "Something went wrong")
            }
        }
    }

    private fun validateAuth(
        name: EditText,
        phone: EditText,
        email: EditText,
        password: EditText,
        confirmPassword: EditText,
        role: String
    ): String? {
        return when {
            name.textValue().length < 2 -> "Enter full name"
            phone.textValue().length != 10 -> "Phone must be 10 digits"
            !email.textValue().contains("@") -> "Enter valid email"
            password.textValue().length < 6 -> "Password needs 6 characters"
            password.textValue() != confirmPassword.textValue() -> "Passwords do not match"
            role.isBlank() -> "Choose a role"
            else -> null
        }
    }

    private fun LinearLayout.vertical(): LinearLayout {
        orientation = LinearLayout.VERTICAL
        return this
    }

    private fun TextView.styled(value: String, sp: Int, textColor: Int, bold: Boolean): TextView {
        text = value
        textSize = sp.toFloat()
        setTextColor(textColor)

        if (bold) {
            setTypeface(typeface, Typeface.BOLD)
        }

        return this
    }

    private fun TextView.center(): TextView {
        gravity = Gravity.CENTER
        return this
    }

    private fun <T : View> T.pad(): T {
        setPadding(24)
        return this
    }

    private fun <T : View> T.margined(): T {
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply {
            setMargins(12, 10, 12, 10)
        }

        return this
    }

    private fun EditText.textValue(): String {
        return text.toString().trim()
    }

    private fun EditText.setTextAndReturn(value: String?): EditText {
        setText(value.orEmpty())
        return this
    }
}
