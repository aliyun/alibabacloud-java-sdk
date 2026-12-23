// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class EnableTelemetryResponseBody extends TeaModel {
    /**
     * <p>The business error code. This parameter is usually empty or not returned when the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Telemetry.StatusUpdateFailed</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business error message. This parameter is usually empty or not returned when the call is successful. The language is determined by the <code>locale</code> parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>Telemetry status update failed, please try again later</p>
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
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li><code>true</code>: The request was successful.</li>
     * <li><code>false</code>: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static EnableTelemetryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableTelemetryResponseBody self = new EnableTelemetryResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableTelemetryResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public EnableTelemetryResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public EnableTelemetryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EnableTelemetryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
