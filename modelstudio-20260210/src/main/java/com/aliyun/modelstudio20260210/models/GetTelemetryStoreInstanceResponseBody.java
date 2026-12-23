// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetryStoreInstanceResponseBody extends TeaModel {
    /**
     * <p>The business error code. This parameter is usually empty or not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Telemetry.InvalidParams</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The underlying Simple Log Service and observability storage instance status.</p>
     */
    @NameInMap("data")
    public GetTelemetryStoreInstanceResponseBodyData data;

    /**
     * <p>The business error message. This parameter is usually empty or not returned when the request is successful. The language of the message is determined by the <code>locale</code> parameter.</p>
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
     * <p>Indicates whether the request was processed successfully. Valid values: <code>true</code> for success and <code>false</code> for failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetTelemetryStoreInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetryStoreInstanceResponseBody self = new GetTelemetryStoreInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTelemetryStoreInstanceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetTelemetryStoreInstanceResponseBody setData(GetTelemetryStoreInstanceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTelemetryStoreInstanceResponseBodyData getData() {
        return this.data;
    }

    public GetTelemetryStoreInstanceResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetTelemetryStoreInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTelemetryStoreInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetTelemetryStoreInstanceResponseBodyDataInstanceInfo extends TeaModel {
        /**
         * <p>The storage instance ID. In Simple Log Service scenarios, the format is <code>project/logstore</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>example-project/bailian-model-audit-log</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        public static GetTelemetryStoreInstanceResponseBodyDataInstanceInfo build(java.util.Map<String, ?> map) throws Exception {
            GetTelemetryStoreInstanceResponseBodyDataInstanceInfo self = new GetTelemetryStoreInstanceResponseBodyDataInstanceInfo();
            return TeaModel.build(map, self);
        }

        public GetTelemetryStoreInstanceResponseBodyDataInstanceInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

    }

    public static class GetTelemetryStoreInstanceResponseBodyData extends TeaModel {
        /**
         * <p>The storage instance information. This parameter may be empty if the instance is not ready.</p>
         */
        @NameInMap("instanceInfo")
        public GetTelemetryStoreInstanceResponseBodyDataInstanceInfo instanceInfo;

        /**
         * <p>The storage instance status. Valid values: <code>NotExist</code> (no instance found), <code>NotReady</code> (the instance is in initialization or is temporarily unavailable for queries), and <code>Ready</code> (the instance is ready). This parameter may be empty if the underlying service is not activated.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("instanceStatus")
        public String instanceStatus;

        /**
         * <p>Indicates whether Simple Log Service is activated. If the value is <code>false</code>, activate Simple Log Service first. This status does not indicate whether the log delivery switch for the workspace is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("serviceOpenStatus")
        public Boolean serviceOpenStatus;

        public static GetTelemetryStoreInstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTelemetryStoreInstanceResponseBodyData self = new GetTelemetryStoreInstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTelemetryStoreInstanceResponseBodyData setInstanceInfo(GetTelemetryStoreInstanceResponseBodyDataInstanceInfo instanceInfo) {
            this.instanceInfo = instanceInfo;
            return this;
        }
        public GetTelemetryStoreInstanceResponseBodyDataInstanceInfo getInstanceInfo() {
            return this.instanceInfo;
        }

        public GetTelemetryStoreInstanceResponseBodyData setInstanceStatus(String instanceStatus) {
            this.instanceStatus = instanceStatus;
            return this;
        }
        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        public GetTelemetryStoreInstanceResponseBodyData setServiceOpenStatus(Boolean serviceOpenStatus) {
            this.serviceOpenStatus = serviceOpenStatus;
            return this;
        }
        public Boolean getServiceOpenStatus() {
            return this.serviceOpenStatus;
        }

    }

}
