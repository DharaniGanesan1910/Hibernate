package demo.hibernate.one_to_many;

public class GetAndUpdate {
   public static void main(String args) {
	   Session session = HBUtils.getSessionFactory().openSession();
	   
	   Student s1 = session.get(Student.class,1);
	   System.out.println(s1);
	   
	   Certificate c1 = session.get(Certificate.class,1);
	   System.out.println(c1);
	   System.out.println(c1.getStudents());
	   session.close();

   }
}
