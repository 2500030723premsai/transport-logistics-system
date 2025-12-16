package Methods;
class Instancevariable1{
	int x=43;
	void display() {
		System.out.println(x);
	}
}

public class InstanceVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Instancevariable1 obj1=new Instancevariable1();
		Instancevariable1 obj2=new Instancevariable1();
    obj1.display();
    //increamenting the obj value
    ++obj1.x;
    obj1.display();
    obj2.display();
	}
}
