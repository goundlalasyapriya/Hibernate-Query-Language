package lasyapriya.com.hql;



import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        // 1. Configure Hibernate
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");  // make sure this file exists in src/main/resources
        cfg.addAnnotatedClass(Employee.class);

        // 2. Build SessionFactory and open a session
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // 3. Begin transaction
        Transaction t = session.beginTransaction();
        session.createQuery("delete from Employee").executeUpdate();
        t.commit();
        // 4. Create Employee objects (eno will be auto-generated)
        t = session.beginTransaction();
        Employee e1 = new Employee("Shruthi", 20000, "Hyderabad");
        Employee e2 = new Employee("Lasya", 25000, "Mumbai");
        Employee e3 = new Employee("Siri", 30000, "Delhi");

        // 5. Put them in a list
         session.save(e1);
         session.save(e2);
         session.save(e3);
         t.commit();
         System.out.println("Employees inserted successfully");
     // 8. Fetch all employees and print
        List<Employee> allEmployees = session.createQuery("from Employee", Employee.class).list();
        System.out.println("\nAll employees in DB:");
        for (Employee emp : allEmployees) {
            System.out.println(emp);
        }
     // Using alias 'e' for Employee
        List<Employee> employeesAlias = session.createQuery("from Employee e", Employee.class).list();
        System.out.println("All employees with alias:");
        for (Employee e : employeesAlias) {
            System.out.println(e);
        }
     // Employees with salary > 20000
        List<Employee> highSalary = session.createQuery("from Employee e where e.sal > 20000", Employee.class).list();
        System.out.println("Employees with salary > 20000:");
        for (Employee e : highSalary) {
            System.out.println(e);
        }
     // Order by salary descending
        List<Employee> orderedEmployees = session.createQuery("from Employee e order by e.sal desc", Employee.class).list();
        System.out.println("Employees ordered by salary descending:");
        for (Employee e : orderedEmployees) {
            System.out.println(e);
        }
     // Using aggregate functions: max, min, avg
        Object maxSal = session.createQuery("select max(e.sal) from Employee e").getSingleResult();
        Object minSal = session.createQuery("select min(e.sal) from Employee e").getSingleResult();
        Object avgSal = session.createQuery("select avg(e.sal) from Employee e").getSingleResult();

        System.out.println("Max Salary: " + maxSal);
        System.out.println("Min Salary: " + minSal);
        System.out.println("Average Salary: " + avgSal);
     // Named parameter example: fetch employee by city
        String city = "Hyderabad";
        List<Employee> cityEmployees = session.createQuery(
            "from Employee e where e.city = :cityName", Employee.class)
            .setParameter("cityName", city)
            .list();

        System.out.println("Employees in Hyderabad:");
        for (Employee e : cityEmployees) {
            System.out.println(e);
        }
     // Positional parameter example: salary > ?
        List<Employee> salaryEmployees = session.createQuery(
            "from Employee e where e.sal > ?1", Employee.class)
            .setParameter(1, 20000)
            .list();
        System.out.println("Employees with salary > 20000 (positional parameter):");
        for (Employee e : salaryEmployees) {
            System.out.println(e);
        }
     // Update employee salary
          t = session.beginTransaction();
        int updated = session.createQuery(
            "update Employee e set e.sal = e.sal + 5000 where e.ename = :name")
            .setParameter("name", "Shruthi")
            .executeUpdate();
        t.commit();
        System.out.println("Rows updated: " + updated);
     // Delete employee by name
         t = session.beginTransaction();
        int deleted = session.createQuery(
            "delete from Employee e where e.ename = :name")
            .setParameter("name", "Siri")
            .executeUpdate();
        t.commit();
        System.out.println("Rows deleted: " + deleted);
     // Fetch employees sorted by salary ascending, show only 2 records (pagination)
        List<Employee> pagedEmployees = session.createQuery("from Employee e order by e.sal asc", Employee.class)
                .setFirstResult(0)  // start from 0th record
                .setMaxResults(2)   // max 2 records
                .list();

        System.out.println("Paged and sorted employees:");
        for (Employee e : pagedEmployees) {
            System.out.println(e);
        }

        // 8. Close session
        session.close();
        sf.close();

        System.out.println("Employees inserted successfully!");
    }
}