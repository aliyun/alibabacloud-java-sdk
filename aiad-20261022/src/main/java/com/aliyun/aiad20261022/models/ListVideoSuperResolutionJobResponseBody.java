// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The jobs on the current page, sorted in descending order of creation time. An empty array is returned if no data is found.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Jobs")
    public java.util.List<ListVideoSuperResolutionJobResponseBodyJobs> jobs;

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
     * <p>F61FA06A-556E-5A16-9D7E-1407099F9B1F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of jobs that match the specified conditions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Total")
    public Long total;

    public static ListVideoSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVideoSuperResolutionJobResponseBody self = new ListVideoSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVideoSuperResolutionJobResponseBody setJobs(java.util.List<ListVideoSuperResolutionJobResponseBodyJobs> jobs) {
        this.jobs = jobs;
        return this;
    }
    public java.util.List<ListVideoSuperResolutionJobResponseBodyJobs> getJobs() {
        return this.jobs;
    }

    public ListVideoSuperResolutionJobResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVideoSuperResolutionJobResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVideoSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListVideoSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListVideoSuperResolutionJobResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListVideoSuperResolutionJobResponseBodyJobsResult extends TeaModel {
        /**
         * <p>The new media asset ID of the output video. It is saved as a persistent identifier of the output.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>427b4e9c393871f1bbf333f728366402</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The temporary playback or download URL of the super-resolved video. If the URL is temporarily unavailable, this field can be null, and you can query it later by using MediaId.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4">https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4</a></p>
         */
        @NameInMap("MediaUrl")
        public String mediaUrl;

        public static ListVideoSuperResolutionJobResponseBodyJobsResult build(java.util.Map<String, ?> map) throws Exception {
            ListVideoSuperResolutionJobResponseBodyJobsResult self = new ListVideoSuperResolutionJobResponseBodyJobsResult();
            return TeaModel.build(map, self);
        }

        public ListVideoSuperResolutionJobResponseBodyJobsResult setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListVideoSuperResolutionJobResponseBodyJobsResult setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class ListVideoSuperResolutionJobResponseBodyJobs extends TeaModel {
        /**
         * <p>The actual algorithm tier that takes effect.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pro</p>
         */
        @NameInMap("AlgoType")
        public String algoType;

        /**
         * <p>The current processing stage. SUPER_RESOLUTION indicates video super resolution, and MEDIA_REGISTER indicates registering the video after super resolution.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIA_REGISTER</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The error message that can be displayed to users. This field has a value only when the status is FAILED. The language is determined by the YikeLang parameter of the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified resource is not found</p>
         */
        @NameInMap("DisplayErrorMessage")
        public String displayErrorMessage;

        /**
         * <p>The error code when the job fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The common English description of the job failure. This field has a value only when the status is FAILED.</p>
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
         * <p>The business ID of the job, which is returned by the submit operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsr_6219895b81ce472a93d28a7466ffa24e</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The media asset ID of the source video when the job is submitted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The super resolution result. This parameter is returned when the job status is FINISHED, and is null in other statuses.</p>
         */
        @NameInMap("Result")
        public ListVideoSuperResolutionJobResponseBodyJobsResult result;

        /**
         * <p>Provided when the job fails. A value of true indicates that the job can be resubmitted. A new ClientToken must be used to re-execute the job.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Retryable")
        public Boolean retryable;

        /**
         * <p>The business status of the job. FINISHED indicates success, and FAILED indicates failure. A successful query does not mean that the job is successful. Valid values: CREATED, EXECUTING, FINISHED, and FAILED.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The actual enhancement strength that takes effect. The value is null for standard. If not specified for pro, the value is mid.</p>
         * 
         * <strong>example:</strong>
         * <p>mid</p>
         */
        @NameInMap("Strength")
        public String strength;

        /**
         * <p>The actual effective output resolution of the short side in pixels.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        @NameInMap("TargetResolution")
        public Integer targetResolution;

        /**
         * <p>The custom JSON string saved during submission. The value is null if this parameter is not passed.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static ListVideoSuperResolutionJobResponseBodyJobs build(java.util.Map<String, ?> map) throws Exception {
            ListVideoSuperResolutionJobResponseBodyJobs self = new ListVideoSuperResolutionJobResponseBodyJobs();
            return TeaModel.build(map, self);
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setAlgoType(String algoType) {
            this.algoType = algoType;
            return this;
        }
        public String getAlgoType() {
            return this.algoType;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setDisplayErrorMessage(String displayErrorMessage) {
            this.displayErrorMessage = displayErrorMessage;
            return this;
        }
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setGmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setResult(ListVideoSuperResolutionJobResponseBodyJobsResult result) {
            this.result = result;
            return this;
        }
        public ListVideoSuperResolutionJobResponseBodyJobsResult getResult() {
            return this.result;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setStrength(String strength) {
            this.strength = strength;
            return this;
        }
        public String getStrength() {
            return this.strength;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setTargetResolution(Integer targetResolution) {
            this.targetResolution = targetResolution;
            return this;
        }
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

        public ListVideoSuperResolutionJobResponseBodyJobs setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
