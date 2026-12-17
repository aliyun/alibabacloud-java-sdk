// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetAiGenerationWithSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The details of the video generation and automatic super-resolution task.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Job")
    public GetAiGenerationWithSuperResolutionJobResponseBodyJob job;

    /**
     * <p>The unique identifier of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>6D3E1B7C-E307-5C00-A184-DFD5BC0EA564</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Check the task status for the execution result of the task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetAiGenerationWithSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAiGenerationWithSuperResolutionJobResponseBody self = new GetAiGenerationWithSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAiGenerationWithSuperResolutionJobResponseBody setJob(GetAiGenerationWithSuperResolutionJobResponseBodyJob job) {
        this.job = job;
        return this;
    }
    public GetAiGenerationWithSuperResolutionJobResponseBodyJob getJob() {
        return this.job;
    }

    public GetAiGenerationWithSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAiGenerationWithSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets extends TeaModel {
        /**
         * <p>The index of the asset. Indexes are unique within the same purpose.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Index")
        public Integer index;

        /**
         * <p>The ID of the asset used to generate the original video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>d4eb4610c6f271f1a20de6e6c4586301</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The purpose of the asset in the video generation process.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>first_frame</p>
         */
        @NameInMap("Slot")
        public String slot;

        /**
         * <p>The ID of the upload record provided when the task is submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>upl_ed0a64b584be4f97911a252435e4f3aa</p>
         */
        @NameInMap("UploadRecordId")
        public String uploadRecordId;

        public static GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets build(java.util.Map<String, ?> map) throws Exception {
            GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets self = new GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets();
            return TeaModel.build(map, self);
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets setSlot(String slot) {
            this.slot = slot;
            return this;
        }
        public String getSlot() {
            return this.slot;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets setUploadRecordId(String uploadRecordId) {
            this.uploadRecordId = uploadRecordId;
            return this;
        }
        public String getUploadRecordId() {
            return this.uploadRecordId;
        }

    }

    public static class GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams extends TeaModel {
        /**
         * <p>Specifies whether to generate audio.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableAudio")
        public Boolean enableAudio;

        /**
         * <p>Specifies whether to automatically expand the prompt. This parameter applies only to the Wan 3.0 series.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PromptExtend")
        public Boolean promptExtend;

        /**
         * <p>The random seed. This parameter applies only to the Wan 3.0 series.</p>
         * 
         * <strong>example:</strong>
         * <p>58342031</p>
         */
        @NameInMap("Seed")
        public Long seed;

        /**
         * <p>Specifies whether to enable the model watermark when generating the original video.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Watermark")
        public Boolean watermark;

        public static GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams build(java.util.Map<String, ?> map) throws Exception {
            GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams self = new GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams();
            return TeaModel.build(map, self);
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams setEnableAudio(Boolean enableAudio) {
            this.enableAudio = enableAudio;
            return this;
        }
        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams setPromptExtend(Boolean promptExtend) {
            this.promptExtend = promptExtend;
            return this;
        }
        public Boolean getPromptExtend() {
            return this.promptExtend;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams setSeed(Long seed) {
            this.seed = seed;
            return this;
        }
        public Long getSeed() {
            return this.seed;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams setWatermark(Boolean watermark) {
            this.watermark = watermark;
            return this;
        }
        public Boolean getWatermark() {
            return this.watermark;
        }

    }

    public static class GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs extends TeaModel {
        /**
         * <p>The media asset ID of the super-resolution video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>65a43af0d9e471f1bf8af6e7e57a6602</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The temporary playback or download URL of the final video. This field can be null if the URL is temporarily unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://media.example.com/video/65a43af0d9e471f1bf8af6e7e57a6602.mp4">https://media.example.com/video/65a43af0d9e471f1bf8af6e7e57a6602.mp4</a></p>
         */
        @NameInMap("MediaUrl")
        public String mediaUrl;

        public static GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs build(java.util.Map<String, ?> map) throws Exception {
            GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs self = new GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs();
            return TeaModel.build(map, self);
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution extends TeaModel {
        /**
         * <p>The effective super-resolution algorithm.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pro</p>
         */
        @NameInMap("AlgoType")
        public String algoType;

        /**
         * <p>The enhancement strength. This parameter has a value only when the pro algorithm is used.</p>
         * 
         * <strong>example:</strong>
         * <p>mid</p>
         */
        @NameInMap("Strength")
        public String strength;

        /**
         * <p>The target number of pixels for the short side of the final video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2160</p>
         */
        @NameInMap("TargetResolution")
        public Integer targetResolution;

        public static GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution build(java.util.Map<String, ?> map) throws Exception {
            GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution self = new GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution();
            return TeaModel.build(map, self);
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution setAlgoType(String algoType) {
            this.algoType = algoType;
            return this;
        }
        public String getAlgoType() {
            return this.algoType;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution setStrength(String strength) {
            this.strength = strength;
            return this;
        }
        public String getStrength() {
            return this.strength;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution setTargetResolution(Integer targetResolution) {
            this.targetResolution = targetResolution;
            return this;
        }
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

    }

    public static class GetAiGenerationWithSuperResolutionJobResponseBodyJob extends TeaModel {
        /**
         * <p>The aspect ratio setting of the original video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>16:9</p>
         */
        @NameInMap("AspectRatio")
        public String aspectRatio;

        /**
         * <p>The duration of the original video, in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Duration")
        public Integer duration;

        /**
         * <p>The English error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>An external service is temporarily unavailable</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The time when the task was created, in ISO 8601 format with time zone.</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-17T06:45:35.068+00:00</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The assets used for this generation. This is an empty array for text-to-video tasks.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("InputAssets")
        public java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets> inputAssets;

        /**
         * <p>The ID of the task returned when the task is submitted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The model parameters used for this generation.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("JobParams")
        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams jobParams;

        /**
         * <p>The actual generation method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>image_to_video</p>
         */
        @NameInMap("JobType")
        public String jobType;

        /**
         * <p>The model used to generate the original video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wan3.0-video-prime</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The list of final videos. This list contains one video when the task status is Finished, and is an empty array in other states.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Outputs")
        public java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs> outputs;

        /**
         * <p>The prompt for the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A blue paper boat drifts slowly on the water surface, with the camera moving steadily forward</p>
         */
        @NameInMap("Prompt")
        public String prompt;

        /**
         * <p>The resolution of the original video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        @NameInMap("Resolution")
        public String resolution;

        /**
         * <p>The status of the task. Created indicates that the task is created, Executing indicates that the task is being processed, Finished indicates that the task is completed, and Failed indicates that the task failed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The actual configurations used for super-resolution.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SuperResolution")
        public GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution superResolution;

        public static GetAiGenerationWithSuperResolutionJobResponseBodyJob build(java.util.Map<String, ?> map) throws Exception {
            GetAiGenerationWithSuperResolutionJobResponseBodyJob self = new GetAiGenerationWithSuperResolutionJobResponseBodyJob();
            return TeaModel.build(map, self);
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setAspectRatio(String aspectRatio) {
            this.aspectRatio = aspectRatio;
            return this;
        }
        public String getAspectRatio() {
            return this.aspectRatio;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setInputAssets(java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets> inputAssets) {
            this.inputAssets = inputAssets;
            return this;
        }
        public java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobInputAssets> getInputAssets() {
            return this.inputAssets;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setJobParams(GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams jobParams) {
            this.jobParams = jobParams;
            return this;
        }
        public GetAiGenerationWithSuperResolutionJobResponseBodyJobJobParams getJobParams() {
            return this.jobParams;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setOutputs(java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs> outputs) {
            this.outputs = outputs;
            return this;
        }
        public java.util.List<GetAiGenerationWithSuperResolutionJobResponseBodyJobOutputs> getOutputs() {
            return this.outputs;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAiGenerationWithSuperResolutionJobResponseBodyJob setSuperResolution(GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution superResolution) {
            this.superResolution = superResolution;
            return this;
        }
        public GetAiGenerationWithSuperResolutionJobResponseBodyJobSuperResolution getSuperResolution() {
            return this.superResolution;
        }

    }

}
