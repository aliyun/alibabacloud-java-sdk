// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permission to manage and that has standard CMS initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The idempotency token used to identify the same creation request. Keep the token and request content unchanged when you retry the request.</p>
     * 
     * <strong>example:</strong>
     * <p>catalog-001-create-01</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The record in JSON format. The fields must be included in the write whitelist.</p>
     */
    @NameInMap("Record")
    public String recordShrink;

    /**
     * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products refers to the products table.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static CreateAppDatabaseRecordShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAppDatabaseRecordShrinkRequest self = new CreateAppDatabaseRecordShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAppDatabaseRecordShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public CreateAppDatabaseRecordShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAppDatabaseRecordShrinkRequest setRecordShrink(String recordShrink) {
        this.recordShrink = recordShrink;
        return this;
    }
    public String getRecordShrink() {
        return this.recordShrink;
    }

    public CreateAppDatabaseRecordShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
