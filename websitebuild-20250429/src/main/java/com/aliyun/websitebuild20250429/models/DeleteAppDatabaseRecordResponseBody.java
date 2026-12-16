// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class DeleteAppDatabaseRecordResponseBody extends TeaModel {
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public DeleteAppDatabaseRecordResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static DeleteAppDatabaseRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAppDatabaseRecordResponseBody self = new DeleteAppDatabaseRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAppDatabaseRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteAppDatabaseRecordResponseBody setData(DeleteAppDatabaseRecordResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteAppDatabaseRecordResponseBodyData getData() {
        return this.data;
    }

    public DeleteAppDatabaseRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteAppDatabaseRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteAppDatabaseRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteAppDatabaseRecordResponseBodyData extends TeaModel {
        @NameInMap("AlreadyDeleted")
        public Boolean alreadyDeleted;

        @NameInMap("Deleted")
        public Boolean deleted;

        @NameInMap("DeletedAt")
        public String deletedAt;

        @NameInMap("Id")
        public String id;

        @NameInMap("Revision")
        public Long revision;

        public static DeleteAppDatabaseRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteAppDatabaseRecordResponseBodyData self = new DeleteAppDatabaseRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteAppDatabaseRecordResponseBodyData setAlreadyDeleted(Boolean alreadyDeleted) {
            this.alreadyDeleted = alreadyDeleted;
            return this;
        }
        public Boolean getAlreadyDeleted() {
            return this.alreadyDeleted;
        }

        public DeleteAppDatabaseRecordResponseBodyData setDeleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }
        public Boolean getDeleted() {
            return this.deleted;
        }

        public DeleteAppDatabaseRecordResponseBodyData setDeletedAt(String deletedAt) {
            this.deletedAt = deletedAt;
            return this;
        }
        public String getDeletedAt() {
            return this.deletedAt;
        }

        public DeleteAppDatabaseRecordResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DeleteAppDatabaseRecordResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
