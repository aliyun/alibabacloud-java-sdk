// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsShrinkRequest extends TeaModel {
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
    public String expectedRevisionsShrink;

    /**
     * <p>The filter conditions in JSON format. This parameter is mutually exclusive with ids. All matched records are updated.</p>
     */
    @NameInMap("Filters")
    public String filtersShrink;

    /**
     * <p>The primary keys of the records to update. This parameter is mutually exclusive with filters.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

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
    public String patchShrink;

    /**
     * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products indicates commodities.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static BatchUpdateAppDatabaseRecordsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateAppDatabaseRecordsShrinkRequest self = new BatchUpdateAppDatabaseRecordsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setExpectedRevisionsShrink(String expectedRevisionsShrink) {
        this.expectedRevisionsShrink = expectedRevisionsShrink;
        return this;
    }
    public String getExpectedRevisionsShrink() {
        return this.expectedRevisionsShrink;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setFiltersShrink(String filtersShrink) {
        this.filtersShrink = filtersShrink;
        return this;
    }
    public String getFiltersShrink() {
        return this.filtersShrink;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setPatchShrink(String patchShrink) {
        this.patchShrink = patchShrink;
        return this;
    }
    public String getPatchShrink() {
        return this.patchShrink;
    }

    public BatchUpdateAppDatabaseRecordsShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
