import java.util.*;

public class MadLib extends ConsoleProgram
{
    // Private constants
    private static final char PLACEHOLDER_START_CHARACTER = '[';
    private static final char PLACEHOLDER_END_CHARACTER = ']';
    
    // File reader to get the template from the "madlib.txt" file
    private MadLibFileReader madLibFileReader = new MadLibFileReader();
    
    public void run()
    {
        // Gets the template from the file
        String template = madLibFileReader.getMadLibTemplate();
        
        // Check if template exists
        if(template == null || template.length() == 0)
        {
            println("Error: Template is empty.");
            return;
        }
        
        // Generate the final mad lib
        String finalMadLib = replaceAllPlaceholders(template);
        
        // Print final story
        println("\nFinal Mad Lib:\n");
        println(finalMadLib);
    }
    
    /**
     * Finds all placeholders inside brackets []
     * and returns them in an ArrayList.
     */
    private ArrayList<String> getPlaceholders(String template)
    {
        ArrayList<String> words = new ArrayList<String>();
        
        for(int i = 0; i < template.length(); i++)
        {
            if(template.charAt(i) == PLACEHOLDER_START_CHARACTER)
            {
                int endIndex = template.indexOf(PLACEHOLDER_END_CHARACTER, i);
                
                // malformed template
                if(endIndex == -1)
                {
                    return null;
                }
                
                String placeholder = template.substring(i + 1, endIndex);
                words.add(placeholder);
                
                i = endIndex;
            }
        }
        
        return words;
    }
    
    /**
     * Asks user to input replacement words for each
     * placeholder in the ArrayList placeholders.
     * Returns an ArrayList containing each replacement
     * word in the order they were input.
     */
    private ArrayList<String> getReplacements(ArrayList<String> placeholders)
    {
        ArrayList<String> replacements = new ArrayList<String>();
        
        for(int i = 0; i < placeholders.size(); i++)
        {
            String userInput = readLine("Enter a " + placeholders.get(i) + ": ");
            replacements.add(userInput);
        }
        
        return replacements;
    }
    
    /**
     * Replaces the first instance of the String placeholder
     * inside the String template with the String replacement.
     * Returns a new String that is the result of this replacement.
     */
    private String replacePlaceholder(String template, String placeholder, String replacement)
    {
        int startIndex = template.indexOf(placeholder);
        
        // placeholder not found
        if(startIndex == -1)
        {
            return template;
        }
        
        String before = template.substring(0, startIndex);
        String after = template.substring(startIndex + placeholder.length());
        
        return before + replacement + after;
    }
    
    /**
     * Asks the user to input replacement Strings
     * for each placeholder in the template.
     * Replaces each placeholder with the corresponding replacement.
     * Returns the resulting Mad Lib.
     */
    private String replaceAllPlaceholders(String template)
    {
        // get placeholders
        ArrayList<String> placeholders = getPlaceholders(template);
        
        // malformed template
        if(placeholders == null)
        {
            return "Error: Malformed template.";
        }
        
        // no placeholders found
        if(placeholders.size() == 0)
        {
            return template;
        }
        
        // get user replacements
        ArrayList<String> replacements = getReplacements(placeholders);
        
        // replace each placeholder one at a time
        for(int i = 0; i < placeholders.size(); i++)
        {
            String placeholder = "[" + placeholders.get(i) + "]";
            String replacement = replacements.get(i);
            
            template = replacePlaceholder(template, placeholder, replacement);
        }
        
        return template;
    }
}