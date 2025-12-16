package Constractors;

public class DemoClassException extends Exception {
	DemoClassException()
	{ 
	  }
	private static int idno[]= {100,101,102};
	private static String name[]= {"arun","vivek", "jeshu"};
	private static double marks[]= {45,80,60};
	
	DemoClassException(String str){
		super(str);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("ID no."+"\t"+"nameofstudents"+"\t"+"Marks");
			for(int i=0;i<3;i++) {
				System.out.println(idno[i]+"\t"+name[i]+ "\t"+"\t"+marks[i]);
				if(marks[i]<35) {
					DemoClassException d=new DemoClassException("your are fail in exam");
					throw d;
				}
			}
		}catch (DemoClassException d) {
			d.printStackTrace();
		}
		finally {
			System.out.println("Great job students");
		}
	}
}