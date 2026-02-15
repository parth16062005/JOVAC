// API Base URL
const API_URL = 'http://localhost:8080/api/quotes';

// Global variable to store current quote ID
let currentQuoteId = null;

// Show toast notification
function showToast(message, type = 'success') {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.className = `toast show ${type}`;

    setTimeout(() => {
        toast.className = 'toast';
    }, 3000);
}

// Get Random Quote
function getRandomQuote() {
    fetch(`${API_URL}/random`)
        .then(response => {
            if (!response.ok) {
                throw new Error('No quotes available');
            }
            return response.json();
        })
        .then(data => {
            displayMainQuote(data);
            showToast('New quote loaded! 🎉');
        })
        .catch(error => {
            showToast('Please add some quotes first!', 'error');
            console.error('Error:', error);
        });
}

// Display main quote
function displayMainQuote(quote) {
    currentQuoteId = quote.id;
    document.getElementById('quoteText').textContent = `"${quote.text}"`;
    document.getElementById('quoteAuthor').textContent = `- ${quote.author}`;
    document.getElementById('likesCount').textContent = quote.likesCount;
    document.getElementById('likeBtn').disabled = false;
}

// Like current quote
function likeCurrentQuote() {
    if (!currentQuoteId) {
        showToast('Please select a quote first!', 'error');
        return;
    }

    fetch(`${API_URL}/${currentQuoteId}/like`, {
        method: 'PUT'
    })
        .then(response => response.json())
        .then(data => {
            document.getElementById('likesCount').textContent = data.likesCount;
            showToast('Quote liked! ❤️');
        })
        .catch(error => {
            showToast('Error liking quote', 'error');
            console.error('Error:', error);
        });
}

// Get all quotes
function getAllQuotes() {
    fetch(API_URL)
        .then(response => response.json())
        .then(data => {
            displayQuotesList(data, 'allQuotesList');
            if (data.length === 0) {
                document.getElementById('allQuotesList').innerHTML = '<p style="text-align:center; color:#666;">No quotes yet. Add your first quote! 📝</p>';
            }
        })
        .catch(error => {
            showToast('Error fetching quotes', 'error');
            console.error('Error:', error);
        });
}

// Get quotes by category
function getQuotesByCategory(category) {
    fetch(`${API_URL}/category/${category}`)
        .then(response => response.json())
        .then(data => {
            displayQuotesList(data, 'allQuotesList');
            showToast(`Showing ${category} quotes 📂`);
            if (data.length === 0) {
                document.getElementById('allQuotesList').innerHTML = `<p style="text-align:center; color:#666;">No ${category} quotes found. Add one! 📝</p>`;
            }
        })
        .catch(error => {
            showToast('Error fetching quotes', 'error');
            console.error('Error:', error);
        });
}

// Get top liked quotes
function getTopQuotes() {
    fetch(`${API_URL}/top`)
        .then(response => response.json())
        .then(data => {
            displayQuotesList(data, 'topQuotesList');
            if (data.length === 0) {
                document.getElementById('topQuotesList').innerHTML = '<p style="text-align:center; color:#666;">No quotes yet! 📝</p>';
            } else {
                showToast('Showing trending quotes! 🔥');
            }
        })
        .catch(error => {
            showToast('Error fetching top quotes', 'error');
            console.error('Error:', error);
        });
}

// Display quotes list - UPDATED WITH DELETE BUTTON
function displayQuotesList(quotes, elementId) {
    const container = document.getElementById(elementId);

    if (quotes.length === 0) {
        container.innerHTML = '<p style="text-align:center;">No quotes found.</p>';
        return;
    }

    container.innerHTML = quotes.map(quote => `
        <div class="quote-item">
            <p class="text">"${quote.text}"</p>
            <p class="author">- ${quote.author}</p>
            <span class="category">${quote.category}</span>
            <p class="likes">❤️ ${quote.likesCount} likes</p>
            <button class="btn-delete" onclick="deleteQuote(${quote.id})">🗑️ Delete</button>
        </div>
    `).join('');
}

// Add new quote
function addNewQuote() {
    const text = document.getElementById('newQuoteText').value.trim();
    const author = document.getElementById('newAuthor').value.trim();
    const category = document.getElementById('newCategory').value;

    if (!text || !author || !category) {
        showToast('Please fill all fields!', 'error');
        return;
    }

    const quoteData = {
        text: text,
        author: author,
        category: category
    };

    fetch(API_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(quoteData)
    })
        .then(response => response.json())
        .then(data => {
            showToast('Quote added successfully! ✨');
            // Clear form
            document.getElementById('newQuoteText').value = '';
            document.getElementById('newAuthor').value = '';
            document.getElementById('newCategory').value = '';
            // Refresh all quotes list
            getAllQuotes();
        })
        .catch(error => {
            showToast('Error adding quote', 'error');
            console.error('Error:', error);
        });
}

// Delete quote - NEW FUNCTION
function deleteQuote(quoteId) {
    if (!confirm('Are you sure you want to delete this quote?')) {
        return;
    }

    fetch(`${API_URL}/${quoteId}`, {
        method: 'DELETE'
    })
        .then(response => {
            if (response.ok) {
                showToast('Quote deleted successfully! 🗑️');
                getAllQuotes(); // Refresh list
            } else {
                throw new Error('Failed to delete');
            }
        })
        .catch(error => {
            showToast('Error deleting quote', 'error');
            console.error('Error:', error);
        });
}

// Load all quotes on page load
window.addEventListener('load', () => {
    getAllQuotes();
});