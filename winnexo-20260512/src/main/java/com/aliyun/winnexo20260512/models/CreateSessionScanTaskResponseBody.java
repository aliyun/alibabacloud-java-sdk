// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanTaskResponseBody extends TeaModel {
    /**
     * <p>The identifier of the reason why the current operation cannot be performed. This field is empty when the operation is allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_RESULT_NOT_READY</p>
     */
    @NameInMap("blockedReason")
    public String blockedReason;

    /**
     * <p>The business status code. A value of 200 indicates success. A failure returns a backend error code, such as ERR.* or InvalidParameter.*.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The task definition ID. This ID is returned by the create or list tasks operation and is a positive integer in string format.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The initial execution information returned when the task is created and run immediately.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;taskKey&quot;:&quot;SCAN-20261214-0123456789ab&quot;,&quot;status&quot;:&quot;SUCCESS&quot;,&quot;dispatchStatus&quot;:&quot;SUBMITTED&quot;}</p>
     */
    @NameInMap("execution")
    public CreateSessionScanTaskResponseBodyExecution execution;

    /**
     * <p>The error description. This field is empty when the operation is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The next scheduled execution time in UTC. This field is empty when the schedule is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-21T01:00:00Z</p>
     */
    @NameInMap("nextRunAt")
    public String nextRunAt;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the schedule is enabled. Scheduled executions are not triggered when the schedule is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("scheduleEnabled")
    public Boolean scheduleEnabled;

    /**
     * <p>The current task version. Pass the version number returned by the most recent query when you update the task.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("version")
    public Integer version;

    public static CreateSessionScanTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanTaskResponseBody self = new CreateSessionScanTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanTaskResponseBody setBlockedReason(String blockedReason) {
        this.blockedReason = blockedReason;
        return this;
    }
    public String getBlockedReason() {
        return this.blockedReason;
    }

    public CreateSessionScanTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateSessionScanTaskResponseBody setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public CreateSessionScanTaskResponseBody setExecution(CreateSessionScanTaskResponseBodyExecution execution) {
        this.execution = execution;
        return this;
    }
    public CreateSessionScanTaskResponseBodyExecution getExecution() {
        return this.execution;
    }

    public CreateSessionScanTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateSessionScanTaskResponseBody setNextRunAt(String nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }
    public String getNextRunAt() {
        return this.nextRunAt;
    }

    public CreateSessionScanTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSessionScanTaskResponseBody setScheduleEnabled(Boolean scheduleEnabled) {
        this.scheduleEnabled = scheduleEnabled;
        return this;
    }
    public Boolean getScheduleEnabled() {
        return this.scheduleEnabled;
    }

    public CreateSessionScanTaskResponseBody setVersion(Integer version) {
        this.version = version;
        return this;
    }
    public Integer getVersion() {
        return this.version;
    }

    public static class CreateSessionScanTaskResponseBodyExecution extends TeaModel {
        /**
         * <p>The scheduling and delivery status. This status changes asynchronously after the request is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("dispatchStatus")
        public String dispatchStatus;

        /**
         * <p>The scan status. Valid values:</p>
         * <ul>
         * <li>QUEUED: The scan is queued.</li>
         * <li>RUNNING: The scan is running.</li>
         * <li>SUCCESS: The scan is successful.</li>
         * <li>FAILED: The scan failed.</li>
         * <li>CANCELLED: The scan is canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The execution ID of a scan. This ID is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        @NameInMap("taskKey")
        public String taskKey;

        public static CreateSessionScanTaskResponseBodyExecution build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskResponseBodyExecution self = new CreateSessionScanTaskResponseBodyExecution();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskResponseBodyExecution setDispatchStatus(String dispatchStatus) {
            this.dispatchStatus = dispatchStatus;
            return this;
        }
        public String getDispatchStatus() {
            return this.dispatchStatus;
        }

        public CreateSessionScanTaskResponseBodyExecution setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateSessionScanTaskResponseBodyExecution setTaskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }
        public String getTaskKey() {
            return this.taskKey;
        }

    }

}
