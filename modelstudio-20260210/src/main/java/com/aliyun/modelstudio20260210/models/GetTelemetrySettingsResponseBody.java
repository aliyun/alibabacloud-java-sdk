// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetrySettingsResponseBody extends TeaModel {
    /**
     * <p>The business error code. This parameter is usually empty or not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Telemetry.InvalidParams</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The array of observability configuration records that meet the conditions. An empty array is returned if no matching configuration is found. Records with a disabled status are not automatically appended.</p>
     */
    @NameInMap("data")
    public java.util.List<GetTelemetrySettingsResponseBodyData> data;

    /**
     * <p>The business error message. This parameter is usually empty or not returned when the request is successful. The language is determined by the locale parameter.</p>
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
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><code>true</code>: The request is successful.</li>
     * <li><code>false</code>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetTelemetrySettingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetrySettingsResponseBody self = new GetTelemetrySettingsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTelemetrySettingsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetTelemetrySettingsResponseBody setData(java.util.List<GetTelemetrySettingsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetTelemetrySettingsResponseBodyData> getData() {
        return this.data;
    }

    public GetTelemetrySettingsResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetTelemetrySettingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTelemetrySettingsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetTelemetrySettingsResponseBodyData extends TeaModel {
        /**
         * <p>The resource ID of the observability configuration. The current value is <code>all</code>, which indicates all models.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The resource type of the observability configuration. The value is <code>model</code> for model scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>model</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        /**
         * <p>The status of the observability configuration. The value is in lowercase. Valid values:</p>
         * <ul>
         * <li><code>enable</code>: enabled.</li>
         * <li><code>disable</code>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("telemetryStatus")
        public String telemetryStatus;

        /**
         * <p>The type of the observability configuration. Valid values:</p>
         * <ul>
         * <li><code>AuditLog</code>: model audit logs.</li>
         * <li><code>InferenceLog</code>: model inference logs.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AuditLog</p>
         */
        @NameInMap("telemetryType")
        public String telemetryType;

        /**
         * <p>The ID of the workspace to which the observability configuration belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-xxxxxxxxxxxxxxxx</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetTelemetrySettingsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTelemetrySettingsResponseBodyData self = new GetTelemetrySettingsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTelemetrySettingsResponseBodyData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public GetTelemetrySettingsResponseBodyData setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetTelemetrySettingsResponseBodyData setTelemetryStatus(String telemetryStatus) {
            this.telemetryStatus = telemetryStatus;
            return this;
        }
        public String getTelemetryStatus() {
            return this.telemetryStatus;
        }

        public GetTelemetrySettingsResponseBodyData setTelemetryType(String telemetryType) {
            this.telemetryType = telemetryType;
            return this;
        }
        public String getTelemetryType() {
            return this.telemetryType;
        }

        public GetTelemetrySettingsResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
