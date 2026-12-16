// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and for which standard CMS is initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The mapping of record UUIDs to expected version numbers. When updating versioned records by using Ids, you must provide a version for each record.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;:2}</p>
     */
    @NameInMap("ExpectedRevisions")
    public java.util.Map<String, Long> expectedRevisions;

    /**
     * <p>Used only to clear placeholder data. Only one condition is allowed: is_sample equals true. In this case, set is_deleted to true in Patch and omit Ids.</p>
     */
    @NameInMap("Filters")
    public java.util.List<java.util.Map<String, ?>> filters;

    /**
     * <p>The UUIDs of the records to be updated. This parameter is mutually exclusive with Filters.</p>
     */
    @NameInMap("Ids")
    public java.util.List<String> ids;

    /**
     * <p>The maximum number of records to process in this request. The maximum value is 200.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>Contains only the writable columns to be modified. Fields not specified retain their original values.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;Thickened recycled paper bag&quot;}</p>
     */
    @NameInMap("Patch")
    public java.util.Map<String, ?> patch;

    /**
     * <p>The name of the site content table in lowercase. The valid values depend on the operation. For example, products indicates commodities.</p>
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
