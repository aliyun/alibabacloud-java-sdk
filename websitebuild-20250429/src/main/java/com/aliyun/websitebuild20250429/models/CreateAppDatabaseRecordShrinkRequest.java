// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that is managed by the current account and initialized with the standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The idempotency token used to identify a specific creation request. Keep the token and request content unchanged when you retry the request.</p>
     * 
     * <strong>example:</strong>
     * <p>catalog-001-create-01</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The record to be created. The keys are writable column names, and the values must match the data types of the columns. To add a product, you must provide the title and slug.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;}</p>
     */
    @NameInMap("Record")
    public String recordShrink;

    /**
     * <p>The name of the site content table. Use lowercase table names. The valid values depend on the operation. For example, products represents product data.</p>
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
