package beanwithotherbean;

public class PersonBean {
	
	/*
	 Bean with other Bean
	 Aggregation Relationship
	 Indirect Relationship
	 HAS-A Relationship
	 Wrapper Class
	 */
	
	private int pid;
	private String pname;
	
	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setName(String Pname) {
		this.pname = Pname;
	}

	@Override
	public String toString() {
		return "PersonBean [profid=" + pid + ", pname=" + pname + "]";
	}
	

}
