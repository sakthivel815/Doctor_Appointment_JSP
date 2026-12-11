package model;

	public class Adminmodel {
	private String staffid;
	private String staffname;
	private String staffrole;
	private String staffpassword;
	public Adminmodel(String staffid, String staffname, String staffrole, String staffpassword) {
		
		this.staffid = staffid;
		this.staffname = staffname;
		this.staffrole = staffrole;
		this.staffpassword = staffpassword;
}
	public Adminmodel() {
	
	}
	public String getStaffid() {
		return staffid;
	}
	public void setStaffid(String staffid) {
		this.staffid = staffid;
	}
	public String getStaffname() {
		return staffname;
	}
	public void setStaffname(String staffname) {
		this.staffname = staffname;
	}
	public String getStaffrole() {
		return staffrole;
	}
	public void setStaffrole(String staffrole) {
		this.staffrole = staffrole;
	}
	public String getStaffpassword() {
		return staffpassword;
	}
	public void setStaffpassword(String staffpassword) {
		this.staffpassword = staffpassword;
	}
}