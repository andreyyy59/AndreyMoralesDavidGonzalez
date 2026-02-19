public class Main {
    public static void main(String[] args) {

        Engine electricEngine = new ElectricEngine();
        Engine combustionEngine = new CombustionEngine();

        Driver humanDriver = new Human();
        Driver robotDriver = new Robot();

        Transport t1 = new Transport(electricEngine, humanDriver);
        t1.deliver("Bogotá", "Medicinas");

        Transport t2 = new Transport(combustionEngine, robotDriver);
        t2.deliver("Medellín", "Comida");
    }
}
