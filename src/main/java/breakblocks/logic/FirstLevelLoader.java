package breakblocks.logic;

public class FirstLevelLoader extends Level{

    public Level getNextLevel(){
        return new Level1();
    }

    public String getLevelImage(){
        return null;
    }

}//end class
