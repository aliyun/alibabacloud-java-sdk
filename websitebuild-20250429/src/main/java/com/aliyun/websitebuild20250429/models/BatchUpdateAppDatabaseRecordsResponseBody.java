// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The results of the batch update of site content records.</p>
     */
    @NameInMap("Data")
    public BatchUpdateAppDatabaseRecordsResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>You do not have permissions to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static BatchUpdateAppDatabaseRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateAppDatabaseRecordsResponseBody self = new BatchUpdateAppDatabaseRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchUpdateAppDatabaseRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchUpdateAppDatabaseRecordsResponseBody setData(BatchUpdateAppDatabaseRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchUpdateAppDatabaseRecordsResponseBodyData getData() {
        return this.data;
    }

    public BatchUpdateAppDatabaseRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchUpdateAppDatabaseRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchUpdateAppDatabaseRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchUpdateAppDatabaseRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The number of records that were successfully updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedCount")
        public Integer affectedCount;

        /**
         * <p>The list of records that failed to update, including the original sequence number, record identifier, and failure cause.</p>
         */
        @NameInMap("FailedItems")
        public java.util.List<java.util.Map<String, ?>> failedItems;

        /**
         * <p>The UUIDs of the records that were successfully updated.</p>
         */
        @NameInMap("UpdatedIds")
        public java.util.List<String> updatedIds;

        public static BatchUpdateAppDatabaseRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchUpdateAppDatabaseRecordsResponseBodyData self = new BatchUpdateAppDatabaseRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchUpdateAppDatabaseRecordsResponseBodyData setAffectedCount(Integer affectedCount) {
            this.affectedCount = affectedCount;
            return this;
        }
        public Integer getAffectedCount() {
            return this.affectedCount;
        }

        public BatchUpdateAppDatabaseRecordsResponseBodyData setFailedItems(java.util.List<java.util.Map<String, ?>> failedItems) {
            this.failedItems = failedItems;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getFailedItems() {
            return this.failedItems;
        }

        public BatchUpdateAppDatabaseRecordsResponseBodyData setUpdatedIds(java.util.List<String> updatedIds) {
            this.updatedIds = updatedIds;
            return this;
        }
        public java.util.List<String> getUpdatedIds() {
            return this.updatedIds;
        }

    }

}
