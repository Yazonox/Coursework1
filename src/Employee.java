public class Employee {

    private int id;
    private String firstName;
    private String secondName;
    private String surname;
    private int department;
    private int salary;

    private static int idCounter = 1;


    public Employee(String firstName, String secondName, String surname, int department, int salary) {

        this.id = idCounter;
        this.firstName = firstName;
        this.secondName = secondName;
        this.surname = surname;
        this.department = department;
        this.salary = salary;

        idCounter++;
    }

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getSecondName() {
        return this.secondName;
    }

    public String getSurname() {
        return this.surname;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    //Вывод полной информации о сотруднике
    @Override
    public String toString() {
        return "Идентификатор: " + this.id + ", Ф.И.О.: " + this.surname + " " + this.firstName + " " + this.secondName + ", Отдел: " + this.department + ", Зарплата: " + this.salary;
    }

    //Вывод короткой информации о сотруднике
    public String printShortInfo() {
       return "Ф.И.О.: " + this.surname + " " + this.firstName + " " + this.secondName + ", Зарплата: " + this.salary;
    }

    //Сравнение объектов сотрудников по полю "зарплата"
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Employee obj1 = (Employee) obj;

        return salary == obj1.salary;
    }
}
