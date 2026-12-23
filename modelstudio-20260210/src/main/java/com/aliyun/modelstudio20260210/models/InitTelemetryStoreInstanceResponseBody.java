// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class InitTelemetryStoreInstanceResponseBody extends TeaModel {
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
    public InitTelemetryStoreInstanceResponseBodyData data;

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
     * <p>Indicates whether the request is processed successfully. <code>true</code> indicates success. <code>false</code> indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static InitTelemetryStoreInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InitTelemetryStoreInstanceResponseBody self = new InitTelemetryStoreInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public InitTelemetryStoreInstanceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public InitTelemetryStoreInstanceResponseBody setData(InitTelemetryStoreInstanceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public InitTelemetryStoreInstanceResponseBodyData getData() {
        return this.data;
    }

    public InitTelemetryStoreInstanceResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public InitTelemetryStoreInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public InitTelemetryStoreInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class InitTelemetryStoreInstanceResponseBodyDataInstanceInfo extends TeaModel {
        /**
         * <p>The storage instance ID. In Simple Log Service scenarios, the format is <code>project/logstore</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>example-project/bailian-model-audit-log</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        public static InitTelemetryStoreInstanceResponseBodyDataInstanceInfo build(java.util.Map<String, ?> map) throws Exception {
            InitTelemetryStoreInstanceResponseBodyDataInstanceInfo self = new InitTelemetryStoreInstanceResponseBodyDataInstanceInfo();
            return TeaModel.build(map, self);
        }

        public InitTelemetryStoreInstanceResponseBodyDataInstanceInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

    }

    public static class InitTelemetryStoreInstanceResponseBodyData extends TeaModel {
        /**
         * <p>The storage instance information. This parameter can be empty when the instance is not ready.</p>
         */
        @NameInMap("instanceInfo")
        public InitTelemetryStoreInstanceResponseBodyDataInstanceInfo instanceInfo;

        /**
         * <p>The storage instance status. Valid values: <code>NotExist</code> (no instance is found), <code>NotReady</code> (the instance is in initialization or is temporarily unqueryable), and <code>Ready</code> (the instance is ready). This parameter may be empty when the underlying service is not activated.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("instanceStatus")
        public String instanceStatus;

        /**
         * <p>Indicates whether Simple Log Service is activated. If the value is <code>false</code>, activate Simple Log Service first. This status does not indicate that the log delivery switch for the workspace is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("serviceOpenStatus")
        public Boolean serviceOpenStatus;

        public static InitTelemetryStoreInstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            InitTelemetryStoreInstanceResponseBodyData self = new InitTelemetryStoreInstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public InitTelemetryStoreInstanceResponseBodyData setInstanceInfo(InitTelemetryStoreInstanceResponseBodyDataInstanceInfo instanceInfo) {
            this.instanceInfo = instanceInfo;
            return this;
        }
        public InitTelemetryStoreInstanceResponseBodyDataInstanceInfo getInstanceInfo() {
            return this.instanceInfo;
        }

        public InitTelemetryStoreInstanceResponseBodyData setInstanceStatus(String instanceStatus) {
            this.instanceStatus = instanceStatus;
            return this;
        }
        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        public InitTelemetryStoreInstanceResponseBodyData setServiceOpenStatus(Boolean serviceOpenStatus) {
            this.serviceOpenStatus = serviceOpenStatus;
            return this;
        }
        public Boolean getServiceOpenStatus() {
            return this.serviceOpenStatus;
        }

    }

}
