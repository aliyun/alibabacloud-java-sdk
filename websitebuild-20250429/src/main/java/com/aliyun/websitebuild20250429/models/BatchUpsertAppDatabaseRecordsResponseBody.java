// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpsertAppDatabaseRecordsResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The results of batch creating or updating site content records.</p>
     */
    @NameInMap("Data")
    public BatchUpsertAppDatabaseRecordsResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>No permissions to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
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

    public static BatchUpsertAppDatabaseRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchUpsertAppDatabaseRecordsResponseBody self = new BatchUpsertAppDatabaseRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchUpsertAppDatabaseRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchUpsertAppDatabaseRecordsResponseBody setData(BatchUpsertAppDatabaseRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchUpsertAppDatabaseRecordsResponseBodyData getData() {
        return this.data;
    }

    public BatchUpsertAppDatabaseRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchUpsertAppDatabaseRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchUpsertAppDatabaseRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchUpsertAppDatabaseRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The number of records that failed to be processed.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("FailedCount")
        public Integer failedCount;

        /**
         * <p>The processing results of individual records. Locate the input record by the original sequence number and determine whether it was successful based on the status.</p>
         */
        @NameInMap("Results")
        public java.util.List<java.util.Map<String, ?>> results;

        /**
         * <p>The number of records skipped according to the processing strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SkippedCount")
        public Integer skippedCount;

        /**
         * <p>The number of records that were successfully created or updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SuccessCount")
        public Integer successCount;

        /**
         * <p>The total number of records submitted in this batch.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static BatchUpsertAppDatabaseRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchUpsertAppDatabaseRecordsResponseBodyData self = new BatchUpsertAppDatabaseRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchUpsertAppDatabaseRecordsResponseBodyData setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public BatchUpsertAppDatabaseRecordsResponseBodyData setResults(java.util.List<java.util.Map<String, ?>> results) {
            this.results = results;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getResults() {
            return this.results;
        }

        public BatchUpsertAppDatabaseRecordsResponseBodyData setSkippedCount(Integer skippedCount) {
            this.skippedCount = skippedCount;
            return this;
        }
        public Integer getSkippedCount() {
            return this.skippedCount;
        }

        public BatchUpsertAppDatabaseRecordsResponseBodyData setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

        public BatchUpsertAppDatabaseRecordsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
