// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class UpdateAppDatabaseRecordShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and that is initialized with standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>Required when modifying a record with a revision number. Use the revision returned when you read the record. If a version conflict occurs, re-read the record first.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ExpectedRevision")
    public Long expectedRevision;

    /**
     * <p>The UUID of the target record.</p>
     * 
     * <strong>example:</strong>
     * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>Contains only the writable columns that need to be modified. Fields that are not specified retain their original values.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;Thickened recycled paper bag&quot;}</p>
     */
    @NameInMap("Patch")
    public String patchShrink;

    /**
     * <p>The name of the site content table. Use a lowercase table name. The available options depend on the operation. For example, products represents products.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static UpdateAppDatabaseRecordShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppDatabaseRecordShrinkRequest self = new UpdateAppDatabaseRecordShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAppDatabaseRecordShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public UpdateAppDatabaseRecordShrinkRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public UpdateAppDatabaseRecordShrinkRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public UpdateAppDatabaseRecordShrinkRequest setPatchShrink(String patchShrink) {
        this.patchShrink = patchShrink;
        return this;
    }
    public String getPatchShrink() {
        return this.patchShrink;
    }

    public UpdateAppDatabaseRecordShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
