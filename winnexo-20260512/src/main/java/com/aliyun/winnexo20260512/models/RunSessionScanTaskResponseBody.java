// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RunSessionScanTaskResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code, such as ERR.* or InvalidParameter.*, indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The task definition ID, which is returned by the create or list task operation. The value must be a positive integer in string format.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The scheduling and delivery status. The status changes asynchronously after the request is accepted.</p>
     * 
     * <strong>example:</strong>
     * <p>SUBMITTED</p>
     */
    @NameInMap("dispatchStatus")
    public String dispatchStatus;

    /**
     * <p>The error description. This field is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The scan status. Valid values:</p>
     * <ul>
     * <li>QUEUED: Queued.</li>
     * <li>RUNNING: Running.</li>
     * <li>SUCCESS: Successful.</li>
     * <li>FAILED: Failed.</li>
     * <li>CANCELLED: Canceled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The execution ID of the scan, which is returned by the run operation or the execution record list.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    public static RunSessionScanTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RunSessionScanTaskResponseBody self = new RunSessionScanTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public RunSessionScanTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RunSessionScanTaskResponseBody setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public RunSessionScanTaskResponseBody setDispatchStatus(String dispatchStatus) {
        this.dispatchStatus = dispatchStatus;
        return this;
    }
    public String getDispatchStatus() {
        return this.dispatchStatus;
    }

    public RunSessionScanTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RunSessionScanTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RunSessionScanTaskResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public RunSessionScanTaskResponseBody setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

}
