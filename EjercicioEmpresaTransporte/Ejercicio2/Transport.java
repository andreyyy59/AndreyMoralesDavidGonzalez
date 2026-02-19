public class Transport {

    Engine engine;
    Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        driver.navigate();
        engine.move();
        System.out.println("Delivering " + cargo + " to " + destination);
    }

}
