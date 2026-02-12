package com.nepali.typing;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * NepaliTextGenerator - Generates practice texts for Nepali typing practice
 * This class provides various difficulty levels of Nepali text for typing practice.
 */
public class NepaliTextGenerator {
    
    private static final Random random = new Random();
    
    // Easy level texts - short and simple
    private static final String[] EASY_TEXTS = {
        "नमस्कार",
        "धन्यवाद",
        "राम्रो छ",
        "म नेपाली हुँ",
        "नेपाल सुन्दर छ"
    };
    
    // Medium level texts
    private static final String[] MEDIUM_TEXTS = {
        "नमस्कार म नेपाली सिक्दै छु",
        "नेपाल एक सुन्दर देश हो",
        "काठमाडौं नेपालको राजधानी हो",
        "म नेपाली भाषा बोल्छु",
        "हिमाल धेरै अग्लो छ"
    };
    
    // Hard level texts
    private static final String[] HARD_TEXTS = {
        "नेपालमा विभिन्न जातजाति र संस्कृति पाइन्छ",
        "हिमालय पर्वत संसारको सबैभन्दा अग्लो पर्वत हो",
        "नेपाली भाषा देवनागरी लिपिमा लेखिन्छ",
        "काठमाडौं उपत्यकामा धेरै ऐतिहासिक स्थलहरू छन्",
        "नेपालको राष्ट्रिय पशु गाई हो र राष्ट्रिय चरा डाँफे हो"
    };
    
    /**
     * Get a random text based on difficulty level
     * @param level Difficulty level: "easy", "medium", or "hard"
     * @return A practice text string
     */
    public static String getRandomText(String level) {
        String[] texts;
        
        switch (level.toLowerCase()) {
            case "easy":
                texts = EASY_TEXTS;
                break;
            case "hard":
                texts = HARD_TEXTS;
                break;
            case "medium":
            default:
                texts = MEDIUM_TEXTS;
                break;
        }
        
        return texts[random.nextInt(texts.length)];
    }
    
    /**
     * Get all texts for a specific difficulty level
     * @param level Difficulty level
     * @return List of all texts for that level
     */
    public static List<String> getAllTexts(String level) {
        List<String> textList = new ArrayList<>();
        String[] texts;
        
        switch (level.toLowerCase()) {
            case "easy":
                texts = EASY_TEXTS;
                break;
            case "hard":
                texts = HARD_TEXTS;
                break;
            case "medium":
            default:
                texts = MEDIUM_TEXTS;
                break;
        }
        
        for (String text : texts) {
            textList.add(text);
        }
        
        return textList;
    }
    
    /**
     * Get a custom practice text combining multiple sentences
     * @param numSentences Number of sentences to include
     * @param level Difficulty level
     * @return Combined practice text
     */
    public static String getCustomText(int numSentences, String level) {
        StringBuilder customText = new StringBuilder();
        
        for (int i = 0; i < numSentences; i++) {
            customText.append(getRandomText(level));
            if (i < numSentences - 1) {
                customText.append(" ");
            }
        }
        
        return customText.toString();
    }
}
