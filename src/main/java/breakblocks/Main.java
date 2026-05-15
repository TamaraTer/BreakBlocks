package breakblocks;

import breakblocks.logic.Logic;
import breakblocks.view.View;
import breakblocks.view.App;

public class Main {

    public static void main(String[] args) {
        interfaceInstantiation();
        App.main(args);
    }
    private static void interfaceInstantiation() {
        Logic.createLogic();
        View.setLogic(Logic.getLogic());
        View.createView();
        Logic.setView(View.getView());
    }
}//end class