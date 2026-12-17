// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class DeleteAppDatabaseRecordRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has been initialized with the standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>Specifies whether to check reference relationships. This parameter must be set to true when you delete categories or single pages.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CheckReferences")
    public Boolean checkReferences;

    /**
     * <p>Required when modifying a record that has a version number. Use the revision returned when you read the record. If a version conflict occurs, re-read the record first.</p>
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
     * <p>The name of the site content table. Use lowercase table names. The valid values depend on the operation. For example, products represents commodities.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static DeleteAppDatabaseRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAppDatabaseRecordRequest self = new DeleteAppDatabaseRecordRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAppDatabaseRecordRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public DeleteAppDatabaseRecordRequest setCheckReferences(Boolean checkReferences) {
        this.checkReferences = checkReferences;
        return this;
    }
    public Boolean getCheckReferences() {
        return this.checkReferences;
    }

    public DeleteAppDatabaseRecordRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public DeleteAppDatabaseRecordRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DeleteAppDatabaseRecordRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
