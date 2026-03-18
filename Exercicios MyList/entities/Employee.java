package entities;

public class Employee {

    private Integer Id;
    private String Name;
    private Double Salary;

    public Employee(Integer id, String name, Double salary) {
        Id = id;
        Name = name;
        Salary = salary;
    }
    
    public Integer getId() {
        return Id;
    }   
    public void setId(Integer id) {
        this.Id = id;
    }

    public String getName() {
        return Name;
    }   
    public void setName(String name) {
        this.Name = name;
    }

    public Double getSalary() {
        return Salary;
    }   

    public void setSalary(Double Salary) {
        this.Salary = Salary;
    }

    public void increaseSalary(double percentage) {
        Salary += Salary * percentage / 100.0;
    }
    
    @Override
    public String toString() {
        return Id + "," + Name + "," + Salary; 
    }

    }