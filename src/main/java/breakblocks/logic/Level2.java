package breakblocks.logic;

public class Level2 extends Level{

    public Level2(){
        super(500,5,110);
        csvPath="Level2.csv";
        setBrickMatrix();
    }

    public Level getNextLevel(){
        return new Level3();
    }

    public String getLevelImage(){
        return getClass().getResource("/breakblocks/view/Level2.png").toString();
    }

}//end class
