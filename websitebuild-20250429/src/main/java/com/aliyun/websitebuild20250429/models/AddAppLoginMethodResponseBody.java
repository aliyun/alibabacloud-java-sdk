// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AddAppLoginMethodResponseBody extends TeaModel {
    /**
     * <p>The access denial details returned by the gateway, which is typically a JSON string. This is used only when authentication fails and the gateway provides details.</p>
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
     * <p>The application name returned in the response, which is used to locate the service that generated the response.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned in the response, which is used to supplement error diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_ARGUMENT</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message returned in the response, which is used to supplement the error context.</p>
     * 
     * <strong>example:</strong>
     * <p>The BizId parameter is invalid</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of parameters for the error message. This is returned only when the error response contains parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The registered login method, which includes the login method ID, type, masked login identifier, and registration time.</p>
     */
    @NameInMap("Module")
    public AddAppLoginMethodResponseBodyModule module;

    /**
     * <p>The unique identifier of the API request, which is used to associate request logs and troubleshoot issues.</p>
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
     * <p>The synchronous execution flag in the common response. For the business processing result, see Module.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static AddAppLoginMethodResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddAppLoginMethodResponseBody self = new AddAppLoginMethodResponseBody();
        return TeaModel.build(map, self);
    }

    public AddAppLoginMethodResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public AddAppLoginMethodResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public AddAppLoginMethodResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public AddAppLoginMethodResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public AddAppLoginMethodResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public AddAppLoginMethodResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public AddAppLoginMethodResponseBody setModule(AddAppLoginMethodResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public AddAppLoginMethodResponseBodyModule getModule() {
        return this.module;
    }

    public AddAppLoginMethodResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddAppLoginMethodResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public AddAppLoginMethodResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public AddAppLoginMethodResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class AddAppLoginMethodResponseBodyModule extends TeaModel {
        /**
         * <p>The time when the login method was added, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-06T08:40:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The application login method ID.</p>
         * 
         * <strong>example:</strong>
         * <p>45d2f3e5-e67c-4fa9-81b4-b475cb9e843e</p>
         */
        @NameInMap("LoginMethodId")
        public String loginMethodId;

        /**
         * <p>The masked login identifier. For mobile phone numbers, only the first three and last four digits are displayed.</p>
         * 
         * <strong>example:</strong>
         * <p>138****0000</p>
         */
        @NameInMap("MaskedIdentifier")
        public String maskedIdentifier;

        /**
         * <p>The login method type. The initial version supports PHONE_OTP.</p>
         * 
         * <strong>example:</strong>
         * <p>PHONE_OTP</p>
         */
        @NameInMap("Type")
        public String type;

        public static AddAppLoginMethodResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            AddAppLoginMethodResponseBodyModule self = new AddAppLoginMethodResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public AddAppLoginMethodResponseBodyModule setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public AddAppLoginMethodResponseBodyModule setLoginMethodId(String loginMethodId) {
            this.loginMethodId = loginMethodId;
            return this;
        }
        public String getLoginMethodId() {
            return this.loginMethodId;
        }

        public AddAppLoginMethodResponseBodyModule setMaskedIdentifier(String maskedIdentifier) {
            this.maskedIdentifier = maskedIdentifier;
            return this;
        }
        public String getMaskedIdentifier() {
            return this.maskedIdentifier;
        }

        public AddAppLoginMethodResponseBodyModule setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
