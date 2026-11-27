package DemoJDBC;
import com.JDBC.dao.Demo_Mainjdbc;
import com.JDBC.model.Students;

public class Main {

	public static void main(String[] args) {

		Demo_Mainjdbc jdbc = new Demo_Mainjdbc();
		Students s = new Students(0,"harshit", 78);

		System.out.println("----- INSERT -----");
//		jdbc.insert(s);
		
		System.out.println("------UPDATE-----");
//		jdbc.update();
		
		System.out.println("------DELETE-----");
//		jdbc.delete();
		
		System.out.println("----- STUDENT RECORDS -----");
		jdbc.selectAll();
		
			}
}