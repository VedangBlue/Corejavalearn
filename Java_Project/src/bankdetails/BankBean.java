package bankdetails;

public class BankBean {
	
	private int bankID;
	private String bankName;
	private String bankLoc;
	
	
	@Override
	public String toString() {
		return "BankBean [bankID=" + bankID + ", bankName=" + bankName + ", bankLoc=" + bankLoc + "]";
	}
	public int getBankID() {
		return bankID;
	}
	public void setBankID(int bankID) {
		this.bankID = bankID;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBankLoc() {
		return bankLoc;
	}
	public void setBankLoc(String bankLoc) {
		this.bankLoc = bankLoc;
	}
	
	
}
