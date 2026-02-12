package com.nepali.typing;

/**
 * TypingStats - Calculates and manages typing statistics
 * This class provides methods to calculate WPM, accuracy, and other typing metrics
 */
public class TypingStats {
    
    private int totalCharacters;
    private int correctCharacters;
    private int incorrectCharacters;
    private long startTime;
    private long endTime;
    
    /**
     * Constructor initializes a new typing session
     */
    public TypingStats() {
        this.totalCharacters = 0;
        this.correctCharacters = 0;
        this.incorrectCharacters = 0;
        this.startTime = 0;
        this.endTime = 0;
    }
    
    /**
     * Start the typing timer
     */
    public void startTimer() {
        this.startTime = System.currentTimeMillis();
    }
    
    /**
     * Stop the typing timer
     */
    public void stopTimer() {
        this.endTime = System.currentTimeMillis();
    }
    
    /**
     * Calculate typing statistics based on target and user input
     * @param targetText The text that should be typed
     * @param userInput The text actually typed by the user
     */
    public void calculateStats(String targetText, String userInput) {
        this.totalCharacters = targetText.length();
        this.correctCharacters = 0;
        this.incorrectCharacters = 0;
        
        int minLength = Math.min(targetText.length(), userInput.length());
        
        for (int i = 0; i < minLength; i++) {
            if (targetText.charAt(i) == userInput.charAt(i)) {
                this.correctCharacters++;
            } else {
                this.incorrectCharacters++;
            }
        }
        
        // Account for missing or extra characters
        if (userInput.length() < targetText.length()) {
            this.incorrectCharacters += (targetText.length() - userInput.length());
        } else if (userInput.length() > targetText.length()) {
            this.incorrectCharacters += (userInput.length() - targetText.length());
        }
    }
    
    /**
     * Calculate Words Per Minute (WPM)
     * Assumes average word length of 5 characters
     * @return WPM as a double
     */
    public double getWPM() {
        if (startTime == 0 || endTime == 0) {
            return 0.0;
        }
        
        long timeInMillis = endTime - startTime;
        double timeInMinutes = timeInMillis / (1000.0 * 60.0);
        
        if (timeInMinutes == 0) {
            return 0.0;
        }
        
        double wordsTyped = correctCharacters / 5.0;
        return wordsTyped / timeInMinutes;
    }
    
    /**
     * Calculate accuracy percentage
     * @return Accuracy as a percentage (0-100)
     */
    public double getAccuracy() {
        if (totalCharacters == 0) {
            return 100.0;
        }
        
        return (correctCharacters * 100.0) / totalCharacters;
    }
    
    /**
     * Get time elapsed in seconds
     * @return Time in seconds
     */
    public double getTimeInSeconds() {
        if (startTime == 0 || endTime == 0) {
            return 0.0;
        }
        
        return (endTime - startTime) / 1000.0;
    }
    
    /**
     * Get the number of correct characters
     * @return Number of correct characters
     */
    public int getCorrectCharacters() {
        return correctCharacters;
    }
    
    /**
     * Get the number of incorrect characters
     * @return Number of incorrect characters
     */
    public int getIncorrectCharacters() {
        return incorrectCharacters;
    }
    
    /**
     * Get the total number of characters
     * @return Total characters
     */
    public int getTotalCharacters() {
        return totalCharacters;
    }
    
    /**
     * Generate a formatted statistics report
     * @return Formatted string with all statistics
     */
    public String getReport() {
        StringBuilder report = new StringBuilder();
        report.append("===== Typing Statistics Report =====\n");
        report.append(String.format("Time: %.2f seconds\n", getTimeInSeconds()));
        report.append(String.format("WPM: %.2f\n", getWPM()));
        report.append(String.format("Accuracy: %.2f%%\n", getAccuracy()));
        report.append(String.format("Correct Characters: %d/%d\n", correctCharacters, totalCharacters));
        report.append(String.format("Incorrect Characters: %d\n", incorrectCharacters));
        report.append("====================================");
        
        return report.toString();
    }
    
    /**
     * Reset all statistics
     */
    public void reset() {
        this.totalCharacters = 0;
        this.correctCharacters = 0;
        this.incorrectCharacters = 0;
        this.startTime = 0;
        this.endTime = 0;
    }
}
