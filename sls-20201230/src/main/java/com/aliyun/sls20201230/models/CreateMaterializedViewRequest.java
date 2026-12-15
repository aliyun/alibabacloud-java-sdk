// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateMaterializedViewRequest extends TeaModel {
    /**
     * <p>The aggregation interval for the results of the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("aggIntervalMins")
    public Integer aggIntervalMins;

    /**
     * <p>The name of the Logstore.</p>
     * 
     * <strong>example:</strong>
     * <p>test-logstore</p>
     */
    @NameInMap("logstore")
    public String logstore;

    /**
     * <p>The name of the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The original SQL query statement executed by the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li>| select count(*) from log</li>
     * </ul>
     */
    @NameInMap("originalSql")
    public String originalSql;

    /**
     * <p>The number of shards.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("shardCount")
    public Integer shardCount;

    /**
     * <p>The start time.</p>
     * <p>The value is a UNIX timestamp in seconds, which represents the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1760530000</p>
     */
    @NameInMap("startTime")
    public Integer startTime;

    /**
     * <p>The retention period, in days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static CreateMaterializedViewRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMaterializedViewRequest self = new CreateMaterializedViewRequest();
        return TeaModel.build(map, self);
    }

    public CreateMaterializedViewRequest setAggIntervalMins(Integer aggIntervalMins) {
        this.aggIntervalMins = aggIntervalMins;
        return this;
    }
    public Integer getAggIntervalMins() {
        return this.aggIntervalMins;
    }

    public CreateMaterializedViewRequest setLogstore(String logstore) {
        this.logstore = logstore;
        return this;
    }
    public String getLogstore() {
        return this.logstore;
    }

    public CreateMaterializedViewRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateMaterializedViewRequest setOriginalSql(String originalSql) {
        this.originalSql = originalSql;
        return this;
    }
    public String getOriginalSql() {
        return this.originalSql;
    }

    public CreateMaterializedViewRequest setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

    public CreateMaterializedViewRequest setStartTime(Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    public Integer getStartTime() {
        return this.startTime;
    }

    public CreateMaterializedViewRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

}
