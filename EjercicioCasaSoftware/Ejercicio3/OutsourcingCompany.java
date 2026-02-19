public class OutsourcingCompany extends Company {

    public Employee[] getEmployees() {
        return new Employee[] {
            new Programmer(),
            new Tester()
        };
    }
}
