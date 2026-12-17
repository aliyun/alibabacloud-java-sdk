// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The job details.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Job")
    public GetVideoSuperResolutionJobResponseBodyJob job;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>C2F39EDC-5806-5A97-A254-CF6B63F43F57</p>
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

    public static GetVideoSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVideoSuperResolutionJobResponseBody self = new GetVideoSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVideoSuperResolutionJobResponseBody setJob(GetVideoSuperResolutionJobResponseBodyJob job) {
        this.job = job;
        return this;
    }
    public GetVideoSuperResolutionJobResponseBodyJob getJob() {
        return this.job;
    }

    public GetVideoSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetVideoSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetVideoSuperResolutionJobResponseBodyJobResult extends TeaModel {
        /**
         * <p>The new media asset ID of the output video. This is saved as a persistent identifier for the output.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>427b4e9c393871f1bbf333f728366402</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The temporary playback or download URL of the super-resolved video. This field can be null if the URL is temporarily unavailable. You can query it later by MediaId.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4">https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4</a></p>
         */
        @NameInMap("MediaUrl")
        public String mediaUrl;

        public static GetVideoSuperResolutionJobResponseBodyJobResult build(java.util.Map<String, ?> map) throws Exception {
            GetVideoSuperResolutionJobResponseBodyJobResult self = new GetVideoSuperResolutionJobResponseBodyJobResult();
            return TeaModel.build(map, self);
        }

        public GetVideoSuperResolutionJobResponseBodyJobResult setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetVideoSuperResolutionJobResponseBodyJobResult setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class GetVideoSuperResolutionJobResponseBodyJob extends TeaModel {
        /**
         * <p>The actual effective algorithm tier.</p>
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
         * <p>No relevant resources found</p>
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
         * <p>The super-resolution result. This is returned when the job status is FINISHED, and is null in other states.</p>
         */
        @NameInMap("Result")
        public GetVideoSuperResolutionJobResponseBodyJobResult result;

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
         * <p>The actual effective enhancement strength. This value is null for standard. If not specified for pro, the value is mid.</p>
         * 
         * <strong>example:</strong>
         * <p>mid</p>
         */
        @NameInMap("Strength")
        public String strength;

        /**
         * <p>The actual effective pixel count of the short side of the output.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        @NameInMap("TargetResolution")
        public Integer targetResolution;

        /**
         * <p>The custom JSON string saved during submission. This value is null if not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static GetVideoSuperResolutionJobResponseBodyJob build(java.util.Map<String, ?> map) throws Exception {
            GetVideoSuperResolutionJobResponseBodyJob self = new GetVideoSuperResolutionJobResponseBodyJob();
            return TeaModel.build(map, self);
        }

        public GetVideoSuperResolutionJobResponseBodyJob setAlgoType(String algoType) {
            this.algoType = algoType;
            return this;
        }
        public String getAlgoType() {
            return this.algoType;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setDisplayErrorMessage(String displayErrorMessage) {
            this.displayErrorMessage = displayErrorMessage;
            return this;
        }
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setGmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setResult(GetVideoSuperResolutionJobResponseBodyJobResult result) {
            this.result = result;
            return this;
        }
        public GetVideoSuperResolutionJobResponseBodyJobResult getResult() {
            return this.result;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setStrength(String strength) {
            this.strength = strength;
            return this;
        }
        public String getStrength() {
            return this.strength;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setTargetResolution(Integer targetResolution) {
            this.targetResolution = targetResolution;
            return this;
        }
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

        public GetVideoSuperResolutionJobResponseBodyJob setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
