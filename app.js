// Nepali Typing Practice Application - Vanilla JavaScript

// Practice texts in Nepali
const practiceTexts = [
    'नमस्कार म नेपाली सिक्दै छु',
    'नेपाल एक सुन्दर देश हो',
    'काठमाडौं नेपालको राजधानी हो',
    'म नेपाली भाषा बोल्छु',
    'हिमाल धेरै अग्लो छ',
    'नेपालमा धेरै संस्कृति छ',
    'म टाइपिंग सिक्दै छु',
    'यो धेरै राम्रो अभ्यास हो'
];

// Virtual keyboard layout
const keyboardLayout = [
    ['क', 'ख', 'ग', 'घ', 'ङ', 'च', 'छ', 'ज', 'झ', 'ञ'],
    ['ट', 'ठ', 'ड', 'ढ', 'ण', 'त', 'थ', 'द', 'ध', 'न'],
    ['प', 'फ', 'ब', 'भ', 'म', 'य', 'र', 'ल', 'व', 'श'],
    ['ष', 'स', 'ह', 'क्ष', 'त्र', 'ज्ञ', 'अ', 'आ', 'इ', 'ई'],
    ['उ', 'ऊ', 'ए', 'ऐ', 'ओ', 'औ', 'ं', 'ः', '।']
];

// Application state
let state = {
    currentText: '',
    userInput: '',
    isStarted: false,
    isCompleted: false,
    startTime: null,
    endTime: null,
    stats: {
        wpm: 0,
        accuracy: 0,
        time: 0,
        correctChars: 0,
        totalChars: 0
    },
    activeKey: ''
};

// Initialize the application
function init() {
    loadNewText();
    setupEventListeners();
    render();
}

// Load a random practice text
function loadNewText() {
    const randomText = practiceTexts[Math.floor(Math.random() * practiceTexts.length)];
    state = {
        currentText: randomText,
        userInput: '',
        isStarted: false,
        isCompleted: false,
        startTime: null,
        endTime: null,
        stats: {
            wpm: 0,
            accuracy: 0,
            time: 0,
            correctChars: 0,
            totalChars: randomText.length
        },
        activeKey: randomText[0]
    };
    render();
}

// Start typing practice
function startTyping() {
    state.isStarted = true;
    state.startTime = Date.now();
    render();
    document.getElementById('userInput').focus();
}

// Complete typing practice
function completeTyping() {
    state.isCompleted = true;
    state.endTime = Date.now();
    state.isStarted = false;
    updateStats();
    render();
}

// Update statistics
function updateStats() {
    if (!state.startTime) return;

    const currentTime = state.endTime || Date.now();
    const timeInSeconds = (currentTime - state.startTime) / 1000;
    const timeInMinutes = timeInSeconds / 60;

    // Calculate WPM (words per minute) - assuming average word length of 5 characters
    const wordsTyped = state.userInput.length / 5;
    const wpm = timeInMinutes > 0 ? Math.round(wordsTyped / timeInMinutes) : 0;

    // Calculate accuracy
    let correctChars = 0;
    for (let i = 0; i < state.userInput.length; i++) {
        if (state.userInput[i] === state.currentText[i]) {
            correctChars++;
        }
    }
    const accuracy = state.userInput.length > 0 ? Math.round((correctChars / state.userInput.length) * 100) : 100;

    state.stats = {
        wpm,
        accuracy,
        time: Math.round(timeInSeconds),
        correctChars,
        totalChars: state.currentText.length
    };
}

// Handle input change
function handleInputChange(e) {
    if (!state.isStarted) return;
    
    const value = e.target.value;
    
    // Only allow input up to the length of current text
    if (value.length <= state.currentText.length) {
        state.userInput = value;
        
        // Highlight the next expected character on keyboard
        if (value.length < state.currentText.length) {
            state.activeKey = state.currentText[value.length];
        }
        
        // Update stats in real-time
        updateStats();
        
        // Check if completed
        if (value === state.currentText) {
            completeTyping();
        } else {
            render();
        }
    }
}

// Handle key press
function handleKeyPress(e) {
    if (!state.isStarted && e.key !== 'Enter') {
        startTyping();
    }
}

// Setup event listeners
function setupEventListeners() {
    // Re-setup on each render
    setTimeout(() => {
        const inputElement = document.getElementById('userInput');
        if (inputElement) {
            inputElement.addEventListener('input', handleInputChange);
            inputElement.addEventListener('keypress', handleKeyPress);
        }
        
        const startBtn = document.getElementById('startBtn');
        if (startBtn) {
            startBtn.addEventListener('click', startTyping);
        }
        
        const newTextBtn = document.getElementById('newTextBtn');
        if (newTextBtn) {
            newTextBtn.addEventListener('click', loadNewText);
        }
        
        const practiceAgainBtn = document.getElementById('practiceAgainBtn');
        if (practiceAgainBtn) {
            practiceAgainBtn.addEventListener('click', loadNewText);
        }
    }, 0);
}

// Render text display with colored characters
function renderTextDisplay() {
    return state.currentText.split('').map((char, index) => {
        let className = '';
        if (index < state.userInput.length) {
            className = state.userInput[index] === char ? 'correct' : 'incorrect';
        } else if (index === state.userInput.length) {
            className = 'current';
        }
        return `<span class="${className}">${char}</span>`;
    }).join('');
}

// Render keyboard
function renderKeyboard() {
    let html = '<div class="keyboard"><h3>नेपाली कीबोर्ड</h3>';
    
    keyboardLayout.forEach(row => {
        html += '<div class="keyboard-row">';
        row.forEach(key => {
            const activeClass = state.activeKey === key ? 'active' : '';
            html += `<div class="key ${activeClass}">${key}</div>`;
        });
        html += '</div>';
    });
    
    // Add spacebar
    const spaceActiveClass = state.activeKey === ' ' ? 'active' : '';
    html += `<div class="keyboard-row"><div class="key spacebar ${spaceActiveClass}">Space</div></div>`;
    html += '</div>';
    
    return html;
}

// Main render function
function render() {
    const root = document.getElementById('root');
    
    if (state.isCompleted) {
        root.innerHTML = `
            <div class="app-container">
                <div class="header">
                    <h1>🇳🇵 नेपाली टाइपिंग अभ्यास</h1>
                    <p>Nepali Keyboard Typing Practice</p>
                </div>
                <div class="completion-message">
                    <h2>🎉 बधाई छ! Congratulations!</h2>
                    <p>You completed the typing practice!</p>
                    <p><strong>Speed:</strong> ${state.stats.wpm} WPM</p>
                    <p><strong>Accuracy:</strong> ${state.stats.accuracy}%</p>
                    <p><strong>Time:</strong> ${state.stats.time} seconds</p>
                    <div class="controls" style="margin-top: 20px;">
                        <button id="practiceAgainBtn" class="btn btn-primary">Practice Again</button>
                    </div>
                </div>
            </div>
        `;
    } else {
        root.innerHTML = `
            <div class="app-container">
                <div class="header">
                    <h1>🇳🇵 नेपाली टाइपिंग अभ्यास</h1>
                    <p>Nepali Keyboard Typing Practice</p>
                </div>

                <div class="stats-container">
                    <div class="stat-card">
                        <h3>Speed (WPM)</h3>
                        <div class="value">${state.stats.wpm}</div>
                    </div>
                    <div class="stat-card">
                        <h3>Accuracy</h3>
                        <div class="value">${state.stats.accuracy}%</div>
                    </div>
                    <div class="stat-card">
                        <h3>Time (s)</h3>
                        <div class="value">${state.stats.time}</div>
                    </div>
                    <div class="stat-card">
                        <h3>Progress</h3>
                        <div class="value">${state.userInput.length}/${state.currentText.length}</div>
                    </div>
                </div>

                <div class="practice-area">
                    <div class="text-display">
                        ${renderTextDisplay()}
                    </div>

                    <div class="input-area">
                        <input
                            id="userInput"
                            type="text"
                            value="${state.userInput}"
                            placeholder="${state.isStarted ? 'Type here...' : 'Click Start Practice to begin...'}"
                            ${!state.isStarted && state.userInput.length === 0 ? 'disabled aria-label="Type the displayed text. Click Start Practice button to begin."' : 'aria-label="Type the displayed Nepali text here"'}
                        />
                    </div>

                    <div class="controls">
                        ${!state.isStarted ? '<button id="startBtn" class="btn btn-primary">Start Practice</button>' : ''}
                        <button id="newTextBtn" class="btn btn-secondary">New Text</button>
                    </div>
                </div>

                ${renderKeyboard()}
            </div>
        `;
    }
    
    // Re-setup event listeners after render
    setupEventListeners();
}

// Start the application when DOM is loaded
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', init);
} else {
    init();
}
