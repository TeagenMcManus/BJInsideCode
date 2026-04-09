//This is the going to be the main starting page of the code
//When the code is first ran this is where it will start

//Imports
//The first import is needed so that we get and use a persons input 
import java.util.Scanner;


//This creates the entire class structure that will be used for this file
//All the code for this file will get put into this class
//The class name HAS to be the same name as the files; IE: starting.java, Class name = starting
public class starting {

    //The clear screen function doesnt need to be added for the code to work
    //All it does is add an x amount of space to make it look like the screen was cleared
    //Function to clear the terminal when called/ did look this up 
    protected void clearScreen() {

        //Simulates a "clear screen" by adding a lot of space between the content
        for(int i = 0; i < 10; i++) {
            System.out.println();

        } //Ends the for function

    } //Ends clearScreen


    //Same goes for the pause() function, it doesnt needed to be added for a code to work
    //I just add it to make the game/app/ECT a little more realistc and makes the user think that the computer is actually thinking when its not
    //Theres actually a study on this look it up, "standford marshmallow experiment"
    protected void pause() {

        //Adds a gap
        System.out.println("\n---------------");

        //Tells the user to continue
        System.out.print("Press Enter to continue...");
        userInput.nextLine();

        //Clears the screen
        clearScreen();
    } //Ends the pause


    //This is the classes structure, without it the code will not run
    //The reason is because when the class is called it will use this function for the structure
    //It NEEDS to be the same name as the class name and files name
    public starting() {

        //It calls the starting screen so that way the text will show up
        startScreen();

    } //Ends starting()


    //The main function NEEDS to be in the starting file, the reasoing is becuase this will be the first thing that the code runs
    //Without this the code will not run and you will get the error:
    //Main method not found in class ClassName, please define the main method as: public static void main(String[] args)
    public static void main(String[] args) {


        //This will create a new class by calling the starting() class, it will always have to call which ever class you want it to run first
        new starting();

    } //end main()


    //This is the start screen funciton, depending on what type of coding project you are working on this can/will look different then mine
    //Heres the break down of the sequence for the function:
    //Public: Allows to be accessed outside of this class
    //Void: makes it so the function doesnt need a return value
    //startScreen(): Is the name of the function, whenever you create a function you will need the () at the end of it
    public void startScreen() {

        //This is how you create a variable that grabs a users input and then can be used else where
        Scanner userInput = new Scanner(System.in);
        int user;

        //The "do" function is used with a "switch" and "case" it needs to be paired with a "while function"
        //This can be used for many purposes such as for a menu that loops until the user chooses to quit or exit
        //It uses a integer for the switch function so when grabbing an input make sure it is stored as an integer
        do {

            //This is how you will show text in the console for the user to read it
            //The "S" in system MUST BE capitalized otherwise you will get an error
            //For this instance we wont be using "print" but what it does is that it will print the text onto the first line, even if theres already text on it
            //Instead we are going to use "println" for this text, which will print the text and then go onto the next line, which makes it eaiser for structuring the text
            System.out.println("   Welcome to Black Jack!!!");
            System.out.println("------------------------------");

            //This will just tell the user what they can press to do what action, it is not case dependant so you can make it whatever you want it to be
            System.out.println("Press 1 to start");
            System.out.println("Press 9 to exit");

            //You dont need to add this part and can just have them use the top text to put their input
            //But i tend to add this so that it can look cleaner
            System.out.println("--------------");

            //This is when we will use "print" instead of the "println" so that the users input area will be on the same line as the text
            //I added a space at the end of this text since this is the line that the user will user for their input, and i dont want their input to be in a jamble with the text
            System.out.print("What is your decision?: ");

            //This is how you can grab the users input, sinc the switch function takes an integer we have to set this input into an integer
            //The "user" is just what we are calling the variable that the input info is stored in, it can be called what ever you want it to be
            //The "Interger.parseInt" makes sure that the input is indeed a integer
            //Since we want the input to be on the same line as the text line asking for the user decision we need to use "nextLine" for it
            user = Integer.parseInt(userInput.nextLine());

            //The switch will tell the code what variable is getting used in the "case" structure
            //For this one we will use the "user" variable for it
            switch(user) {

                //You can have as many case structures as you want
                //When using "case" the number after the word "case" is what the code is looking for, if the variable has that number then it goes into that case structure
                case 1: 

                    //This is where the user gets sent into the actual game with the menu
                
                case 2: 
                    
                    //This is how the user can leave the game and menu all together
                    //All we do is a break word so that the code will exit out of this
                    //The place that really quits out of the menu is the "while" loop function that is sitting outside of the do function


                //The default is primarly used to in this code for when a user puts in a input wrong
                //It acts as a "backing" in a sense where if the case(s) dont find a matching number then this will show
                default: 
                    
                    //tells the user incorrect input and restarts
                    System.out.println("---------------");
                    System.out.println("Incorrect Input, Refreshing Screen...");
            
                    //Puases the menu so the reader can read
                    pause();

                    //Clear the screen
                    clearScreen();
                    break;
            } //ends the switch function

        } //Ends the do function

        //This is how the code will loop inside the do function, it needs to be outside of the do function but not outside the "startingScreen" in order for it to work
        while(user != 9);
    } //edns the startScreen()


} //Ends the starting screen class