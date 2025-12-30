package interfaces;

class Sim{
	
	private long number;
	private String service_provider;
	private String local_call_rate;
	
	public Sim() {
		super();
	}
	
	public Sim(long num) {
		super();
		number=num;
	}
	
	
	public Sim(long number, String service_provider) {
		super();
		this.number = number;
		this.service_provider = service_provider;
	}
	
	public Sim(long number, String service_provider, String local_call_rate) {
		super();
		this.number = number;
		this.service_provider = service_provider;
		this.local_call_rate = local_call_rate;
	}

	public void printSimDetails() {
		System.out.println("Provider_Name: "+ service_provider+"\nNumber: "+number+"\nCall_Rate: "+local_call_rate);
	}

	public String getService_provider() {
		return service_provider;
	}

	public void setService_provider(String service_provider) {
		this.service_provider = service_provider;
	}

	public String getLocal_call_rate() {
		return local_call_rate;
	}

	public void setLocal_call_rate(String local_call_rate) {
		this.local_call_rate = local_call_rate;
	}

	public long getNumber() {
		return number;
	}
	
	
}
public class SimCard {

	public static void main(String[] args) {
		Sim s=new Sim();
		s.printSimDetails();
		
		System.out.println("=================");
		
		Sim s2=new Sim(987654321);
		s2.printSimDetails();
		
		System.out.println("================");
		
		s2.setService_provider("AIRTEL");
		s2.setLocal_call_rate("2p/s");
		
		s2.printSimDetails();
		
		System.out.println("================");
		s.printSimDetails();
	}

}
