// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpsertAppDatabaseRecordsShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and for which the standard CMS is initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The key used to determine whether a record already exists. Use external_sync_key for products, articles, cases, blogs, and media, type_slug for categories, and relation_edge for content associations.</p>
     * 
     * <strong>example:</strong>
     * <p>external_sync_key</p>
     */
    @NameInMap("ConflictKey")
    public String conflictKey;

    /**
     * <p>The maximum number of records to process in this request. The maximum value is 200.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The action to take when an active record is matched. require_revision updates the record based on the version, and skip skips existing versioned records.</p>
     * 
     * <strong>example:</strong>
     * <p>require_revision</p>
     */
    @NameInMap("OnExisting")
    public String onExisting;

    /**
     * <p>Each element represents a record and contains the fields that correspond to the conflict key. To update an existing versioned record that matches the conflict key, specify ExpectedRevision in the element.</p>
     */
    @NameInMap("Records")
    public String recordsShrink;

    /**
     * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products refers to products.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static BatchUpsertAppDatabaseRecordsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpsertAppDatabaseRecordsShrinkRequest self = new BatchUpsertAppDatabaseRecordsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setConflictKey(String conflictKey) {
        this.conflictKey = conflictKey;
        return this;
    }
    public String getConflictKey() {
        return this.conflictKey;
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setOnExisting(String onExisting) {
        this.onExisting = onExisting;
        return this;
    }
    public String getOnExisting() {
        return this.onExisting;
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setRecordsShrink(String recordsShrink) {
        this.recordsShrink = recordsShrink;
        return this;
    }
    public String getRecordsShrink() {
        return this.recordsShrink;
    }

    public BatchUpsertAppDatabaseRecordsShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
