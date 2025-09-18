package Model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private List<Loan> loans;

    // Constructor 
    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    // Agregar un préstamo a la lista del usuario
    public void addLoan(Loan loan) { loans.add(loan); }

    // Obtener la lista de préstamos
    public List<Loan> getLoans() { return loans; }

    // Representación en String del usuario
    @Override
    public String toString() {
        return id + " - " + name;
    }
}

