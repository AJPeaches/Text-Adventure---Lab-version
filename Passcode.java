package Labs;

public class Passcode extends ItemTest{

    private boolean usedCode;

    public Passcode(){
        super("PASSCODE", false);
        usedCode = false;
    }

    @Override 
    public void useItem(){
        if (GameTest.location.getName().equals("Attic")){
            //if we continued to finish lab game.
        }
    }
    
}
