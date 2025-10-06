package com.example.library.service;

import com.example.library.model.Loan;
import com.example.library.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Optional<Loan> getLoanById(Long id) {
        return loanRepository.findById(id);
    }

    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    public Loan updateLoan(Long id, Loan loanDetails) {
        return loanRepository.findById(id)
                .map(loan -> {
                    loan.setUser(loanDetails.getUser());
                    loan.setBook(loanDetails.getBook());
                    loan.setFechaPrestamo(loanDetails.getFechaPrestamo());
                    loan.setFechaDevolucion(loanDetails.getFechaDevolucion());
                    loan.setEstado(loanDetails.getEstado());
                    return loanRepository.save(loan);
                })
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id " + id));
    }

    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }
}
