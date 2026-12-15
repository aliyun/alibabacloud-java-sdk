// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ReportGenerationTargetResponseBody extends TeaModel {
    /**
     * <p>The access denial details returned by the gateway, typically a JSON string. Used only when authentication fails and the gateway provides details.</p>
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
     * <p>The application name returned in the response. Used to identify the service that generated the response.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned in the response. Used to supplement error diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_ARGUMENT</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message returned in the response. Used to supplement the error context.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid BizId parameter</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of parameters for the error message. Returned only when the error response contains parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The acceptance result of the submission. Check Result to determine whether the request is registered, conflicted, or rejected.</p>
     */
    @NameInMap("Module")
    public ReportGenerationTargetResponseBodyModule module;

    /**
     * <p>The unique identifier of the API request. Used to associate request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code returned in the response. Used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error message returned in the response. Used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>System error</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The synchronous execution flag in the common response. For the business processing result, see Module.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static ReportGenerationTargetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ReportGenerationTargetResponseBody self = new ReportGenerationTargetResponseBody();
        return TeaModel.build(map, self);
    }

    public ReportGenerationTargetResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public ReportGenerationTargetResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public ReportGenerationTargetResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public ReportGenerationTargetResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public ReportGenerationTargetResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public ReportGenerationTargetResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public ReportGenerationTargetResponseBody setModule(ReportGenerationTargetResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public ReportGenerationTargetResponseBodyModule getModule() {
        return this.module;
    }

    public ReportGenerationTargetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ReportGenerationTargetResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public ReportGenerationTargetResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public ReportGenerationTargetResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class ReportGenerationTargetResponseBodyModule extends TeaModel {
        /**
         * <p>The result status. RECEIVED indicates registration or identical resubmission. CONFLICT indicates a conflict with registered content. REJECTED indicates that the request does not meet parameter, access scope, or binding requirements.</p>
         * 
         * <strong>example:</strong>
         * <p>RECEIVED</p>
         */
        @NameInMap("Result")
        public String result;

        public static ReportGenerationTargetResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            ReportGenerationTargetResponseBodyModule self = new ReportGenerationTargetResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public ReportGenerationTargetResponseBodyModule setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

    }

}
