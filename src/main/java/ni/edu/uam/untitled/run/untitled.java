package ni.edu.uam.untitled.run;

import org.openxava.util.*;



public class untitled {

	public static void main(String[] args) throws Exception {
		DBServer.start("untitled-db");
		AppServer.run("untitled");
	}

}
