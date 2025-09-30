package nexalence.projet_gestion.repository;

import nexalence.projet_gestion.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
