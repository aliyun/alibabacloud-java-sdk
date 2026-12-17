// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoAutoFlipJobResponseBody extends TeaModel {
    /**
     * <p>The tasks on the current page, sorted in descending order of creation time. If no data is found, an empty array is returned.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Jobs")
    public java.util.List<ListVideoAutoFlipJobResponseBodyJobs> jobs;

    /**
     * <p>The current page number. Pages start from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>4CE6F4F7-6C36-54FC-A8B1-F65268E3934E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of tasks that match the query conditions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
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
         * <p>The new media asset ID of the output video. This ID is saved as a persistent identifier for the output.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c0ceaa22b24b71f1bb0aa60d9a55df02</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The temporary playback or download URL of the output. If the media asset is temporarily unavailable, you can query it later by using MediaId.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/video/c0ceaa22b24b71f1bb0aa60d9a55df02.mp4">https://cdn.example.com/assets/2030/01/07/08/video/c0ceaa22b24b71f1bb0aa60d9a55df02.mp4</a></p>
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
         * <p>The current task step of the node.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIA_REGISTER</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The error message that can be displayed to users. This parameter has a value only when the task status is FAILED. The language is determined by the YikeLang parameter in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>Resource not found</p>
         */
        @NameInMap("DisplayErrorMessage")
        public String displayErrorMessage;

        /**
         * <p>The error code returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The common English description of the task failure. This parameter has a value only when the task status is FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>The requested resource was not found</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The creation time in ISO 8601 format.</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2030-01-07T08:00:00Z</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The last update time in ISO 8601 format.</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2030-01-07T08:00:05Z</p>
         */
        @NameInMap("GmtModifiedTime")
        public String gmtModifiedTime;

        /**
         * <p>The business ID of the task, which is returned by the submit operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vaf_1e513a549c2e45d1abfd1c1493f524a0</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The media asset ID of the source video when the task is submitted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The height of the output video, in pixels. This parameter is required and must be a positive integer. No default value is provided. The value is not limited to portrait mode or a 9:16 aspect ratio.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1920</p>
         */
        @NameInMap("OutputHeight")
        public Integer outputHeight;

        /**
         * <p>The width of the output video, in pixels. This parameter is required and must be a positive integer. No default value is provided.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        @NameInMap("OutputWidth")
        public Integer outputWidth;

        /**
         * <p>The task result. This parameter has a value only when Status is FINISHED. Otherwise, the value is null.</p>
         */
        @NameInMap("Result")
        public ListVideoAutoFlipJobResponseBodyJobsResult result;

        /**
         * <p>Indicates whether the task can be retried. This parameter is provided when the task fails. A value of true indicates that the task can be resubmitted. To re-execute the task, you must use a new ClientToken.</p>
         */
        @NameInMap("Retryable")
        public Boolean retryable;

        /**
         * <p>The business status of the task. A value of FINISHED indicates success, and a value of FAILED indicates failure. A successful query does not mean that the task is successful. Valid values: CREATED, EXECUTING, FINISHED, and FAILED.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The custom JSON string saved when the task is submitted. If this parameter is not specified, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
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
