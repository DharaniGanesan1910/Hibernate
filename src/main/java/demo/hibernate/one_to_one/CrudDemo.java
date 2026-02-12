package demo.hibernate.one_to_one;

public class CrudDemo {
   
	public static void main(String args[]) {
		Session session = HBUtils.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee employee = session.get(Employee.class,2);
		System.out.println(employee);
		employee.setLaptop(new Laptop("Hp","ROKI3495"));
		session.remove(employee);
		
		Laptop laptop = session.get(Laptop.class,2);
		System.out.println(laptop);
		session.remove(laptop);
				
		
		transaction.commit();
		session.close();
	}
}
