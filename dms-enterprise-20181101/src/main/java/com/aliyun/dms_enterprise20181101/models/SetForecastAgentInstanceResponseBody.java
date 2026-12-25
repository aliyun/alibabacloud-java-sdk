// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SetForecastAgentInstanceResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the operation fails.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7FAD400F-7A5C-4193-8F9A-39D86C4F0231</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The information related to Dify.</p>
     */
    @NameInMap("Root")
    public SetForecastAgentInstanceResponseBodyRoot root;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SetForecastAgentInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetForecastAgentInstanceResponseBody self = new SetForecastAgentInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public SetForecastAgentInstanceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public SetForecastAgentInstanceResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public SetForecastAgentInstanceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SetForecastAgentInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SetForecastAgentInstanceResponseBody setRoot(SetForecastAgentInstanceResponseBodyRoot root) {
        this.root = root;
        return this;
    }
    public SetForecastAgentInstanceResponseBodyRoot getRoot() {
        return this.root;
    }

    public SetForecastAgentInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SetForecastAgentInstanceResponseBodyRoot extends TeaModel {
        /**
         * <p>The identity identifier of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dcf4bf7c47f011ef800000163e1474a0</p>
         */
        @NameInMap("ForecastAgentIdentity")
        public String forecastAgentIdentity;

        /**
         * <p>The instance identity.</p>
         * 
         * <strong>example:</strong>
         * <p>dcf4bf7c47f011ef800000163e1474a0</p>
         */
        @NameInMap("InstanceUuid")
        public String instanceUuid;

        public static SetForecastAgentInstanceResponseBodyRoot build(java.util.Map<String, ?> map) throws Exception {
            SetForecastAgentInstanceResponseBodyRoot self = new SetForecastAgentInstanceResponseBodyRoot();
            return TeaModel.build(map, self);
        }

        public SetForecastAgentInstanceResponseBodyRoot setForecastAgentIdentity(String forecastAgentIdentity) {
            this.forecastAgentIdentity = forecastAgentIdentity;
            return this;
        }
        public String getForecastAgentIdentity() {
            return this.forecastAgentIdentity;
        }

        public SetForecastAgentInstanceResponseBodyRoot setInstanceUuid(String instanceUuid) {
            this.instanceUuid = instanceUuid;
            return this;
        }
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

    }

}
