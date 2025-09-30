package nexalence.projet_gestion.controller;

import nexalence.projet_gestion.entity.Loan;
import nexalence.projet_gestion.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Long id, @RequestBody Loan loanDetails) {
        Loan existingLoan = loanService.getLoanById(id);
        existingLoan.setBook(loanDetails.getBook());
        existingLoan.setUser(loanDetails.getUser());
        existingLoan.setDateEmprunt(loanDetails.getDateEmprunt());
        existingLoan.setDateRetour(loanDetails.getDateRetour());
        Loan updatedLoan = loanService.saveLoan(existingLoan);
        return ResponseEntity.ok(updatedLoan);
    }
    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        Loan savedLoan = loanService.saveLoan(loan);
        return ResponseEntity.ok(savedLoan);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return ResponseEntity.ok("Emprunt supprimé avec succès!");
    }
}
