// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoAutoFlipJobResponseBody extends TeaModel {
    /**
     * <p>当前页任务，按创建时间倒序；无数据返回空数组。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Jobs")
    public java.util.List<ListVideoAutoFlipJobResponseBodyJobs> jobs;

    /**
     * <p>本次查询页码。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>本次查询每页数量。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>本次请求 ID，由平台生成并由后端回填。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>成功响应固定为 true</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>匹配条件的任务总数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Total")
    public Long total;

    public static ListVideoAutoFlipJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVideoAutoFlipJobResponseBody self = new ListVideoAutoFlipJobResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVideoAutoFlipJobResponseBody setJobs(java.util.List<ListVideoAutoFlipJobResponseBodyJobs> jobs) {
        this.jobs = jobs;
        return this;
    }
    public java.util.List<ListVideoAutoFlipJobResponseBodyJobs> getJobs() {
        return this.jobs;
    }

    public ListVideoAutoFlipJobResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVideoAutoFlipJobResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVideoAutoFlipJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListVideoAutoFlipJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListVideoAutoFlipJobResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListVideoAutoFlipJobResponseBodyJobsResult extends TeaModel {
        /**
         * <p>产物视频的新媒资 ID；作为产物持久标识保存。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>产物播放/下载签名 URL，每次查询从媒资服务获取。不要持久化；媒资不可用或地址查询失败时为 null，可稍后重查或通过 MediaId 查询。</p>
         */
        @NameInMap("MediaUrl")
        public String mediaUrl;

        public static ListVideoAutoFlipJobResponseBodyJobsResult build(java.util.Map<String, ?> map) throws Exception {
            ListVideoAutoFlipJobResponseBodyJobsResult self = new ListVideoAutoFlipJobResponseBodyJobsResult();
            return TeaModel.build(map, self);
        }

        public ListVideoAutoFlipJobResponseBodyJobsResult setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListVideoAutoFlipJobResponseBodyJobsResult setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class ListVideoAutoFlipJobResponseBodyJobs extends TeaModel {
        /**
         * <p>当前任务步骤。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>仅 FAILED 时有值，可向用户展示，语言由本次查询的 YikeLang 决定。</p>
         */
        @NameInMap("DisplayErrorMessage")
        public String displayErrorMessage;

        /**
         * <p>仅 FAILED 时有值，为任务错误码；不是请求级错误映射的根 ErrorCode。</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>仅 FAILED 时有值，任务失败的英文公共描述。</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>创建时间，ISO-8601 UTC 字符串。</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-10T09:45:35.068+00:00</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>最近修改时间，ISO-8601 UTC 字符串。</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-10T09:47:50.819+00:00</p>
         */
        @NameInMap("GmtModifiedTime")
        public String gmtModifiedTime;

        /**
         * <p>任务业务 ID，由提交接口返回。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>提交任务时的源视频媒资 ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>输出视频高度（像素），必填正整数；无默认值。不限于竖屏或 9:16 比例。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("OutputHeight")
        public Integer outputHeight;

        /**
         * <p>输出视频宽度（像素），必填正整数；无默认值。比例和实际处理能力由下游决定。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("OutputWidth")
        public Integer outputWidth;

        /**
         * <p>仅 Status=FINISHED 时有值，其余为 null。</p>
         */
        @NameInMap("Result")
        public ListVideoAutoFlipJobResponseBodyJobsResult result;

        /**
         * <p>仅 FAILED 时有值，true 表示临时性错误；需要重做时换新的 ClientToken 提交，同 token 不复活任务。</p>
         */
        @NameInMap("Retryable")
        public Boolean retryable;

        /**
         * <p>业务任务状态。FINISHED 为成功，FAILED 为失败；查询成功不代表任务已成功。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>提交时保存的自定义 JSON 字符串，未传为 null。</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static ListVideoAutoFlipJobResponseBodyJobs build(java.util.Map<String, ?> map) throws Exception {
            ListVideoAutoFlipJobResponseBodyJobs self = new ListVideoAutoFlipJobResponseBodyJobs();
            return TeaModel.build(map, self);
        }

        public ListVideoAutoFlipJobResponseBodyJobs setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setDisplayErrorMessage(String displayErrorMessage) {
            this.displayErrorMessage = displayErrorMessage;
            return this;
        }
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setGmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setOutputHeight(Integer outputHeight) {
            this.outputHeight = outputHeight;
            return this;
        }
        public Integer getOutputHeight() {
            return this.outputHeight;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setOutputWidth(Integer outputWidth) {
            this.outputWidth = outputWidth;
            return this;
        }
        public Integer getOutputWidth() {
            return this.outputWidth;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setResult(ListVideoAutoFlipJobResponseBodyJobsResult result) {
            this.result = result;
            return this;
        }
        public ListVideoAutoFlipJobResponseBodyJobsResult getResult() {
            return this.result;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVideoAutoFlipJobResponseBodyJobs setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
