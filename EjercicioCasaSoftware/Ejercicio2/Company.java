public class Company {

    public void createSoftware() {

        Employee[] employees = {
            new Designer(),
            new Programmer(),
            new Tester()
        };

        for(Employee e : employees) {
            e.doWork();
        }
    }

    public static void main(String[] args) {

        Company company = new Company();
        company.createSoftware();

    }
}