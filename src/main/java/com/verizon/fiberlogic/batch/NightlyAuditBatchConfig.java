package com.verizon.fiberlogic.batch;

import com.verizon.fiberlogic.model.FiberRoute;
import com.verizon.fiberlogic.repository.FiberRouteRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class NightlyAuditBatchConfig {

    @Bean
    public Job nightlyFiberAuditJob(JobRepository jobRepository, Step processStep) {
        return new JobBuilder("nightlyFiberAuditJob", jobRepository)
                .start(processStep)
                .build();
    }

    @Bean
    public Step processStep(JobRepository jobRepository,
                            PlatformTransactionManager transactionManager,
                            ItemReader<FiberRoute> reader,
                            ItemProcessor<FiberRoute, FiberRoute> processor,
                            ItemWriter<FiberRoute> writer) {
        return new StepBuilder("processAuditStep", jobRepository)
                .<FiberRoute, FiberRoute>chunk(100, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public ItemReader<FiberRoute> reader(FiberRouteRepository repository) {
        RepositoryItemReader<FiberRoute> reader = new RepositoryItemReader<>();
        reader.setRepository(repository);
        reader.setMethodName("findByRouteStatus");
        reader.setArguments(java.util.List.of("CALCULATED"));
        Map<String, Sort.Direction> sorts = new HashMap<>();
        sorts.put("id", Sort.Direction.ASC);
        reader.setSort(sorts);
        reader.setPageSize(100);
        return reader;
    }

    @Bean
    public ItemProcessor<FiberRoute, FiberRoute> processor() {
        return route -> {
            if (route.getDistanceKm() != null && route.getDistanceKm() > 50) {
                route.setRouteStatus("HIGH_DISTANCE_REVIEW");
            } else {
                route.setRouteStatus("APPROVED");
            }
            route.setUpdatedAt(java.time.LocalDateTime.now());
            return route;
        };
    }

    @Bean
    public ItemWriter<FiberRoute> writer(FiberRouteRepository repository) {
        RepositoryItemWriter<FiberRoute> writer = new RepositoryItemWriter<>();
        writer.setRepository(repository);
        writer.setMethodName("save");
        return writer;
    }
}
