// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class SubmitEmbodiedOperatorTaskResponseBody extends TeaModel {
    /**
     * <p>The acceptance time of the task. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1797590000000</p>
     */
    @NameInMap("CreatedAt")
    public Long createdAt;

    /**
     * <p>The unique identifier of the operator used by the task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>embodied_precheck_mc</p>
     */
    @NameInMap("OperatorId")
    public String operatorId;

    /**
     * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The operator version fixed upon acceptance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>v1.0.0</p>
     */
    @NameInMap("ResolvedVersion")
    public String resolvedVersion;

    /**
     * <p>The current execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>accepted</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>Indicates whether the operation is successful. A success response returns <code>true</code>, which only indicates successful acceptance and does not mean that remote execution is complete. An error response is returned upon failure.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The unique identifier of the created task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static SubmitEmbodiedOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitEmbodiedOperatorTaskResponseBody self = new SubmitEmbodiedOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitEmbodiedOperatorTaskResponseBody setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setOperatorId(String operatorId) {
        this.operatorId = operatorId;
        return this;
    }
    public String getOperatorId() {
        return this.operatorId;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setResolvedVersion(String resolvedVersion) {
        this.resolvedVersion = resolvedVersion;
        return this;
    }
    public String getResolvedVersion() {
        return this.resolvedVersion;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public SubmitEmbodiedOperatorTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
