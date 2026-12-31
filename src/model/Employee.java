public class Employee {
    
    private int id;
    private String name;
    private double salary;  

    public Employee(int id, String name, double salary) {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    public void setId(int id) {
        try {
            if (id <= 0) {
                throw new IllegalArgumentException("ID must be a positive integer.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        this.id = id;
    }

    public void setName(String name) {
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null or empty.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        this.name = name;
    }

    public void setSalary(double salary) {
        try {
            if (salary <= 0) {
                throw new IllegalArgumentException("Salary must be a positive number.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
