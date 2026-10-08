package br.com.patrickfv.desafioitau.presenter;

import br.com.patrickfv.desafioitau.data.services.CreateTransactionService;
import br.com.patrickfv.desafioitau.domain.usecases.CreateTransaction;
import br.com.patrickfv.desafioitau.infra.repositories.TransactionMemoryRepository;
import br.com.patrickfv.desafioitau.presenter.viewmodel.TransactionViewModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.time.Instant;
import java.util.Date;

@RestController
public class TransactionController {

    TransactionController() {}

    @PostMapping(value = "/transacao", produces = MediaType.APPLICATION_JSON_VALUE)
    void createTransaction(@RequestBody TransactionViewModel transaction) {
        CreateTransaction service = new CreateTransactionService(TransactionMemoryRepository.getInstance());
        service.load(
                transaction.getValor(),
                Date.from(Instant.parse(transaction.getDataHora()))
        );
        //System.out.println("criar transação"+transaction);
    }
}
