package HibernateFirst;

	import org.hibernate.Session;
	import org.hibernate.SessionFactory;
	import org.hibernate.cfg.Configuration;

	public class StudentTest {
	    public static void main(String[] args) {

	        // Load config
	        SessionFactory factory = new Configuration()
	                .configure("hibernate.cfg.xml")
	                .addAnnotatedClass(Student.class)
	                .buildSessionFactory();

	        // Create student object
	        Student s1 = new Student("Rahul Sharma", "Delhi");

	        // Save student
	        Session session = factory.openSession();
	        session.beginTransaction();

	        session.save(s1);

	        session.getTransaction().commit();
	        session.close();

	        System.out.println("Student saved successfully!");
	    }
	}

}
