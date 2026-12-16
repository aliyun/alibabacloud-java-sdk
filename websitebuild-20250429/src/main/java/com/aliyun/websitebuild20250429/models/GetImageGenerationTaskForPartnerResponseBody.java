// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetImageGenerationTaskForPartnerResponseBody extends TeaModel {
    /**
     * <p>The detailed cause of access denial. This field is returned only in scenarios such as RAM authentication failures.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Specifies whether the caller is allowed to retry the current request.</p>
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
     * <p>The dynamic error code returned by the platform, which is used to supplement the specific error description.</p>
     * 
     * <strong>example:</strong>
     * <p>ERROR-oo1</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message, which is used to replace parameter placeholders in the error message.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM_ERROR</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of error parameters returned, which is used to describe the parameters involved in the error.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The error code returned when the request fails. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>PartnerImage.TaskNotFound</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>The image generation task does not exist</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The business response data, which includes the task ID, execution status, statistics, and successful image results.</p>
     */
    @NameInMap("Module")
    public GetImageGenerationTaskForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the request, which is used to locate and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code, which is used to troubleshoot downstream or internal service exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error message, which is used to troubleshoot downstream or internal service exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>System exception</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>Specifies whether the current query request is successful. A success only indicates that the query operation is successful. For the status and result of the task itself, refer to the Module field.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The synchronization processing identifier compatible with the legacy result structure. It does not indicate that the image generation task synchronization is complete.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static GetImageGenerationTaskForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetImageGenerationTaskForPartnerResponseBody self = new GetImageGenerationTaskForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetImageGenerationTaskForPartnerResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetImageGenerationTaskForPartnerResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public GetImageGenerationTaskForPartnerResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public GetImageGenerationTaskForPartnerResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public GetImageGenerationTaskForPartnerResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public GetImageGenerationTaskForPartnerResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public GetImageGenerationTaskForPartnerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetImageGenerationTaskForPartnerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetImageGenerationTaskForPartnerResponseBody setModule(GetImageGenerationTaskForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GetImageGenerationTaskForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public GetImageGenerationTaskForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetImageGenerationTaskForPartnerResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public GetImageGenerationTaskForPartnerResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public GetImageGenerationTaskForPartnerResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetImageGenerationTaskForPartnerResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class GetImageGenerationTaskForPartnerResponseBodyModuleResults extends TeaModel {
        /**
         * <p>The image result URL. For non-site scenarios, it is the CDN URL of the partner shared image library. For site scenarios, the original image link of the model is returned by default, which may have an expiration time. The caller should download and save it promptly, as queries do not refresh the link. After the server-side Diamond material switch is enabled, it is the URL of the site material center.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png">https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png</a></p>
         */
        @NameInMap("ImageUrl")
        public String imageUrl;

        /**
         * <p>The original input index starting from 0. Failed items are not renumbered after being filtered out.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Index")
        public Integer index;

        public static GetImageGenerationTaskForPartnerResponseBodyModuleResults build(java.util.Map<String, ?> map) throws Exception {
            GetImageGenerationTaskForPartnerResponseBodyModuleResults self = new GetImageGenerationTaskForPartnerResponseBodyModuleResults();
            return TeaModel.build(map, self);
        }

        public GetImageGenerationTaskForPartnerResponseBodyModuleResults setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }
        public String getImageUrl() {
            return this.imageUrl;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModuleResults setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

    }

    public static class GetImageGenerationTaskForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The number of explicitly failed items, including items that failed to save after generation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FailedCount")
        public Integer failedCount;

        /**
         * <p>The number of images successfully generated by the model, which may be greater than SuccessCount. When metering is required, a save failure after successful generation may still consume inspiration points. This field does not indicate that the deduction is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("GeneratedCount")
        public Integer generatedCount;

        /**
         * <p>The number of unfinished items. It is 0 in the final state.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PendingCount")
        public Integer pendingCount;

        /**
         * <p>The list of successful images only, sorted in ascending order by the original Index. It is an empty list when there are no successful items. For sites, the original image URL of the model is returned by default, and only successfully saved items are returned after the material switch is enabled. No placeholders are used for failed items.</p>
         */
        @NameInMap("Results")
        public java.util.List<GetImageGenerationTaskForPartnerResponseBodyModuleResults> results;

        /**
         * <p>The task status. Valid values:</p>
         * <ul>
         * <li>PENDING: Not started.</li>
         * <li>RUNNING: Executing.</li>
         * <li>SUCCEEDED: All completed according to the result policy.</li>
         * <li>PARTIALLY_SUCCEEDED: All finished but partially failed.</li>
         * <li>FAILED: All finished with no successful items.
         * A failed task can still be queried successfully.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PARTIALLY_SUCCEEDED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The number of images generated and completed according to the result policy, which is consistent with the length of the Results list. For sites, the original image is returned by default, and saving is required only when the material switch is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SuccessCount")
        public Integer successCount;

        /**
         * <p>The UUID of the accepted task.</p>
         * 
         * <strong>example:</strong>
         * <p>95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The total number of accepted images, ranging from 1 to 10. It equals the sum of the number of successful, failed, and pending images.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static GetImageGenerationTaskForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GetImageGenerationTaskForPartnerResponseBodyModule self = new GetImageGenerationTaskForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setGeneratedCount(Integer generatedCount) {
            this.generatedCount = generatedCount;
            return this;
        }
        public Integer getGeneratedCount() {
            return this.generatedCount;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setPendingCount(Integer pendingCount) {
            this.pendingCount = pendingCount;
            return this;
        }
        public Integer getPendingCount() {
            return this.pendingCount;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setResults(java.util.List<GetImageGenerationTaskForPartnerResponseBodyModuleResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<GetImageGenerationTaskForPartnerResponseBodyModuleResults> getResults() {
            return this.results;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetImageGenerationTaskForPartnerResponseBodyModule setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
