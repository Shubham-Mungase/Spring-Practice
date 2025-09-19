package entites;

public class StudentEntite {
	private int id;
	private String stuname;
	private String city;
	public StudentEntite() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentEntite(int id, String stuname, String city) {
		super();
		this.id = id;
		this.stuname = stuname;
		this.city = city;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStuname() {
		return stuname;
	}
	public void setStuname(String stuname) {
		this.stuname = stuname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "StudentEntite [id=" + id + ", stuname=" + stuname + ", city=" + city + "]";
	}
	
	

}
