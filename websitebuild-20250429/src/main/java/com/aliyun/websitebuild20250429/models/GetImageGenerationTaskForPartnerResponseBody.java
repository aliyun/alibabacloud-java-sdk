// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetImageGenerationTaskForPartnerResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <strong>example:</strong>
     * <p>ERROR-oo1</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <strong>example:</strong>
     * <p>SYSTEM_ERROR</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <strong>example:</strong>
     * <p>PartnerImage.TaskNotFound</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>生图任务不存在</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    @NameInMap("Module")
    public GetImageGenerationTaskForPartnerResponseBodyModule module;

    /**
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <strong>example:</strong>
     * <p>系统异常</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    @NameInMap("Success")
    public Boolean success;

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
         * <strong>example:</strong>
         * <p><a href="https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png">https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png</a></p>
         */
        @NameInMap("ImageUrl")
        public String imageUrl;

        /**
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
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FailedCount")
        public Integer failedCount;

        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("GeneratedCount")
        public Integer generatedCount;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PendingCount")
        public Integer pendingCount;

        @NameInMap("Results")
        public java.util.List<GetImageGenerationTaskForPartnerResponseBodyModuleResults> results;

        /**
         * <strong>example:</strong>
         * <p>PARTIALLY_SUCCEEDED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SuccessCount")
        public Integer successCount;

        /**
         * <strong>example:</strong>
         * <p>95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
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
