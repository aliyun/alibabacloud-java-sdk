// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class DeleteAppDatabaseRecordResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The result of soft deleting the site content record.</p>
     */
    @NameInMap("Data")
    public DeleteAppDatabaseRecordResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>No permission to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. For batch operations, also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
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
        /**
         * <p>Indicates whether the record was already soft-deleted before the request. Repeated deletions do not update the version or deletion time.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AlreadyDeleted")
        public Boolean alreadyDeleted;

        /**
         * <p>Indicates whether the soft delete operation is performed in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Deleted")
        public Boolean deleted;

        /**
         * <p>The time when the record was first soft-deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-15T08:30:20Z</p>
         */
        @NameInMap("DeletedAt")
        public String deletedAt;

        /**
         * <p>The UUID of the processed record.</p>
         * 
         * <strong>example:</strong>
         * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The version number of the record after the operation is completed. You can use this version number for the next version check.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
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
