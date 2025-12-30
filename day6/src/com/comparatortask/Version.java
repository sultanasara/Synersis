package com.comparatortask;

import java.util.Objects;

final public class Version {
	int vno;
	String vname;
	int yop;
	
	public Version(int vno, String vname, int yop) {
		super();
		this.vno = vno;
		this.vname = vname;
		this.yop = yop;
	}

	@Override
	public String toString() {
		return "Version [vno=" + vno + ", vname=" + vname + ", yop=" + yop + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(vname, vno, yop);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Version other = (Version) obj;
		return Objects.equals(vname, other.vname) && vno == other.vno && yop == other.yop;
	}
	
	
}
