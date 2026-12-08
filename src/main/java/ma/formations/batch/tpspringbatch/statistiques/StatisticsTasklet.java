package ma.formations.batch.tpspringbatch.statistiques;


import lombok.RequiredArgsConstructor;
import ma.formations.batch.tpspringbatch.dao.ClientRepository;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StatisticsTasklet implements Tasklet {
    private final ClientRepository clientRepository;
    @Override
    public RepeatStatus execute(
            StepContribution contribution,
            ChunkContext chunkContext)
            throws Exception {
        long totalClients = clientRepository.count();
        chunkContext.getStepContext()
                .getStepExecution()
                .getJobExecution()
                .getExecutionContext()
                .put("totalClients", totalClients);

        System.out.println(
                "Nombre total clients : "+ totalClients);
        return RepeatStatus.FINISHED;
    }
}
