public class Employee extends Person {
    public String role;

    public Employee(String name, String surname, int age, String role) {
        super(name, surname, age);
        this.role = role;
    }

    @Override
    public void info() {
        System.out.println("Sono " + name + " " + surname + " e sono impiegato con il ruolo di " + role);
    }

}
