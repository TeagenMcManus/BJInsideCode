//This file is used for most of the games logic, it can get overwhelming and confusion pretty quick
//So take the time to read each comment to full understand what each part of the code does and how it works

//Since this game requires a random value we use this to import githubs pre-exisitng random utility
import java.util.Random;

//This, just like in the starting file, is how we grab githubs java input ability
import java.util.Scanner;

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

        //Shows the title, its not needed but adds a nice touch to the game
        System.out.println("   BLACKJACK!!!");
        System.out.println("------------------");

        //Calls the getPlayerCared function for the player, its called twice so that the user will draw twice in a row
        getPlayerCard();
        getPlayerCard(); 

        //Acts the same as the getPlayerCard function, but its for the dealer instead
        getDealerCard();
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
    
} //End the class game{}