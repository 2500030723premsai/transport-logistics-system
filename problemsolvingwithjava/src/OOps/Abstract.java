package OOps;

abstract class Mymethod{
	public abstract void calculate(int x) ;
		
	}

 class Square extends Mymethod{
	 
	 public void calculate(int x) {
		 System.out.println("square =" +(x*x));
		
	 }
 }
 class Cube extends Mymethod{

	@Override
	public void calculate(int x) {
		// TODO Auto-generated method stub
		System.out.println("cube="+(x*x*x));
	}
	 
	 
 }
 class Squareroot extends Mymethod {
	 public void calculate(int x){
     System.out.println("square root value =" +Math.sqrt(x));		 
	 }
 }
 class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Square s=new Square();
		s.calculate(3);
		
		Cube c=new Cube();
		c.calculate(3);
      
		Squareroot sq=new Squareroot();
		sq.calculate(9);
	}

}
