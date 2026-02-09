package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class dummyyy {

	public static void main(String[] args)
	{
		String name = "pooja rani wali shetti";
		String[] namesplit = name.split(" ");
		String nam = "pooja wali";
		String[] namsplit = nam.split(" ");
			
//		List<String> arrlist = Arrays.asList(namesplit);
//		ArrayList<String> namelist = new ArrayList<>(arrlist);
	//I am directlty passing Arrays.asList(namesplit) into ArrayListas an argument	
		ArrayList<String> namelist = new ArrayList<>(Arrays.asList(namesplit));
		
	//below is to shuffle the list	
		Collections.shuffle(namelist);
		System.out.println(namelist);
		
		//List<String> namelist = new ArrayList<>(Arrays.asList(namesplit));
		List<String> namList = Arrays.asList(namsplit);
		namelist.removeAll(namList);
		System.out.println(namelist);
		
		List<String> list = new LinkedList<>();
		
		
	}
}
