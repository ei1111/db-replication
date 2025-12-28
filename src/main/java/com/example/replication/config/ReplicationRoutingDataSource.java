package com.example.replication.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.springframework.transaction.support.TransactionSynchronizationManager;

public class ReplicationRoutingDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        // null일 경우 slave 읽기
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            return DataSourceType.Slave;  // ← 트랜잭션 없으면 slave 반환 (Default 사용)
        }

        return TransactionSynchronizationManager.isCurrentTransactionReadOnly()
                ? DataSourceType.Slave
                : DataSourceType.Master;
    }
}
