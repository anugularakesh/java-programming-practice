class Employee {
     static int Id = 1;

     int employeeId;
     String employeeName;
     double salary;

    
    Employee(String employeeName, double salary) {
        this.employeeId = Id++;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    
    Employee(Employee other) {
        this.employeeId = Id++;
        this.employeeName = other.employeeName;
        this.salary = other.salary;
    }

    void display() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee first = new Employee("Maya", 50000);
        Employee second = new Employee(first);

        first.display();
        second.display();
    }
}


    
    

