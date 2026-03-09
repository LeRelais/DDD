package com.example.demo.batch.service;

import com.example.demo.batch.config.SettlementBatchConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SettlementJobLauncher {
    private final JobOperator jobOperator;

    private final Job settlementJob;
    private final Job settlementChunkJob;


    public JobExecution launch(LocalDate settlementDate) throws Exception{
        return launchTasklet(settlementDate);
    }

    public JobExecution launchTasklet(LocalDate settlementDate) throws Exception{
        return jobOperator.start(settlementJob, buildJobParameters(settlementDate, "tasklet"));
    }

    public JobExecution launchChunk(LocalDate settlementDate) throws Exception{
        return jobOperator.start(settlementChunkJob, buildJobParameters(settlementDate, "chunk"));
    }

    private JobParameters buildJobParameters(LocalDate settlementDate, String mode){
        return new JobParametersBuilder()
                .addString("settlementDate", settlementDate.toString())
                .addString("mode", mode)
                .addLong("requestedAt", System.currentTimeMillis())
                .toJobParameters();
    }
}
