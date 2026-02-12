package demo.hibernate.one_to_one;

public class OneToOneDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Session session = HBUtils.getSessionFactory().openSession();
           
          Transaction transaction = session.beginTransaction();
          
          Laptop laptop = new Laptop("Dell" , "EDFRA8704");
          Employee employee = new Employee("Aarav",laptop);
          
          session.persist(employee);
          transaction.commit();
          session.close();
	}

}
