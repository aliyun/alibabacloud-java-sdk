// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class DeleteAppDatabaseRecordRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("CheckReferences")
    public Boolean checkReferences;

    @NameInMap("ExpectedRevision")
    public Long expectedRevision;

    @NameInMap("Id")
    public String id;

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
