public class GameDevCompany extends Company {

    public Employee[] getEmployees() {
        return new Employee[] {
            new Designer(),
            new Programmer()
        };
    }
}
