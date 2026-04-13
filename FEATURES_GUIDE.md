# Features & User Interface Guide

## 🎨 Visual Design

### Design Theme: Terminal/Code Editor Aesthetic
The application features a distinctive dark theme inspired by modern code editors and terminal interfaces, specifically designed for software engineers:

- **Color Scheme**: Dark backgrounds (#0d1117) with syntax-highlighting-inspired accents
- **Typography**: Monospace fonts (JetBrains Mono, Space Mono) throughout
- **Animations**: Smooth transitions, 3D transforms, and micro-interactions
- **Layout**: Grid-based with animated background patterns

## 📱 Pages & Features

### 1. Login Page (`/login.html`)

**Visual Elements:**
- Centered authentication box with glowing border effects
- Terminal-style prompt (`$ login`)
- Form with username and password fields
- Animated loading state during submission
- Link to registration page

**Features:**
- JWT token-based authentication
- Form validation
- Error message display
- Auto-redirect on success
- Remember me (localStorage)

### 2. Registration Page (`/register.html`)

**Visual Elements:**
- Similar design to login page
- Terminal-style prompt (`$ register`)
- Three input fields: username, email, password
- Inline validation hints

**Features:**
- Account creation
- Duplicate username/email prevention
- Password strength requirements
- Automatic login after registration
- Link back to login page

### 3. Dashboard (`/dashboard.html`)

The main application interface with three primary sections:

#### A. Header Bar
**Visual Elements:**
- Sticky header with backdrop blur
- Logo with blinking cursor animation (`> interview.prep()`)
- Username display with @ prefix
- Logout button

**Features:**
- Persistent across scrolling
- Current user identification
- One-click logout

#### B. Left Sidebar (Statistics & Filters)

**Statistics Cards:**
1. **Total Questions** - Count of all questions in database
2. **Due for Review** - Questions needing immediate attention
3. **Success Rate** - Overall performance percentage

**Category Filter:**
- "All Questions" - Default view
- "Due for Review" - Urgent questions only
- Dynamic category list (Java, SQL, Frontend, etc.)
- Active state highlighting
- Smooth hover effects

**Visual Design:**
- Card-based layout with borders
- Hover animations (translate + glow)
- Color-coded statistics
- Sticky positioning for easy access

#### C. Main Content Area

**Content Header:**
- Dynamic title based on current filter
- Action buttons:
  - "+ Add Question" - Opens modal (primary blue)
  - "Start Review" - Begins flashcard session (green)

**Questions Grid:**
Each question card displays:
- **Difficulty Badge**: Color-coded (Easy=Green, Medium=Yellow, Hard=Red)
- **Category Badge**: Blue with topic name
- **Question Text**: Full question display
- **Statistics Row**:
  - Review count (📊 Reviewed: Nx)
  - Success rate (✅ Success: X%)
  - Next review date (⏰ Next: Date) - Red if overdue
- **Action Buttons**: Edit and Delete

**Card Interactions:**
- Hover effect: Slide right with colored left border
- Click to expand (future feature)
- Smooth transitions on all states

### 4. Add/Edit Question Modal

**Visual Elements:**
- Full-screen overlay with blur
- Centered modal with slide-up animation
- Form with organized fields
- Close button (X) with rotate animation on hover

**Form Fields:**
1. **Category Dropdown**
   - Predefined categories
   - Java, SQL, Frontend, System Design, etc.
   
2. **Difficulty Dropdown**
   - Easy, Medium, Hard
   - Maps to PostgreSQL ENUM
   
3. **Question Textarea**
   - Multi-line input
   - Placeholder text
   - Auto-expanding
   
4. **Answer Textarea**
   - Full explanation area
   - Code formatting support
   - Rich text ready

**Features:**
- Add new questions
- Edit existing questions
- Form validation
- Cancel/Save actions
- Keyboard shortcuts (ESC to close)

### 5. Flashcard Review Mode

**Activation:**
- Click "Start Review" button
- Loads all questions due for review
- Replaces main content area

**Flashcard Design:**

**Front Side (Question):**
- Large centered card (800x500px)
- Blue glow effect
- "QUESTION" label in top-left
- Centered question text (1.25rem)
- Hint text at bottom: "Click to reveal answer →"
- Pulsing animation on hint

**Back Side (Answer):**
- Revealed with 3D flip animation (180° Y-axis)
- Green glow effect
- "ANSWER" label in top-left
- Centered answer text
- Same dimensions as front

**3D Flip Animation:**
```
Duration: 600ms
Easing: cubic-bezier(0.4, 0, 0.2, 1)
Transform: rotateY(180deg)
Perspective: 1000px
```

**Performance Rating Buttons:**
Six color-coded options arranged horizontally:

1. **Blank** (Purple) - "Total blackout"
   - Score: 0
   - Effect: Reset to 1 day

2. **Wrong** (Red) - "Incorrect answer"
   - Score: 1
   - Effect: Reset to 1 day

3. **Hard** (Orange) - "Correct w/ difficulty"
   - Score: 2
   - Effect: Short interval increase

4. **Good** (Yellow) - "Correct w/ hesitation"
   - Score: 3
   - Effect: Normal interval increase

5. **Easy** (Blue) - "Correct easily"
   - Score: 4
   - Effect: Larger interval increase

6. **Perfect** (Green) - "Perfect recall"
   - Score: 5
   - Effect: Maximum interval increase

**Button Interactions:**
- Hover: Scale up + glow effect
- Click: Records performance + advances to next card
- Updates spaced repetition algorithm
- Shows next question automatically

**Review Session Features:**
- Progress through queue automatically
- Exit review button at bottom
- Completion message when done
- Statistics update in real-time

## 🎯 User Workflows

### Workflow 1: Adding a Question
```
1. Dashboard → Click "+ Add Question"
2. Modal opens with slide animation
3. Select Category from dropdown
4. Select Difficulty level
5. Type Question in textarea
6. Type Answer in textarea
7. Click "Save Question"
8. Modal closes, question appears in list
9. Statistics update automatically
```

### Workflow 2: Reviewing Questions
```
1. Dashboard → Check "Due for Review" count
2. Click "Start Review" button
3. Flashcard appears with question
4. Think about the answer
5. Click card to flip and reveal answer
6. Rate your performance (0-5)
7. Next card appears automatically
8. Repeat until queue is empty
9. Completion message shows
10. Statistics reflect new review data
```

### Workflow 3: Filtering Questions
```
1. Dashboard → Look at sidebar
2. Click category button (e.g., "Java")
3. Main content filters to show only Java questions
4. View title updates to "Java"
5. Question count reflects filtered results
6. Click "All Questions" to reset filter
```

### Workflow 4: Editing a Question
```
1. Find question in list
2. Click "Edit" button
3. Modal opens with pre-filled data
4. Modify any fields
5. Click "Save Question"
6. Question updates in list
7. Review schedule preserved
```

## 🎨 Animations & Micro-interactions

### Background
- **Animated Grid**: Infinite loop, moves diagonally
- **Duration**: 20 seconds
- **Effect**: Subtle depth and movement

### Cards
- **Hover Transform**: TranslateX(8px)
- **Border Accent**: ScaleY from 0 to 1
- **Box Shadow**: Appears on hover
- **Transition**: 300ms ease

### Buttons
- **Hover**: TranslateY(-2px) + Glow
- **Primary**: Stronger blue glow
- **Success**: Green glow
- **Danger**: Red glow
- **Loading State**: Rotating spinner

### Modal
- **Entry**: Slide up 30px + Fade in
- **Overlay**: Fade in backdrop blur
- **Exit**: Reverse animation
- **Duration**: 300ms

### Flashcard
- **Flip**: 3D rotate on Y-axis
- **Duration**: 600ms
- **Easing**: Custom cubic-bezier
- **Cursor**: Pointer to indicate clickability

### Form Elements
- **Focus**: Border color change + Glow
- **Input**: 300ms transition
- **Validation**: Red border on error
- **Success**: Green border on valid

## 🔤 Typography Hierarchy

### Headings
- **H1**: 2rem, Space Mono, Bold
- **H2**: 1.5rem, Space Mono, Bold
- **H3**: 1.25rem, Space Mono, Bold

### Body
- **Primary**: 0.9rem, JetBrains Mono
- **Secondary**: 0.85rem, JetBrains Mono
- **Small**: 0.75rem, JetBrains Mono

### Special Elements
- **Code**: JetBrains Mono
- **Buttons**: 0.9rem, JetBrains Mono, Medium
- **Labels**: 0.75rem, Uppercase, Letter-spacing: 1px

## 📊 Dashboard Statistics

### Real-time Updates
Statistics update automatically after:
- Adding a question
- Deleting a question
- Completing a review
- Editing question details

### Calculated Metrics
1. **Total Questions**: COUNT of all user's questions
2. **Due for Review**: COUNT where next_review <= NOW()
3. **Success Rate**: (times_correct / times_reviewed) * 100

### Visual Feedback
- Numbers animate on update
- Color-coded values (blue for counts)
- Large, prominent display
- Update without page refresh

## 🎨 Color Coding System

### Difficulty Levels
- **Easy**: Green (#3fb950) - Beginner-friendly
- **Medium**: Yellow (#d29922) - Intermediate
- **Hard**: Red (#f85149) - Advanced

### Categories
- **All**: Blue (#58a6ff) - Primary accent

### Performance Ratings
- **0 (Blank)**: Purple (#bc8cff)
- **1 (Wrong)**: Red (#f85149)
- **2 (Hard)**: Orange (#ff9b5b)
- **3 (Good)**: Yellow (#d29922)
- **4 (Easy)**: Blue (#58a6ff)
- **5 (Perfect)**: Green (#3fb950)

### UI States
- **Hover**: Border color changes to accent
- **Active**: Stronger glow effect
- **Disabled**: Reduced opacity
- **Loading**: Spinning blue indicator

## 📱 Responsive Behavior

### Desktop (>968px)
- Two-column layout (sidebar + main)
- Full feature set visible
- Optimal card sizes

### Tablet (640px - 968px)
- Single column layout
- Sidebar above main content
- Slightly reduced card sizes

### Mobile (<640px)
- Full-width elements
- Stacked performance buttons
- Reduced padding/margins
- Touch-optimized interactions

## 🎯 Empty States

### No Questions
```
Icon: 📝 (Large)
Title: "No questions yet"
Message: "Add your first interview question to get started"
Action: Prominent "Add Question" button
```

### No Due Reviews
```
Icon: ✅
Title: "All caught up!"
Message: "No questions due for review right now"
Action: "Add more questions" or "Review all"
```

### Filtered Results Empty
```
Icon: 🔍
Title: "No questions found"
Message: "Try a different category or add questions"
Action: "Clear filter" button
```

## 🚀 Performance Indicators

### Loading States
- Button text changes to spinner
- Disable during API calls
- Smooth transitions
- User feedback on all actions

### Success Feedback
- Modal closes on success
- List updates automatically
- Statistics refresh
- Subtle success indication

### Error Handling
- Red error messages
- Maintain user input on error
- Clear error descriptions
- Retry options

This comprehensive feature set provides a professional, production-ready interview preparation tool with exceptional UX! 🎉
