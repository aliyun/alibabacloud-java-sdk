// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionResponseBody extends TeaModel {
    /**
     * <p>This parameter is returned only when the execution is submitted with <code>AutoPin=true</code> (strictly read-only computation). Valid values: <code>PENDING</code>, <code>PINNED</code>, <code>SUPERSEDED</code>, and <code>FAILED</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>PINNED</p>
     */
    @NameInMap("AutoPinStatus")
    public String autoPinStatus;

    /**
     * <p>The latest time by which the execution must be completed. The value is a UNIX timestamp in milliseconds. If the execution is not completed within this time limit, the status is <code>EXPIRED</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>1795140540000</p>
     */
    @NameInMap("DeadlineAt")
    public Long deadlineAt;

    /**
     * <p>The error details when the execution fails, is canceled, or times out. This parameter is empty or not returned if no error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Code&quot;:&quot;EXECUTION_EXPIRED&quot;,&quot;Message&quot;:&quot;Dashboard Result execution deadline exceeded; run again to create a new Result&quot;,&quot;Retryable&quot;:false}</p>
     */
    @NameInMap("Error")
    public GetDashboardExecutionResponseBodyError error;

    /**
     * <p>The unique identifier of the query execution.</p>
     * 
     * <strong>example:</strong>
     * <p>dqe_exampleOpaqueExecutionToken01</p>
     */
    @NameInMap("ExecutionId")
    public String executionId;

    /**
     * <p>The time when the execution reaches a terminal state. The value is a UNIX timestamp in milliseconds. This parameter is empty or not returned if the execution is not completed.</p>
     * 
     * <strong>example:</strong>
     * <p>1795140270000</p>
     */
    @NameInMap("FinishedAt")
    public Long finishedAt;

    /**
     * <p>The time when the execution record was created. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795140240000</p>
     */
    @NameInMap("GmtCreate")
    public Long gmtCreate;

    /**
     * <p>The ID of the logical query that corresponds to the execution.</p>
     * 
     * <strong>example:</strong>
     * <p>q_revenue_daily</p>
     */
    @NameInMap("QueryId")
    public String queryId;

    /**
     * <p>The unique identity of the request. It is used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The current execution status. Valid values: <code>QUEUED</code>, <code>RUNNING</code>, <code>SUCCEEDED</code>, <code>FAILED</code>, <code>CANCELLED</code>, and <code>EXPIRED</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The dashboard version number specified when the execution was submitted.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Version")
    public String version;

    public static GetDashboardExecutionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionResponseBody self = new GetDashboardExecutionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionResponseBody setAutoPinStatus(String autoPinStatus) {
        this.autoPinStatus = autoPinStatus;
        return this;
    }
    public String getAutoPinStatus() {
        return this.autoPinStatus;
    }

    public GetDashboardExecutionResponseBody setDeadlineAt(Long deadlineAt) {
        this.deadlineAt = deadlineAt;
        return this;
    }
    public Long getDeadlineAt() {
        return this.deadlineAt;
    }

    public GetDashboardExecutionResponseBody setError(GetDashboardExecutionResponseBodyError error) {
        this.error = error;
        return this;
    }
    public GetDashboardExecutionResponseBodyError getError() {
        return this.error;
    }

    public GetDashboardExecutionResponseBody setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }
    public String getExecutionId() {
        return this.executionId;
    }

    public GetDashboardExecutionResponseBody setFinishedAt(Long finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }
    public Long getFinishedAt() {
        return this.finishedAt;
    }

    public GetDashboardExecutionResponseBody setGmtCreate(Long gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    public GetDashboardExecutionResponseBody setQueryId(String queryId) {
        this.queryId = queryId;
        return this;
    }
    public String getQueryId() {
        return this.queryId;
    }

    public GetDashboardExecutionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDashboardExecutionResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetDashboardExecutionResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class GetDashboardExecutionResponseBodyError extends TeaModel {
        /**
         * <p>The normalized diagnostic error code for the query execution failure. Valid values: <code>EXECUTION_EXPIRED</code>, <code>EXECUTION_CANCELLED</code>, <code>CONNECTOR_THROTTLED</code>, <code>CONNECTOR_TIMEOUT</code>, <code>CONNECTOR_ERROR</code>, <code>RESULT_SCHEMA_MISMATCH</code>, <code>RESULT_BUDGET_EXCEEDED</code>, and <code>EXECUTION_FAILED</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>EXECUTION_EXPIRED</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The human-readable description of the failure cause.</p>
         * 
         * <strong>example:</strong>
         * <p>Dashboard Result execution deadline exceeded; run again to create a new Result</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>Indicates whether the error is a retryable fault. A value of <code>true</code> indicates that the error is retryable. A value of <code>false</code> indicates that you must modify the query or configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Retryable")
        public Boolean retryable;

        /**
         * <p>The raw error code from the upstream service.</p>
         * 
         * <strong>example:</strong>
         * <p>CONNECTOR_QUERY_TIMEOUT</p>
         */
        @NameInMap("UpstreamCode")
        public String upstreamCode;

        public static GetDashboardExecutionResponseBodyError build(java.util.Map<String, ?> map) throws Exception {
            GetDashboardExecutionResponseBodyError self = new GetDashboardExecutionResponseBodyError();
            return TeaModel.build(map, self);
        }

        public GetDashboardExecutionResponseBodyError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetDashboardExecutionResponseBodyError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetDashboardExecutionResponseBodyError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public GetDashboardExecutionResponseBodyError setUpstreamCode(String upstreamCode) {
            this.upstreamCode = upstreamCode;
            return this;
        }
        public String getUpstreamCode() {
            return this.upstreamCode;
        }

    }

}
