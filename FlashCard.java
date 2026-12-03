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
        info.useDelimiter("[#\\n\\r]+");  //Apparently you need this for consequitve delmiters or something
        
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
        
        boolean keepPlaying = true;

        System.out.println("Welcome to flashcard review");

        while(keepPlaying) {
            System.out.print("What would you like to do?\n1. Review my flashcards\n2. Get quizzed on my flashcards\n3. Quit\nPlease enter the corresponding number: ");
            
            int playerChoice;
            try {
                playerChoice = scan.nextInt();
            }
            catch(InputMismatchException e) {
                scan.next();
                playerChoice = 0;
            }

            switch(playerChoice) /*Toby Fox my goat, thank you for teaching me switch statements*/ { 
                case 1:
                    System.out.println("Please enter a " + keyInfo + ":");
                    String playerKey = scan.next();

                    FileWriter fileWriter = new FileWriter(fileName, true);

                    if(map.get(playerKey) != null) {
                        System.out.println("The " + valueInfo + " is " + map.get(playerKey));
                    }
                    else{
                        System.out.println(playerKey + " is not a term. Would you like to add it as a term? (y/n) ");
                        boolean proceed = false;
                        while(!proceed) {
                            String proceedInput = scan.next();
                            if(proceedInput.equalsIgnoreCase("y") || proceedInput.equalsIgnoreCase("yes")) {
                                System.out.println("What is the " + valueInfo + " of " + playerKey + "?");
                                String definition = scan.next();
                                map.put(playerKey, definition);
                                fileWriter.write("\n" + playerKey + "#" + definition);
                                proceed = true;
                            }
                            else if(proceedInput.equalsIgnoreCase("n") || proceedInput.equalsIgnoreCase("no")) {
                                proceed = true;
                            }
                            else {
                                System.out.println("That is not a valid response, please respond with either 'y' to add " + playerKey + " as a term, or 'n' to not add it as a term. Would you like to add " + playerKey + " as a term? (y/n) ");
                            }
                        }
                    }
                    fileWriter.close();
                    break;
                case 2:
                    System.out.println("Now quizzing you on " + keyInfo);
                    // w3 schools showed my how to get all the keys and shuffle the order of them
                    ArrayList<String> listOfKeys = new ArrayList<>(map.keySet());
                    Collections.shuffle(listOfKeys);
                    int numCorrect = 0;
                    for(String curKey : listOfKeys) {
                        System.out.println("What is the " + valueInfo + " of " + curKey + ": ");
                        String playerGuess = scan.next().strip(); //Once again, w3 schools comes in clutch. strip() removes trailing and leading whitespace.
                        if(playerGuess.equalsIgnoreCase(map.get(curKey))) {
                            System.out.println("Correct!");
                            numCorrect++;
                        }
                        else {
                            System.out.println("That is incorrect. The correct answer was " + map.get(curKey));
                        }
                    }
                    System.out.println("The practice quiz is over. You got " + numCorrect + " out of " + listOfKeys.size() + " correct.");
                    break;
                case 3:
                    System.out.println("Thank you for reviewing your flashcards with me.");
                    keepPlaying = false;
                    break;
                default:
                    System.out.println("That is not a valid option. Please select either '1', '2', or '3'");
                    break;
            }
        }

        scan.close();
        
    }
} 
