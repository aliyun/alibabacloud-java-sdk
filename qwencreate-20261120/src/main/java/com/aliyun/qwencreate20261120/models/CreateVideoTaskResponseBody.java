// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateVideoTaskResponseBody extends TeaModel {
    /**
     * <p>The result code of the request processing. <code>OK</code> indicates that the call is successful, and the task progress is subject to data.taskStatus. If the call fails, the corresponding error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The video generation task information, including the task ID, task type, current status, and submission time. The value is <code>null</code> if the call fails.</p>
     */
    @NameInMap("data")
    public CreateVideoTaskResponseBodyData data;

    /**
     * <p>The result description of the API call. The value is <code>SUCCESS</code> if the call is successful, or the cause of failure if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID of the API call. Provide this value when troubleshooting call issues. To query the task progress, use data.taskId.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-request-001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateVideoTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateVideoTaskResponseBody self = new CreateVideoTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateVideoTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateVideoTaskResponseBody setData(CreateVideoTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateVideoTaskResponseBodyData getData() {
        return this.data;
    }

    public CreateVideoTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateVideoTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateVideoTaskResponseBodyData extends TeaModel {
        /**
         * <p>The error code when the task execution fails, which is used to locate the cause of the task failure. The top-level code indicates the result of the API call. For the task status, see data.taskStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The task end time in ISO 8601 format with the time zone offset, such as <code>2026-11-20T20:01:00+08:00</code>. This parameter can be empty if the task has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-20T20:01:00+08:00</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>The cause description when the task execution fails. You can use this parameter together with data.code for troubleshooting. The top-level message describes the result of the API call.</p>
         * 
         * <strong>example:</strong>
         * <p>Input material URL is unavailable or expired</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The task submission time in ISO 8601 format with the UTC+8 time zone offset, such as <code>2026-11-19T00:00:00+08:00</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-19T00:00:00+08:00</p>
         */
        @NameInMap("submitTime")
        public String submitTime;

        /**
         * <p>The task ID. When calling GetGenerationTask, pass this value as taskId to query the task progress and generation results.</p>
         * 
         * <strong>example:</strong>
         * <p>tsk_8a7247f39b2c4d80a6e51c70fd93b142</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The task status. Valid values: <code>PENDING</code> for waiting to be processed, <code>RUNNING</code> for processing, <code>SUCCEEDED</code> for success, <code>FAILED</code> for failure, and <code>CANCELED</code> for canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>FAILED</p>
         */
        @NameInMap("taskStatus")
        public String taskStatus;

        /**
         * <p>The task type. For video generation tasks created by this operation, the value is <code>VIDEO_GENERATION</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>VIDEO_GENERATION</p>
         */
        @NameInMap("taskType")
        public String taskType;

        public static CreateVideoTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateVideoTaskResponseBodyData self = new CreateVideoTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateVideoTaskResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateVideoTaskResponseBodyData setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public CreateVideoTaskResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public CreateVideoTaskResponseBodyData setSubmitTime(String submitTime) {
            this.submitTime = submitTime;
            return this;
        }
        public String getSubmitTime() {
            return this.submitTime;
        }

        public CreateVideoTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CreateVideoTaskResponseBodyData setTaskStatus(String taskStatus) {
            this.taskStatus = taskStatus;
            return this;
        }
        public String getTaskStatus() {
            return this.taskStatus;
        }

        public CreateVideoTaskResponseBodyData setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

    }

}
