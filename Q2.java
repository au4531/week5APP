class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }
}

class Professor extends Employee {
    Professor(String name, int id, double salary) {
        super(name, id, salary);
    }

    double calculateSalary() {
        return salary + 10000;
    }
}

class LabAssistant extends Employee {
    LabAssistant(String name, int id, double salary) {
        super(name, id, salary);
    }

    double calculateSalary() {
        return salary + 5000;
    }
}

class AdministrativeStaff extends Employee {
    AdministrativeStaff(String name, int id, double salary) {
        super(name, id, salary);
    }

    double calculateSalary() {
        return salary + 3000;
    }
}

public class Q2 {
    public static void main(String[] args) {

        Employee p = new Professor("Rahul", 101, 50000);
        Employee l = new LabAssistant("Amit", 102, 30000);
        Employee a = new AdministrativeStaff("Neha", 103, 25000);

        System.out.println("Professor Salary: " + p.calculateSalary());
        System.out.println("Lab Assistant Salary: " + l.calculateSalary());
        System.out.println("Administrative Staff Salary: " + a.calculateSalary());
    }
}