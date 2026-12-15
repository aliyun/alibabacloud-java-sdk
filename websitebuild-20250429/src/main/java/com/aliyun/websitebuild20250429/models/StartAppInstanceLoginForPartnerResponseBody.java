// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class StartAppInstanceLoginForPartnerResponseBody extends TeaModel {
    /**
     * <p>The access denial details returned by the gateway, typically a JSON string. Used only when authentication fails and the gateway provides details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Indicates whether retries are allowed for error responses. If true is returned, you can decide whether to retry based on the error message.</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The application name returned in the response, used to locate the service that generated the response.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned in the response, used to supplement error diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_ARGUMENT</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message returned in the response, used to supplement error context.</p>
     * 
     * <strong>example:</strong>
     * <p>The BizId parameter is invalid</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The parameter list of the error message. Returned only when the error response carries parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The logon initiation result. Returns a flow or a challenge based on the selected mode.</p>
     */
    @NameInMap("Module")
    public StartAppInstanceLoginForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the API request, used to correlate request logs and troubleshoot issues.</p>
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
     * <p>System exception</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The synchronous execution flag in the common response. Check Module for the business processing result.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static StartAppInstanceLoginForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        StartAppInstanceLoginForPartnerResponseBody self = new StartAppInstanceLoginForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public StartAppInstanceLoginForPartnerResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public StartAppInstanceLoginForPartnerResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public StartAppInstanceLoginForPartnerResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public StartAppInstanceLoginForPartnerResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public StartAppInstanceLoginForPartnerResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public StartAppInstanceLoginForPartnerResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public StartAppInstanceLoginForPartnerResponseBody setModule(StartAppInstanceLoginForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public StartAppInstanceLoginForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public StartAppInstanceLoginForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public StartAppInstanceLoginForPartnerResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public StartAppInstanceLoginForPartnerResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public StartAppInstanceLoginForPartnerResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class StartAppInstanceLoginForPartnerResponseBodyModuleChallenge extends TeaModel {
        /**
         * <p>The logon challenge ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
         */
        @NameInMap("ChallengeId")
        public String challengeId;

        /**
         * <p>The challenge validity period in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("ExpiresIn")
        public Integer expiresIn;

        /**
         * <p>The wait time in seconds before the verification code can be resent.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("ResendAfterSeconds")
        public Integer resendAfterSeconds;

        /**
         * <p>The logon method type. The first version supports PHONE_OTP.</p>
         * 
         * <strong>example:</strong>
         * <p>PHONE_OTP</p>
         */
        @NameInMap("Type")
        public String type;

        public static StartAppInstanceLoginForPartnerResponseBodyModuleChallenge build(java.util.Map<String, ?> map) throws Exception {
            StartAppInstanceLoginForPartnerResponseBodyModuleChallenge self = new StartAppInstanceLoginForPartnerResponseBodyModuleChallenge();
            return TeaModel.build(map, self);
        }

        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge setChallengeId(String challengeId) {
            this.challengeId = challengeId;
            return this;
        }
        public String getChallengeId() {
            return this.challengeId;
        }

        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }
        public Integer getExpiresIn() {
            return this.expiresIn;
        }

        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge setResendAfterSeconds(Integer resendAfterSeconds) {
            this.resendAfterSeconds = resendAfterSeconds;
            return this;
        }
        public Integer getResendAfterSeconds() {
            return this.resendAfterSeconds;
        }

        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class StartAppInstanceLoginForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The instance logon challenge.</p>
         */
        @NameInMap("Challenge")
        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge challenge;

        /**
         * <p>The logon flow returned when the v2 status is CONTINUE.</p>
         */
        @NameInMap("Flow")
        public AppLoginFlow flow;

        /**
         * <p>The status. Returns CONTINUE for v2 and CHALLENGE_REQUIRED upon success in legacy mode.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTINUE</p>
         */
        @NameInMap("Status")
        public String status;

        public static StartAppInstanceLoginForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            StartAppInstanceLoginForPartnerResponseBodyModule self = new StartAppInstanceLoginForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public StartAppInstanceLoginForPartnerResponseBodyModule setChallenge(StartAppInstanceLoginForPartnerResponseBodyModuleChallenge challenge) {
            this.challenge = challenge;
            return this;
        }
        public StartAppInstanceLoginForPartnerResponseBodyModuleChallenge getChallenge() {
            return this.challenge;
        }

        public StartAppInstanceLoginForPartnerResponseBodyModule setFlow(AppLoginFlow flow) {
            this.flow = flow;
            return this;
        }
        public AppLoginFlow getFlow() {
            return this.flow;
        }

        public StartAppInstanceLoginForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
