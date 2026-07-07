public class EmployeeBook {

     static Employee[] employees = new Employee[10];


    //Вывод данных о всех сотрудниках
    public static void displeyEmployees() {
        int countNull = 0;
        for (final Employee employee : employees) {

            if (employee != null) {
                countNull++;
                System.out.println(employee);
            }
        }
        if (countNull == 0) {
            System.out.println("Нет данных о сотрудниках");
        }
    }

    //Расчет средней зарплаты
    public static float getAverageSalary() {

        int counter = 0;
        float sumSalary = 0;


        for (int i = 0; i < employees.length; i++) {

            if (employees[i] != null) {
                sumSalary += employees[i].getSalary();
            } else {
                break;
            }

            counter = i;
        }

        if (counter != 0) {
                return sumSalary / (counter + 1);
            } else {
                System.out.println("Отсутствуют данные о сотрудниках");
            }

        return 0;
    }

    //Расчет налога
    public static void taxCalculation(String taxSistem) {

        float tax = 0;
        float koeff = 100f;

        for (final Employee employee : employees) {

            int taxRate1 = 13;
            int taxRate2 = 17;
            int taxRate3 = 21;

            switch (taxSistem) {

                case "PROPORTIONAL": {
                    tax = employee.getSalary() * taxRate1 / koeff;
                    System.out.println("Зарплата: " + employee.getSalary() + ", Ставка: " + taxRate1 + ", Налог: " + tax);
                    break;
                }
                case "PROGRESSIVE": {

                    if (employee.getSalary() < 150) {

                        tax = employee.getSalary() * taxRate1 / koeff;
                        System.out.println("Зарплата: " + employee.getSalary() + ", Ставка: " + taxRate1 + ", Налог: " + tax);

                    } else if (employee.getSalary() >= 150 && employee.getSalary() < 350) {

                        tax = employee.getSalary() * taxRate2 / koeff;
                        System.out.println("Зарплата: " + employee.getSalary() + ", Ставка: " + taxRate2 + ", Налог: " + tax);

                    } else {

                        tax = employee.getSalary() * taxRate3 / koeff;
                        System.out.println("Зарплата: " + employee.getSalary() + ", Ставка: " + taxRate3 + ", Налог: " + tax);
                    }
                    break;
                }
            }
        }
    }//конец расчет налога

    //Индексация зарплат
    public static void salaryIndexation(int dep, int indPercent) {

        int koeff = 100;
        float indResult = 0f;

        for (final Employee employee : employees) {

            if (employee.getDepartment() != dep) {
                continue;
            }

            System.out.println("Зарплата до индексации: " + employee.getSalary());
            indResult = employee.getSalary() + employee.getSalary() * indPercent / koeff;
            employee.setSalary(Math.round(indResult));
            System.out.println("Зарплата после индексации: " + indResult);
        }
    }

    //Получение данных первого  сотрудника с зарплатой выше указанной
    public static void findFirstRich(int departM, int salaryM) {

        for (int i = 0; i < employees.length; i++) {

            if (employees[i].getDepartment() == departM && employees[i].getSalary() > salaryM) {
                System.out.println("Порядковый номер: " + employees[i].getId() + ", " +  employees[i].printShortInfo());
                break;
            }
        }
    }

    //Получение данных  сотрудников с зарплатой ниже указанной "wage"
    public static void findPoorer(int wage, int employeeNumber) {

        int exitLoop = 0;
        int i = 0;

        while (i < employees.length) {

            if (employees[i].getSalary() < wage) {
                System.out.println(employees[i].printShortInfo());
                exitLoop++;
            }

            i++;

            if (exitLoop == employeeNumber) {
                System.out.println("Конец проверки");
                break;
            }
        }
    }


    //Сравнить полученный объект с объектами сотрудников в массиве
    public static boolean isEmployee(Object obj1) {

        for (final Employee employee : employees) {



            if (obj1.equals(employee)) {
                System.out.println("Есть совпадение: " + employee.printShortInfo());
                return true;
            }
        }
        System.out.println("Нет совпадений");
        return false;
    }

    //Метод добавления нового сотрудника.
    public static boolean fillEmpBook(String firstNameM, String secondNameM, String surnameM, int departmentM, int salaryM) {

        for (int i = 0; i < employees.length; i++) {

            if (employees[i] == null) {
                employees[i] = new Employee(firstNameM, secondNameM, surnameM, departmentM, salaryM);
                return true;
            }
        }
        System.out.println("Нет свободных ячеек");
        return false;

    }

    //Метод получения сотрудника по id
    public static Employee findId(int idM) {

        for (final Employee employee : employees) {

            if (employee.getId() == idM) {
                return employee;
            }
        }
        return null;
    }




}
