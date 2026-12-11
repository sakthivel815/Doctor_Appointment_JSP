package model;

public class Patientmodel {
	
	private int token; 
	private int newtoken;
	private String patientname;
	private byte age;
	private long phoneno;
	private String problem;
	private String doctorname;
	private String timing;
	
	public Patientmodel( String patientname, byte age, long phoneno, String problem, String doctorname,
			String timing) {
		
		this.patientname = patientname;
		this.age = age;
		this.phoneno = phoneno;
		this.problem = problem;
		this.doctorname = doctorname;
		this.timing = timing;
	}
	

	public Patientmodel(int token, String patientname, byte age,
	        long phoneno, String problem, String doctorname, String timing) {
	
	    this.token = token;
	    this.patientname = patientname;
	    this.age = age;
	    this.phoneno = phoneno;
	    this.problem = problem;
	    this.doctorname = doctorname;
	    this.timing = timing;
	}

	// new constructor
	public Patientmodel(int token, int newtoken, String patientname, byte age, long phoneno, String problem,
			String doctorname, String timing) {
		this.token = token;
		this.newtoken = newtoken;
		this.patientname = patientname;
		this.age = age;
		this.phoneno = phoneno;
		this.problem = problem;
		this.doctorname = doctorname;
		this.timing = timing;
	}


	public Patientmodel() {
	}


	public int getToken() {
		return token;
	}
	public void setToken(int token) {
		this.token = token;
	}
	public String getPatientname() {
		return patientname;
	}
	public void setPatientname(String patientname) {
		this.patientname = patientname;
	}
	public byte getAge() {
		return age;
	}
	public void setAge(byte age) {
		this.age = age;
	}
	public long getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(long phoneno) {
		this.phoneno = phoneno;
	}
	public String getProblem() {
		return problem;
	}
	public void setProblem(String problem) {
		this.problem = problem;
	}
	public String getDoctorname() {
		return doctorname;
	}
	public void setDoctorname(String doctorname) {
		this.doctorname = doctorname;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
	}
	
	public int getNewtoken() {
		return newtoken;
	}
	
	public void setNewtoken(int newtoken) {
		this.newtoken = newtoken;
	} 

}