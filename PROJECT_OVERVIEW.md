# Technical Interview Preparation Tracker - Project Overview

## 🎯 Project Summary

A full-stack web application designed for software engineers to systematically prepare for technical interviews. Features intelligent spaced repetition, interactive flashcards, and comprehensive tracking of coding and system design questions.

## 🏗️ Architecture

### Technology Stack

**Backend**
- Spring Boot 3.2 (Java 17)
- Spring Security + JWT Authentication
- Hibernate/JPA for ORM
- PostgreSQL Database
- RESTful API Architecture

**Frontend**
- HTML5, CSS3, JavaScript (ES6+)
- No frameworks - Pure vanilla JS
- Modern CSS features (Grid, Flexbox, Custom Properties)
- Responsive design principles

**Security**
- BCrypt password hashing
- JWT token-based authentication
- CORS configuration
- Role-based access control ready

## 📁 Project Structure

```
interview-tracker/
├── src/main/
│   ├── java/com/interview/tracker/
│   │   ├── config/
│   │   │   └── SecurityConfig.java          # Spring Security configuration
│   │   ├── controller/
│   │   │   ├── AuthController.java          # Authentication endpoints
│   │   │   └── QuestionController.java      # Question CRUD + Review
│   │   ├── dto/
│   │   │   ├── AuthRequest.java
│   │   │   ├── RegisterRequest.java
│   │   │   ├── AuthResponse.java
│   │   │   ├── QuestionLogRequest.java
│   │   │   └── ReviewRequest.java
│   │   ├── entity/
│   │   │   ├── User.java                    # User entity with relationships
│   │   │   ├── QuestionLog.java             # Question with spaced repetition
│   │   │   └── Difficulty.java              # ENUM for difficulty levels
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   └── QuestionLogRepository.java   # Complex queries for reviews
│   │   ├── security/
│   │   │   ├── JwtUtil.java                 # JWT token management
│   │   │   └── JwtAuthenticationFilter.java # Request interceptor
│   │   ├── service/
│   │   │   ├── UserService.java             # User management
│   │   │   ├── UserDetailsServiceImpl.java  # Spring Security integration
│   │   │   ├── QuestionService.java         # Business logic
│   │   │   └── SpacedRepetitionService.java # SM-2 algorithm
│   │   └── InterviewTrackerApplication.java # Main application
│   └── resources/
│       ├── static/
│       │   ├── css/
│       │   │   └── styles.css               # Complete styling system
│       │   ├── js/
│       │   │   ├── auth.js                  # Authentication utilities
│       │   │   └── app.js                   # Main application logic
│       │   ├── login.html
│       │   ├── register.html
│       │   ├── dashboard.html
│       │   └── index.html
│       └── application.properties           # Configuration
├── database/
│   └── init.sql                             # Optional DB setup script
├── pom.xml                                  # Maven dependencies
├── README.md                                # Full documentation
├── QUICKSTART.md                            # Quick setup guide
└── .gitignore
```

## 🔑 Key Features Explained

### 1. Spaced Repetition Algorithm (SM-2)

The application implements a modified SuperMemo SM-2 algorithm:

```java
// Core algorithm in SpacedRepetitionService.java
public void updateReviewSchedule(QuestionLog questionLog, int performance) {
    // Performance: 0 (blank) to 5 (perfect)
    // Adjusts ease factor based on performance
    // Calculates next review interval
    // First review: 1 day
    // Second review: 6 days
    // Subsequent: interval * ease_factor
}
```

**Features:**
- Adaptive scheduling based on performance
- Ease factor adjustment (1.3 to 2.5+)
- Failed reviews reset interval
- Tracks success rate per question

### 2. Authentication System

**JWT-based authentication:**
- Login/Register endpoints
- Token expires in 24 hours (configurable)
- Bearer token in Authorization header
- Automatic token validation on requests
- Secure password storage with BCrypt

**Security Flow:**
```
1. User registers/logs in
2. Server generates JWT token
3. Client stores token in localStorage
4. Client includes token in all API requests
5. JwtAuthenticationFilter validates token
6. User-specific data access enforced
```

### 3. Database Schema

**Users Table:**
- Stores user credentials
- BCrypt hashed passwords
- One-to-many relationship with questions

**Question_Logs Table:**
- Comprehensive question metadata
- Spaced repetition fields:
  - `times_reviewed`: Total review count
  - `times_correct`: Successful reviews
  - `interval_days`: Current interval
  - `ease_factor`: Learning difficulty
  - `next_review`: Scheduled date
- PostgreSQL ENUM for difficulty levels

### 4. Frontend Architecture

**Design Philosophy:**
- Terminal/code-editor aesthetic
- Dark theme with syntax highlighting colors
- Monospace fonts for dev-friendly feel
- Smooth animations and transitions
- No jQuery or frameworks - pure JavaScript

**Key Components:**
```javascript
// State management
let questions = [];
let currentFilter = 'all';
let reviewQueue = [];

// API communication via fetch
async function apiCall(endpoint, method, body) {
    // Handles authentication
    // Error handling
    // Response parsing
}

// Flashcard system
function flipCard() {
    // CSS 3D transform
    // Smooth 600ms transition
}
```

### 5. Interactive Flashcards

**Features:**
- 3D flip animation (CSS transform)
- Click to reveal answer
- Performance self-assessment (0-5 scale)
- Automatic progression through queue
- Visual feedback with color coding

**CSS Implementation:**
```css
.flashcard {
    perspective: 1000px;
    transform-style: preserve-3d;
    transition: transform 0.6s cubic-bezier(0.4, 0, 0.2, 1);
}

.flashcard.flipped {
    transform: rotateY(180deg);
}
```

## 🔌 API Endpoints

### Authentication
```
POST /api/auth/register
POST /api/auth/login
```

### Questions
```
GET    /api/questions              # Get all user's questions
POST   /api/questions              # Create question
PUT    /api/questions/{id}         # Update question
DELETE /api/questions/{id}         # Delete question
GET    /api/questions/due          # Get questions for review
GET    /api/questions/categories   # Get user's categories
GET    /api/questions/statistics   # Get dashboard stats
POST   /api/questions/review       # Record review performance
```

## 🎨 Design System

### Color Palette
```css
--bg-primary: #0d1117      /* Main background */
--bg-secondary: #161b22    /* Cards, panels */
--bg-tertiary: #21262d     /* Inputs, buttons */
--border-color: #30363d    /* Borders */
--accent-blue: #58a6ff     /* Primary actions */
--accent-green: #3fb950    /* Success, Easy */
--accent-yellow: #d29922   /* Medium */
--accent-red: #f85149      /* Hard, Danger */
```

### Typography
- **Display**: Space Mono (command-line feel)
- **Body**: JetBrains Mono (code editor style)
- **Monospace throughout**: Consistent dev aesthetic

### Animations
- Grid background movement
- Card hover transforms
- Button glow effects
- Modal slide-up
- Flashcard 3D flip
- Loading spinners

## 🔧 Configuration Options

### Application Properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/interview_tracker
spring.datasource.username=postgres
spring.datasource.password=postgres

# Hibernate
spring.jpa.hibernate.ddl-auto=update  # create, update, validate, none

# JWT
jwt.secret=your-secret-key
jwt.expiration=86400000  # 24 hours in milliseconds

# Server
server.port=8080
```

## 🚀 Deployment Considerations

### Production Checklist
- [ ] Change JWT secret to strong random key
- [ ] Update CORS settings for production domain
- [ ] Set `spring.jpa.hibernate.ddl-auto=validate`
- [ ] Enable HTTPS
- [ ] Configure database connection pooling
- [ ] Set up proper logging
- [ ] Add rate limiting
- [ ] Configure session timeout
- [ ] Set up database backups
- [ ] Monitor application health

### Environment Variables
Consider using environment variables for:
- Database credentials
- JWT secret
- API keys
- Server port

## 📊 Performance Features

### Database Optimization
```sql
-- Indexes for fast queries
CREATE INDEX idx_question_logs_user_id ON question_logs(user_id);
CREATE INDEX idx_question_logs_next_review ON question_logs(next_review);
CREATE INDEX idx_question_logs_category ON question_logs(category);
```

### Frontend Optimization
- Minimal bundle size (no frameworks)
- CSS animations (GPU accelerated)
- Lazy loading of question list
- Efficient DOM updates
- LocalStorage for auth persistence

## 🔐 Security Features

1. **Password Security**
   - BCrypt hashing with salt
   - No plain text storage
   - Configurable strength

2. **JWT Tokens**
   - Signed with HS256
   - Expiration validation
   - User-specific claims

3. **Authorization**
   - Per-request validation
   - User-specific data isolation
   - Protected endpoints

4. **CORS Protection**
   - Configurable origins
   - Credential support
   - Method restrictions

## 🧪 Testing Recommendations

### Unit Tests
- Service layer logic
- Spaced repetition algorithm
- JWT token generation/validation

### Integration Tests
- API endpoints
- Database operations
- Authentication flow

### E2E Tests
- User registration/login
- Question CRUD operations
- Review workflow
- Statistics calculation

## 📈 Future Enhancements

### Short Term
- Search functionality
- Export/Import questions
- Mobile responsive improvements
- Dark/Light theme toggle

### Medium Term
- Question tags system
- Study session analytics
- Collaborative features
- Question marketplace

### Long Term
- Mobile apps (iOS/Android)
- AI-powered question generation
- Video explanations
- Interview scheduling integration

## 💡 Learning Resources

This project demonstrates:
- RESTful API design
- JWT authentication
- ORM with Hibernate
- Spaced repetition algorithms
- Modern CSS techniques
- Vanilla JavaScript patterns
- Spring Security configuration
- Database relationship mapping

## 🤝 Contributing Guidelines

1. Fork the repository
2. Create a feature branch
3. Follow existing code style
4. Write tests for new features
5. Update documentation
6. Submit pull request

## 📄 License

MIT License - Free to use, modify, and distribute.

## 🎓 Educational Value

This project is ideal for learning:
- Full-stack development
- Spring Boot ecosystem
- Modern JavaScript
- Database design
- Authentication patterns
- Algorithm implementation
- UI/UX design

Built with passion for helping engineers ace their technical interviews! 🚀
