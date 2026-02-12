package demo.hibernate.one_to_many;

public class OneToManyDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Student student1 = new Student();
      Student student2 = new Student();
      Student student3 = new Student();

      student1.setName("Harish");
      student2.setName("Harini");
	  
      List<Student> studentList = List.of(student1, student2, student3);
      Cerificate certificate = new Certificate("OCJP", studentsList);
      
      student1.setCertificate(certificate);
      student2.setCertificate(certificate);
      student3.setCertificate(certificate);

      Session session =HBUtils.getSessionFactory().openSession();
      
      session.beginTransaction();
      
      session.persist(certificate);
      
      session.getT
	}

}
