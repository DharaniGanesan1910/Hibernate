package demo.hibernate.one_to_one;
import jakarta.persistance.Entity;
import jakarta.persistance.GeneratedType;
import jakarta.persistance.GeneratedValue;
import jakarta.persistance.Id;
import jakarta.persistance.OneToOne;
import jakarta.persistance.JoinColumn;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
