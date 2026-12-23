// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class DisableTelemetryResponseBody extends TeaModel {
    /**
     * <p>The business error code. This parameter is usually empty or not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Telemetry.InvalidParams</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business error message. This parameter is usually empty or not returned when the request is successful. The specific language is affected by <code>locale</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid request parameters</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The request ID, which is used to locate and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01A1F397-6D12-12CF-9575-FF4383C5EA11</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was processed successfully. <code>true</code>: Success. <code>false</code>: Failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static DisableTelemetryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableTelemetryResponseBody self = new DisableTelemetryResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableTelemetryResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DisableTelemetryResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DisableTelemetryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DisableTelemetryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
