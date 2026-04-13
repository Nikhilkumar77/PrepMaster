# Quick Start Guide

Get up and running with the Interview Tracker in 5 minutes!

## Prerequisites Check

```bash
# Check Java version (need 17+)
java -version

# Check Maven version
mvn -version

# Check PostgreSQL is running
psql --version
```

## Step 1: Database Setup (2 minutes)

```bash
# Login to PostgreSQL
psql -U postgres

# Create database
CREATE DATABASE interview_tracker;

# Exit
\q
```

## Step 2: Configure Application (1 minute)

Edit `src/main/resources/application.properties`:

```properties
# Update these lines with your PostgreSQL credentials
spring.datasource.username=postgres
spring.datasource.password=your_password
```

## Step 3: Run Application (2 minutes)

```bash
# Navigate to project directory
cd interview-tracker

# Run the application
mvn spring-boot:run
```

Wait for the message: `Started InterviewTrackerApplication`

## Step 4: Access Application

Open your browser:
```
http://localhost:8080
```

You'll be redirected to the login page. Click "Create one" to register!

## First Steps in the App

1. **Register**: Create your account
2. **Add a Question**: Click "+ Add Question"
3. **Fill in Details**:
   - Category: Java
   - Difficulty: Easy
   - Question: "What is polymorphism?"
   - Answer: Your answer here
4. **Start Review**: Click "Start Review" to practice!

## Troubleshooting

### Port 8080 Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Database Connection Failed
- Verify PostgreSQL is running
- Check username/password in application.properties
- Ensure database `interview_tracker` exists

### JWT Secret Key Error
- Update jwt.secret in application.properties to a long random string

## Sample Questions to Add

Try adding these to get started:

**Java**
- Q: "Difference between == and .equals()?"
- A: "== compares references, .equals() compares content"

**SQL**
- Q: "What's an INNER JOIN?"
- A: "Returns only matching rows from both tables"

**Frontend**
- Q: "What is the Virtual DOM?"
- A: "Lightweight copy of the real DOM for efficient updates"

## Next Steps

- Explore the category filter in the sidebar
- Check your statistics dashboard
- Try the spaced repetition review system
- Add questions from different categories

## Need Help?

- Check the full README.md for detailed information
- Review application logs in the terminal
- Verify database connection with `psql -U postgres -d interview_tracker`

Happy studying! 🚀
