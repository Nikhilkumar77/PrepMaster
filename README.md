# 🎯 PrepMaster

Master your technical interview preparation with intelligent spaced repetition.

## Features

### Core Features
- **Question Management**: Add, edit, and delete interview questions with categorization
- **Spaced Repetition**: Smart algorithm (SM-2) calculates optimal review schedules based on your performance
- **Interactive Flashcards**: Beautiful flip animations for reviewing questions
- **Performance Tracking**: Detailed statistics on review history and success rates
- **Category Filtering**: Organize questions by topic (Java, SQL, Frontend, System Design, etc.)
- **Multi-User Support**: Spring Security authentication with JWT tokens

### Technical Stack
- **Backend**: Spring Boot 3.2, Java 17
- **Security**: Spring Security with JWT authentication
- **Database**: PostgreSQL with Hibernate/JPA
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Design**: Terminal/code-editor inspired aesthetic with dark theme

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL 12 or higher
- Modern web browser

## Setup Instructions

### 1. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE interview_tracker;
```

The application will automatically create the necessary tables on first run.

### 2. Configuration

Edit `src/main/resources/application.properties` to match your database settings:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/interview_tracker
spring.datasource.username=your_username
spring.datasource.password=your_password
```

**Important**: Change the JWT secret key in production:
```properties
jwt.secret=your-secret-key-here-change-this-in-production-make-it-long-and-secure
```

### 3. Build and Run

Using Maven:

```bash
# Navigate to project directory
cd interview-tracker

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access the Application

Open your browser and navigate to:
- Main page: `http://localhost:8080`
- Login: `http://localhost:8080/login.html`
- Register: `http://localhost:8080/register.html`

## Usage Guide

### Getting Started

1. **Register an Account**: Create your account with username, email, and password
2. **Add Questions**: Click "Add Question" to create your first interview question
3. **Categorize**: Organize questions by topic and set difficulty levels
4. **Review**: Click "Start Review" to practice questions due for review
5. **Self-Assess**: After viewing the answer, rate your performance (0-5)

### Spaced Repetition Algorithm

The application uses a modified SuperMemo SM-2 algorithm:

- **Performance Scale**:
  - 0: Complete blackout (no recall)
  - 1: Wrong answer but felt familiar
  - 2: Correct with significant difficulty
  - 3: Correct with some hesitation
  - 4: Correct easily
  - 5: Perfect recall

- **Review Schedule**:
  - First review: 1 day
  - Second review: 6 days
  - Subsequent reviews: Calculated based on ease factor and previous interval
  - Failed reviews (< 3): Reset to 1 day

### API Endpoints

#### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

#### Questions
- `GET /api/questions` - Get all user's questions
- `POST /api/questions` - Create new question
- `PUT /api/questions/{id}` - Update question
- `DELETE /api/questions/{id}` - Delete question
- `GET /api/questions/due` - Get questions due for review
- `GET /api/questions/categories` - Get all user's categories
- `GET /api/questions/statistics` - Get user statistics
- `POST /api/questions/review` - Record review performance

## Project Structure

```
interview-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/interview/tracker/
│   │   │   ├── config/           # Security configuration
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/              # Data transfer objects
│   │   │   ├── entity/           # JPA entities
│   │   │   ├── repository/       # Data repositories
│   │   │   ├── security/         # JWT security
│   │   │   └── service/          # Business logic
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/          # Stylesheets
│   │       │   └── js/           # JavaScript files
│   │       └── application.properties
│   └── test/                     # Test files
└── pom.xml                       # Maven dependencies
```

## Database Schema

### Users Table
- `id` - Primary key
- `username` - Unique username
- `email` - Unique email
- `password` - BCrypt hashed password
- `created_at` - Account creation timestamp

### Question_Logs Table
- `id` - Primary key
- `user_id` - Foreign key to users
- `question` - Question text
- `answer` - Answer/solution
- `category` - Topic category
- `difficulty` - ENUM (EASY, MEDIUM, HARD)
- `times_reviewed` - Review count
- `times_correct` - Correct review count
- `last_reviewed` - Last review timestamp
- `next_review` - Next scheduled review
- `interval_days` - Current interval in days
- `ease_factor` - SM-2 ease factor
- `created_at`, `updated_at` - Timestamps

## Design Philosophy

The application features a terminal/code-editor inspired aesthetic:
- Dark theme with syntax-highlighting-inspired colors
- Monospace fonts (JetBrains Mono, Space Mono)
- Command-line inspired interactions
- Animated grid background
- Smooth transitions and micro-interactions
- Accessibility-first design

## Future Enhancements

- Export/Import questions (JSON, CSV)
- Collaborative question sharing
- Tag system for more granular categorization
- Study session analytics and insights
- Mobile-responsive design improvements
- Dark/light theme toggle
- Question search functionality
- Bulk operations

## Contributing

Feel free to submit issues and enhancement requests!

## License

MIT License - feel free to use this project for learning and development.

## Support

For issues or questions:
1. Check the console logs (browser and application)
2. Verify database connection
3. Ensure JWT token is valid
4. Check CORS settings if accessing from different origin

## Credits

Built with ❤️ for software engineers preparing for technical interviews.
