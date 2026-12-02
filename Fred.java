package Labs;

public class Fred extends NPC{

    private boolean gaveMoney;
    private int convoNumber;
    private boolean comboOpen;

    public Fred(){
        super("FRED");
        gaveMoney = false;
        convoNumber = 0;
    }

    @Override
    public void give(ItemTest i){//Fred only wants money
        if (i.getItemName().equals("MONEY")){
            if(GameTest.findInventoryItem("MONEY") != null){
                GameTest.print("With a reluctance befitting the situation, you hand over your life's savings. Fred thumbs through the bills.");
                say("Sick man, thanks for the 20 bucks.");
                GameTest.removeFromInventory(i);
                gaveMoney = true;
            }
        }
        else {
            say("The hell is this, man? I don't want this.");
            GameTest.print("It seems Fred isn't interested in "+i.getItemName()+".");
        }
    }

    @Override
    public void talk(){
        switch(convoNumber){
            case 0:
                convo0();
                break;
            case 1:
                convo1();
                break;
        }
    }

    public int convo0(){
        say("What do you want, loser?");
        String[] responses = {
        "Give me the safe combination!!!!", 
        "Do you know what's up with the car?", 
        "Nothing, you smell."
        };
        int option = getResponse(responses);
        switch(option) {
            case 1:
                say("Why should I, nerd?");
                convoNumber = 3;
                break;
            case 2:
                say("No. What'd you do to it this time?");
                convoNumber = 2;
                break;
            case 3:
                say("Me? As if, check yourself before you go pointing fingers.");
                convoNumber = 1;
                break;
        }
        return convoNumber;
    }

    public int convo1(){
        GameTest.print("Stealthily, you smell yourself before talking to Fred. He rolls his eyes at you.");
        say("Got any other pithy remarks to share with the class?");
        String[] responses = {
            "The safe password... Hand it over!",
            "*Cast a curse on Fred*"
        };
        int option = getResponse(responses);
        switch (option) {
            case 1:
                say("No way man, I'm not handing anything over until you give me what's mine!");
                convoNumber = 3;
                break;
            case 2:
                say("What is that, Curse of Bloodletting?");
                GameTest.print("Fred snatches the MTG card from your grasp. Drat, foiled again!");
                convoNumber = 3;
                break;
        }
        return convoNumber;
    }

    public int convo2(){
        say("What now?");
        String[] responses = {
            "The safe password... Hand it over!",
            "*Cast a curse on Fred*"
        };
        int option = getResponse(responses);
        switch (option) {
            case 1:
                say("No way man, I'm not handing anything over until you give me what's mine!");
                convoNumber = 3;
                break;
            case 2:
                say("What is that, Curse of Bloodletting?");
                GameTest.print("Fred snatches the MTG card from your grasp. Drat, foiled again!");
                convoNumber = 3;
                break;
        }
        return convoNumber;
    }

    public int convo3(){
        say("So? What'll it be this time, Stink?");
        String[] responses = {
            "If I pay you, will you give me the password?",
            "*Cast a curse on Fred*"
        };
        int option = getResponse(responses);
        switch (option) {
            case 1:
                say("Uh, duh? You shoulda started with that.");
                convoNumber = 4;
                break;
            case 2:
                say("What is that, Curse of Bloodletting?");
                GameTest.print("Fred snatches the MTG card from your grasp. Drat, foiled again!");
                convoNumber = 3;
                break;
        }
        return convoNumber;
    }

    public int convo4(){
        if (gaveMoney==true){
            say("I guess you what the passcode now, huh?");
            String[] responses = {
                "Yes.",
                "No, I just like giving away all my money. YES I WANT THE PASSCODE"
            };
            int option = getResponse(responses);
            switch (option) {
                case 1:
                    say("Here it is little man, a deal's a deal.");
                    GameTest.print("Then, Fred slides the piece of torn graph paper across the counter.");
                    GameTest.location.addItem("PASSCODE", new Passcode());
                    convoNumber = 5;
                    break;
                case 2:
                    say("Well now you aren't getting it.");
                    convoNumber = 4;
                    break;
            }
        }           
        else if(gaveMoney==false){
            say("I'm not seeing any cash in my hand.");
            convoNumber = 4;
        }
        return convoNumber;
    }
}
