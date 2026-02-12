package demo.hibernate.one_to_many;

import java.util.List;

@Entity
public class Certificate {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 private String title;
 
 @OneToMany(mappedBy = "certificate" ,cascade = CascadeType.ALL)
 private List<Student> students;

 public Certificate() {
	super();
 }

 public Certificate(int id, String title, List<Student> students) {
	super();
	this.id = id;
	this.title = title;
	this.students = students;
 }

 @Override
 public String toString() {
	return "Certificate [id=" + id + ", title=" + title +  "]";
 }

 public int getId() {
	return id;
 }

 public void setId(int id) {
	this.id = id;
 }

 public String getTitle() {
	return title;
 }

 public void setTitle(String title) {
	this.title = title;
 }

 public List<Student> getStudents() {
	return students;
 }

 public void setStudents(List<Student> students) {
	this.students = students;
 }
}
