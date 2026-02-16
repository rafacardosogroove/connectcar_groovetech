package commons.actions;

import commons.start.LocalVariables;
import commons.start.StartParameters;

public class SelectAction {

        public static boolean effectiveAction(LocalVariables lv, StartParameters stp) throws Throwable {


        lv.getValueAttribute();

        Thread.sleep(300);
        DefineAction.defineAction(lv);



        if (ExecutionAction.executionAction(stp, lv) == false) return false;


        return true;

    }


}
