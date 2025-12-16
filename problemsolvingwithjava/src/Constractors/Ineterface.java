package Constractors;
interface printer{
	public abstract void Dog();
	public abstract void Bat();
}
class Eating implements printer{

	@Override
	public void Dog() {
		// TODO Auto-generated method stub
		System.out.println("dogs eats daily 100gms of chicken  with rice. ");
	}

	@Override
	public void Bat() {
		// TODO Auto-generated method stub
		System.out.println("dogs shouts like........ whof.. whof...");
	}
	
}

public class Ineterface {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Eating e=new Eating();
		e.Dog();
		e.Bat();

	}

}
