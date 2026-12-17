// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has been initialized with the standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The name of the field used to query distinct values. This parameter is only applicable to the distinct_values mode.</p>
     * 
     * <strong>example:</strong>
     * <p>status</p>
     */
    @NameInMap("DistinctField")
    public String distinctField;

    /**
     * <p>The filter conditions in JSON format.</p>
     */
    @NameInMap("Filters")
    public String filtersShrink;

    /**
     * <p>The array of grouping fields.</p>
     */
    @NameInMap("GroupBy")
    public String groupByShrink;

    /**
     * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    /**
     * <p>The maximum number of rows to return for the statistical results. Maximum value: 2000.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The array of aggregation metrics.</p>
     */
    @NameInMap("Metrics")
    public String metricsShrink;

    /**
     * <p>The statistical method. group_agg performs grouping and aggregation by field, distinct_values queries deduplicate values, and jsonb_specs_summary summarizes item specifications.</p>
     * 
     * <strong>example:</strong>
     * <p>group_agg</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products represents items.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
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
