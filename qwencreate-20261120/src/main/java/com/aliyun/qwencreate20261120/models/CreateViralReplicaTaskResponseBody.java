// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateViralReplicaTaskResponseBody extends TeaModel {
    /**
     * <p>The result code of the request processing. OK indicates that the call is successful, and the task progress is subject to data.taskStatus. If the call fails, the corresponding error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The information about the viral video replication task created in this call, including the task ID and current status. If the task has failed, this object may also contain the task error details. The value is null if the call fails.</p>
     */
    @NameInMap("data")
    public CreateViralReplicaTaskResponseBodyData data;

    /**
     * <p>The result description of the API call. The value is SUCCESS if the call is successful, or the cause of the failure if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID of the API call. Provide this value when you troubleshoot call issues. To query the task progress, use data.taskId.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-request-001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateViralReplicaTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateViralReplicaTaskResponseBody self = new CreateViralReplicaTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateViralReplicaTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateViralReplicaTaskResponseBody setData(CreateViralReplicaTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateViralReplicaTaskResponseBodyData getData() {
        return this.data;
    }

    public CreateViralReplicaTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateViralReplicaTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateViralReplicaTaskResponseBodyData extends TeaModel {
        /**
         * <p>The task-level error code. This parameter is returned when an error occurs during task processing and an error code is available. You can use this parameter together with message in the same object for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The task end time in ISO 8601 format with the UTC+8 time zone offset. This parameter is omitted if the task has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-20T20:01:00+08:00</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>The task-level error description. This parameter is returned when error details are available to explain the cause of the replication task failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Input material URL is unavailable or expired</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The task submission time in ISO 8601 format with the UTC+8 time zone offset, such as 2026-11-19T00:00:00+08:00.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-20T20:00:00+08:00</p>
         */
        @NameInMap("submitTime")
        public String submitTime;

        /**
         * <p>The task ID. When you call GetGenerationTask, pass this value as taskId to query the task progress and generation results.</p>
         * 
         * <strong>example:</strong>
         * <p>task_example_001</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The task status. PENDING indicates that the task is waiting to be processed. RUNNING indicates that the task is being processed. SUCCEEDED indicates that the task is successful. FAILED indicates that the task failed. CANCELED indicates that the task is canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>FAILED</p>
         */
        @NameInMap("taskStatus")
        public String taskStatus;

        /**
         * <p>The task type. For a viral video replication task created by this operation, the value is VIRAL_REPLICA.</p>
         * 
         * <strong>example:</strong>
         * <p>VIRAL_REPLICA</p>
         */
        @NameInMap("taskType")
        public String taskType;

        public static CreateViralReplicaTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskResponseBodyData self = new CreateViralReplicaTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateViralReplicaTaskResponseBodyData setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public CreateViralReplicaTaskResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public CreateViralReplicaTaskResponseBodyData setSubmitTime(String submitTime) {
            this.submitTime = submitTime;
            return this;
        }
        public String getSubmitTime() {
            return this.submitTime;
        }

        public CreateViralReplicaTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CreateViralReplicaTaskResponseBodyData setTaskStatus(String taskStatus) {
            this.taskStatus = taskStatus;
            return this;
        }
        public String getTaskStatus() {
            return this.taskStatus;
        }

        public CreateViralReplicaTaskResponseBodyData setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

    }

}
