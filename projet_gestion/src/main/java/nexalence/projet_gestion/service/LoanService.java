package nexalence.projet_gestion.service;


import nexalence.projet_gestion.entity.Loan;
import nexalence.projet_gestion.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .map(loan -> loan)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));
    }
    public Loan saveLoan(Loan loan) {
        return loanRepository.save(loan);
    }
    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }
}
