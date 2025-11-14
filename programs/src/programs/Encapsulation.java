package programs;

public class Encapsulation {
	private String name;
	private String address;
	private String rollback;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getRollback() {
		return rollback;
	}
	public void setRollback(String rollback) {
		this.rollback = rollback;
	}
	
	
	
}
class test{
	 
	Encapsulation encapse=new Encapsulation();
	
	
}