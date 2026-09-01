package bankdetails;

public class AccountBean {
	
	private int accID;
	private String accName;
	private BankBean bb;
	
	
	public int getAccID() {
		return accID;
	}
	public void setAccID(int accID) {
		this.accID = accID;
	}
	public String getAccName() {
		return accName;
	}
	public void setAccName(String accName) {
		this.accName = accName;
	}
	public BankBean getBb() {
		return bb;
	}
	public void setBb(BankBean bb) {
		this.bb = bb;
	}
	
	
}
