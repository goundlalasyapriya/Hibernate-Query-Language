package lasyapriya.com.hql;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)//
   private int eno;
  private String ename;
  private int sal;
  private String city;
  public Employee() {}

  // 2. Parameterized constructor (for easy object creation)
  public Employee(String ename, int sal, String city) {
      this.ename = ename;
      this.sal = sal;
      this.city = city;
  }
 
public int getEno() {
  return eno;
}

public void setEno(int eno) {
  this.eno = eno;
}

public String getEname() {
  return ename;
}

public void setEname(String ename) {
  this.ename = ename;
}

public int getSal() {
  return sal;
}

public void setSal(int sal) {
  this.sal = sal;
}

public String getCity() {
  return city;
}

public void setCity(String city) {
  this.city = city;
}

@Override
public String toString() {
  return "Employee [ename=" + ename + ", sal=" + sal + ", city=" + city + "]";
}
 

}