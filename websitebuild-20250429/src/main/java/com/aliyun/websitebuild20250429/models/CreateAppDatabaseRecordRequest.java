// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("ClientToken")
    public String clientToken;

    @NameInMap("Record")
    public java.util.Map<String, ?> record;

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
