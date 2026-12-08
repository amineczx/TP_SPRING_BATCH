package ma.formations.batch.tpspringbatch.config;
import lombok.RequiredArgsConstructor;
import ma.formations.batch.tpspringbatch.model.Client;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
public class BatchConfig {
    @Bean
    public Job clientJob(
            JobRepository jobRepository,
            Step importClienStep,
            Step statisticsStep,
            Step pdfReportStep) {
        return new JobBuilder(
                "clientJob",
                jobRepository)
                .start(importClienStep)
                .next(statisticsStep)
                .next(pdfReportStep)
                .build();}}

