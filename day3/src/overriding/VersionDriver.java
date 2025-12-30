package overriding;

public class VersionDriver {

	public static void main(String[] args) {
//		Version21 version=new Version21();
//		version.features();
		
		Version34 ver=new Version34();
		ver.features(); // calling from child class reference and using super keyword will also calls parent method
	}

}
