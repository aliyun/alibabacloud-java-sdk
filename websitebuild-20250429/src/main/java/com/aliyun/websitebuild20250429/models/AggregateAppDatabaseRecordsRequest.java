// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("DistinctField")
    public String distinctField;

    @NameInMap("Filters")
    public java.util.List<java.util.Map<String, ?>> filters;

    @NameInMap("GroupBy")
    public java.util.List<String> groupBy;

    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    @NameInMap("Limit")
    public Integer limit;

    @NameInMap("Metrics")
    public java.util.List<java.util.Map<String, ?>> metrics;

    @NameInMap("Mode")
    public String mode;

    @NameInMap("Table")
    public String table;

    public static AggregateAppDatabaseRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        AggregateAppDatabaseRecordsRequest self = new AggregateAppDatabaseRecordsRequest();
        return TeaModel.build(map, self);
    }

    public AggregateAppDatabaseRecordsRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public AggregateAppDatabaseRecordsRequest setDistinctField(String distinctField) {
        this.distinctField = distinctField;
        return this;
    }
    public String getDistinctField() {
        return this.distinctField;
    }

    public AggregateAppDatabaseRecordsRequest setFilters(java.util.List<java.util.Map<String, ?>> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    public AggregateAppDatabaseRecordsRequest setGroupBy(java.util.List<String> groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    public AggregateAppDatabaseRecordsRequest setIncludeDeleted(Boolean includeDeleted) {
        this.includeDeleted = includeDeleted;
        return this;
    }
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public AggregateAppDatabaseRecordsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public AggregateAppDatabaseRecordsRequest setMetrics(java.util.List<java.util.Map<String, ?>> metrics) {
        this.metrics = metrics;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getMetrics() {
        return this.metrics;
    }

    public AggregateAppDatabaseRecordsRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public AggregateAppDatabaseRecordsRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
