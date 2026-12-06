// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class VerifyAppInstanceLoginForPartnerResponseBody extends TeaModel {
    /**
     * <p>The access denial details returned by the gateway, typically a JSON string. This is used only when authentication fails and the gateway provides details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Specifies whether retries are allowed for error responses. If true is returned, you can determine whether to retry based on the error message.</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The application name returned in the response. It is used to locate the service that generated the response.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned in the response. It is used to supplement error diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_ARGUMENT</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message returned in the response. It is used to supplement the error context.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid BizId parameter</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of parameters for the error message. This is returned only when the error response contains parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The result of the login step. Returns Flow when sending or resending the code, and returns session information when the verification succeeds.</p>
     */
    @NameInMap("Module")
    public VerifyAppInstanceLoginForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the API request. It is used to correlate request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code returned in the response for issue troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error description returned in the response for issue troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>System error</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The synchronous execution flag in the common response. Refer to Module for the business processing result.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static VerifyAppInstanceLoginForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VerifyAppInstanceLoginForPartnerResponseBody self = new VerifyAppInstanceLoginForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setModule(VerifyAppInstanceLoginForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public VerifyAppInstanceLoginForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public VerifyAppInstanceLoginForPartnerResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class VerifyAppInstanceLoginForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The member authorization revision number at the time of issuance. This is returned only upon successful verification.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AuthRevision")
        public Long authRevision;

        /**
         * <p>The expiration time in ISO 8601 UTC format. The latest possible time is when the instance expires. This is returned only upon successful verification.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-06T16:40:00Z</p>
         */
        @NameInMap("ExpiresAt")
        public String expiresAt;

        /**
         * <p>The login flow returned when the v2 status is CONTINUE.</p>
         */
        @NameInMap("Flow")
        public AppLoginFlow flow;

        /**
         * <p>The scope. The current value is CHAT_WORKBENCH. This is returned only upon successful verification.</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT_WORKBENCH</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The session reference for the current site returned upon successful verification. Keep this reference secure.</p>
         * 
         * <strong>example:</strong>
         * <p>ws2.bm90LWEtcmVhbC1zZXNzaW9uLXRva2VuLWV4YW1wbGU</p>
         */
        @NameInMap("SessionRef")
        public String sessionRef;

        /**
         * <p>Returns CONTINUE when sending or resending the code, and returns AUTHENTICATED when the verification succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTHENTICATED</p>
         */
        @NameInMap("Status")
        public String status;

        public static VerifyAppInstanceLoginForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            VerifyAppInstanceLoginForPartnerResponseBodyModule self = new VerifyAppInstanceLoginForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setAuthRevision(Long authRevision) {
            this.authRevision = authRevision;
            return this;
        }
        public Long getAuthRevision() {
            return this.authRevision;
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setFlow(AppLoginFlow flow) {
            this.flow = flow;
            return this;
        }
        public AppLoginFlow getFlow() {
            return this.flow;
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setSessionRef(String sessionRef) {
            this.sessionRef = sessionRef;
            return this;
        }
        public String getSessionRef() {
            return this.sessionRef;
        }

        public VerifyAppInstanceLoginForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
