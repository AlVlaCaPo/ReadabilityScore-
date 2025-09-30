package readability;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Reader {

    public static String difficulty(String text) {
        return text.length() > 100 ? "HARD" : "EASY";
    }

    public static String averageSentences(String text){
        String patternSentences = "[.!?]";
        String[] sentences = text.split(patternSentences);
        int average = 0;
        for (String sentence : sentences) {
            String[] words = sentence.split("\\s");
            average += words.length;
        }
        return average/sentences.length <= 10 ? "EASY" : "HARD";
    }

    public static void analyzer(String text){
        int characters = text.replace(" ","").length();
        String[] arrayWords = text.split("\\s");
        int words = arrayWords.length;
        int sentences = text.split("[.!?]").length;System.out.println("Words: " + words);
        System.out.println("Sentences: " + sentences);
        System.out.println("Characters: " + characters);
        System.out.println("Syllables: " + getSyllables(arrayWords));
        System.out.println("Polysyllables: " + gePolysyllables(arrayWords));
    }

    public static int getSyllables(String[] words){
        int syllables = 0;
        for (String word : words) {
            syllables += syllablesWord(word);
        }
        return syllables;
    }

    public static int gePolysyllables(String[] words){
        int polysyllables = 0;
        for (String word: words){
            if(syllablesWord(word) > 2)
                polysyllables++;
        }
        return polysyllables;
    }

    public static int syllablesWord(String word){
        //Limpiamos la palabra de signos de puntuacion y pasamos a bocales
        word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
        //Quitamos la e al final para no contarla como silaba segun las reglas
        if (word.endsWith("e")) {
            word = word.substring(0, word.length() - 1);
        }
        //Matcheamos las vocales y las agrupamos con + por si hay duplicados de vocales
        Matcher matcher = Pattern.compile("[aeiouy]+").matcher(word);
        int silabas = 0;
        while (matcher.find()) {
            silabas++;
        }
        return Math.max(silabas, 1);
    }

    public static int understandingAge(double score){
        double scoreUpper = Math.ceil(score);
        return (int) scoreUpper + 5;
    }

    public static void ARI(String text){
        int characters = text.replace(" ","").length();
        String[] arrayWords = text.split("\\s");
        int words = arrayWords.length;
        int sentences = text.split("[.!?]").length;
        double score = 4.71 * ((double) characters /words) + 0.5 * ((double) words /sentences) - 21.43;
        System.out.printf("Automated Readability Index: %.2f (about %d-year-olds).\n", score, understandingAge(score));
    }

    public static void FK(String text){
        String[] arrayWords = text.split("\\s");
        int words = arrayWords.length;
        int sentences = text.split("[.!?]").length;
        int syllables = getSyllables(arrayWords);
        double score = 0.39 * ((double) words / sentences) + 11.8 * ((double)syllables / words) - 15.59;
        System.out.printf("Flesch–Kincaid readability tests: %.2f (about %d-year-olds).\n", score, understandingAge(score));
    }

    public static void SMOG(String text){
        String[] arrayWords = text.split("\\s");
        int sentences = text.split("[.!?]").length;
        int polysyllables = gePolysyllables(arrayWords);
        double score = 1.043 * Math.sqrt(polysyllables * ((double)30/sentences)) + 3.1291;
        System.out.printf("Simple Measure of Gobbledygook: %.2f (about %d-year-olds).\n", score, understandingAge(score));
    }

    public static void CL(String text){
        int characters = text.replace(" ","").length();String[] arrayWords = text.split("\\s");
        int words = arrayWords.length;
        int sentences = text.split("[.!?]").length;
        //Calculamos L
        double L = ((double)characters/words) * 100;
        //Calculamos S
        double S = ((double)sentences/words) * 100;
        double score = 0.0588 * L - 0.296 * S - 15.8;
        System.out.printf("Coleman–Liau index: %.2f (about %d-year-olds).\n", score, understandingAge(score));
    }

}
