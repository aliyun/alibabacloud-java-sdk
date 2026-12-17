// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordRequest extends TeaModel {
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
    public java.util.Map<String, ?> record;

    /**
     * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products refers to the products table.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
    @NameInMap("Table")
    public String table;

    public static CreateAppDatabaseRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAppDatabaseRecordRequest self = new CreateAppDatabaseRecordRequest();
        return TeaModel.build(map, self);
    }

    public CreateAppDatabaseRecordRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public CreateAppDatabaseRecordRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAppDatabaseRecordRequest setRecord(java.util.Map<String, ?> record) {
        this.record = record;
        return this;
    }
    public java.util.Map<String, ?> getRecord() {
        return this.record;
    }

    public CreateAppDatabaseRecordRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
