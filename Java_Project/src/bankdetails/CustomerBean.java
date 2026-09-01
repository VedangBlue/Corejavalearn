package bankdetails;

public class CustomerBean {
	
	private int custID;
	private String custName;
	private double bankBal;
	private BankBean bb;
	
	public int getCustID() {
		return custID;
	}
	public void setCustID(int custID) {
		this.custID = custID;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public double getBankBal() {
		return bankBal;
	}
	public void setBankBal(double bankBal) {
		this.bankBal = bankBal;
	}
	public BankBean getBb() {
		return bb;
	}
	public void setBb(BankBean bb) {
		this.bb = bb;
	}
	

}
