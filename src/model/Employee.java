package model;

/**
 * Shared Employee model used across Section 3 and Section 4 questions.
 *
 * Fields  :  id, name, dept, salary
 * Note    :  salary is intentionally kept as int to match interview-style
 *            integer arithmetic (mapToInt, summingInt, averagingInt, etc.)
 */
public class Employee {

    private int    id;
    private String name;
    private String dept;
    private int    salary;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Employee() {}

    public Employee(int id, String name, String dept, int salary) {
        this.id     = id;
        this.name   = name;
        this.dept   = dept;
        this.salary = salary;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int    getId()                  { return id; }
    public void   setId(int id)            { this.id = id; }

    public String getName()                { return name; }
    public void   setName(String name)     { this.name = name; }

    public String getDept()                { return dept; }
    public void   setDept(String dept)     { this.dept = dept; }

    public int    getSalary()              { return salary; }
    public void   setSalary(int salary)    { this.salary = salary; }

    // ── toString ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Employee{id=" + id +
               ", name='" + name + '\'' +
               ", dept='" + dept + '\'' +
               ", salary=" + salary + '}';
    }
}
