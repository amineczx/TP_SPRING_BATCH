package ma.formations.batch.tpspringbatch.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ma.formations.batch.tpspringbatch.model.Client;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository
        extends JpaRepository<Client, Long> {
}
