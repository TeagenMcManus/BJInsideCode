//This file is used for most of the games logic, it can get overwhelming and confusion pretty quick
//So take the time to read each comment to full understand what each part of the code does and how it works

//Since this game requires a random value we use this to import githubs pre-exisitng random utility
import java.util.Random;

//This, just like in the starting file, is how we grab githubs java input ability
import java.util.Scanner;

//This allows for us to create an array, a list, so that when the player picks a new card they can see all the past cards that they have drawn
import java.util.ArrayList; 

//Since the files name is "game" and not "Game", we need to make sure that we spell it right
//Its good practice to always captialize the classes and files name, but i dont like good practice and prefer quickness in coding
public class game {

    //This is the same as in starting.java, it allows us to grab the users input and use it
    //Since we are not needing a integer for the input in this one we wont add it into a integer variable
    Scanner userInput = new Scanner(System.in);

    //This is how you can create the variable to use for the random utility, adter the first "Random" is where you can name it
    //For this part we will name it randomNumGen, or random number generator, for easy understanding
    //Its good practice to captitalize each new name when you have multiple inside a varible, that way you know where each word starts and can read it easier (its also really handy for when you shorten words; IE: randomNumGen, i didnt do that so that you can read it easier)
    //Its good to note that you cant have a variable name that has spaces in it, i dont know why but most code doesnt like it when you do it
    Random randomNumberGenerator = new Random();

    //This is the variables that will be used inside this classes game
    //Since they store the values of the cards "drawn" we put them into a int, or integer
    int playerCardTotal = 0;
    int dealerCardTotal = 0;

    //This variable will be used to be added to the win loose and tie stats in the starting file
    //Without it the starting file wont keep track of the WLT ratio, for this file we will make it so the resaults only have a 1,2, or 3
    //I will add an if statment inside of the starting file to add to each type of score depending on the number
    int winLossTieResult;

    //This specific line allows for us to create a new array with the name of cardFaces and dealerCards, this allows us to track previous cards drawn aswell as any new ones that get drawn, this will get shown near the end of this code
    ArrayList<String> cardFaces = new ArrayList<>();
    ArrayList<String> dealerCards = new ArrayList<>();



    //This function acts the exact same as the one in the starting file, all it does is add space after text to create the illusion of the screen clearing
    protected void clearScreen() {

        //Simulates a "clear screen" by adding a lot of space between the content
        for(int i = 0; i < 10; i++) {
            System.out.println();

        } //Ends the for function

    } //Ends clearScreen


    //This also acts the exact same as in the starting file, it just pauses the screen
    protected void pause() {

        //Adds a gap
        System.out.println("\n---------------");

        //Tells the user to continue
        System.out.print("Press Enter to continue...");
        userInput.nextLine();

        //Clears the screen
        clearScreen();
    } //Ends the pause

    //This is where the game gets started at, it gets called in the starting file on line 159
    public game() {

        //This will send the user to the startGame function, which ACTUALLY starts the game
        startGame();

    } //Ends the game()


    //This is the class function that "starts" the game, but to be more specificly it draws the cards
    public void startGame() {

        //This will reset the values on all the arrays incase the user wants to keep playing after already completing a match
        cardFaces.clear();
        dealerCards.clear();
        playerCardTotal = 0;
        dealerCardTotal = 0;

        //Shows the title, its not needed but adds a nice touch to the game
        System.out.println("   BLACKJACK!!!");
        System.out.println("------------------");

        //Calls the getPlayerCared function for the player, its called twice so that the user will draw twice in a row
        getPlayerCard();
        getPlayerCard(); 

        //Adds a gap to make it easier for the user to read
        System.out.println("-------------------");
        //Acts the same as the getPlayerCard function, but its for the dealer instead
        getDealerCard();

        //This will start the players turn, which will allow for the user to hit or stnad
        playerTurn();

        //This if statment will only run the dealers turn fucntion if the player didnt bust
        if (playerCardTotal <= 21) {

            //This starts the dealerTurn() function so that the dealer, "computer", can get its cards
            dealerTurn();
        } //Ends the if statement

        //This functions only purpose is to check to see if the dealer or user won the hand, if the user wins then the "win" variable get a +1 added to it
        //It is the same way for the "losses" variable and "ties" variable
        checkWin();

        //Triggers the pause() function so the user can read the screen
        pause();

    } //Ends the startGame()

    //This is where all the functionalitys for the players turn will end up, this is where the user can hit or stand and see their current total card values
    public void playerTurn() {

        //Adds a gap to make it easier to read
        System.out.println("");

        //This will loop through the code structure untill the user decides to stand or if they bust
        //When you need to do something that is a yes or no, instead of using a 1 and 0 (or other variations) you can use true or false
        //It doesnt have to be true or false but when you do use it, it allows you to not need a logic opperator (>, <, =, ...) which can save time when coding
        while(true) {

            //This is just barrier, it makes it eaiser for the user to read the different text
            System.out.println("-------------------");

            //This will tell the user whats their total card value between all cards in their hand and the type of cards they have
            System.out.println("   Your Cards");
            System.out.println("----------------");
            System.out.println("Type of Cards: " + cardFaces);
            System.out.println("Your Current Total Card Value: " + playerCardTotal);

            //This is just barrier, it makes it eaiser for the user to read the different text
            System.out.println("-------------------");

            //This just ask the user if they want to hit or stand during the game
            //Since we will be grabbing the input from this line we wont use println but instead just print so that the input box stays on the same line as the text
            System.out.print("Do You Want to Hit(h) or Stand(S)?: ");

            //Since we need the users input to be a string, we will need to add it to a string variable like this
            String userChoice = userInput.nextLine();

            //This will clear the screen so that the user can read any new text that pops up without clouding the screen
            clearScreen();
            
            //Now that we have the users input we can put it into an if function so that they can be sent to the differnet sections depending on what they decided to do
            //The reasoning behind the ".equalsIgnoreCase" is so that way if the user put in the input as a captial word the code doesnt freak out and throw an error
            //Since the user can eaither put "hit" or just "h" we need an or operator, we can do that by adding a double line "||" after the first clause to do so
            //Doing this makes the code check to see if either case, that being if the user said "hit" or "h" is true, instead of having 2 of the same if statment
            if(userChoice.equalsIgnoreCase("hit") || userChoice.equalsIgnoreCase("h")) {

                //This will send the user into the getPlayerCard() function so that a new card can be drawn
                getPlayerCard();

                //This if statment checks to see if the new card drawn makes the user bust, and if it does then it will take the user out of the while function and let them know that they lost that round
                if (playerCardTotal > 21) {

                    //This tells the user that they busted and what cards they had, without telling the user what cards they had they would be confused on how they lost
                    System.out.println("Your cards: " + cardFaces);
                    System.out.println("Your Current Total Card Value: " + playerCardTotal);
                    System.out.println("-------------------------------");
                    System.out.println("You Busted!!!! :( :( :(");

                    //This pauses the screen so that the user can read the text and then clears the screen
                    pause();

                    //This kills the function and doesnt allow the user to play anymore
                    break;

                } //Ends the if()

            } //Ends the if()

            //This checks to see if the user decides to stand, if they do then it just kills the function and allows for the dealer to go
            //When you have multiple if statments that dont work together; IE: the user hits and so they cant stand at that moment, you can do an else if statment
            //This makes it so that the code does check each if statment like it would if you only used "if"
            //When you have mutiple if statments using else if allows for the code to be less laggy and take a shorter amount of time, since the code doesnt have to cycle and check and statment
            else if(userChoice.equalsIgnoreCase("stand") || userChoice.equalsIgnoreCase("s")) {
                break; 
            } //Ends the else if()

            //The else statment acts like the default as seen in the starting file, when a user puts in a incorrect input it tells the user such and resends them back to screen
            //When ever you have a user give an input, you should always add an else or default at the end, depending on which one your using, to catch any bad inputs they might put in
            else {
                
                //This tells the user that they put an incorrect input in
                System.out.println("Incorrect Input, Please Try Again.");

                //This will pause the screen so that the user can read the text
                pause();

            } //Ends the else{}
        } //Ends the while{}

        //This will tell the user their final cards value and face card
        System.out.println("   Your Final Cards Stats");
        System.out.println("----------------------------");
        System.out.println("Type of Cards: " + cardFaces);
        System.out.println("Total Value Of Your Cards: " + playerCardTotal);
        System.out.println("----------------------------");

    } //Ends the playerTurn()


    //Once the user has finished with their turn then the code starts the dealers turn
    public void dealerTurn() {

        //This allows for the dealer to keep drawing cards until the card value gets at or above 17
        while(dealerCardTotal < 17) {

            //This just adds a gap so the dealers turn values are seperated from the users
            System.out.println("");

            //Calls the getDealerCard() function so the dealer gets cards
            getDealerCard();

            //This will tell the user their final cards value and face card
            System.out.println("   Dealers Cards Stats");
            System.out.println("----------------------------");
            System.out.println("Type of Cards: " + cardFaces);
            System.out.println("Total Value Of Dealers Cards: " + dealerCardTotal);
            System.out.println("----------------------------");

            //This adds a delay to make the dealer feel more "human" and so that the user can see the dealers cards
            //When using thread, which is a java thing, you must put it inside a try and catch method otherwise it wont complete, for the catch i just have it empty so the user doesnt have to worry about it
            try {

                //When dealing with the sleep method the time is kept in miliseconds, so inorder for me to have a 2 second delay i need 2000 miliseconds
                Thread.sleep(5000);
            } //Ends the try{}
            
            catch (InterruptedException e) {
                System.out.println("");
            } //Ends the catch{}

        } //Ends the while()
    } //Ends dealerTurn()


    //This is the function stucture that allows for the user to draw a card when they want to hit
    public void getPlayerCard() {

        //This line uses the random utility that we got from importing at the top, when java grabs a random number it starts from 0 and goes until the number before the one you choose for it to stop at
        //So for this instance the random utilty really only chooses from 0-12 since we have it set to 13, in order to fix this we just have to add a +1 to value at the end to fix it
        int randomNumber = randomNumberGenerator.nextInt(13) + 1;

        //This is where the cardName will be stored until it is added into teh cardFaces array
        String cardName;

        //This is where we store the cards value, since it will be an integer we have to set the variable to integer only by putting "int" infront
        //This variable will only be used inside of this structure, but will get added to the playersCardTotal variable at the end
        int cardValue;

        //These different if statments determine what type of card was drawn, without it the user will never know what they draw
        //Since its mostly repeating things i wont go into depth on each one, but will describe specific parts of each as needed
        if(randomNumber == 1) {
            cardName = "Ace";

            //Since this is a rudementry card game, we wont be checking to see if the user wants a 1 or 11 when they draw and instead will only keep the value at 11
            cardValue = 11;
        } //Ends the if{}

        //Since we need to check if the card is either a 2 or 10 we have to check that both instance match, we can do this by using the "and" operator, &&
        //We have to do this becuase if we just check if the cards value is equal or greater then 2 then we would never get a jack, queen, or king card
        else if(randomNumber >= 2 && randomNumber <= 10) {

            //This will set the value of the card to its name if its withing the 2-10 range, we have to set it as a string so that it can match the other ones
            cardName = String.valueOf(randomNumber);

            //This gives the cardValue varaible the random number that was drawn, so that it can be added to the total later
            cardValue = randomNumber;
        } //Ends the else if{}

        //When the user gets an 11-13 it tells the user that its either face card and sets the value to 10
        //We wont be adding a if statment that checks to see which value matches with what face card, since this is a rudementry game
        else {
            cardName = "Face Card (J/Q/K)";
            cardValue = 10;
        } //Ends the else{}

        // Add value to player's total
        playerCardTotal += cardValue;

        //This is where we add the cards name to the array we specified at the top of the class
        //When adding something to an array you need to have an ".add" in order for the array to be added 
        cardFaces.add(cardName);

        //Tells the user what card they drew and the vaule
        System.out.println("You Drew: " + cardName + " (Card Value: " + cardValue + ")");

    } //Ends the getPlayerCard()


    //This function allows the dealer to draw a card/ it is extremely similar to the getPlayerCard() function so i wont be going over it in depth and only will do a quick summary of each line
    public void getDealerCard() {

        //Generate a random number from 1–13
        int randomNumber = randomNumberGenerator.nextInt(13) + 1;

        //Variable to store 1 card 
        String cardName;

        //Stores the value of the card
        int cardValue;

        //Determine what card was drawn
        if(randomNumber == 1) {
            cardName = "Ace";
            cardValue = 11;
        } //Ends if{}

        else if(randomNumber >= 2 && randomNumber <= 10) {
            cardName = String.valueOf(randomNumber);
            cardValue = randomNumber;
        } //Ends else if{}

        else {
            cardName = "Face Card (J/Q/K)";
            cardValue = 10;
        } //Ends else{}

        //Add value to dealer's total
        dealerCardTotal += cardValue;

        //Store the card in dealers list
        dealerCards.add(cardName);

        //Show what the dealer drew
        System.out.println("Dealer drew: " + cardName + " (" + cardValue + ")");
        System.out.println("-------------------");

    } //Ends the getDealerCard()


    //This function checks to see if the user won the game
    public void checkWin() {

        //Clears the screen so that the user can read the final results without any extra text
        clearScreen();

        //Tells the user that these are the final results
        System.out.println("   Final Results");
        System.out.println("-------------------");

        //Adds a gap so the user can better read the card stats
        System.out.println("");

        //This will tell the user their final cards value and face card
        System.out.println("   Your Final Cards Stats");
        System.out.println("----------------------------");
        System.out.println("Type of Cards: " + cardFaces);
        System.out.println("Total Value Of Your Cards: " + playerCardTotal);
        System.out.println("----------------------------");

        //Adds a gap so the user can better read the card stats
        System.out.println("");

        //This will tell the user their final cards value and face card
        System.out.println("   Dealers Final Cards Stats");
        System.out.println("-------------------------------");
        System.out.println("Type of Cards: " + cardFaces);            
        System.out.println("Total Value Of Dealers Cards: " + dealerCardTotal);
        System.out.println("----------------------------");

        //Checks to see if the player busted
        if(playerCardTotal > 21) {
        System.out.println("You Busted!");

        } //Ends the if{}

        //Checks to see if the dealer went over 21 or if the player has a higher value then the dealer
        else if(dealerCardTotal > 21 || playerCardTotal > dealerCardTotal) {
            System.out.println("You Won!");
            winLossTieResult = 1;

        } //Ends the else if{}

        //Checks to see if the dealer has a higher value then the user
        else if(playerCardTotal < dealerCardTotal) {
            System.out.println("You lose!");
            winLossTieResult = 2;

        } //Ends the else if{}

        //It will declare that its a tie if no other if statments are true
        else {
            System.out.println("It's a tie!");
            winLossTieResult = 3;
        } //Ends the else{}

        //Pauses the screen so the user can read
        pause();

    } //Ends the checkWin()

    //This will be how the starting.java file gets the final winLossTie result, check in case 1: of the starting file to see more about this
    public int getResult() {

        //Will send the value of the value of the varaible back to the starting file
        return winLossTieResult;
    }
} //End the class game{}