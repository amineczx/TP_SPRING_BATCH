package ma.formations.batch.tpspringbatch.writer;

import org.springframework.batch.infrastructure.item.database.BeanPropertyItemSqlParameterSourceProvider;
import ma.formations.batch.tpspringbatch.model.Client;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;
@Configuration
public class Writer {

    @Bean
    public JdbcBatchItemWriter<Client> clientWriter(
            DataSource dataSource) {

        JdbcBatchItemWriter<Client> writer =
                new JdbcBatchItemWriter<>();

        writer.setDataSource(dataSource);

        writer.setSql(""" 
            INSERT INTO CLIENTS 
            (nom,prenom,email) 
            VALUES 
            (:nom,:prenom,:email) 
            """);
        writer.setItemSqlParameterSourceProvider(
                new BeanPropertyItemSqlParameterSourceProvider<>());

        return writer;}
}

