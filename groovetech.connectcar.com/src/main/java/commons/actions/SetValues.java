package commons.actions;

import commons.start.LocalVariables;
import commons.start.StartParameters;

 

public class SetValues {

	public static void setValores(StartParameters params,LocalVariables lv, String nameElement, String attribute, String valueAttr,
			String valueField, String action, String message) throws Throwable {

		
		
		lv.setRobotNameElement(nameElement);;
		lv.setRobotAtributte(attribute);
		lv.setRobotValueAtributte(valueAttr);;
		lv.setRobotValueFild(valueField);
		lv.setRobotAction(action);
		lv.setMessage(message);

		
		SelectAction.effectiveAction(lv, params);



	}

}
