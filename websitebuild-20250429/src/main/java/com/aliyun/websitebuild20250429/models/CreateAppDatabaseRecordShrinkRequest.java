// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordShrinkRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("ClientToken")
    public String clientToken;

    @NameInMap("Record")
    public String recordShrink;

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
