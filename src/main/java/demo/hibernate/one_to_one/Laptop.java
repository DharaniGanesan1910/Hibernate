package demo.hibernate.one_to_one;
import jakarta.persistance.Entity;
import jakarta.persistance.GeneratedType;
import jakarta.persistance.GeneratedValue;
import jakarta.persistance.Id;
import jakarta.persistance.OneToOne;
import jakarta.persistance.JoinColumn;

@Entity
public class Laptop {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String brand;
	private String serialNo;
	
	
	public Laptop() {
		super();
	}
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "laptop_id")
	private Laptop laptop;
	
	public Laptop(int id, String brand, String serialNo) {
		super();
		this.id = id;
		this.brand = brand;
		this.serialNo = serialNo;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}
}
