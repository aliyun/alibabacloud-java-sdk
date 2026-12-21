// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CancelEmbodiedOperatorTaskResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the cancellation request is accepted. A value of <code>true</code> does not mean that the remote execution has stopped.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CancelRequested")
    public Boolean cancelRequested;

    /**
     * <p>The request ID, used for Tracing Analysis and troubleshooting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The current execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cancelling</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>Indicates whether the operation is successful. A successful response returns <code>true</code>, which only indicates that the cancellation request is accepted. If the operation fails, an error response is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static CancelEmbodiedOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelEmbodiedOperatorTaskResponseBody self = new CancelEmbodiedOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelEmbodiedOperatorTaskResponseBody setCancelRequested(Boolean cancelRequested) {
        this.cancelRequested = cancelRequested;
        return this;
    }
    public Boolean getCancelRequested() {
        return this.cancelRequested;
    }

    public CancelEmbodiedOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CancelEmbodiedOperatorTaskResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public CancelEmbodiedOperatorTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public CancelEmbodiedOperatorTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
