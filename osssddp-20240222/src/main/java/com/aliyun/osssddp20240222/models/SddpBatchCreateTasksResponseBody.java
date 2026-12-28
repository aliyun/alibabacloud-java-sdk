// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpBatchCreateTasksResponseBody extends TeaModel {
    /**
     * <p>The number of buckets for which task creation failed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FailedCount")
    public Integer failedCount;

    /**
     * <p>The processing results of each bucket, returned in the same order as the input in BucketList.</p>
     */
    @NameInMap("Items")
    public java.util.List<SddpBatchCreateTasksResponseBodyItems> items;

    /**
     * <p>The unique identifier of the request, which can be used to query the call history.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The number of buckets that were successfully processed, including buckets for which an existing task ID is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SuccessCount")
    public Integer successCount;

    public static SddpBatchCreateTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpBatchCreateTasksResponseBody self = new SddpBatchCreateTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpBatchCreateTasksResponseBody setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }
    public Integer getFailedCount() {
        return this.failedCount;
    }

    public SddpBatchCreateTasksResponseBody setItems(java.util.List<SddpBatchCreateTasksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SddpBatchCreateTasksResponseBodyItems> getItems() {
        return this.items;
    }

    public SddpBatchCreateTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpBatchCreateTasksResponseBody setSuccessCount(Integer successCount) {
        this.successCount = successCount;
        return this;
    }
    public Integer getSuccessCount() {
        return this.successCount;
    }

    public static class SddpBatchCreateTasksResponseBodyItems extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The error code returned when the bucket fails to be processed.</p>
         * 
         * <strong>example:</strong>
         * <p>oss_task_create_failed</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The error message returned when the bucket fails to be processed.</p>
         * 
         * <strong>example:</strong>
         * <p>The OSS task could not be created. Please retry.</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>Indicates whether the bucket was successfully processed. A value of true indicates that a task ID is returned. A value of false indicates that the processing failed.</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <p>The task ID returned when the processing is successful. You can use it to query or manage the task for the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>452801</p>
         */
        @NameInMap("TaskId")
        public Long taskId;

        public static SddpBatchCreateTasksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SddpBatchCreateTasksResponseBodyItems self = new SddpBatchCreateTasksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SddpBatchCreateTasksResponseBodyItems setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public SddpBatchCreateTasksResponseBodyItems setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public SddpBatchCreateTasksResponseBodyItems setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public SddpBatchCreateTasksResponseBodyItems setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public SddpBatchCreateTasksResponseBodyItems setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

    }

}
