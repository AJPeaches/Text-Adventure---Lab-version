package Labs;

import java.util.Scanner;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.*;


public class GameTest{
        //Instance variables
        public static String error = "ERROR";
        public static RoomTest location = WorldTest.buildWorld();
        //Lists, Maps, and GUI
        public static ArrayList <ItemTest> inventory = new ArrayList<ItemTest>();//player inventory list
        public static ArrayList <String> inputLog = new ArrayList<String>();//player input log
        private static TextAdventureGUITEST gui;
        //Scanner(s)
        static Scanner input = new Scanner(System.in);
        //Main: runs game
        public static void main(String[] args){
            addRoomDesc();
            gui = new TextAdventureGUITEST();
            gui.createAndShowGUI();
            print("");
        }

        public static void addRoomDesc(){
            File RoomTestDescriptions = new File("RoomTestDesc.txt");
            if (RoomTestDescriptions.exists()){
                try {
                    String name = "";//room name
                    String desc = "";//room desc
                    String line = "";//current line, there to prevent skipping lines
                    Scanner roomReader = new Scanner(RoomTestDescriptions);
                    while (roomReader.hasNextLine()){
                        name = roomReader.nextLine();
                        desc = "";
                        line = "";
                        while (!line.equals("#")){
                            desc += line;
                            line = roomReader.nextLine();
                        }
                        RoomTest.RoomTestMap.put(name, desc);
                    }
                    roomReader.close();
                }
                catch(FileNotFoundException exeception){
                    print(error);
                    exeception.printStackTrace();
                }
            }
        }

        public static void saveGame(){
            try {
                File saveFile = new File("save0.sav");
                saveFile.createNewFile();
                ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(saveFile));
                outStream.writeObject(location);
                outStream.writeObject(inventory);
                outStream.writeObject(RoomTest.WorldExplored);
                outStream.close();
            }
            catch(IOException execept){
                print(error);
                execept.printStackTrace();
            }
        }

        public static void loadGame(){
            File saveFile = new File("save0.sav");
            try {
                ObjectInputStream inStream = new ObjectInputStream(new FileInputStream(saveFile));
                location = (RoomTest) inStream.readObject();
                inventory = (ArrayList <ItemTest>) inStream.readObject();
                RoomTest.WorldExplored = (HashMap <String, RoomTest>) inStream.readObject();
                inStream.close();
            }
            catch(Exception exeception){
                print(error);
                exeception.printStackTrace();
            }
        }

        public static void print(Object obj){
            gui.updateGameText(obj.toString());
        }

        public static String getInputLog(){
            String inputString = "";
            for (String s : inputLog){
                inputString += s + "\n";
            }
            return inputString;
        }

        public static void takeItem(String name){
            name = name.strip();
        if (location.hasItem(name) == true){//Checks if location has item with inputted name
            if (location.getRoomItem(name).isHeavy() == false){
                inventory.add(location.getRoomItem(name));
                print("You take the "+location.getRoomItem(name)+"!");//
                inputLog.add("You take the "+location.getRoomItem(name)+"!");
                location.removeItem(name);
            }
            else if (location.getRoomItem(name).isHeavy() == true){
                print("You cannot lift the "+location.getRoomItem(name)+"!");
                inputLog.add("You cannot lift the "+location.getRoomItem(name)+"!");
            }
        }
        else {
            print("There is no"+name+"to take!");
            inputLog.add("There is no"+name+"to take!");
        }
        }//end Take Item

        public static String getInventory(){
            String inv = "Inventory: ";
            if (inventory.size() == 0){
                inv += "Empty";
            }
            else {
                for (int i = 0; i < inventory.size(); i++){
                    inv += inventory.get(i).getItemName();//get name per index, so names in order of pick up
                    if (i != inventory.size()-1){
                        inv += ", ";
                    }
                }
            }
            return inv;
        }

        public static void addToInventory(ItemTest i){
            inventory.add(i);
        }

        public static void removeFromInventory(ItemTest i){
            inventory.remove(i);
        }

        public static RoomTest getLocation(){
            return location;
        }

        public static ItemTest findInventoryItem(String itemName){
            ItemTest item = null;
            for (ItemTest i : inventory){
                if (i.getItemName().equals(itemName))
                    item = i;
            }
            return item;
        }

        public static void move(String d){//d = direction
            int way = -1; //placeholder array int
                switch(d.toUpperCase()){
                    case "EAST":
                        way = 0;
                        break;//Ends case statement at correct case, increases run speed.
                    case "WEST":
                        way = 1;
                        break;
                    case "NORTH":
                        way = 2;
                        break;
                    case "SOUTH":
                        way = 3;
                        break;
                    case "UP":
                        way = 4;
                        break;
                    case "DOWN":
                        way = 5;
                        break;
                    default:
                        GameTest.print("Please input a valid direction.");
                        inputLog.add("Please input a valid direction.");
                        return;
                }//End Switch case
                if (location.getExit(way) != null){
                    if (location.getExit(way).checkIsLocked() == true){
                        GameTest.print("The door is locked!");
                        return;
                    }
                    else {
                        GameTest.print("You move "+ d.toLowerCase()+".");
                        inputLog.add("You move "+ d.toLowerCase()+".");
                    }
                }
                else {
                    GameTest.print("You cannot go that way!");
                    inputLog.add("You cannot go "+d+"!");
                    return;
                }
                location = location.getExit(way);
                GameTest.print("");
                   //gui.updateGameText(location.toString());
        }//end Move method
        
        public static void runGame(String c){
            // String choice = "n/a";
            //location description
            //gui.updateGameText(location.toString());
            String[] fullCommand;
            fullCommand = c
                .toUpperCase()
                .replaceAll("\\b(THE|TO)\\b", " ")
                .split(" ");
            String command = fullCommand[0];
            String itemName;
            // //player input
            // while (!choice.equals("exit")){
            //     gui.updateGameText("Command:");
            //     choice = input.nextLine().toUpperCase();
            //     String [] splitChoice = choice.split(" ");
                //movement check
                switch(command){
                    case "GO", "MOVE":
                        if (fullCommand.length < 2){
                            GameTest.print("Please input a direction to move.");
                        }
                        else {
                            move(fullCommand[1]);
                        }
                        break;
                    case "EAST", "WEST", "NORTH", "SOUTH", "UP", "DOWN":
                        move(command);
                        break;//end movement
                    case "TAKE"://take item
                        if (fullCommand.length < 2){
                            GameTest.print("Please input an item to take.");
                            break;
                        }
                        itemName = "";
                        for (int i = 1; i < fullCommand.length; i++){
                            itemName += fullCommand[i];
                        }
                        takeItem(itemName);
                        break;
                    case "USE":
                        if (fullCommand.length < 2){
                            GameTest.print("Please input an item to use.");
                            break;
                        }
                        if (inventory.size() != 0){//if inventory isn't empty 
                            for (int i = 0; i < inventory.size(); i++){
                                if (inventory.get(i).getItemName().equals(fullCommand[1])){//if item name is same as inputted
                                    inventory.get(i).useItem();//use item
                                    break;
                                }
                            }
                            break;
                        }
                        else
                        {
                            GameTest.print("You don't have "+fullCommand[1]+" in your inventory!");
                        }
                        break;
                    case "OPEN":
                        if (fullCommand.length < 2){
                            GameTest.print("Please input something to open.");
                            break;
                        }
                        else if (findInventoryItem(fullCommand[1])!=null){//if inventory contains string name
                            ItemTest.getItem(fullCommand[1]).open();
                        }
                        else if (location.hasItem(fullCommand[1])){
                            location.getRoomItem(fullCommand[1]).open();
                        }
                        break;
                    case "CLOSE":
                        if (fullCommand.length < 2){
                            GameTest.print("Please input something to close.");
                            break;
                        }
                        else if (inventory.size() != 0){//if inventory isn't empty
                            if (findInventoryItem(fullCommand[1]) != null){//if inventory contains string name
                                ItemTest.getItem(fullCommand[1]).close();
                            }
                        }   
                        else if (location.hasItem(fullCommand[1]) == true){
                            location.getRoomItem(fullCommand[1]).close();
                        }
                        break;
                    case "READ":
                        if (fullCommand.length < 2){
                            GameTest.print("Please specify what to read.");
                        }
                        else if (findInventoryItem(fullCommand[1]) != null){//if inventory isn't empty  
                            ItemTest.getItem(fullCommand[1]).read();
                            }
                        break;
                    case "TALK":
                        if (fullCommand.length < 2){
                            GameTest.print("Please specify who you're talking to!.");
                            break;
                        }
                        else if(location.getNPC(fullCommand[1]) != null){
                            location.getNPC(fullCommand[1]).talk();
                        }
                        break;
                    case "GIVE":
                        if (fullCommand.length < 2){
                            GameTest.print("Give what to who?");
                        }
                        if (location.getNPC(fullCommand[1]) != null){//NPC name check, checks if in room
                            if(findInventoryItem(fullCommand[2])!=null){

                                location.getNPC(fullCommand[1]).give(findInventoryItem(fullCommand[2]));
                            }
                            else{
                                GameTest.print("You don't have "+fullCommand[2]+"!");
                            }
                        }
                        else{
                            GameTest.print(fullCommand[1]+" isn't here!");
                        }

                        break;
                    case "SAVE":
                        saveGame();
                        GameTest.print("Game saved!");
                        inputLog.add("Game saved!");
                        break;
                    case "LOAD":
                        loadGame();
                        GameTest.print("Game loaded!");
                        inputLog.add("Game loaded!");
                        break;
                    case "EXIT":
                        GameTest.print("Farewell, see you next time!");
                        break;
                }//end input
            }//end while
        }//end runGame()
    //end program