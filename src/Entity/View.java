package Entity;

public class View {
	
	private String Accountholdername;
	private String Address;
	private long AdharNo;
	private String PanNo;
	private double AccBalance;
	private long MoblileNo;
	private long AccNo;
	private String Branch;
	private String City;
	
	public String getAccountholdername() {
		return Accountholdername;
	}
	public void setAccountholdername(String accountholdername) {
		Accountholdername = accountholdername;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public long getAdharNo(){
		return AdharNo;
	}
	public void setAdharNo(long adharno) {
		AdharNo = adharno;
	}
	public String getPanNo() {
		return PanNo;
	}
	public void setPanNo(String panno) {
		PanNo = panno;
	}
	public double getAccBalance() {
		return AccBalance;
	}
	public void setAccBalance(double accbalance) {
		AccBalance = accbalance;
	}
	public long getMoblileNo() {
		return MoblileNo;
	}
	public void setMoblileNo(long moblileNo) {
		MoblileNo = moblileNo;
	}
	public long getAccNo() {
		return AccNo;
	}
	public void setAccNo(long accNo) {
		AccNo = accNo;
	}
	public String getBranch() {
		return Branch;
	}
	public void setBranch(String branch) {
		Branch = branch;
	}
	public String getCity() {
		return City;
	}
	public void setCity(String city) {
		City = city;
	}
	@Override
	public String toString() {
		return "View [Accountholdername=" + Accountholdername + ", Address=" + Address + ", AdharNo=" + AdharNo
				+ ", PanNo=" + PanNo + ", AccBalance=" + AccBalance + ", MoblileNo=" + MoblileNo + ", AccNo=" + AccNo
				+ ", Branch=" + Branch + ", City=" + City + "]";
	}
	
	
}
