public class App {
    public static void main(String[] args) throws Exception {
        OfficeManager manager = new OfficeManager("Massimo", "Magno", 40, "tesoreria");

        Employee impiegato = new Employee("Carlo", "Martello", 32, "assistente");

        manager.info();
        impiegato.info();
    }
}
