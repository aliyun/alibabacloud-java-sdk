// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AssetAnswerSSEResponseBody extends TeaModel {
    /**
     * <p>The details of the RAM authentication failure.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public AssetAnswerSSEResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results of table assets.</p>
     * 
     * <strong>example:</strong>
     * <p>1001</p>
     */
    @NameInMap("Data")
    public Object data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The host ID.</p>
     * 
     * <strong>example:</strong>
     * <p>100.127.196.34</p>
     */
    @NameInMap("HostId")
    public String hostId;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Specifies whether the service is published to the service catalog as a recommended service.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Recommend")
    public String recommend;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>7FAD400F-7A5C-4193-8F9A-39D86C4F0231</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <ul>
     * <li><strong>true</strong>: Disabled successfully.</li>
     * <li><strong>false</strong>: Failed to disable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The trace ID used to track the service request.</p>
     * 
     * <strong>example:</strong>
     * <p>0a06e1e316757357507896067d3780</p>
     */
    @NameInMap("TraceId")
    public String traceId;

    public static AssetAnswerSSEResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AssetAnswerSSEResponseBody self = new AssetAnswerSSEResponseBody();
        return TeaModel.build(map, self);
    }

    public AssetAnswerSSEResponseBody setAccessDeniedDetail(AssetAnswerSSEResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public AssetAnswerSSEResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public AssetAnswerSSEResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AssetAnswerSSEResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public AssetAnswerSSEResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public AssetAnswerSSEResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public AssetAnswerSSEResponseBody setHostId(String hostId) {
        this.hostId = hostId;
        return this;
    }
    public String getHostId() {
        return this.hostId;
    }

    public AssetAnswerSSEResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AssetAnswerSSEResponseBody setRecommend(String recommend) {
        this.recommend = recommend;
        return this;
    }
    public String getRecommend() {
        return this.recommend;
    }

    public AssetAnswerSSEResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AssetAnswerSSEResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public AssetAnswerSSEResponseBody setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }
    public String getTraceId() {
        return this.traceId;
    }

    public static class AssetAnswerSSEResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The name of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>AssetAnswerSSE</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The identity identifier used for authentication in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>xx</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The ID of the authorization principal owner.</p>
         * 
         * <strong>example:</strong>
         * <p>xx</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authorization principal.</p>
         * 
         * <strong>example:</strong>
         * <p>xx</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded complete diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEAAAAAaJQJ5zhGNzBCNzFGLUJEODctNTAzQi1CNTUxLUMwODI2NzhFRDRERA==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The cause of the authentication failure.</p>
         * 
         * <strong>example:</strong>
         * <p>xx</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>System</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static AssetAnswerSSEResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            AssetAnswerSSEResponseBodyAccessDeniedDetail self = new AssetAnswerSSEResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public AssetAnswerSSEResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

}
