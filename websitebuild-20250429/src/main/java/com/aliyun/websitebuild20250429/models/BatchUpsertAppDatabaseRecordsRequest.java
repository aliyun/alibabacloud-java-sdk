// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpsertAppDatabaseRecordsRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that is managed by the current account and has the standard CMS initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The key used to determine whether a record already exists. Use external_sync_key for products, articles, cases, blogs, and media. Use type_slug for categories. Use relation_edge for content associations.</p>
     * 
     * <strong>example:</strong>
     * <p>external_sync_key</p>
     */
    @NameInMap("ConflictKey")
    public String conflictKey;

    /**
     * <p>The maximum number of records to process in this request. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The action to take when an active record is matched. require_revision updates the record by version. skip skips existing versioned records.</p>
     * 
     * <strong>example:</strong>
     * <p>require_revision</p>
     */
    @NameInMap("OnExisting")
    public String onExisting;

    /**
     * <p>The array of records. The fields must be included in the write whitelist.</p>
     */
    @NameInMap("Records")
    public java.util.List<java.util.Map<String, ?>> records;

    /**
     * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products represents products.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static BatchUpsertAppDatabaseRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpsertAppDatabaseRecordsRequest self = new BatchUpsertAppDatabaseRecordsRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpsertAppDatabaseRecordsRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public BatchUpsertAppDatabaseRecordsRequest setConflictKey(String conflictKey) {
        this.conflictKey = conflictKey;
        return this;
    }
    public String getConflictKey() {
        return this.conflictKey;
    }

    public BatchUpsertAppDatabaseRecordsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public BatchUpsertAppDatabaseRecordsRequest setOnExisting(String onExisting) {
        this.onExisting = onExisting;
        return this;
    }
    public String getOnExisting() {
        return this.onExisting;
    }

    public BatchUpsertAppDatabaseRecordsRequest setRecords(java.util.List<java.util.Map<String, ?>> records) {
        this.records = records;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getRecords() {
        return this.records;
    }

    public BatchUpsertAppDatabaseRecordsRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
