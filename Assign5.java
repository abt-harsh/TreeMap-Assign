import java.util.TreeMap;

public class Assign5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    TreeMap<String,String> t=new TreeMap<>();
		
		
			t.put("C1","Red");
			t.put("C2","Green");
			t.put("C3","Black");
			t.put("C4","White");
			
			System.out.println(t);
			t.containsKey("C1");
			t.containsKey("C2");
			t.containsKey("C3");
			t.containsValue("C4");
			System.out.println(t);

	}

}
