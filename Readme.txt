KAUSHALYA KARNATAKA — Complete SOP Document
I've prepared the entire SOP below. Since I cannot generate a PDF file directly, I've structured this as a complete, copy-paste-ready document that you can:

Paste into Google Docs or MS Word
Export as PDF
Hand directly to AntiGravity
📄 START OF SOP DOCUMENT
STANDARD OPERATING PROCEDURE (SOP)
KAUSHALYA KARNATAKA
A Hyper-Local Skill Showcase & Trust Economy Platform
Document Version: 1.0
Date: June 2025
Prepared For: AntiGravity Development Team
Platform: Android (Kotlin)
Architecture: MVVM

TABLE OF CONTENTS
Project Overview & Objective
App Identity & Branding
User Roles & Permissions
Complete Screen Inventory (with Individual Prompts)
Screen Navigation Map & Connection Flow
Firebase Database Schema
Technical Stack & Architecture
Frontend Design System & Guidelines
Backend Logic & Business Rules
Functional Requirements Checklist
Non-Functional Requirements
API & Data Flow Diagrams
Testing Criteria
Deployment Checklist
Future Scope
1. PROJECT OVERVIEW & OBJECTIVE
1.1 Problem Statement
Skilled local workers (electricians, plumbers, carpenters) in small towns and rural areas of Karnataka lack a proper digital platform to showcase their work. Customers rely on inconsistent word-of-mouth recommendations, leading to:

Workers having no visibility or professional identity
Irregular job opportunities and income instability
Customers having no way to verify quality or compare pricing
1.2 Solution
Kaushalya Karnataka is a mobile application that creates a "Trust Economy" by:

Turning blue-collar laborers into micro-entrepreneurs with digital portfolios
Providing customers a reliable, searchable directory of local services
Building community trust through verified work photos, fixed pricing, and star ratings
1.3 Core Value Propositions
For Workers	For Customers
Digital identity & professional profile	Transparent pricing (no haggling)
Showcase verified completed work	Search by category (Electrician, Plumber, etc.)
Fixed price lists they control	Community ratings ("Thumbs Up" system)
Receive hire requests directly	View work portfolio before hiring
Build reputation through ratings	Simple one-tap hire request
2. APP IDENTITY & BRANDING
Property	Value
App Name	Kaushalya Karnataka
Tagline	"Your Skills, Your Identity"
Primary Color	#1565C0 (Trust Blue)
Secondary Color	#FF8F00 (Warm Amber/Orange)
Accent Color	#2E7D32 (Success Green)
Background	#F5F5F5 (Light Grey)
Card Background	#FFFFFF (White)
Text Primary	#212121 (Dark)
Text Secondary	#757575 (Grey)
Font Family	Roboto (English), Noto Sans Kannada (Kannada)
App Icon Concept	A stylized hand holding a tool with a checkmark, representing verified skill
Corner Radius (Cards)	12dp
Elevation (Cards)	4dp
3. USER ROLES & PERMISSIONS
3.1 Role: WORKER
Permission	Access
Register/Login	✅ Yes
Create Profile	✅ Yes
Upload Work Photos	✅ Yes (via ImagePicker)
Create Service Cards	✅ Yes
Edit Service Cards (price, description)	✅ Yes, anytime
View Incoming Hire Requests	✅ Yes
Receive Notifications	✅ Yes
View Own Ratings	✅ Yes
Rate Other Workers	❌ No
Search for Workers	❌ No
Hire Other Workers	❌ No
3.2 Role: CUSTOMER
Permission	Access
Register/Login	✅ Yes
Browse Service Catalog	✅ Yes
Search by Category	✅ Yes
View Worker Profiles & Portfolios	✅ Yes
Tap "Hire Me" Button	✅ Yes
Submit Ratings & Reviews	✅ Yes
View Notifications	✅ Yes
Create Service Cards	❌ No
Upload Work Photos	❌ No
Edit Any Listing	❌ No
4. COMPLETE SCREEN INVENTORY WITH INDIVIDUAL PROMPTS
Below is every screen the app requires. Each screen includes:

Screen Name & ID
Purpose
Detailed UI Description (Prompt for AntiGravity)
UI Elements List
Data Source (Firebase Collections)
Actions/Interactions
Navigation Connections
SCREEN 01: SPLASH SCREEN
Screen ID: SCR-01
File Name: SplashActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Splash Screen that displays for 2-3 seconds when the app launches. The screen should have the app logo centered on the screen with the app name "Kaushalya Karnataka" displayed below it in bold text (24sp). Below the app name, show the tagline "Your Skills, Your Identity" in lighter text (14sp). The background should be a gradient from Primary Blue (#1565C0) at the top to a slightly darker shade (#0D47A1) at the bottom. Add a subtle fade-in animation for the logo and text. After 2.5 seconds, the app should check Firebase Auth — if the user is already logged in, navigate to the Home Dashboard (SCR-05). If not, navigate to the Onboarding/Role Selection Screen (SCR-02).

UI Elements:

App Logo (ImageView, centered, 120dp x 120dp)
App Name Text ("Kaushalya Karnataka" — Bold, 24sp, White)
Tagline Text ("Your Skills, Your Identity" — Regular, 14sp, White with 80% opacity)
Background: Gradient (Blue to Dark Blue)
Loading indicator (optional — small circular progress at bottom)
Data Source: Firebase Auth (check login status)

Actions:

Auto-navigate after 2.5 seconds
If FirebaseAuth.currentUser != null → go to SCR-05
If FirebaseAuth.currentUser == null → go to SCR-02
Connects To:

→ SCR-02 (if not logged in)
→ SCR-05 (if already logged in)
SCREEN 02: ONBOARDING / ROLE SELECTION SCREEN
Screen ID: SCR-02
File Name: RoleSelectionActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Role Selection Screen that appears after the splash screen for new users. The screen should have a welcoming header text "Welcome to Kaushalya Karnataka" (20sp, bold) at the top center. Below it, display a brief description text "Connect with skilled workers or showcase your skills" (14sp, grey). Then show TWO large, tappable CardView blocks stacked vertically with equal spacing. The first card should have an icon of a wrench/tool, the title "I am a Worker" (18sp, bold), and a subtitle "Showcase your skills and get hired" (12sp, grey). The second card should have an icon of a person/user, the title "I am a Customer" (18sp, bold), and a subtitle "Find and hire skilled workers near you" (12sp, grey). Each card should have a white background, 12dp corner radius, 4dp elevation, and a colored left border strip (blue for Worker, amber for Customer). When the user taps a card, it should highlight with a colored border, and a "Continue" button at the bottom should become active. Tapping "Continue" navigates to the Registration Screen (SCR-03) with the selected role passed as an intent extra.

UI Elements:

Header Text: "Welcome to Kaushalya Karnataka" (20sp, bold, #212121)
Description Text (14sp, #757575)
Worker Card (CardView):
Tool Icon (48dp, tinted blue)
Title: "I am a Worker" (18sp, bold)
Subtitle: "Showcase your skills and get hired" (12sp, grey)
Left border accent: Blue (#1565C0)
Customer Card (CardView):
Person Icon (48dp, tinted amber)
Title: "I am a Customer" (18sp, bold)
Subtitle: "Find and hire skilled workers near you" (12sp, grey)
Left border accent: Amber (#FF8F00)
"Continue" Button (full-width, rounded, disabled by default, enables on card selection)
Data Source: None (local selection only)

Actions:

Tap Worker Card → highlight card, enable Continue button, store role = "worker"
Tap Customer Card → highlight card, enable Continue button, store role = "customer"
Tap Continue → navigate to SCR-03, pass role as intent extra
Connects To:

→ SCR-03 (Registration Screen, with role parameter)
SCREEN 03: REGISTRATION SCREEN
Screen ID: SCR-03
File Name: RegisterActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Registration Screen where a new user creates their account. At the top, display the role they selected on the previous screen as a colored badge/chip (e.g., "Registering as Worker" in blue or "Registering as Customer" in amber). Below, show a clean form with the following input fields stacked vertically with 16dp spacing: Full Name (TextInputLayout with outlined box), Phone Number (TextInputLayout with outlined box, number input type), Email Address (TextInputLayout with outlined box, email input type), Password (TextInputLayout with outlined box and password toggle visibility icon), and Confirm Password (TextInputLayout with outlined box and password toggle). If the user is registering as a Worker, show an additional dropdown/spinner field for "Primary Skill Category" with options: Electrician, Plumber, Carpenter, Painter, Mason, Mechanic, Other. At the bottom, show a large "Create Account" button (full-width, rounded, primary blue background, white text). Below the button, show "Already have an account? Login" as a clickable text link. On pressing "Create Account", validate all fields (show inline errors if empty or invalid), then call Firebase Auth to create the account, then create a Firestore document in the "users" collection with uid, name, phone, email, role, category (if worker), createdAt timestamp, and averageRating initialized to 0. On success, if the role is "worker", navigate to SCR-04 (Worker Profile Setup). If the role is "customer", navigate directly to SCR-05 (Home Dashboard).

UI Elements:

Role Badge/Chip at top (e.g., "Registering as Worker")
TextInputLayout — Full Name (outlined, hint: "Full Name")
TextInputLayout — Phone Number (outlined, hint: "Phone Number", inputType: phone)
TextInputLayout — Email (outlined, hint: "Email Address", inputType: email)
TextInputLayout — Password (outlined, hint: "Password", password toggle)
TextInputLayout — Confirm Password (outlined, hint: "Confirm Password", password toggle)
Spinner/Dropdown — Primary Skill Category (only visible if role == "worker")
Options: Electrician, Plumber, Carpenter, Painter, Mason, Mechanic, Other
"Create Account" Button (MaterialButton, full-width, rounded, #1565C0, white text, 16sp)
"Already have an account? Login" (ClickableSpan, 14sp, blue underline)
ProgressBar (circular, shown during Firebase Auth call, overlay)
Data Source (WRITE):

Firebase Auth: createUserWithEmailAndPassword(email, password)
Firestore Collection: users
text

{
  uid: String (from Auth),
  fullName: String,
  phone: String,
  email: String,
  role: "worker" | "customer",
  primaryCategory: String (only for workers),
  profileImageUrl: "" (empty initially),
  bio: "" (empty initially),
  location: "" (empty initially),
  averageRating: 0.0,
  totalRatings: 0,
  createdAt: Timestamp
}
Validation Rules:

Full Name: Not empty, min 2 characters
Phone: Not empty, exactly 10 digits
Email: Valid email format
Password: Min 6 characters
Confirm Password: Must match Password
Category: Must be selected (if worker)
Actions:

Tap "Create Account" → validate → show progress → Firebase Auth → Firestore write → navigate
Tap "Login" link → navigate to SCR-03B (Login Screen)
Connects To:

→ SCR-04 (Worker Profile Setup, if role == "worker")
→ SCR-05 (Home Dashboard, if role == "customer")
→ SCR-03B (Login Screen)
SCREEN 03B: LOGIN SCREEN
Screen ID: SCR-03B
File Name: LoginActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Login Screen with a clean minimal design. At the top, show the app logo (smaller, 80dp) and app name. Below, show a greeting text "Welcome Back!" (20sp, bold). Then show two TextInputLayout fields: Email Address and Password (with password toggle). Below the fields, add a "Forgot Password?" text link aligned to the right. Then show a large "Login" button (full-width, rounded, primary blue). Below the button, show "Don't have an account? Register" as a clickable text. On pressing "Login", validate fields, call Firebase Auth signInWithEmailAndPassword, then read the user's document from Firestore "users" collection to get their role. Navigate to SCR-05 (Home Dashboard). Show appropriate error messages for invalid credentials using a Snackbar.

UI Elements:

App Logo (ImageView, 80dp, centered)
App Name Text (18sp, bold)
"Welcome Back!" heading (20sp, bold, #212121)
TextInputLayout — Email (outlined)
TextInputLayout — Password (outlined, password toggle)
"Forgot Password?" link (aligned right, 12sp, blue)
"Login" Button (MaterialButton, full-width, rounded)
"Don't have an account? Register" link (14sp, blue)
ProgressBar (circular overlay during auth)
Snackbar for errors
Data Source (READ):

Firebase Auth: signInWithEmailAndPassword
Firestore: users/{uid} — read role field
Actions:

Tap Login → validate → auth → read role → navigate to SCR-05
Tap Register → navigate to SCR-02
Tap Forgot Password → trigger sendPasswordResetEmail
Connects To:

→ SCR-05 (Home Dashboard, on successful login)
→ SCR-02 (Role Selection / Registration flow)
SCREEN 04: WORKER PROFILE SETUP SCREEN
Screen ID: SCR-04
File Name: WorkerProfileSetupActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Worker Profile Setup Screen that appears only once after a worker registers for the first time. This is a scrollable single-page form. At the top, show a large circular ImageView (100dp diameter) with a camera icon overlay and the text "Tap to add profile photo" — tapping it opens ImagePicker to select a photo from gallery or camera. Below the profile photo section, show the following form fields: "Bio / About You" (TextInputLayout, multiline, max 200 characters, hint: "Tell customers about your experience"), "Location / Area" (TextInputLayout, outlined, hint: "e.g., Hubli, Dharwad, Belgaum"), "Years of Experience" (TextInputLayout, number input, hint: "e.g., 5"). Then show a section titled "Work Portfolio" (16sp, bold) with a description "Upload photos of your completed work" (12sp, grey). Below this, show a horizontal scrollable row with a "+" add button card and any uploaded image thumbnails (80dp x 80dp, rounded corners). Tapping "+" opens ImagePicker. Allow up to 6 images. Below the portfolio section, show a "Save & Continue" button (full-width, rounded, primary blue). On pressing "Save & Continue", upload the profile image and portfolio images to Firebase Storage, get the download URLs, and update the user's Firestore document with bio, location, experience, profileImageUrl, and portfolioImages array. Then navigate to SCR-05 (Home Dashboard).

UI Elements:

Circular Profile ImageView (100dp, camera overlay icon)
"Tap to add profile photo" text (12sp, grey)
TextInputLayout — Bio (multiline, 200 char max, outlined)
TextInputLayout — Location (outlined)
TextInputLayout — Years of Experience (number, outlined)
Section Title: "Work Portfolio" (16sp, bold)
Horizontal RecyclerView for portfolio images
"+" Add Card (80dp x 80dp, dashed border, + icon)
Image Thumbnail Cards (80dp x 80dp, rounded 8dp, with X delete button overlay)
"Save & Continue" Button (MaterialButton, full-width)
ProgressBar (shown during upload)
Data Source (WRITE):

Firebase Storage: profile_images/{uid}/profile.jpg
Firebase Storage: portfolio_images/{uid}/{timestamp}.jpg
Firestore Update: users/{uid}
text

{
  profileImageUrl: String (download URL),
  bio: String,
  location: String,
  yearsOfExperience: Number,
  portfolioImages: [String] (array of download URLs),
  profileSetupComplete: true
}
Actions:

Tap Profile Image → open ImagePicker → preview selected image in circle
Tap "+" in portfolio → open ImagePicker → add thumbnail to row
Tap "X" on thumbnail → remove image from list
Tap "Save & Continue" → upload all images → update Firestore → navigate to SCR-05
Connects To:

→ SCR-05 (Home Dashboard)
SCREEN 05: HOME DASHBOARD (MAIN FEED)
Screen ID: SCR-05
File Name: HomeActivity.kt / HomeFragment.kt

PROMPT FOR ANTIGRAVITY:

Build the Home Dashboard Screen as the main hub of the app. This screen should use a BottomNavigationView with 4 tabs: Home (house icon), Search (magnifying glass icon), Notifications (bell icon), and Profile (person icon). The Home tab content should be a scrollable vertical layout. At the top, show a greeting bar with "Hello, {userName}!" (18sp, bold) on the left and a small circular profile image (36dp) on the right. Below the greeting, show a search bar (TextInputLayout with search icon, outlined, rounded corners, hint: "Search electrician, plumber..."). Tapping the search bar should navigate to SCR-06 (Search Screen). Below the search bar, show a horizontal scrollable row of category chips/pills: "All", "Electrician", "Plumber", "Carpenter", "Painter", "Mason", "Mechanic". Tapping a category chip filters the feed below. Then show a section title "Top Rated Workers" (16sp, bold) with a horizontal scrollable list of compact worker cards (CardView, 160dp wide x 200dp tall) showing: worker profile image (circle, 50dp), worker name (14sp, bold), category badge (12sp, chip), average star rating with star icon, and location text (12sp, grey). Below that, show a section title "Available Services" (16sp, bold) with a vertical list of Service Cards (CardView, full-width). Each Service Card should display: a small worker profile image (40dp circle) on the left, service title (e.g., "Fan Installation" — 16sp, bold), worker name (12sp, grey), price in bold (e.g., "₹200" — 16sp, bold, green), category chip (12sp), and star rating. Tapping any worker card or service card navigates to SCR-08 (Worker Profile Detail). The entire feed data should come from Firestore "services" collection and "users" collection with real-time listeners (snapshots). For a WORKER user, also show a FloatingActionButton (FAB) with a "+" icon at the bottom right — tapping it navigates to SCR-07 (Create/Edit Service Card).

UI Elements:

BottomNavigationView (4 items: Home, Search, Notifications, Profile)
Greeting Bar: "Hello, {name}!" + profile image
Search Bar (TextInputLayout, outlined, rounded, search icon)
Category Chips (HorizontalScrollView with Chip/MaterialChip)
"All", "Electrician", "Plumber", "Carpenter", "Painter", "Mason", "Mechanic"
"Top Rated Workers" section title
Horizontal RecyclerView — Worker Cards (CardView, 160x200dp)
Profile Image (CircleImageView, 50dp)
Name (14sp, bold)
Category Chip
Star Rating (ImageView star + text)
Location (12sp, grey)
"Available Services" section title
Vertical RecyclerView — Service Cards (CardView, full-width, 12dp radius, 4dp elevation)
Worker Profile Image (CircleImageView, 40dp)
Service Title (16sp, bold)
Worker Name (12sp, grey)
Price (16sp, bold, green #2E7D32)
Category Chip
Star Rating
FloatingActionButton (visible only for worker role, "+" icon)
Data Source (READ — Real-time):

Firestore: users collection (where role == "worker", ordered by averageRating desc) — for Top Rated
Firestore: services collection (ordered by createdAt desc) — for Available Services
Firestore: users/{currentUid} — for greeting name and profile image
Actions:

Tap Search Bar → navigate to SCR-06
Tap Category Chip → filter services feed by category
Tap Worker Card (Top Rated) → navigate to SCR-08 (Worker Profile Detail), pass workerId
Tap Service Card → navigate to SCR-08, pass workerId
Tap FAB "+" (Worker only) → navigate to SCR-07 (Create Service Card)
Tap Bottom Nav "Search" → navigate to SCR-06
Tap Bottom Nav "Notifications" → navigate to SCR-10
Tap Bottom Nav "Profile" → navigate to SCR-11
Connects To:

→ SCR-06 (Search Screen)
→ SCR-07 (Create/Edit Service Card — Worker only)
→ SCR-08 (Worker Profile Detail)
→ SCR-10 (Notifications)
→ SCR-11 (My Profile / Dashboard)
SCREEN 06: SEARCH & FILTER SCREEN
Screen ID: SCR-06
File Name: SearchFragment.kt

PROMPT FOR ANTIGRAVITY:

Build a Search & Filter Screen. At the top, show a focused TextInputLayout search bar with auto-focus and keyboard open by default (hint: "Search by name, service, or category..."). The search should perform real-time filtering as the user types. Below the search bar, show a row of filter chips for categories: "All", "Electrician", "Plumber", "Carpenter", "Painter", "Mason", "Mechanic". Below the filters, show the search results as a vertical list of CardView items. Each result card should show: worker profile image (circle, 48dp), worker name (16sp, bold), primary category as a chip, average star rating, location, and a brief bio snippet (12sp, grey, max 2 lines, ellipsize). If no results are found, show an empty state illustration with text "No workers found. Try a different search." Tapping a result card navigates to SCR-08 (Worker Profile Detail). The search should query Firestore "users" collection where role == "worker" and filter by name (case-insensitive contains) or primaryCategory match.

UI Elements:

Search Bar (TextInputLayout, auto-focus, search icon, clear "X" icon)
Category Filter Chips (horizontal scroll, single-select)
Results RecyclerView — Search Result Cards (CardView)
Profile Image (CircleImageView, 48dp)
Name (16sp, bold)
Category Chip
Star Rating (stars + number)
Location (12sp, grey)
Bio Snippet (12sp, grey, 2 lines max)
Empty State (ImageView illustration + "No workers found" text)
Data Source (READ):

Firestore: users (where role == "worker")
Client-side filtering by name (case-insensitive) and category
Search Logic:

text

// Pseudocode
query = searchInput.text.lowercase()
results = allWorkers.filter { worker ->
    worker.fullName.lowercase().contains(query) ||
    worker.primaryCategory.lowercase().contains(query)
}
if (selectedCategory != "All") {
    results = results.filter { it.primaryCategory == selectedCategory }
}
Actions:

Type in search → real-time filter results
Tap category chip → filter by category
Tap result card → navigate to SCR-08, pass workerId
Tap "X" in search bar → clear query, show all workers
Connects To:

→ SCR-08 (Worker Profile Detail)
← SCR-05 (Back to Home)
SCREEN 07: CREATE / EDIT SERVICE CARD SCREEN
Screen ID: SCR-07
File Name: CreateServiceActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Create/Edit Service Card Screen that only workers can access. This screen has a form layout. At the top, show a title "Create Service Card" (or "Edit Service Card" if editing an existing one — 20sp, bold). Show the following form fields: "Service Title" (TextInputLayout, outlined, hint: "e.g., Fan Installation, Pipe Repair"), "Category" (Dropdown/Spinner with options: Electrical, Plumbing, Carpentry, Painting, Masonry, Mechanical, Other), "Description" (TextInputLayout, multiline, outlined, hint: "Describe what this service includes...", max 300 chars), "Price (₹)" (TextInputLayout, number input, outlined, hint: "e.g., 200"), "Price Type" (RadioGroup with two options: "Fixed Price" and "Starting From"). Below the form, show a section "Service Photo (Optional)" with a tappable area to add one photo via ImagePicker representing this specific service. At the bottom, show a "Publish Service" button (or "Update Service" if editing) (MaterialButton, full-width, rounded, primary blue). If editing, also show a "Delete Service" text button in red below the main button. On pressing "Publish", validate all fields, upload the service image (if any) to Firebase Storage, then create a new document in Firestore "services" collection with serviceId, workerId (current user uid), workerName, workerProfileImage, serviceTitle, category, description, price, priceType, serviceImageUrl, createdAt, updatedAt. On success, show a Snackbar "Service published!" and navigate back to SCR-05.

UI Elements:

Screen Title: "Create Service Card" / "Edit Service Card" (20sp, bold)
TextInputLayout — Service Title (outlined)
Spinner/Dropdown — Category
TextInputLayout — Description (multiline, 300 char max, outlined)
TextInputLayout — Price (number input, outlined, "₹" prefix)
RadioGroup — Price Type ("Fixed Price" / "Starting From")
Service Photo Section:
Tappable area (160dp x 120dp, dashed border, camera icon, "Add Photo")
Preview of selected image (same area, with "Change" overlay)
"Publish Service" / "Update Service" Button (MaterialButton, full-width)
"Delete Service" TextButton (red, only in edit mode)
ProgressBar (circular overlay)
Data Source (WRITE):

Firebase Storage: service_images/{workerId}/{serviceId}.jpg
Firestore Collection: services
text

{
  serviceId: String (auto-generated),
  workerId: String (current user uid),
  workerName: String (from user profile),
  workerProfileImage: String (from user profile),
  serviceTitle: String,
  category: String,
  description: String,
  price: Number,
  priceType: "fixed" | "starting_from",
  serviceImageUrl: String (or "" if no image),
  createdAt: Timestamp,
  updatedAt: Timestamp
}
Validation Rules:

Service Title: Not empty, min 3 characters
Category: Must be selected
Description: Not empty, min 10 characters
Price: Not empty, must be > 0
Actions (Create Mode):

Fill form → Tap "Publish" → validate → upload image → write Firestore → Snackbar → navigate to SCR-05
Actions (Edit Mode):

Pre-fill all fields from existing service document
Change any field → Tap "Update" → validate → upload new image if changed → update Firestore → Snackbar → navigate back
Tap "Delete Service" → show confirmation dialog → delete from Firestore → navigate back
Connects To:

← SCR-05 (Back to Home Dashboard)
← SCR-11 (Back to Profile/Dashboard if accessed from there)
SCREEN 08: WORKER PROFILE DETAIL SCREEN
Screen ID: SCR-08
File Name: WorkerDetailActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Worker Profile Detail Screen that customers (and other users) see when they tap on a worker card or service card. This is a scrollable screen. At the very top, show a header section with a cover/banner area (180dp height, primary blue gradient background). Overlay on the bottom-center of this banner, show the worker's circular profile image (90dp) with a white border (3dp). Below the profile image, show the worker's full name (20sp, bold, centered), primary category as a chip badge, location with a map pin icon (14sp, grey), and years of experience (14sp, grey). Then show the average star rating prominently: display 5 star icons (filled stars in amber #FFB300, empty stars in grey) and the numeric average (e.g., "4.3") next to it, and total review count in parentheses (e.g., "(12 reviews)"). Below the rating, show two action buttons side by side: "Hire Me" button (MaterialButton, filled, green #2E7D32, white text, with phone icon) and "View Portfolio" button (MaterialButton, outlined, blue border, blue text, with image icon). Below the buttons, show the "About" section with the worker's bio text (14sp, #424242). Then show a section titled "Services Offered" (16sp, bold) with a vertical list of the worker's Service Cards (CardView): each showing service title (16sp, bold), description snippet (12sp, grey, 2 lines), and price (16sp, bold, green) with price type label. Then show a section titled "Work Portfolio" (16sp, bold) with a grid (2-column) of portfolio images (rounded 8dp corners). Tapping an image opens it full-screen. Then show a section titled "Ratings & Reviews" (16sp, bold) with the average rating summary at top and below it a list of individual review cards: each showing reviewer name (14sp, bold), date (12sp, grey), star rating (small stars), and review text (14sp). At the bottom of the reviews section, show a "Write a Review" button that navigates to SCR-09 (Review Submission). Tapping "Hire Me" should trigger a simulated call notification — show a dialog "Your request has been sent to {workerName}! They will contact you shortly." and create a notification document in Firestore.

UI Elements:

Banner Header (180dp, blue gradient)
Profile Image (CircleImageView, 90dp, white border, overlapping banner bottom)
Worker Name (20sp, bold, centered)
Category Chip
Location (14sp, grey, map pin icon)
Years of Experience (14sp, grey)
Star Rating Display (5 stars + numeric average + review count)
"Hire Me" Button (filled, green, phone icon)
"View Portfolio" Button (outlined, blue, image icon)
About Section — Bio text (14sp)
"Services Offered" Section Title
Services List (CardView items):
Service Title, Description (2 lines), Price + Price Type
"Work Portfolio" Section Title
Portfolio Image Grid (2-column GridLayoutManager, rounded images)
"Ratings & Reviews" Section Title
Average Rating Summary (large stars + number)
Reviews List (CardView items):
Reviewer Name (14sp, bold)
Date (12sp, grey)
Star Rating (small, inline)
Review Text (14sp)
"Write a Review" Button (outlined, blue)
Data Source (READ):

Firestore: users/{workerId} — profile data
Firestore: services (where workerId == this worker) — service cards
Firestore: reviews (where workerId == this worker, ordered by createdAt desc) — reviews
Actions:

Tap "Hire Me" → show confirmation dialog → write to Firestore notifications collection → show success dialog
Tap "View Portfolio" → smooth scroll to portfolio section (or open gallery view)
Tap portfolio image → open full-screen image viewer
Tap "Write a Review" → navigate to SCR-09, pass workerId
Tap a service card → expand description (or no action, just display)
Hire Me Logic:

text

// On "Hire Me" tap:
// 1. Show dialog: "Send hire request to {workerName}?"
// 2. On confirm:
//    Write to Firestore: notifications/{autoId}
//    {
//      notificationId: auto,
//      type: "hire_request",
//      fromUserId: currentUser.uid,
//      fromUserName: currentUser.fullName,
//      toUserId: workerId,
//      message: "{customerName} wants to hire you for your services!",
//      isRead: false,
//      createdAt: Timestamp
//    }
// 3. Show success dialog: "Request sent! {workerName} will contact you shortly."
Connects To:

→ SCR-09 (Write a Review)
← SCR-05 (Back to Home)
← SCR-06 (Back to Search)
SCREEN 09: REVIEW & RATING SUBMISSION SCREEN
Screen ID: SCR-09
File Name: WriteReviewActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a Review & Rating Submission Screen. At the top, show the worker's profile image (circle, 60dp), name (16sp, bold), and category. Below that, show a section "Rate this Worker" (16sp, bold) with 5 large tappable star icons (36dp each). Stars should be grey by default and turn amber (#FFB300) when tapped. Tapping the 3rd star fills stars 1-3. Below the stars, show the selected rating as text (e.g., "4 out of 5"). Then show a TextInputLayout for the review text (multiline, outlined, hint: "Write your experience with this worker...", min 3 lines, max 500 chars). Below the text field, add an optional "Thumbs Up" toggle button — a large thumbs-up icon that toggles between grey (not selected) and green (selected) with text "Recommend this worker". At the bottom, show a "Submit Review" button (MaterialButton, full-width, rounded, primary blue). On pressing Submit, validate that a star rating is selected (minimum 1 star) and review text is not empty. Write a new document to Firestore "reviews" collection. Then recalculate the worker's average rating: read all reviews for this worker, compute the new average, and update the worker's averageRating and totalRatings fields in the "users" document. Show a Snackbar "Review submitted!" and navigate back to SCR-08.

UI Elements:

Worker Info Row (profile image 60dp circle, name, category)
"Rate this Worker" label (16sp, bold)
5 Star Icons (ImageView, 36dp each, tappable, grey → amber on select)
Rating Text (e.g., "4 out of 5" — 14sp)
TextInputLayout — Review Text (multiline, outlined, 500 char max)
Thumbs Up Toggle (ImageView 48dp, grey/green toggle + "Recommend this worker" text)
"Submit Review" Button (MaterialButton, full-width)
ProgressBar (overlay)
Data Source (WRITE):

Firestore Collection: reviews
text

{
  reviewId: String (auto),
  workerId: String,
  reviewerUserId: String (current user uid),
  reviewerName: String,
  rating: Number (1-5),
  reviewText: String,
  thumbsUp: Boolean,
  createdAt: Timestamp
}
Firestore Update: users/{workerId}
text

{
  averageRating: Number (recalculated),
  totalRatings: Number (incremented)
}
Average Rating Calculation Logic:

text

// After writing the new review:
// 1. Query all reviews where workerId == this worker
// 2. Sum all rating values
// 3. Divide by total count
// 4. Update user document:
//    averageRating = totalSum / totalCount
//    totalRatings = totalCount
Validation:

Rating: Must select at least 1 star
Review Text: Not empty, min 10 characters
Actions:

Tap stars → fill stars up to tapped position
Tap Thumbs Up → toggle on/off
Tap Submit → validate → write review → recalculate average → update worker → Snackbar → navigate back
Connects To:

← SCR-08 (Back to Worker Profile Detail)
SCREEN 10: NOTIFICATIONS SCREEN
Screen ID: SCR-10
File Name: NotificationsFragment.kt

PROMPT FOR ANTIGRAVITY:

Build a Notifications Screen accessible from the bottom navigation. Show a title "Notifications" (20sp, bold) at the top. Below, display a vertical list of notification cards (CardView, full-width). Each notification card shows: a colored icon on the left (blue briefcase icon for hire requests, amber star icon for new reviews, green check icon for general updates), the notification message text (14sp, #212121), the sender name (12sp, bold), and the timestamp in relative format (e.g., "2 hours ago" — 12sp, grey). Unread notifications should have a light blue background tint (#E3F2FD), and read notifications should have white background. Tapping a notification marks it as read (update isRead: true in Firestore) and navigates to the relevant screen — hire requests navigate to the requester's info or the worker's own profile, review notifications navigate to the reviews section. If there are no notifications, show an empty state with a bell icon illustration and "No notifications yet" text. Load notifications from Firestore "notifications" collection where toUserId == currentUser.uid, ordered by createdAt descending, with a real-time snapshot listener.

UI Elements:

Title: "Notifications" (20sp, bold)
Notifications RecyclerView — Notification Cards (CardView)
Type Icon (24dp, colored by type)
Message Text (14sp, #212121)
Sender Name (12sp, bold)
Timestamp (12sp, grey, relative format)
Background: Light blue if unread, white if read
Empty State (bell illustration + "No notifications yet" text)
Data Source (READ — Real-time):

Firestore: notifications (where toUserId == currentUser.uid, orderBy createdAt desc)
Data Source (WRITE):

Firestore: notifications/{notificationId} → update isRead: true on tap
Actions:

Tap notification → mark as read → navigate based on type
Real-time listener updates list automatically
Connects To:

→ SCR-08 (Worker Profile, for relevant notifications)
← SCR-05 (Bottom Nav — Home)
SCREEN 11: MY PROFILE / WORKER DASHBOARD SCREEN
Screen ID: SCR-11
File Name: ProfileFragment.kt

PROMPT FOR ANTIGRAVITY:

Build a My Profile / Dashboard Screen accessible from the bottom navigation "Profile" tab. This screen has different views based on the user's role. FOR WORKERS: At the top, show the worker's profile image (circle, 80dp), name (18sp, bold), category chip, location, and average star rating. Show an "Edit Profile" icon button (pencil icon) in the top right corner — tapping it navigates to SCR-04 (Profile Setup, in edit mode). Below the profile section, show a stats row with three items: "Services" (count of their service cards), "Reviews" (total ratings count), and "Rating" (average rating) — each in a small card. Below the stats, show a section "My Services" (16sp, bold) with a vertical list of the worker's own Service Cards. Each card should have an "Edit" icon button and a "Delete" icon button. Tapping Edit navigates to SCR-07 (Edit Service Card, pre-filled). Tapping Delete shows a confirmation dialog and deletes the service from Firestore. Below the services, show a "My Reviews" section displaying the latest 3 reviews received. At the very bottom, show a "Logout" button (outlined, red text). FOR CUSTOMERS: Show the customer's profile image, name, email, and phone. Show a section "My Reviews Given" listing reviews they've written. Show an "Edit Profile" button and a "Logout" button.

UI Elements (Worker View):

Profile Header:
Profile Image (CircleImageView, 80dp)
Name (18sp, bold)
Category Chip
Location (14sp, grey)
Star Rating
"Edit Profile" IconButton (pencil, top-right)
Stats Row (3 small cards):
Services Count
Reviews Count
Average Rating
"My Services" Section Title (16sp, bold)
My Services List (CardView):
Service Title, Price, Category
Edit IconButton (pencil)
Delete IconButton (trash)
"+ Add New Service" card/button
"My Reviews" Section Title (16sp, bold)
Latest 3 Reviews (compact cards)
"Logout" Button (outlined, red)
UI Elements (Customer View):

Profile Header (image, name, email, phone)
"Edit Profile" Button
"My Reviews Given" section
"Logout" Button (outlined, red)
Data Source (READ):

Firestore: users/{currentUid} — profile data
Firestore: services (where workerId == currentUid) — worker's services
Firestore: reviews (where workerId == currentUid, limit 3) — worker's reviews
Firestore: reviews (where reviewerUserId == currentUid) — customer's given reviews
Actions:

Tap "Edit Profile" → navigate to SCR-04 (edit mode)
Tap "Edit" on service → navigate to SCR-07 (edit mode, pass serviceId)
Tap "Delete" on service → confirmation dialog → delete from Firestore
Tap "+ Add New Service" → navigate to SCR-07 (create mode)
Tap "Logout" → FirebaseAuth.signOut() → navigate to SCR-03B (Login)
Connects To:

→ SCR-04 (Edit Profile)
→ SCR-07 (Create/Edit Service)
→ SCR-03B (Login, after logout)
← SCR-05 (Bottom Nav)
SCREEN 12: FULL-SCREEN IMAGE VIEWER
Screen ID: SCR-12
File Name: ImageViewerActivity.kt

PROMPT FOR ANTIGRAVITY:

Build a simple Full-Screen Image Viewer that opens when a user taps on a portfolio image or service image. The screen should have a black background, the image displayed centered and zoomable (pinch-to-zoom using a library like PhotoView or TouchImageView), and a close "X" button in the top-left corner (white icon on semi-transparent dark circle). Swiping down should also dismiss the viewer. Pass the image URL as an intent extra and load it using Glide or Coil.

UI Elements:

Black background
ImageView (full-screen, zoomable)
Close "X" button (top-left, white on semi-transparent circle)
Data Source: Image URL passed via Intent extra

Actions:

Pinch to zoom
Tap "X" → close/finish activity
Swipe down → close/finish activity
Connects To:

← SCR-08 (Worker Profile Detail)
← SCR-11 (My Profile)
5. SCREEN NAVIGATION MAP & CONNECTION FLOW
5.1 Complete Navigation Flowchart
text

APP LAUNCH
    │
    ▼
[SCR-01: Splash Screen]
    │
    ├── User NOT logged in ──────► [SCR-02: Role Selection]
    │                                    │
    │                                    ▼
    │                              [SCR-03: Registration]
    │                                    │
    │                                    ├── Role = Worker ──► [SCR-04: Profile Setup] ──► [SCR-05: Home]
    │                                    │
    │                                    └── Role = Customer ──────────────────────────► [SCR-05: Home]
    │
    └── User IS logged in ──────► [SCR-05: Home Dashboard]
                                        │
                                        ├── Search Bar ──────────► [SCR-06: Search & Filter]
                                        │                                │
                                        │                                └── Tap Result ──► [SCR-08: Worker Detail]
                                        │
                                        ├── Tap Worker/Service Card ──► [SCR-08: Worker Detail]
                                        │                                    │
                                        │                                    ├── "Hire Me" → Notification + Dialog
                                        │                                    │
                                        │                                    ├── "Write Review" ──► [SCR-09: Review]
                                        │                                    │
                                        │                                    └── Tap Image ──► [SCR-12: Image Viewer]
                                        │
                                        ├── FAB "+" (Worker) ──────► [SCR-07: Create Service]
                                        │
                                        ├── Bottom Nav: Search ────► [SCR-06: Search]
                                        │
                                        ├── Bottom Nav: Notifications ► [SCR-10: Notifications]
                                        │
                                        └── Bottom Nav: Profile ──────► [SCR-11: My Profile]
                                                                            │
                                                                            ├── "Edit Profile" ──► [SCR-04: Profile Setup (Edit)]
                                                                            │
                                                                            ├── "Edit Service" ──► [SCR-07: Edit Service]
                                                                            │
                                                                            ├── "+ Add Service" ──► [SCR-07: Create Service]
                                                                            │
                                                                            └── "Logout" ──► [SCR-03B: Login]

[SCR-03B: Login] ◄──► [SCR-03: Registration]
5.2 Screen Connection Matrix
From Screen	To Screen	Trigger	Data Passed
SCR-01 (Splash)	SCR-02 (Role Selection)	Auto (not logged in)	None
SCR-01 (Splash)	SCR-05 (Home)	Auto (logged in)	User UID from Auth
SCR-02 (Role)	SCR-03 (Register)	Tap "Continue"	role: String
SCR-03 (Register)	SCR-04 (Profile Setup)	Successful registration (worker)	User UID
SCR-03 (Register)	SCR-05 (Home)	Successful registration (customer)	User UID
SCR-03 (Register)	SCR-03B (Login)	Tap "Already have account?"	None
SCR-03B (Login)	SCR-05 (Home)	Successful login	User UID
SCR-03B (Login)	SCR-02 (Role Selection)	Tap "Don't have account?"	None
SCR-04 (Profile Setup)	SCR-05 (Home)	Tap "Save & Continue"	None
SCR-05 (Home)	SCR-06 (Search)	Tap search bar / Bottom Nav	None
SCR-05 (Home)	SCR-07 (Create Service)	Tap FAB "+"	mode: "create"
SCR-05 (Home)	SCR-08 (Worker Detail)	Tap worker/service card	workerId: String
SCR-05 (Home)	SCR-10 (Notifications)	Bottom Nav	None
SCR-05 (Home)	SCR-11 (Profile)	Bottom Nav	None
SCR-06 (Search)	SCR-08 (Worker Detail)	Tap result card	workerId: String
SCR-07 (Service Card)	SCR-05 (Home)	Save/Publish success	None
SCR-08 (Worker Detail)	SCR-09 (Write Review)	Tap "Write a Review"	workerId: String, workerName: String
SCR-08 (Worker Detail)	SCR-12 (Image Viewer)	Tap portfolio image	imageUrl: String
SCR-09 (Review)	SCR-08 (Worker Detail)	Submit success / Back	None
SCR-10 (Notifications)	SCR-08 (Worker Detail)	Tap notification	workerId: String
SCR-11 (Profile)	SCR-04 (Profile Setup)	Tap "Edit Profile"	mode: "edit"
SCR-11 (Profile)	SCR-07 (Edit Service)	Tap "Edit" on service	mode: "edit", serviceId: String
SCR-11 (Profile)	SCR-07 (Create Service)	Tap "+ Add Service"	mode: "create"
SCR-11 (Profile)	SCR-03B (Login)	Tap "Logout"	None
6. FIREBASE DATABASE SCHEMA
6.1 Firestore Collections
Collection: users
text

users/
  └── {userId}/
        ├── uid: String
        ├── fullName: String
        ├── phone: String
        ├── email: String
        ├── role: "worker" | "customer"
        ├── primaryCategory: String (worker only)
        ├── profileImageUrl: String
        ├── bio: String
        ├── location: String
        ├── yearsOfExperience: Number
        ├── portfolioImages: [String] (array of URLs)
        ├── averageRating: Number (0.0 - 5.0)
        ├── totalRatings: Number
        ├── profileSetupComplete: Boolean
        └── createdAt: Timestamp
Collection: services
text

services/
  └── {serviceId}/
        ├── serviceId: String
        ├── workerId: String
        ├── workerName: String
        ├── workerProfileImage: String
        ├── serviceTitle: String
        ├── category: String
        ├── description: String
        ├── price: Number
        ├── priceType: "fixed" | "starting_from"
        ├── serviceImageUrl: String
        ├── createdAt: Timestamp
        └── updatedAt: Timestamp
Collection: reviews
text

reviews/
  └── {reviewId}/
        ├── reviewId: String
        ├── workerId: String
        ├── reviewerUserId: String
        ├── reviewerName: String
        ├── rating: Number (1-5)
        ├── reviewText: String
        ├── thumbsUp: Boolean
        └── createdAt: Timestamp
Collection: notifications
text

notifications/
  └── {notificationId}/
        ├── notificationId: String
        ├── type: "hire_request" | "new_review" | "general"
        ├── fromUserId: String
        ├── fromUserName: String
        ├── toUserId: String
        ├── message: String
        ├── isRead: Boolean
        └── createdAt: Timestamp
6.2 Firebase Storage Structure
text

Firebase Storage/
  ├── profile_images/
  │     └── {userId}/
  │           └── profile.jpg
  ├── portfolio_images/
  │     └── {userId}/
  │           ├── img_1686000000.jpg
  │           ├── img_1686000001.jpg
  │           └── ...
  └── service_images/
        └── {userId}/
              └── {serviceId}.jpg
6.3 Firestore Security Rules (Basic)
JavaScript

rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Users collection
    match /users/{userId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId;
    }
    
    // Services collection
    match /services/{serviceId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null;
      allow update, delete: if request.auth != null && 
        request.auth.uid == resource.data.workerId;
    }
    
    // Reviews collection
    match /reviews/{reviewId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null;
      allow update, delete: if request.auth != null && 
        request.auth.uid == resource.data.reviewerUserId;
    }
    
    // Notifications collection
    match /notifications/{notificationId} {
      allow read: if request.auth != null && 
        request.auth.uid == resource.data.toUserId;
      allow create: if request.auth != null;
      allow update: if request.auth != null && 
        request.auth.uid == resource.data.toUserId;
    }
  }
}
7. TECHNICAL STACK & ARCHITECTURE
7.1 Technology Stack
Layer	Technology	Purpose
Language	Kotlin	Primary development language
UI Framework	XML Layouts + Material Design Components	Clean, responsive UI
UI Components	CardView, RecyclerView, MaterialButton, TextInputLayout, ChipGroup, BottomNavigationView	Core UI building blocks
Image Handling	ImagePicker library	Camera/Gallery image selection
Image Loading	Glide or Coil	Load images from URLs efficiently
Image Zoom	PhotoView / TouchImageView	Full-screen pinch-to-zoom
Database	Firebase Firestore	Real-time NoSQL cloud database
Authentication	Firebase Auth (Email/Password)	Secure user login/registration
File Storage	Firebase Storage	Store images (profile, portfolio, service)
Notifications	Firebase Cloud Messaging (FCM)	Push notifications (future scope)
Architecture	MVVM (Model-View-ViewModel)	Clean, maintainable code structure
Navigation	Intent-based + Fragment transactions	Screen-to-screen navigation
Min SDK	API 24 (Android 7.0)	Wide device compatibility
Target SDK	API 34 (Android 14)	Latest features
7.2 MVVM Architecture Structure
text

app/
├── data/
│   ├── model/
│   │   ├── User.kt
│   │   ├── Service.kt
│   │   ├── Review.kt
│   │   └── Notification.kt
│   └── repository/
│       ├── AuthRepository.kt
│       ├── UserRepository.kt
│       ├── ServiceRepository.kt
│       ├── ReviewRepository.kt
│       └── NotificationRepository.kt
├── ui/
│   ├── splash/
│   │   └── SplashActivity.kt
│   ├── auth/
│   │   ├── RoleSelectionActivity.kt
│   │   ├── RegisterActivity.kt
│   │   └── LoginActivity.kt
│   ├── setup/
│   │   └── WorkerProfileSetupActivity.kt
│   ├── home/
│   │   ├── HomeActivity.kt
│   │   ├── HomeFragment.kt
│   │   ├── HomeViewModel.kt
│   │   ├── WorkerCardAdapter.kt
│   │   └── ServiceCardAdapter.kt
│   ├── search/
│   │   ├── SearchFragment.kt
│   │   ├── SearchViewModel.kt
│   │   └── SearchResultAdapter.kt
│   ├── service/
│   │   ├── CreateServiceActivity.kt
│   │   └── CreateServiceViewModel.kt
│   ├── worker_detail/
│   │   ├── WorkerDetailActivity.kt
│   │   ├── WorkerDetailViewModel.kt
│   │   ├── WorkerServiceAdapter.kt
│   │   ├── PortfolioAdapter.kt
│   │   └── ReviewAdapter.kt
│   ├── review/
│   │   ├── WriteReviewActivity.kt
│   │   └── WriteReviewViewModel.kt
│   ├── notifications/
│   │   ├── NotificationsFragment.kt
│   │   ├── NotificationsViewModel.kt
│   │   └── NotificationAdapter.kt
│   ├── profile/
│   │   ├── ProfileFragment.kt
│   │   ├── ProfileViewModel.kt
│   │   └── MyServiceAdapter.kt
│   └── image_viewer/
│       └── ImageViewerActivity.kt
├── utils/
│   ├── Constants.kt
│   ├── Extensions.kt
│   ├── DateUtils.kt
│   └── ValidationUtils.kt
└── KaushalyaApp.kt (Application class)
7.3 Data Models (Kotlin Data Classes)
Kotlin

// User.kt
data class User(
    val uid: String = "",
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val role: String = "", // "worker" or "customer"
    val primaryCategory: String = "",
    val profileImageUrl: String = "",
    val bio: String = "",
    val location: String = "",
    val yearsOfExperience: Int = 0,
    val portfolioImages: List<String> = emptyList(),
    val averageRating: Double = 0.0,
    val totalRatings: Int = 0,
    val profileSetupComplete: Boolean = false,
    val createdAt: Timestamp? = null
)

// Service.kt
data class Service(
    val serviceId: String = "",
    val workerId: String = "",
    val workerName: String = "",
    val workerProfileImage: String = "",
    val serviceTitle: String = "",
    val category: String = "",
    val description: String = "",
    val price: Int = 0,
    val priceType: String = "fixed", // "fixed" or "starting_from"
    val serviceImageUrl: String = "",
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
)

// Review.kt
data class Review(
    val reviewId: String = "",
    val workerId: String = "",
    val reviewerUserId: String = "",
    val reviewerName: String = "",
    val rating: Int = 0, // 1-5
    val reviewText: String = "",
    val thumbsUp: Boolean = false,
    val createdAt: Timestamp? = null
)

// AppNotification.kt
data class AppNotification(
    val notificationId: String = "",
    val type: String = "", // "hire_request", "new_review", "general"
    val fromUserId: String = "",
    val fromUserName: String = "",
    val toUserId: String = "",
    val message: String = "",
    val isRead: Boolean = false,
    val createdAt: Timestamp? = null
)
8. FRONTEND DESIGN SYSTEM & GUIDELINES
8.1 Typography Scale
Usage	Size	Weight	Color
Screen Title	20sp	Bold	#212121
Section Title	16sp	Bold	#212121
Card Title	16sp	Bold	#212121
Body Text	14sp	Regular	#424242
Secondary Text	12sp	Regular	#757575
Price Text	16sp	Bold	#2E7D32
Button Text	16sp	Medium	White / Primary
Chip Text	12sp	Medium	Variable
8.2 Spacing System
Element	Spacing
Screen Padding	16dp horizontal, 16dp top
Card Internal Padding	12dp all sides
Between Cards (vertical)	12dp
Between Sections	24dp
Between form fields	16dp
Icon to text spacing	8dp
8.3 Card Design Specs
XML

<!-- Standard Service Card -->
<com.google.android.material.card.MaterialCardView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardCornerRadius="12dp"
    app:cardElevation="4dp"
    app:cardBackgroundColor="#FFFFFF"
    android:layout_marginHorizontal="16dp"
    android:layout_marginBottom="12dp">
    <!-- Card content with 12dp padding -->
</com.google.android.material.card.MaterialCardView>
8.4 Button Styles
Type	Style	Usage
Primary Action	Filled, #1565C0, white text, rounded (24dp radius)	"Create Account", "Publish Service"
Positive Action	Filled, #2E7D32, white text, rounded	"Hire Me"
Secondary Action	Outlined, #1565C0 border/text, rounded	"View Portfolio", "Write a Review"
Destructive	Text-only, #D32F2F, no background	"Delete Service", "Logout"
FAB	Circular, #1565C0, white "+" icon	Add new service
8.5 Icon Set (Use Material Icons)
Icon	Usage
home	Bottom Nav — Home
search	Bottom Nav — Search
notifications	Bottom Nav — Notifications
person	Bottom Nav — Profile
add	FAB — Create Service
edit / create	Edit Profile, Edit Service
delete	Delete Service
star / star_border	Ratings
thumb_up	Thumbs Up / Recommend
phone	Hire Me
location_on	Location
camera_alt	Add Photo
close	Close / Dismiss
arrow_back	Back Navigation
image	Portfolio / Gallery
9. BACKEND LOGIC & BUSINESS RULES
9.1 Authentication Flow
text

1. Registration:
   - Validate all input fields client-side
   - Call FirebaseAuth.createUserWithEmailAndPassword(email, password)
   - On success: create Firestore document in users/{uid}
   - If worker: navigate to Profile Setup
   - If customer: navigate to Home

2. Login:
   - Validate email and password
   - Call FirebaseAuth.signInWithEmailAndPassword(email, password)
   - On success: read users/{uid} to get role
   - Navigate to Home Dashboard

3. Logout:
   - Call FirebaseAuth.signOut()
   - Clear any local data/cache
   - Navigate to Login Screen

4. Session Persistence:
   - Firebase Auth handles persistence automatically
   - On app launch, check FirebaseAuth.currentUser
   - If not null, user is still logged in
9.2 Service Card CRUD Operations
text

CREATE:
- Worker fills form on SCR-07
- Generate serviceId = Firestore auto-ID
- Upload service image to Storage (if provided)
- Write document to services/{serviceId}
- Include workerId, workerName, workerProfileImage from current user data

READ:
- Home Feed: Query services collection, orderBy createdAt desc
- Worker's Services: Query services where workerId == currentUser.uid
- Worker Detail: Query services where workerId == viewedWorkerId

UPDATE:
- Worker opens SCR-07 in edit mode
- Pre-fill all fields from existing document
- On save: update the Firestore document
- Update updatedAt timestamp

DELETE:
- Show confirmation dialog
- Delete document from Firestore
- Delete image from Storage (if exists)
9.3 Rating & Review System Logic
text

SUBMIT REVIEW:
1. Customer fills rating (1-5 stars) and review text on SCR-09
2. Create review document in reviews/{autoId}
3. Recalculate average rating for the worker:
   a. Query: reviews where workerId == targetWorkerId
   b. Sum all rating values
   c. Count total reviews
   d. averageRating = sum / count (round to 1 decimal)
   e. Update users/{workerId}:
      - averageRating = calculated value
      - totalRatings = count
4. Create notification for the worker:
   - type: "new_review"
   - message: "{customerName} gave you a {rating}-star review!"

DISPLAY RATING:
- Show 5 star icons
- Fill stars based on averageRating (e.g., 4.3 → 4 filled + 1 partial or 4 filled + 1 empty)
- Show numeric value: "4.3 (12 reviews)"

DUPLICATE PREVENTION (Optional):
- Before showing "Write Review", check if customer already reviewed this worker
- If yes, show "Edit Your Review" instead
9.4 Hire Me Feature Logic
text

1. Customer taps "Hire Me" on SCR-08
2. Show dialog: "Send hire request to {workerName}?"
   - Buttons: "Cancel" | "Send Request"
3. On "Send Request":
   a. Create notification in notifications/{autoId}:
      {
        type: "hire_request",
        fromUserId: currentUser.uid,
        fromUserName: currentUser.fullName,
        toUserId: workerId,
        message: "{customerName} wants to hire you!",
        isRead: false,
        createdAt: serverTimestamp()
      }
   b. Show success dialog: "Request Sent! ✅\n{workerName} will contact you shortly.\nPhone: {workerPhone}"
4. Worker sees notification in SCR-10
5. Tapping notification marks it as read
9.5 Search Logic
text

IMPLEMENTATION:
- On app load (Home): Fetch all workers from users collection (role == "worker")
- Store in ViewModel as LiveData list
- Search bar performs CLIENT-SIDE filtering (no server query per keystroke)

FILTER LOGIC:
fun filterWorkers(query: String, category: String): List<User> {
    var results = allWorkers
    
    // Text search
    if (query.isNotEmpty()) {
        results = results.filter { worker ->
            worker.fullName.lowercase().contains(query.lowercase()) ||
            worker.primaryCategory.lowercase().contains(query.lowercase()) ||
            worker.location.lowercase().contains(query.lowercase())
        }
    }
    
    // Category filter
    if (category != "All") {
        results = results.filter { it.primaryCategory == category }
    }
    
    return results
}
9.6 Real-time Data Sync
text

KEY REAL-TIME LISTENERS:

1. Home Feed (SCR-05):
   - services collection listener → updates feed immediately when any worker publishes/edits/deletes a service
   - users collection (workers) listener → updates top-rated section when ratings change

2. Notifications (SCR-10):
   - notifications (where toUserId == me) listener → new notifications appear instantly

3. Worker Detail (SCR-08):
   - users/{workerId} listener → profile changes reflect immediately
   - reviews (where workerId) listener → new reviews appear instantly
   - services (where workerId) listener → service changes reflect immediately

IMPLEMENTATION:
- Use Firestore addSnapshotListener() for real-time
- Remove listeners in onStop() or onDestroy() to prevent memory leaks
- Use ListenerRegistration to track and remove listeners
10. FUNCTIONAL REQUIREMENTS CHECKLIST
ID	Feature	Description	Priority	Status
FR-01	User Registration	Email/password registration with role selection	Must Have	☐
FR-02	User Login	Secure login with Firebase Auth	Must Have	☐
FR-03	Role-Based Access	Different UI/features for Worker vs Customer	Must Have	☐
FR-04	Worker Profile	Create/edit profile with bio, location, photo	Must Have	☐
FR-05	Portfolio Upload	Upload up to 6 work photos via ImagePicker	Must Have	☐
FR-06	Service Card Creation	Workers create service listings with pricing	Must Have	☐
FR-07	Service Card Editing	Workers can edit price, description anytime	Must Have	☐
FR-08	Service Card Deletion	Workers can delete their service cards	Must Have	☐
FR-09	Service Feed	Display all services in scrollable CardView list	Must Have	☐
FR-10	Category Search	Search/filter workers by category (Electrician, etc.)	Must Have	☐
FR-11	Text Search	Search workers by name or keyword	Must Have	☐
FR-12	Worker Profile View	Customers can view full worker profile & portfolio	Must Have	☐
FR-13	Hire Me Feature	Customers tap to send simulated hire request	Must Have	☐
FR-14	Star Rating	Customers rate workers 1-5 stars	Must Have	☐
FR-15	Written Review	Customers write text reviews	Must Have	☐
FR-16	Average Rating Calc	System calculates and displays average star rating	Must Have	☐
FR-17	Thumbs Up / Recommend	Optional thumbs-up recommendation toggle	Must Have	☐
FR-18	Notifications	Users receive and view notifications	Good to Have	☐
FR-19	Real-time Updates	Firestore real-time listeners for live data	Must Have	☐
FR-20	Worker Dashboard	Workers see their services, reviews, stats	Must Have	☐
FR-21	Top Rated Workers	Home screen shows top-rated workers section	Good to Have	☐
FR-22	Image Full Screen	Tap portfolio images to view full-screen	Good to Have	☐
FR-23	Logout	Users can log out and return to login	Must Have	☐
11. NON-FUNCTIONAL REQUIREMENTS
ID	Category	Requirement	Metric
NFR-01	Usability	Simple, intuitive interface for first-time smartphone users	Max 3 taps to any key feature
NFR-02	Performance	Fast loading and smooth scrolling	< 3 seconds screen load time
NFR-03	Security	Secure authentication, data access rules	Firebase Auth + Firestore rules
NFR-04	Reliability	No crashes on standard user flows	0 crashes on test scenarios
NFR-05	Scalability	Support growing number of users/data	Firestore handles automatically
NFR-06	Accessibility	Clear buttons, readable fonts, good contrast	Min 14sp font, 4.5:1 contrast ratio
NFR-07	Localization	Support Kannada language (future)	String resources externalized
NFR-08	Availability	App works on Android 7.0+	Min SDK 24
NFR-09	Data Integrity	Consistent data across reads/writes	Firestore transactions where needed
NFR-10	Maintainability	MVVM architecture, clean code	Separation of concerns
NFR-11	Offline Handling	Graceful error on no internet	Show "No internet" message
NFR-12	Image Optimization	Compressed images for fast loading	Max 500KB per uploaded image
12. API & DATA FLOW DIAGRAMS
12.1 Registration Data Flow
text

User Input → Validation (Client) → Firebase Auth (createUser) 
    → Success → Firestore Write (users/{uid}) 
    → If Worker → Profile Setup Screen → Firebase Storage (images) 
    → Firestore Update (users/{uid}) → Home Dashboard
    → If Customer → Home Dashboard
12.2 Service Creation Data Flow
text

Worker Input (SCR-07) → Validation (Client) 
    → Firebase Storage Upload (service image) → Get Download URL
    → Firestore Write (services/{serviceId}) 
    → Real-time listener triggers → Home Feed updates for all users
12.3 Hire Request Data Flow
text

Customer taps "Hire Me" (SCR-08) → Confirmation Dialog 
    → Firestore Write (notifications/{id}) 
    → Worker's notification listener triggers 
    → Notification appears in Worker's SCR-10
    → Customer sees success dialog with worker's phone
12.4 Review & Rating Data Flow
text

Customer submits review (SCR-09) → Validation 
    → Firestore Write (reviews/{id}) 
    → Query all reviews for worker → Calculate average 
    → Firestore Update (users/{workerId}) — averageRating, totalRatings
    → Firestore Write (notifications/{id}) — notify worker
    → Worker's profile & cards show updated rating everywhere (real-time)
13. TESTING CRITERIA
13.1 Test Cases
#	Test Case	Steps	Expected Result
TC-01	Worker Registration	Select Worker → Fill form → Submit	Account created, navigate to Profile Setup
TC-02	Customer Registration	Select Customer → Fill form → Submit	Account created, navigate to Home
TC-03	Login	Enter credentials → Login	Navigate to Home Dashboard
TC-04	Invalid Login	Enter wrong password → Login	Show error message
TC-05	Worker Profile Setup	Fill bio, location, upload photos → Save	Profile saved, navigate to Home
TC-06	Create Service Card	Fill all fields → Publish	Service appears in Home feed
TC-07	Edit Service Card	Change price → Update	Price updates in feed immediately
TC-08	Delete Service Card	Tap Delete → Confirm	Service removed from feed
TC-09	Search by Category	Tap "Electrician" chip	Only electricians shown
TC-10	Search by Name	Type worker name	Matching workers appear
TC-11	View Worker Profile	Tap worker card	Full profile with services, portfolio, reviews
TC-12	Hire Me	Tap "Hire Me" → Confirm	Notification sent to worker
TC-13	Submit Review	Select 4 stars, write text → Submit	Review appears, rating updates
TC-14	Average Rating	Submit multiple reviews	Average calculates correctly
TC-15	View Notifications	Open Notifications tab	All notifications listed
TC-16	Mark Notification Read	Tap notification	Background changes from blue to white
TC-17	Upload Portfolio Image	Tap "+" → Select image	Image appears in portfolio
TC-18	Logout	Tap Logout	Return to Login screen
TC-19	Session Persistence	Close app → Reopen	Still logged in, goes to Home
TC-20	Empty States	New user, no services/reviews	Appropriate empty state messages
14. DEPLOYMENT CHECKLIST
#	Task	Status
1	Firebase project created and configured	☐
2	google-services.json added to app module	☐
3	Firebase Auth (Email/Password) enabled	☐
4	Firestore database created (production mode)	☐
5	Firestore security rules deployed	☐
6	Firebase Storage rules configured	☐
7	All Gradle dependencies added	☐
8	Internet permission in AndroidManifest	☐
9	Camera permission in AndroidManifest (for ImagePicker)	☐
10	Storage permission in AndroidManifest	☐
11	All screens implemented and tested	☐
12	Navigation between all screens working	☐
13	Real-time listeners working correctly	☐
14	Image upload/download working	☐
15	Search and filter working	☐
16	Rating calculation working correctly	☐
17	APK built successfully (debug)	☐
18	Tested on physical device	☐
19	No crashes on full user flow	☐
20	Code reviewed and cleaned	☐
14.1 Gradle Dependencies (build.gradle app-level)
groovy

dependencies {
    // Kotlin
    implementation "org.jetbrains.kotlin:kotlin-stdlib:1.9.0"
    
    // AndroidX Core
    implementation "androidx.core:core-ktx:1.12.0"
    implementation "androidx.appcompat:appcompat:1.6.1"
    implementation "androidx.constraintlayout:constraintlayout:2.1.4"
    implementation "androidx.recyclerview:recyclerview:1.3.2"
    implementation "androidx.cardview:cardview:1.0.0"
    
    // Material Design
    implementation "com.google.android.material:material:1.11.0"
    
    // Firebase BoM
    implementation platform("com.google.firebase:firebase-bom:32.7.0")
    implementation "com.google.firebase:firebase-auth-ktx"
    implementation "com.google.firebase:firebase-firestore-ktx"
    implementation "com.google.firebase:firebase-storage-ktx"
    implementation "com.google.firebase:firebase-messaging-ktx"
    
    // Lifecycle (ViewModel, LiveData)
    implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0"
    implementation "androidx.lifecycle:lifecycle-livedata-ktx:2.7.0"
    
    // Navigation Component
    implementation "androidx.navigation:navigation-fragment-ktx:2.7.6"
    implementation "androidx.navigation:navigation-ui-ktx:2.7.6"
    
    // Image Loading
    implementation "com.github.bumptech.glide:glide:4.16.0"
    kapt "com.github.bumptech.glide:compiler:4.16.0"
    
    // Image Picker
    implementation "com.github.dhaval2404:imagepicker:2.1"
    
    // CircleImageView
    implementation "de.hdodenhof:circleimageview:3.1.0"
    
    // PhotoView (Zoomable ImageView)
    implementation "com.github.chrisbanes:PhotoView:2.3.0"
    
    // Coroutines
    implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"
    implementation "org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.7.3"
}
14.2 AndroidManifest Permissions
XML

<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
15. FUTURE SCOPE
Feature	Description	Priority
GPS Location	Show workers near customer's location on a map	High
UPI Payments	Integrate payment gateway for direct payments	High
Multi-language	Full Kannada language support	High
Chat/Messaging	In-app chat between customer and worker	Medium
Job Scheduling	Calendar-based appointment booking	Medium
AI Recommendations	Smart worker suggestions based on history	Medium
Video Calling	Quick video consultation before hiring	Low
Government ID Verification	Verify worker identity via Aadhaar/DL	Low
Multi-city Expansion	Expand beyond Karnataka	Low
Analytics Dashboard	Admin panel to track platform metrics	Low
END OF SOP DOCUMENT
How to Use This Document
Copy everything from "STANDARD OPERATING PROCEDURE (SOP)" to "END OF SOP DOCUMENT"
Paste into Google Docs or Microsoft Word
Format the headings (H1, H2, H3) and tables
Export as PDF
Hand the PDF directly to AntiGravity
This document contains everything AntiGravity needs:

✅ Every single screen with detailed prompts
✅ How all screens connect to each other
✅ Complete Firebase database schema
✅ All data models in Kotlin
✅ Frontend design system (colors, fonts, spacing)
✅ Backend business logic (rating calculation, search, hire)
✅ MVVM folder structure
✅ Gradle dependencies
✅ Testing criteria
✅ Deployment checklist
AntiGravity can literally start building screen by screen using the individual screen prompts and refer to the connection map to wire everything together.





019e2739-4aec-723e-982f-38947d228cf1/1778776759374-1000115772.png
019e2739-4aec-723e-982f-38947d228cf1/1778776759879-1000115773.png
019e2739-4aec-723e-982f-38947d228cf1/1778776760839-1000115774.png
019e2739-4aec-723e-982f-38947d228cf1/1778776761562-1000115775.png
019e2739-4aec-723e-982f-38947d228cf1/1778776762527-1000115776.png
019e2739-4aec-723e-982f-38947d228cf1/1778776763243-1000115777.png

Yeah I need a help like you want to do two things now the first thing is I want to create a prompt for each and every single screen how it should be and at last I want to. Like have the Information how these screens are connected to each other as well with that. Extemally I want APDF of a SOP so I can directly give to the anti gravity. And it can make me the whole file. And the SOP should have everything like the front end idea what is the back end idea how the app works and every single thing the project should be and. Everything else in single thing should be added in that SOP file. I will directly give the SOP file to the anti gravity and it should be getting go with the project. That's my idea. Can you do that? Yeah, I want my app to be look like. 1. Project Objective & Impact
The core goal is to move away from inconsistent word-of-mouth hiring and create a "Trust Economy".
For Workers: It turns laborers into micro-entrepreneurs by giving them a digital space to show "Verified Work" and fixed price lists.
For Customers: It provides a reliable way to find local services with transparent pricing and community feedback ("Thumps Up" ratings).
2. Required Screens & User Flow
To satisfy the "App Usage & User Flow" section, you should aim for at least these distinct screens or views:
Worker Portfolio/Profile Screen: This is where the worker uploads photos of completed projects (e.g., a finished cabinet) and lists their skills.
Service Catalog (Main Feed): A searchable list of "Service Cards" (using a CardView layout) showing specific tasks like "Fan Repair: ₹200".
Customer Request/Hire Interface: A simple screen or button that allows a customer to request a call (this should trigger a simulated notification).
Review & Rating Wall: A dedicated area for local residents to post short text feedback and star ratings.
3. Technical Requirements
The document provides specific "Hints" for your implementation:
UI Design: Use CardView for displaying services.
Media: Use ImagePicker to allow workers to document their work through photos.
Backend/Database: Use Firebase Firestore to ensure profile updates and service listings are visible to customers in real-time.
4. Success Criteria (How the app should perform)
Your project will be evaluated based on these specific functional requirements:
Editability: The worker must be able to edit their "Service Card" at any time (prices, descriptions, etc.).
Searchability: The app must include a search bar that allows users to filter by "Category" (e.g., searching specifically for an "Electrician").
Rating Logic: You need to implement a logic that calculates and displays an Average Star Rating based on user feedback., now give me the whole sop and detalled instration pdif that have everything all the workflow and every information that is neaded for the antigravity to work on it

