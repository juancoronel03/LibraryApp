package Model;

import java.time.LocalDate;

public class Loan {
    private Book book;
    private User user;
    private LocalDate loanDate;
    private LocalDate returnDate;

    // Constructor 
    public Loan(Book book, User user) {
        this.book = book;
        this.user = user;
        this.loanDate = LocalDate.now();
        this.returnDate = loanDate.plusDays(8); // duración estándar 8 días
    }

    // Representación en String del préstamo
    @Override
    public String toString() {
        return "Usuario: " + user +
               ", Libro: " + book.getTitle() +
               ", Prestado: " + loanDate +
               ", Devolver: " + returnDate;
    }
}

