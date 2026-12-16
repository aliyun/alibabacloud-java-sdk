// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordResponseBody extends TeaModel {
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public CreateAppDatabaseRecordResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static CreateAppDatabaseRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAppDatabaseRecordResponseBody self = new CreateAppDatabaseRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAppDatabaseRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAppDatabaseRecordResponseBody setData(CreateAppDatabaseRecordResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAppDatabaseRecordResponseBodyData getData() {
        return this.data;
    }

    public CreateAppDatabaseRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAppDatabaseRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAppDatabaseRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAppDatabaseRecordResponseBodyData extends TeaModel {
        @NameInMap("Created")
        public Boolean created;

        @NameInMap("Record")
        public java.util.Map<String, ?> record;

        public static CreateAppDatabaseRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAppDatabaseRecordResponseBodyData self = new CreateAppDatabaseRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAppDatabaseRecordResponseBodyData setCreated(Boolean created) {
            this.created = created;
            return this;
        }
        public Boolean getCreated() {
            return this.created;
        }

        public CreateAppDatabaseRecordResponseBodyData setRecord(java.util.Map<String, ?> record) {
            this.record = record;
            return this;
        }
        public java.util.Map<String, ?> getRecord() {
            return this.record;
        }

    }

}
