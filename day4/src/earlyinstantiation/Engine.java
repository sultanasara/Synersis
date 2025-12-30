package earlyinstantiation;

public class Engine {
	
	private int eno;
	private String chasis;
	private String e_type;
	
	public Engine(int eno, String chasis, String e_type) {
		super();
		this.eno = eno;
		this.chasis = chasis;
		this.e_type = e_type;
	}
	
	
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getChasis() {
		return chasis;
	}
	public void setChasis(String chasis) {
		this.chasis = chasis;
	}
	public String getE_type() {
		return e_type;
	}
	public void setE_type(String e_type) {
		this.e_type = e_type;
	}


	@Override
	public String toString() {
		return "Engine [eno=" + eno + ", chasis=" + chasis + ", e_type=" + e_type + "]";
	}
	
	
}
