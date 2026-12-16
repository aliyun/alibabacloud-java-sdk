// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsShrinkRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("DistinctField")
    public String distinctField;

    @NameInMap("Filters")
    public String filtersShrink;

    @NameInMap("GroupBy")
    public String groupByShrink;

    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    @NameInMap("Limit")
    public Integer limit;

    @NameInMap("Metrics")
    public String metricsShrink;

    @NameInMap("Mode")
    public String mode;

    @NameInMap("Table")
    public String table;

    public static AggregateAppDatabaseRecordsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        AggregateAppDatabaseRecordsShrinkRequest self = new AggregateAppDatabaseRecordsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public AggregateAppDatabaseRecordsShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setDistinctField(String distinctField) {
        this.distinctField = distinctField;
        return this;
    }
    public String getDistinctField() {
        return this.distinctField;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setFiltersShrink(String filtersShrink) {
        this.filtersShrink = filtersShrink;
        return this;
    }
    public String getFiltersShrink() {
        return this.filtersShrink;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setGroupByShrink(String groupByShrink) {
        this.groupByShrink = groupByShrink;
        return this;
    }
    public String getGroupByShrink() {
        return this.groupByShrink;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setIncludeDeleted(Boolean includeDeleted) {
        this.includeDeleted = includeDeleted;
        return this;
    }
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setMetricsShrink(String metricsShrink) {
        this.metricsShrink = metricsShrink;
        return this;
    }
    public String getMetricsShrink() {
        return this.metricsShrink;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public AggregateAppDatabaseRecordsShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
