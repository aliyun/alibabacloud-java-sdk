// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SubmitImageGenerationTaskForPartnerResponseBody extends TeaModel {
    /**
     * <p>The detailed cause of access denial. This parameter is returned only in scenarios such as RAM authentication failures.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Indicates whether the caller is allowed to retry the current request.</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The name of the application that generated the error code.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned by the platform to supplement the specific error.</p>
     * 
     * <strong>example:</strong>
     * <p>ERROR-oo1</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message used to replace parameter placeholders in the error message.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM_ERROR</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of error parameters returned to describe the parameters involved in the error.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The error code returned when the request fails. This parameter is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>PartnerImage.InvalidRequest</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails. This parameter is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid image generation parameters. Metering requires a specified site and a maximum of 10 images per batch</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The business response data, which includes the ID, status, and total number of accepted images of the accepted task.</p>
     */
    @NameInMap("Module")
    public SubmitImageGenerationTaskForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the request, which is used to locate and troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code used to troubleshoot downstream or internal service exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error message used to troubleshoot downstream or internal service exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>System exception</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>Indicates whether the submission request is successful. A success only indicates that the task is persistently accepted, not that the image generation is complete.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The synchronous processing identifier compatible with the legacy result structure. It does not indicate that the image generation task is synchronously completed.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static SubmitImageGenerationTaskForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitImageGenerationTaskForPartnerResponseBody self = new SubmitImageGenerationTaskForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setModule(SubmitImageGenerationTaskForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public SubmitImageGenerationTaskForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public SubmitImageGenerationTaskForPartnerResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class SubmitImageGenerationTaskForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The status is PENDING for initial acceptance. Idempotent replay returns the current execution status of the original task. For images and partial failures, refer to the snapshot from the query API.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The UUID of the persisted task. Idempotent replay uses the original ID for querying.</p>
         * 
         * <strong>example:</strong>
         * <p>95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The original total number of accepted images, ranging from 1 to 10. This number does not decrease due to generation failures.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static SubmitImageGenerationTaskForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            SubmitImageGenerationTaskForPartnerResponseBodyModule self = new SubmitImageGenerationTaskForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public SubmitImageGenerationTaskForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitImageGenerationTaskForPartnerResponseBodyModule setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public SubmitImageGenerationTaskForPartnerResponseBodyModule setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
