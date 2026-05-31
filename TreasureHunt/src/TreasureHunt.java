/*

Anoushka Rane
May 2 - May 8
Assignment 3 - TreasureHunt

A program that analyzes maps in the form of text and navigates the maze from a given starting point to find the treasure. 
Tracks the time to find the treasure in each maze, and the total time to find the treasure in all maps in the text file. 
Tells the user whether the treasure can be found from the given starting point.
Total time is always under 100 ms. 

*/

import java.util.concurrent.TimeUnit; //for time conversion
import java.io.BufferedReader;
import java.io.FileReader;

public class TreasureHunt {

    public static void main(String[] args) throws Exception {
        
        long startT = System.nanoTime(); // START, time I start is stored here, this is where I start the timer

        // trys to open the text file to read it
        try (BufferedReader br = new BufferedReader(new FileReader("TreasureHunt/src/Input.txt"))) {

            // line 1: # of maps - stores this value
            int maps = Integer.valueOf(br.readLine());

            // objects of the map class
            Map treasure = new Map(); // will be used to store treasure coordinates
            Map start = new Map(); // will be used to store starting position coordinates
            Map newMap = new Map(); // will be used to store dimensions (rows and columns) of each map

            String dims; // will be used to store line in file containing the dimensions
            char[][] map; // will be used to store 2D array of each map

            // performs the following actions for each map; iterates through each map
            for(int i = 0; i < maps; i++) {

                // indicates which map is being processed
                System.out.println("Processing map " + (i + 1));

                // line 2: dimensions separated by a space - stores row and column values
                dims = br.readLine();
                newMap.x = Integer.valueOf(String.valueOf(dims.charAt(0)));
                newMap.y = 0;

                // resets starting and treasure position
                start.x = -1;
                start.y = -1;
                treasure.x = -1;
                treasure.y = -1;
                
                // if length is 5 - each dimension is two characters long
                if(dims.length() == 5) {
                    // checks if dimensions are formatted correctly - with a space between them
                    if(dims.charAt(2) == ' ') {
                        // stores second character of line in row variable
                        newMap.x = newMap.x * 10 + Integer.valueOf(String.valueOf(dims.charAt(1)));

                        // stores fourth and fifth character of line in column variable
                        newMap.y = Integer.valueOf(String.valueOf(dims.charAt(3))) * 10 + Integer.valueOf(String.valueOf(dims.charAt(4)));
                    }
                    else {
                        System.out.println("Dimension formatting error.");
                        // will exit to prevent errors
                        System.exit(0);
                    }
                }
                // if length is 3 - each dimension is one character long
                else if(dims.length() == 3) {
                    // checks if dimensions are formatted correctly - with a space between them
                    if(dims.charAt(1) == ' ') {
                        // stores third character of line
                        newMap.y = Integer.valueOf(String.valueOf(dims.charAt(2)));
                    }
                    else {
                        System.out.println("Dimension formatting error.");
                        // will exit to prevent errors
                        System.exit(0);
                    }
                }
                // if length is 4 - one dimension is one character long and the other dimension is two characters long
                else if(dims.length() == 4) {
                    // checks if dimensions are formatted correctly - with a space between them either at the 2nd or 3rd position
                    if(dims.charAt(1) == ' ' || dims.charAt(2) == ' ') {
                        // if second character is not empty - first dimension is two characters long
                        if(dims.charAt(1) != ' ') {
                            // stores second character in row variable 
                            newMap.x = newMap.y * 10 + Integer.valueOf(String.valueOf(dims.charAt(1))); 
                            // stores fourth character in column variable
                            newMap.y = Integer.valueOf(String.valueOf(dims.charAt(3)));
                        }
                        // second dimension is two characters long
                        else {
                            // stores third and fourth character in column variable
                            newMap.y = Integer.valueOf(String.valueOf(dims.charAt(2))) * 10 + Integer.valueOf(String.valueOf(dims.charAt(3)));
                        }
                    }
                    else {
                        System.out.println("Dimension formatting error.");
                        // will exit to prevent errors
                        System.exit(0);
                    }
                }
                // if dimensions did not match any scenario above, file did not display dimensions as it should have
                else {
                    System.out.println("Dimension formatting error.");
                    // will exit to prevent errors
                    System.exit(0);
                }

                // checks if dimensions are not exceeding limit
                if (newMap.x > 50 || newMap.y > 50 || newMap.x < 1 || newMap.y < 1) {
                    System.out.println("Dimensions exceed the limit. Must be 1-50.");
                    // will exit to prevent errors
                    System.exit(0);
                }

                map = new char[newMap.x][newMap.y]; // initializes with given row and column values

                String line = ""; // will be used to temporarily store each line of the map in the file 

                // iterates through each row of the array; performs the following actions for each row in the map
                for(int a = 0; a < newMap.x; a++) {

                    // reads one line at a time
                    line = br.readLine();

                    // iterates through each column of the array; performs the following actions for each column in a row in the map
                    for(int b = 0; b < newMap.y; b++) {

                        // stores each character of line in the map
                        map[a][b] = line.charAt(b);

                        // sets coordinates of treasure (prevent 0 from being a coordinate)
                        if(map[a][b] == 'T') {
                            treasure.x = a + 1;
                            treasure.y = b + 1;
                        }

                        // sets coordinates of starting position
                        if(map[a][b] == 'S') {
                            start.x = a;
                            start.y = b;
                        }
                    }
                }

                // if there is no starting position, will exit as that's a formatting error
                if (start.x == -1 || start.y == -1) {
                    System.out.println("Start position is not provided.");
                    // exits to prevent errors
                    System.exit(0);
                }

                // calls function to determine if treasure exists
                if(exists(map, start.x, start.y)) {

                    // displays treasure coordinates if found
                    System.out.println("Treasure found at row " + treasure.x + " and column " + treasure.y + " !");
                }
                // will not display treasure coordinates if not found by function
                else {
                    System.out.println("Treasure not found.");
                }

                // calls function to display time until now
                display(System.nanoTime() - startT);

                System.out.println();
            }

        }
        // displays error message if file cannot be opened or found
        catch (Exception e) {
            System.out.println("File cannot be found or is not formatted correctly.");
            // will exit to prevent errors
            System.exit(0);
        }

        // calls function to display time until now
        display(System.nanoTime() - startT); // DURATION, END - START you get how long it takes you from start to finish
    }

    // displays time until now; takes duration in milliseconds 
    static void display(long duration) {
        // convert ms to s
        long secondsDuration = TimeUnit.SECONDS.convert(duration, TimeUnit.NANOSECONDS);
        long millisecondsDuration = TimeUnit.MILLISECONDS.convert(duration, TimeUnit.NANOSECONDS);

        //display time elapsed
        System.out.println("Elapsed Time: " + secondsDuration + "s (" + millisecondsDuration + "ms)");
    }

    // checks if point is valid, takes coordinates of point and map 2D array, returns whether point is valid or invalid using true/false
    static boolean valid(int r, int c, char[][] map) {

        // stores max rows and max columns as per map dimensions
        int rLen = map.length;
        int cLen = map[0].length;

        // if point is out of bounds - invalid - returns false
        if(r < 0 || r > rLen - 1 || c < 0 || c > cLen - 1) {
            return false;
        }

        // if point is a wall or has been visited - invalid - returns false
        if(map[r][c] == 'X' || map[r][c] == 'V') {
            return false;
        }

        // if it doesn't fit the above scenarios, it is valid - returns true
        return true;
    }

    // recursive function that checks if treasure exists in map
    // takes current position and map
    // returns true/false
    static boolean exists(char[][] map, int r, int c) {
    
        // calls function to check validity of point 
        if (!(valid(r, c, map))) {
            // exits by returning false as point is not valid
            return false;
        }

        // checks if the point is the treasure
        if(map[r][c] == 'T') {
            // exits by returning true as the treasure has been found
            return true;
        }
        
        // marks point as visited
        map[r][c] = 'V';

        // calls function to check all four directions of point to see if treasure is either up, down, left, or right
        if(exists(map, r - 1, c) || exists(map, r + 1, c) || exists(map, r, c - 1) || exists(map, r, c + 1)) {
            // returns true as treasure does exist somewhere
            return true;
        }

        // at this point, has visited every point and cannot do anything more, so exits by returning false as treasure does not exist or cannot be found
        return false;
    }

}
