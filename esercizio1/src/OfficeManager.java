public class OfficeManager extends Person {
    public String office;

    public OfficeManager(String name, String surname, int age, String office) {
        super(name, surname, age);
        this.office = office;
    }

    @Override
    public void info() {
        System.out.println("Sono " + name + " " + surname + " e sono il responsabile dell'ufficio " + office);
    }

}
