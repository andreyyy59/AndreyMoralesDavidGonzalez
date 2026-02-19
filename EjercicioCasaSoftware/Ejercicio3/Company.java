public abstract class Company {

    abstract Employee[] getEmployees();

    public void createSoftware() {

        Employee[] employees = getEmployees();

        for(Employee e : employees) {
            e.doWork();
        }
    }

    public static void main(String[] args) {

        Company gameDev = new GameDevCompany();
        gameDev.createSoftware();

        System.out.println("----");

        Company outsourcing = new OutsourcingCompany();
        outsourcing.createSoftware();
    }
}

