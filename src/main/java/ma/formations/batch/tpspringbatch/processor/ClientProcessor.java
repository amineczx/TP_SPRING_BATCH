package ma.formations.batch.tpspringbatch.processor;

import ma.formations.batch.tpspringbatch.model.Client;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class ClientProcessor
        implements ItemProcessor<Client, Client> {

    @Override
    public Client process(Client client) {

        client.setNom(
                client.getNom().toUpperCase());
        client.setPrenom(
                client.getPrenom().toUpperCase());
        return client;}
}