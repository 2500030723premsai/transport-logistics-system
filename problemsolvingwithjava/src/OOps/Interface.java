package OOps;

interface Printer{
   public abstract void connect();
   public abstract void disconnect();
   
}

class Hp implements Printer{

	@Override
	public void connect() {
		// TODO Auto-generated method stub
		System.out.println("connect to be hp laptop");
	}
	
	public void printhp(){
		System.out.println("i am printing in hp printer");
		
	}
    
	@Override
	public void disconnect() {
		// TODO Auto-generated method stub
		System.out.println("disconnected to the hp printer");
		
	}
	
}
  
class Epson implements Printer{

	@Override
	public void connect() {
		// TODO Auto-generated method stub
		System.out.println("connected to epson printer");
		
	}
	

	@Override
	public void disconnect() {
		// TODO Auto-generated method stub
		System.out.println("disconect to epson printer ");
	}	
}

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hp h=new Hp();
		h.connect();
		h.disconnect();
		 Epson e=new Epson();
		 e.connect();
		 e.disconnect();
		 
       
	}

}
