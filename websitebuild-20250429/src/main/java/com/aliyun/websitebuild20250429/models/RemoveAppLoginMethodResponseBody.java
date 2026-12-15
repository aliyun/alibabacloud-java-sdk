// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class RemoveAppLoginMethodResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial returned by the gateway, typically a JSON string. This parameter is used only when authentication fails and the gateway provides details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Indicates whether retries are allowed for error responses. If true is returned, you can determine whether to retry based on the error message.</p>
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
     * <p>The list of parameters for the error message. This parameter is returned only when the error response contains parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The logon method removal result, which includes the ID of the operated logon method and the removal status.</p>
     */
    @NameInMap("Module")
    public RemoveAppLoginMethodResponseBodyModule module;

    /**
     * <p>The unique identifier of the API request, which is used to correlate request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code returned in the response for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error message returned in the response for troubleshooting.</p>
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

    public static RemoveAppLoginMethodResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveAppLoginMethodResponseBody self = new RemoveAppLoginMethodResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveAppLoginMethodResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public RemoveAppLoginMethodResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public RemoveAppLoginMethodResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public RemoveAppLoginMethodResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public RemoveAppLoginMethodResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public RemoveAppLoginMethodResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public RemoveAppLoginMethodResponseBody setModule(RemoveAppLoginMethodResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public RemoveAppLoginMethodResponseBodyModule getModule() {
        return this.module;
    }

    public RemoveAppLoginMethodResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RemoveAppLoginMethodResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public RemoveAppLoginMethodResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public RemoveAppLoginMethodResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class RemoveAppLoginMethodResponseBodyModule extends TeaModel {
        /**
         * <p>The ID of the logon method in lowercase UUID format. You can obtain the ID from the registration result or the list.</p>
         * 
         * <strong>example:</strong>
         * <p>45d2f3e5-e67c-4fa9-81b4-b475cb9e843e</p>
         */
        @NameInMap("LoginMethodId")
        public String loginMethodId;

        /**
         * <p>Indicates whether a valid record was removed. A value of true indicates that a valid record was removed. A value of false indicates that the instance does not have the valid record. If you retry the same request, the original receipt is returned.</p>
         */
        @NameInMap("Removed")
        public Boolean removed;

        public static RemoveAppLoginMethodResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            RemoveAppLoginMethodResponseBodyModule self = new RemoveAppLoginMethodResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public RemoveAppLoginMethodResponseBodyModule setLoginMethodId(String loginMethodId) {
            this.loginMethodId = loginMethodId;
            return this;
        }
        public String getLoginMethodId() {
            return this.loginMethodId;
        }

        public RemoveAppLoginMethodResponseBodyModule setRemoved(Boolean removed) {
            this.removed = removed;
            return this;
        }
        public Boolean getRemoved() {
            return this.removed;
        }

    }

}
