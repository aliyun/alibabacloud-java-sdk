// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and that has standard CMS initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The mapping from primary keys to expected versions.</p>
     */
    @NameInMap("ExpectedRevisions")
    public java.util.Map<String, Long> expectedRevisions;

    /**
     * <p>The filter conditions in JSON format. This parameter is mutually exclusive with ids. All matched records are updated.</p>
     */
    @NameInMap("Filters")
    public java.util.List<java.util.Map<String, ?>> filters;

    /**
     * <p>The primary keys of the records to update. This parameter is mutually exclusive with filters.</p>
     */
    @NameInMap("Ids")
    public java.util.List<String> ids;

    /**
     * <p>The maximum number of records to process in this request. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The unified update payload in JSON format. The fields must be included in the write whitelist.</p>
     */
    @NameInMap("Patch")
    public java.util.Map<String, ?> patch;

    /**
     * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products indicates commodities.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static BatchUpdateAppDatabaseRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateAppDatabaseRecordsRequest self = new BatchUpdateAppDatabaseRecordsRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpdateAppDatabaseRecordsRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public BatchUpdateAppDatabaseRecordsRequest setExpectedRevisions(java.util.Map<String, Long> expectedRevisions) {
        this.expectedRevisions = expectedRevisions;
        return this;
    }
    public java.util.Map<String, Long> getExpectedRevisions() {
        return this.expectedRevisions;
    }

    public BatchUpdateAppDatabaseRecordsRequest setFilters(java.util.List<java.util.Map<String, ?>> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    public BatchUpdateAppDatabaseRecordsRequest setIds(java.util.List<String> ids) {
        this.ids = ids;
        return this;
    }
    public java.util.List<String> getIds() {
        return this.ids;
    }

    public BatchUpdateAppDatabaseRecordsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public BatchUpdateAppDatabaseRecordsRequest setPatch(java.util.Map<String, ?> patch) {
        this.patch = patch;
        return this;
    }
    public java.util.Map<String, ?> getPatch() {
        return this.patch;
    }

    public BatchUpdateAppDatabaseRecordsRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
