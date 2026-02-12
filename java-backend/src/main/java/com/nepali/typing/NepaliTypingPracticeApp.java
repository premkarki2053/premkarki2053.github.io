package com.nepali.typing;

import java.util.Scanner;

/**
 * NepaliTypingPracticeApp - Main application class for Nepali typing practice
 * This is a console-based demonstration of the typing practice functionality
 */
public class NepaliTypingPracticeApp {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueTyping = true;
        
        System.out.println("========================================");
        System.out.println("  Nepali Keyboard Typing Practice");
        System.out.println("  नेपाली टाइपिंग अभ्यास");
        System.out.println("========================================\n");
        
        while (continueTyping) {
            // Select difficulty level
            System.out.println("Select difficulty level:");
            System.out.println("1. Easy (सजिलो)");
            System.out.println("2. Medium (मध्यम)");
            System.out.println("3. Hard (गाह्रो)");
            System.out.print("Enter your choice (1-3): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            String level = "medium";
            switch (choice) {
                case 1:
                    level = "easy";
                    break;
                case 2:
                    level = "medium";
                    break;
                case 3:
                    level = "hard";
                    break;
                default:
                    System.out.println("Invalid choice. Using medium level.");
                    break;
            }
            
            // Get practice text
            String practiceText = NepaliTextGenerator.getRandomText(level);
            
            System.out.println("\n----------------------------------------");
            System.out.println("Practice Text:");
            System.out.println(practiceText);
            System.out.println("----------------------------------------");
            System.out.println("\nPress Enter when you're ready to start typing...");
            scanner.nextLine();
            
            // Initialize statistics
            TypingStats stats = new TypingStats();
            stats.startTimer();
            
            // Get user input
            System.out.println("Type the text above (press Enter when done):");
            String userInput = scanner.nextLine();
            
            // Stop timer and calculate stats
            stats.stopTimer();
            stats.calculateStats(practiceText, userInput);
            
            // Display results
            System.out.println("\n" + stats.getReport());
            
            // Provide feedback
            double accuracy = stats.getAccuracy();
            if (accuracy >= 95) {
                System.out.println("\n🎉 बधाई छ! Excellent typing! (उत्कृष्ट!)");
            } else if (accuracy >= 80) {
                System.out.println("\n👍 राम्रो! Good job! (राम्रो!)");
            } else if (accuracy >= 60) {
                System.out.println("\n💪 Keep practicing! (अभ्यास जारी राख्नुहोस्!)");
            } else {
                System.out.println("\n📚 More practice needed! (थप अभ्यास आवश्यक छ!)");
            }
            
            // Ask if user wants to continue
            System.out.print("\nDo you want to practice more? (y/n): ");
            String response = scanner.nextLine().toLowerCase();
            continueTyping = response.equals("y") || response.equals("yes");
            System.out.println();
        }
        
        System.out.println("Thank you for practicing! धन्यवाद!");
        System.out.println("Keep improving your Nepali typing skills!");
        scanner.close();
    }
}
