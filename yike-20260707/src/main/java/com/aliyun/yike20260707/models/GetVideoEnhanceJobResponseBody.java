// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoEnhanceJobResponseBody extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>[{}]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<GetVideoEnhanceJobResponseBodyArtifacts> artifacts;

    /**
     * <p>The job details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Job")
    public GetVideoEnhanceJobResponseBodyJob job;

    /**
     * <p><strong>[Deprecated]</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Polling")
    public Integer polling;

    /**
     * <p>RequestId</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetVideoEnhanceJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVideoEnhanceJobResponseBody self = new GetVideoEnhanceJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVideoEnhanceJobResponseBody setArtifacts(java.util.List<GetVideoEnhanceJobResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<GetVideoEnhanceJobResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public GetVideoEnhanceJobResponseBody setJob(GetVideoEnhanceJobResponseBodyJob job) {
        this.job = job;
        return this;
    }
    public GetVideoEnhanceJobResponseBodyJob getJob() {
        return this.job;
    }

    public GetVideoEnhanceJobResponseBody setPolling(Integer polling) {
        this.polling = polling;
        return this;
    }
    public Integer getPolling() {
        return this.polling;
    }

    public GetVideoEnhanceJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetVideoEnhanceJobResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The artifact ID, which is the media asset ID. This parameter is returned only when the status is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The artifact name, which remains consistent across calls.</p>
         * 
         * <strong>example:</strong>
         * <p>test_pre</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The artifact status. Valid values: generating, completed, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>generating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The Asset Type (video).</p>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetVideoEnhanceJobResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            GetVideoEnhanceJobResponseBodyArtifacts self = new GetVideoEnhanceJobResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public GetVideoEnhanceJobResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetVideoEnhanceJobResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetVideoEnhanceJobResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVideoEnhanceJobResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetVideoEnhanceJobResponseBodyJobEnhanceResult extends TeaModel {
        /**
         * <p>The size of the output file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The URL of the output file.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://xxxxxx">http://xxxxxx</a></p>
         */
        @NameInMap("OutputUrl")
        public String outputUrl;

        /**
         * <p>The signed download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://xxxxxx">http://xxxxxx</a></p>
         */
        @NameInMap("SignedUrl")
        public String signedUrl;

        public static GetVideoEnhanceJobResponseBodyJobEnhanceResult build(java.util.Map<String, ?> map) throws Exception {
            GetVideoEnhanceJobResponseBodyJobEnhanceResult self = new GetVideoEnhanceJobResponseBodyJobEnhanceResult();
            return TeaModel.build(map, self);
        }

        public GetVideoEnhanceJobResponseBodyJobEnhanceResult setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public GetVideoEnhanceJobResponseBodyJobEnhanceResult setOutputUrl(String outputUrl) {
            this.outputUrl = outputUrl;
            return this;
        }
        public String getOutputUrl() {
            return this.outputUrl;
        }

        public GetVideoEnhanceJobResponseBodyJobEnhanceResult setSignedUrl(String signedUrl) {
            this.signedUrl = signedUrl;
            return this;
        }
        public String getSignedUrl() {
            return this.signedUrl;
        }

    }

    public static class GetVideoEnhanceJobResponseBodyJob extends TeaModel {
        /**
         * <p>The output codec. Valid values: H264 and H265.</p>
         * 
         * <strong>example:</strong>
         * <p>H264</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The time when the task was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-06T02:06:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The task result.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("EnhanceResult")
        public GetVideoEnhanceJobResponseBodyJobEnhanceResult enhanceResult;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Task processing failed.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The time when the task was completed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T01:48:48Z</p>
         */
        @NameInMap("FinishTime")
        public String finishTime;

        /**
         * <p>The input configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;Media&quot;,&quot;Media&quot;:&quot;xxxxxxxx&quot;}</p>
         */
        @NameInMap("Input")
        public String input;

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The output media asset ID.</p>
         * 
         * <strong>example:</strong>
         * <p>b2fae2e0ec6371f19b2ce6e7c4586001</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The enhancement model type. Valid value: WonderVSR-Pro.</p>
         * 
         * <strong>example:</strong>
         * <p>WonderVSR-Pro</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The output configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;Media&quot;}</p>
         */
        @NameInMap("Output")
        public String output;

        /**
         * <p>The task progress. Valid values: 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>89</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The job status. Valid values:</p>
         * <ul>
         * <li>Init: Initialized.</li>
         * <li>Processing: Running.</li>
         * <li>Success: Succeeded.</li>
         * <li>Fail: Failed.</li>
         * <li>Cancelled: Canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Processing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The time when the task was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-09-09T03:29:24Z</p>
         */
        @NameInMap("SubmitTime")
        public String submitTime;

        /**
         * <p>The short edge of the target resolution.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        @NameInMap("TargetShortEdge")
        public Integer targetShortEdge;

        /**
         * <p>The user pass-through data.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static GetVideoEnhanceJobResponseBodyJob build(java.util.Map<String, ?> map) throws Exception {
            GetVideoEnhanceJobResponseBodyJob self = new GetVideoEnhanceJobResponseBodyJob();
            return TeaModel.build(map, self);
        }

        public GetVideoEnhanceJobResponseBodyJob setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public GetVideoEnhanceJobResponseBodyJob setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetVideoEnhanceJobResponseBodyJob setEnhanceResult(GetVideoEnhanceJobResponseBodyJobEnhanceResult enhanceResult) {
            this.enhanceResult = enhanceResult;
            return this;
        }
        public GetVideoEnhanceJobResponseBodyJobEnhanceResult getEnhanceResult() {
            return this.enhanceResult;
        }

        public GetVideoEnhanceJobResponseBodyJob setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetVideoEnhanceJobResponseBodyJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetVideoEnhanceJobResponseBodyJob setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public GetVideoEnhanceJobResponseBodyJob setInput(String input) {
            this.input = input;
            return this;
        }
        public String getInput() {
            return this.input;
        }

        public GetVideoEnhanceJobResponseBodyJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetVideoEnhanceJobResponseBodyJob setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetVideoEnhanceJobResponseBodyJob setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public GetVideoEnhanceJobResponseBodyJob setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetVideoEnhanceJobResponseBodyJob setOutput(String output) {
            this.output = output;
            return this;
        }
        public String getOutput() {
            return this.output;
        }

        public GetVideoEnhanceJobResponseBodyJob setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public GetVideoEnhanceJobResponseBodyJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVideoEnhanceJobResponseBodyJob setSubmitTime(String submitTime) {
            this.submitTime = submitTime;
            return this;
        }
        public String getSubmitTime() {
            return this.submitTime;
        }

        public GetVideoEnhanceJobResponseBodyJob setTargetShortEdge(Integer targetShortEdge) {
            this.targetShortEdge = targetShortEdge;
            return this;
        }
        public Integer getTargetShortEdge() {
            return this.targetShortEdge;
        }

        public GetVideoEnhanceJobResponseBodyJob setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
