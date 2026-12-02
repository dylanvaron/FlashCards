import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String,String> map = new HashMap(); // You cant use Map because it is an abstract data type, you have to use a certian implementation of it, like HashMap
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        
        String key;
        String value;
        while(info.hasNext()) {
            key = info.next();
            value = info.next();
            map.put(key, value);
        }
        info.close();

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        System.out.println("Please enter a " + keyInfo + ":");
        String playerKey = scan.next();
        FileWriter fileWriter = new FileWriter(fileName);
        if(map.get(playerKey) != null) {
            System.out.println("The " + valueInfo + "is " + map.get(playerKey));
        }
        else{
            System.out.println(playerKey + " is not a term. Would you like to add it as a term? (y/n) ");
            boolean proceed = false;
            while(!proceed) {
                String proceedInput = scan.next();
                if(proceedInput.equalsIgnoreCase("y") || proceedInput.equalsIgnoreCase("yes")) {
                    System.out.println("What is the definition of " + playerKey + "?");
                    String definition = scan.next();
                    map.put(playerKey, definition);
                    fileWriter.write(playerKey + "#" + definition);
                    proceed = true;
                }
                else if(proceedInput.equalsIgnoreCase("n") || proceedInput.equalsIgnoreCase("no")) {
                    proceed = true;
                }
                else {
                    System.out.println("That is not a valid response, please respond with either 'y' to add " + playerKey + " as a term, or 'n' to not add it as a term. Would you like to add " + playerKey + "as a term? (y/n) ");
                }
            }
        }

    }
} 
