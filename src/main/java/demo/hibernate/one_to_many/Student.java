package demo.hibernate.one_to_many;

@Entity
public class Student {
	 @Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int id;
	 private String name;
	 
	 @ManyToOne
	 @JoinColumn(name = "cert_id")
	 private Certificate certificate;

	 public Student() {
		super();
	 }

	 public Student(int id, String name, Certificate certificate) {
		super();
		this.id = id;
		this.name = name;
		this.certificate = certificate;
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

	 public Certificate getCertificate() {
		 return certificate;
	 }

	 public void setCertificate(Certificate certificate) {
		 this.certificate = certificate;
	 }
}
