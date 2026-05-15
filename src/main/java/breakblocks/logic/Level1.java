package breakblocks.logic;

public class Level1 extends Level{

    public Level1(){
        super(350,5,129);
        csvPath="Level1.csv";
        setBrickMatrix();
    }

    public Level getNextLevel(){
        return new Level2();
    }

    public String getLevelImage(){
        return getClass().getResource("/breakblocks/view/Level1.png").toString();
    }

}//end class
