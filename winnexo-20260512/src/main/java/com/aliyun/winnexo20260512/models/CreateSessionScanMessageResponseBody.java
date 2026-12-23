// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanMessageResponseBody extends TeaModel {
    /**
     * <p>The message ID of the assistant response for the current turn.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-22</p>
     */
    @NameInMap("assistantMessageId")
    public String assistantMessageId;

    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The turn ID of the custom analysis, which is used to locate the response within the same execution.</p>
     * 
     * <strong>example:</strong>
     * <p>gen-01</p>
     */
    @NameInMap("generationId")
    public String generationId;

    /**
     * <p>The generation status. Valid values: QUEUED: Queued. RUNNING: Generating. SUCCESS: Successful. FAILED: Failed. CANCELLED: Canceled.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("generationStatus")
    public String generationStatus;

    /**
     * <p>The error description. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The processing phase of the generation for the current turn.</p>
     * 
     * <strong>example:</strong>
     * <p>PREPARING</p>
     */
    @NameInMap("phase")
    public String phase;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The acceptance status of the generation request. Valid values: PENDING: Pending. ACCEPTED: Accepted.</p>
     * 
     * <strong>example:</strong>
     * <p>ACCEPTED</p>
     */
    @NameInMap("submitStatus")
    public String submitStatus;

    /**
     * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    public static CreateSessionScanMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanMessageResponseBody self = new CreateSessionScanMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanMessageResponseBody setAssistantMessageId(String assistantMessageId) {
        this.assistantMessageId = assistantMessageId;
        return this;
    }
    public String getAssistantMessageId() {
        return this.assistantMessageId;
    }

    public CreateSessionScanMessageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateSessionScanMessageResponseBody setGenerationId(String generationId) {
        this.generationId = generationId;
        return this;
    }
    public String getGenerationId() {
        return this.generationId;
    }

    public CreateSessionScanMessageResponseBody setGenerationStatus(String generationStatus) {
        this.generationStatus = generationStatus;
        return this;
    }
    public String getGenerationStatus() {
        return this.generationStatus;
    }

    public CreateSessionScanMessageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateSessionScanMessageResponseBody setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public CreateSessionScanMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSessionScanMessageResponseBody setSubmitStatus(String submitStatus) {
        this.submitStatus = submitStatus;
        return this;
    }
    public String getSubmitStatus() {
        return this.submitStatus;
    }

    public CreateSessionScanMessageResponseBody setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

}
