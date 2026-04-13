// Check authentication on page load
checkAuth();

// State management
let questions = [];
let currentFilter = 'all';
let reviewQueue = [];
let currentReviewIndex = 0;

// Initialize dashboard
document.addEventListener('DOMContentLoaded', () => {
    const username = getUsername();
    document.getElementById('current-username').textContent = `@${username}`;
    
    loadStatistics();
    loadQuestions();
    loadCategories();
    setupEventListeners();
});

function setupEventListeners() {
    // Category filter buttons
    document.querySelectorAll('.category-btn').forEach(btn => {
        btn.addEventListener('click', () => {
            document.querySelectorAll('.category-btn').forEach(b => b.classList.remove('active'));
            btn.classList.add('active');
            currentFilter = btn.dataset.category;
            filterQuestions();
        });
    });
    
    // Question form submission
    document.getElementById('question-form').addEventListener('submit', handleQuestionSubmit);
}

// Load statistics
async function loadStatistics() {
    try {
        const stats = await apiCall('/questions/statistics');
        document.getElementById('total-questions').textContent = stats.totalQuestions;
        document.getElementById('due-questions').textContent = stats.dueForReview;
        document.getElementById('success-rate').textContent = `${stats.overallSuccessRate}%`;
    } catch (error) {
        console.error('Failed to load statistics:', error);
    }
}

// Load all questions
async function loadQuestions() {
    try {
        questions = await apiCall('/questions');
        displayQuestions(questions);
    } catch (error) {
        console.error('Failed to load questions:', error);
    }
}

// Load categories
async function loadCategories() {
    try {
        const categories = await apiCall('/questions/categories');
        const dynamicCategoriesDiv = document.getElementById('dynamic-categories');
        
        dynamicCategoriesDiv.innerHTML = categories.map(category => `
            <button class="category-btn" data-category="${category}">${category}</button>
        `).join('');
        
        // Add event listeners to dynamic category buttons
        dynamicCategoriesDiv.querySelectorAll('.category-btn').forEach(btn => {
            btn.addEventListener('click', () => {
                document.querySelectorAll('.category-btn').forEach(b => b.classList.remove('active'));
                btn.classList.add('active');
                currentFilter = btn.dataset.category;
                filterQuestions();
            });
        });
    } catch (error) {
        console.error('Failed to load categories:', error);
    }
}

// Display questions
function displayQuestions(questionsToDisplay) {
    const container = document.getElementById('questions-container');
    
    if (questionsToDisplay.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <div class="empty-state-icon">📝</div>
                <h3>No questions found</h3>
                <p>Add questions or change your filter</p>
            </div>
        `;
        return;
    }
    
    container.innerHTML = `
        <div class="questions-grid">
            ${questionsToDisplay.map(q => createQuestionCard(q)).join('')}
        </div>
    `;
}

// Create question card HTML
function createQuestionCard(question) {
    const successRate = question.timesReviewed > 0 
        ? Math.round((question.timesCorrect / question.timesReviewed) * 100) 
        : 0;
    
    const nextReviewDate = new Date(question.nextReview);
    const isOverdue = nextReviewDate <= new Date();
    
    return `
        <div class="question-card">
            <div class="question-header">
                <div class="question-meta">
                    <span class="badge badge-${question.difficulty.toLowerCase()}">${question.difficulty}</span>
                    <span class="badge badge-category">${question.category}</span>
                </div>
            </div>
            
            <div class="question-text">${question.question}</div>
            
            <div class="question-stats">
                <span>📊 Reviewed: ${question.timesReviewed}x</span>
                <span>✅ Success: ${successRate}%</span>
                <span ${isOverdue ? 'style="color: var(--accent-red)"' : ''}>
                    ⏰ Next: ${nextReviewDate.toLocaleDateString()}
                </span>
            </div>
            
            <div class="question-actions">
                <button class="btn btn-sm" onclick="editQuestion(${question.id})">Edit</button>
                <button class="btn btn-sm btn-danger" onclick="deleteQuestion(${question.id})">Delete</button>
            </div>
        </div>
    `;
}

// Filter questions
function filterQuestions() {
    let filtered = questions;
    
    if (currentFilter === 'all') {
        filtered = questions;
        document.getElementById('view-title').textContent = 'All Questions';
    } else if (currentFilter === 'due') {
        filtered = questions.filter(q => new Date(q.nextReview) <= new Date());
        document.getElementById('view-title').textContent = 'Due for Review';
    } else {
        filtered = questions.filter(q => q.category === currentFilter);
        document.getElementById('view-title').textContent = currentFilter;
    }
    
    displayQuestions(filtered);
}

// Modal functions
function openAddModal() {
    document.getElementById('modal-title').textContent = 'Add Question';
    document.getElementById('question-form').reset();
    document.getElementById('question-id').value = '';
    document.getElementById('question-modal').classList.add('active');
}

function closeModal() {
    document.getElementById('question-modal').classList.remove('active');
}

async function editQuestion(id) {
    const question = questions.find(q => q.id === id);
    if (!question) return;
    
    document.getElementById('modal-title').textContent = 'Edit Question';
    document.getElementById('question-id').value = question.id;
    document.getElementById('category').value = question.category;
    document.getElementById('difficulty').value = question.difficulty;
    document.getElementById('question').value = question.question;
    document.getElementById('answer').value = question.answer;
    document.getElementById('question-modal').classList.add('active');
}

async function handleQuestionSubmit(e) {
    e.preventDefault();
    
    const questionId = document.getElementById('question-id').value;
    const data = {
        category: document.getElementById('category').value,
        difficulty: document.getElementById('difficulty').value,
        question: document.getElementById('question').value,
        answer: document.getElementById('answer').value,
    };
    
    try {
        if (questionId) {
            // Update existing question
            await apiCall(`/questions/${questionId}`, 'PUT', data);
        } else {
            // Create new question
            await apiCall('/questions', 'POST', data);
        }
        
        closeModal();
        await loadQuestions();
        await loadStatistics();
        await loadCategories();
        filterQuestions();
    } catch (error) {
        alert('Failed to save question: ' + error.message);
    }
}

async function deleteQuestion(id) {
    if (!confirm('Are you sure you want to delete this question?')) return;
    
    try {
        await apiCall(`/questions/${id}`, 'DELETE');
        await loadQuestions();
        await loadStatistics();
        await loadCategories();
        filterQuestions();
    } catch (error) {
        alert('Failed to delete question: ' + error.message);
    }
}

// Review/Flashcard functions
async function startReview() {
    try {
        reviewQueue = await apiCall('/questions/due');
        
        if (reviewQueue.length === 0) {
            alert('No questions due for review! Come back later.');
            return;
        }
        
        currentReviewIndex = 0;
        document.getElementById('questions-container').style.display = 'none';
        document.querySelector('.content-header').style.display = 'none';
        document.getElementById('flashcard-view').style.display = 'block';
        
        showCurrentFlashcard();
    } catch (error) {
        alert('Failed to load review questions: ' + error.message);
    }
}

function showCurrentFlashcard() {
    if (currentReviewIndex >= reviewQueue.length) {
        exitReview();
        alert('Review complete! Great job! 🎉');
        return;
    }
    
    const question = reviewQueue[currentReviewIndex];
    document.getElementById('question-content').textContent = question.question;
    document.getElementById('answer-content').textContent = question.answer;
    
    // Reset flip state
    document.getElementById('flashcard').classList.remove('flipped');
}

function flipCard() {
    document.getElementById('flashcard').classList.toggle('flipped');
}

async function recordPerformance(performance) {
    const question = reviewQueue[currentReviewIndex];
    
    try {
        await apiCall('/questions/review', 'POST', {
            questionId: question.id,
            performance: performance
        });
        
        // Move to next question
        currentReviewIndex++;
        showCurrentFlashcard();
        
        // Reload statistics
        await loadStatistics();
    } catch (error) {
        alert('Failed to record review: ' + error.message);
    }
}

function exitReview() {
    document.getElementById('flashcard-view').style.display = 'none';
    document.getElementById('questions-container').style.display = 'block';
    document.querySelector('.content-header').style.display = 'flex';
    
    // Reload questions to show updated review dates
    loadQuestions();
    filterQuestions();
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modal = document.getElementById('question-modal');
    if (event.target === modal) {
        closeModal();
    }
}
