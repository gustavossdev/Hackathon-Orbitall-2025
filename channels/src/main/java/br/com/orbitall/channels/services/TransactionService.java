package br.com.orbitall.channels.services;

import br.com.orbitall.channels.models.Transaction;
import br.com.orbitall.channels.repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CustomerService customerService;

    public Transaction createTransaction(Transaction transaction) {
        // Validate customer exists
        customerService.findById(transaction.getCustomerId());

        transaction.setId(UUID.randomUUID());
        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setActive(true);
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionsByCustomerId(UUID customerId) {
        return transactionRepository.findByCustomerId(customerId);
    }
}