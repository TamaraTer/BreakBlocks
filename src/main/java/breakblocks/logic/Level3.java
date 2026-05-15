package breakblocks.logic;

public class Level3 extends Level{

    public Level3(){
        super(600,5,90);
        csvPath="Level3.csv";
        setBrickMatrix();
    }

    public Level getNextLevel(){
        return null;
    }

    public String getLevelImage(){
        return getClass().getResource("/breakblocks/view/Level3.png").toString();
    }

}//end class

