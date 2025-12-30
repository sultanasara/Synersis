package com.comparatortask;

import java.util.Arrays;

public class VersionDriver {

	Version v[]= {new Version(19, "IOS.1.90", 2021), new Version(22, "IOSDC.1.90", 2023),new Version(21, "IOSXZ.1.90", 2022)};
	
	public void sortByVno() {
		Arrays.sort(v,new CompareByVersionNumber());
		for(Version v1: v)
			System.out.println(v1);
	}
	
	public void sortByVname() {
		Arrays.sort(v, new CompareByName());
		for(Version v1: v)
			System.out.println(v1);
	}
	
	public static void main(String[] args) {
		VersionDriver d= new VersionDriver();
		d.sortByVno();
		System.out.println("=============================");
		d.sortByVname();
	}

}
