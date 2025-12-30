package overriding;

abstract class WhatsApp{
	abstract public void send();
	
	public void m1() {
		System.out.println("non-static method from whatsapp");
	}
}

class Application extends WhatsApp{

	@Override
	public void send() {
		System.out.println("send() is implemented...");
	}
	
	public void m1() {
		System.out.println("non-static method from Application");
	}
	
}

public class WhatsAppDriver {

	public static void main(String[] args) {
		WhatsApp app= new Application();
		app.send();
		app.m1();  // child class implementation since v are creating obj for child class but storing it in parent ref

	}

}
