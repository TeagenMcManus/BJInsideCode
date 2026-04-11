//This is the going to be the main starting page of the code
//When the code is first ran this is where it will start

//Imports
//The first import is needed so that we get and use a persons input 
import java.util.Scanner;


//This creates the entire class structure that will be used for this file, this is also how you will structure the other class structures, with their seperate names of course
//All the code for this file will get put into this class
//The class name HAS to be the same name as the files; IE: starting.java, Class name = starting
public class starting {

    //This is how you create a variable that grabs a users input and then can be used else where
    Scanner userInput = new Scanner(System.in);
    int user;

    //These are the variables, the purpose of these is to be able to keep track of data so that we can use it else where in the code
    //These ones we have set to "int" which just means its set to an integer. There are multiple types of varaibles that can be used but for now you will mostly be using strings and int
    int wins = 0;
    int losses = 0;
    int ties = 0;


    //The clear screen function doesnt need to be added for the code to work
    //All it does is add an x amount of space to make it look like the screen was cleared
    //the "protected" in the function allows for the function to be used for both privated classes (can only be used in that specific class) and public classes (can be used outside the class if the function is called)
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


        //The "do" function is used with a "switch" and "case" it needs to be paired with a "while function"
        //This can be used for many purposes such as for a menu that loops until the user chooses to quit or exit
        //It uses a integer for the switch function so when grabbing an input make sure it is stored as an integer
        do {

            //This is how you will show text in the console for the user to read it
            //The "S" in system MUST BE capitalized otherwise you will get an error
            //For this instance we wont be using "print" but what it does is that it will print the text onto the first line, even if theres already text on it
            //Instead we are going to use "println" for this text, which will print the text and then go onto the next line, which makes it eaiser for structuring the text and for the user to read and understand
            System.out.println("   Welcome to Black Jack!!!");
            System.out.println("");

            //This will tell the user the current scores that they have, Wins/Losses/and ties
            System.out.println("   Current Scores");
            System.out.println("-------------------");
            
            //This is how you will print out the variables, it can be structered differently if needed but for this case we will do it like this
            System.out.println("Wins: " + wins + ", Losses: " + losses + ", Ties: " + ties);

            //This just acts as a barrier from the scores and the users menu, it just makes the text on screen easier for the user to read
            System.out.println("---------------------");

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
            //When we want a specific type of input to stop the user from using a different kind; IE: i want an integer (1,2,3,4,5,...) but the user does a string; IE ("e","apple", "Something", ECT), we use a try and catch
            //What this does is that what ever is in the "try" section of the code will be tried, and it will get pushed into the "catch" if it will give an error; IE a wring input
            try {

                //The "user" is just what we are calling the variable that the input info is stored in, it can be called what ever you want it to be
                //The "Interger.parseInt" makes sure that the input is indeed a integer
                //Since we want the input to be on the same line as the text line asking for the user decision we need to use "nextLine" for it
                user = Integer.parseInt(userInput.nextLine());
            } 

            //When an error occurs, such as the example in the top comment before the "try" it will get sent to here, in the brackets we do "Exeption e" to simbalize all errors, but can be changed to specify only specific errors if needed
            //For this catch method we have it setting the users input to 0, which will tell the user that they have an incorrect input using the default section in the "do" function and run them through the screen again
            catch (Exception e) {
                user = 0;
            }


            //The switch will tell the code what variable is getting used in the "case" structure
            //For this one we will use the "user" variable for it
            switch(user) {
                

                //You can have as many case structures as you want
                //When using "case" the number after the word "case" is what the code is looking for, if the variable has that number then it goes into that case structure
                case 1: 
                    
                    //This uses the "clearScreen" function to push the text up so that it doesnt cloud the screen
                    clearScreen();

                    //Tells the user that the game is starting
                    System.out.println("Game Is Starting!");

                    //This pauses the screen so the user can read the text and then will push them into the game screen
                    pause();

                    //This is where the user will get sent into the game, you have to do it by doing "new (name of the class you want to use" in order for the the class in that file to be called and used
                    game game = new game(); 

                    //When wanting to grab a value from anohter file you can grab it like this
                    //What this line is doing is using the variable of results, we do game.getResult to go into the game file and access the getResult return value
                    int results = game.getResult();

                    //These if statments check to see what the return value is of getResult inside of game
                    //Depending on what the value is, the if statment will add 1 to the respected variable
                    if(results == 1) {

                        //When you want to add just 1 to a varaible you can do a ++ instead, this helps out not only with time but with the way your code will look
                        //For instance if i wanted to add 1 to wins and not use wins++ i would have to do: wins += 1, which can be done but there is an easier way to do it
                        wins++;

                    } //Ends the if{}

                    else if(results == 2) {
                        losses++;

                    } //Ends the else if{}

                    else {
                        ties++;

                    } //Ends the else{}

                    //This is where the user gets sent into the actual game with the menu
                    //Whenever you use a case structure you always need to add a "break" at the end, the reasoing is becuase if you dont then the code will run through each case, IE: case 1, case 9, and then the default
                    break;
                

                //For this case its used to exit the code, we have it set to a 9 so that the user doesnt accidently hit it when trying to type a 1 to start the game, oppsite sides of the keyboard
                case 9: 

                    //This tells the user what is happening, for this instance its letting them know that game is ending and that the menu will close
                    System.out.println("Game is Ending!");

                    //This pauses the menu so that the user can read the screen, it will then move into the break statment
                    pause();

                    //This is how the user can leave the game and menu all together
                    //All we do is a break word so that the code will exit out of this
                    //The place that really quits out of the menu is the "while" loop function that is sitting outside of the do function
                    break; 


                //The default is primarly used to in this code for when a user puts in a input wrong
                //It acts as a "backing" in a sense where if the case(s) dont find a matching number then this will show
                default: 
                    

                    //The beginning part of this text, "---------", is just used to seperate the different text, its not needed but can make it easier for the user to read it
                    System.out.println("---------------");
                    System.out.println("Incorrect Input, Refreshing Screen...");
            

                    //This will send the user to the pause screen function, once again its not needed but can help the user since it allows them to read text and then it clears the screen
                    //Refer to the top section where "Pause" and "ClearScreen" are located for more info
                    pause(); 
                    
                    //Just like the break in case 1 and 9, this is used to stop the code from running through each section again
                    break;

            } //ends the switch function

        } //Ends the do function


        //This is how the code will loop inside the do function, it needs to be outside of the do function but not outside the "startingScreen" in order for it to work
        while(user != 9);

    } //Ends the startScreen()


} //Ends the starting screen class