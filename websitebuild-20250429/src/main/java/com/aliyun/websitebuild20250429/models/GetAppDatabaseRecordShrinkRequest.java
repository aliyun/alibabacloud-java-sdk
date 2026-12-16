// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppDatabaseRecordShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has been initialized with the standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The UUID of the record. If you specify Id, you cannot specify LookupKey at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The associated data to return at the same time. For products, you can expand product_skus and product_category_links.</p>
     */
    @NameInMap("Include")
    public String includeShrink;

    /**
     * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    /**
     * <p>Specifies whether to include soft-deleted child records when expanding associated data. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeDeletedChildren")
    public Boolean includeDeletedChildren;

    /**
     * <p>Looks up a record by business key. You can query products by Slug or ExternalSyncKey. For categories, you must specify both CategoryType and Slug. You cannot specify this parameter and Id at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Slug&quot;:&quot;paper-bag&quot;}</p>
     */
    @NameInMap("LookupKey")
    public String lookupKeyShrink;

    /**
     * <p>The name of the site content table. Use lowercase table names. The valid values depend on the operation. For example, products represents products.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static GetAppDatabaseRecordShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppDatabaseRecordShrinkRequest self = new GetAppDatabaseRecordShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetAppDatabaseRecordShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public GetAppDatabaseRecordShrinkRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetAppDatabaseRecordShrinkRequest setIncludeShrink(String includeShrink) {
        this.includeShrink = includeShrink;
        return this;
    }
    public String getIncludeShrink() {
        return this.includeShrink;
    }

    public GetAppDatabaseRecordShrinkRequest setIncludeDeleted(Boolean includeDeleted) {
        this.includeDeleted = includeDeleted;
        return this;
    }
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public GetAppDatabaseRecordShrinkRequest setIncludeDeletedChildren(Boolean includeDeletedChildren) {
        this.includeDeletedChildren = includeDeletedChildren;
        return this;
    }
    public Boolean getIncludeDeletedChildren() {
        return this.includeDeletedChildren;
    }

    public GetAppDatabaseRecordShrinkRequest setLookupKeyShrink(String lookupKeyShrink) {
        this.lookupKeyShrink = lookupKeyShrink;
        return this;
    }
    public String getLookupKeyShrink() {
        return this.lookupKeyShrink;
    }

    public GetAppDatabaseRecordShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
