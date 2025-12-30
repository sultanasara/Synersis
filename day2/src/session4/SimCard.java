package session4;

public class SimCard {

	long num;
	String status;
	String network;
	public static void main(String[] args) {
		SimCard card=new SimCard();
		card.num=987654321;
		card.status="Active";
		card.network="Airtel";
		
		System.out.println(card.network + "--" + card.num +"--"+card.status);
		
		card.network="Jio";
		card.status="Inactive";
		card.num=1234567890;
		
		System.out.println(card.network + "--" + card.num +"--"+card.status);
	}

}
