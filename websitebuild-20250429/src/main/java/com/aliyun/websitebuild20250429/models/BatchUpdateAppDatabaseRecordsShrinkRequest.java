// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsShrinkRequest extends TeaModel {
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
    public String expectedRevisionsShrink;

    /**
     * <p>Used only to clear placeholder data. Only one condition is allowed: is_sample equals true. In this case, set is_deleted to true in Patch and omit Ids.</p>
     */
    @NameInMap("Filters")
    public String filtersShrink;

    /**
     * <p>The UUIDs of the records to be updated. This parameter is mutually exclusive with Filters.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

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
    public String patchShrink;

    /**
     * <p>The name of the site content table in lowercase. The valid values depend on the operation. For example, products indicates commodities.</p>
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
