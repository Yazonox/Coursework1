
public class Main {
    public static void main(String[] args) {

        System.out.println("Курсовая работа 1");
        System.out.println();

        //Создание объекта сотрудника
        Employee KruglovaNA = new Employee("Наталья", "Алексеевна", "Круглова", 1, 450);

        //Вывод полной информации о сотруднике
        System.out.println("Полная информация о сотруднике");
        System.out.println(KruglovaNA);
        System.out.println();

        //Вывод короткой информации о сотруднике
        System.out.println("Краткая информация о сотруднике");
        System.out.println(KruglovaNA.printShortInfo());
        System.out.println();

        //Создание 2-го сотрудника
        System.out.println("Создание второго сотрудника");
        Employee CherepanovAP = new Employee("Андрей", "Петрович", "Черепанов", 2, 380);
        System.out.println(CherepanovAP);
        System.out.println();

        //Сравнение объектов типа "Employee"
        System.out.println("Сравнение объектов: " + KruglovaNA.equals(CherepanovAP));
        System.out.println();

        //Заполнение книги сотрудников
        System.out.println("Заполнение книги сотрудников");
        EmployeeBook.fillEmpBook("Петр", "Сергеевич", "Иванов", 1, 450);
        EmployeeBook.fillEmpBook("Анна", "Владимировна", "Смирнова", 2, 380);
        EmployeeBook.fillEmpBook("Дмитрий", "Александрович", "Козлов", 2, 365);
        EmployeeBook.fillEmpBook("Елена", "Николаевна", "Васильева", 3, 300);
        EmployeeBook.fillEmpBook("Андрей", "Иванович", "Михайлов", 3, 280);
        EmployeeBook.fillEmpBook("Ольга", "Константиновна", "Новикова", 4, 200);
        EmployeeBook.fillEmpBook("Сергей", "Михайлович", "Федоров", 4, 180);
        EmployeeBook.fillEmpBook("Ирина", "Павловна", "Лебедева", 4, 195);
        EmployeeBook.fillEmpBook("Николай", "Викторович", "Григорьев", 5, 120);
        EmployeeBook.fillEmpBook("Мария", "Федоровна", "Соколова", 5, 100);

        EmployeeBook.fillEmpBook("Владимир", "Юрьевич", "Павлов", 5, 100);
        System.out.println();

        System.out.println("Вывод данных обо всех сотрудниках");
        //Вывод данных обо всех сотрудниках
        EmployeeBook.displeyEmployees();
        System.out.println();

        System.out.println("Вывод значения средней зарплаты");
        //Вывод значения средней зарплаты
        System.out.println("Средняя зарплата: " + EmployeeBook.getAverageSalary());
        System.out.println();

        System.out.println("Расчет налога");
        //Расчет налога
        EmployeeBook.taxCalculation("PROGRESSIVE");
        System.out.println();

        System.out.println("Индексация зарплат");
        //Индексация зарплат
        EmployeeBook.salaryIndexation(3,10);
        System.out.println();

        System.out.println("Получение данных первого  сотрудника с зарплатой выше указанной");
        //Получение данных первого  сотрудника с зарплатой выше указанной
        EmployeeBook.findFirstRich(4,190);
        System.out.println();

        System.out.println("Получение данных  сотрудников с зарплатой ниже указанной");
        //Получение данных  сотрудников с зарплатой ниже указанной "wage"
        EmployeeBook.findPoorer(300,3);
        System.out.println();

        System.out.println("Сравнение  объектов с объектами сотрудников в массиве");
        //Сравнить полученный объект с объектами сотрудников в массиве
        System.out.println(EmployeeBook.isEmployee(CherepanovAP));
        System.out.println(EmployeeBook.isEmployee(KruglovaNA));
        System.out.println();

        System.out.println("Получение сотрудника по id");
        //Получение сотрудника по "id"
        System.out.println(EmployeeBook.findId(7));
    }
}