// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListAiGenerationWithSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The tasks on the current page, sorted in descending order by creation time. An empty array is returned if no matching records are found.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Jobs")
    public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobs> jobs;

    /**
     * <p>The current page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of tasks returned per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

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

    /**
     * <p>The total number of tasks that match the filter conditions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Total")
    public Long total;

    public static ListAiGenerationWithSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAiGenerationWithSuperResolutionJobResponseBody self = new ListAiGenerationWithSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setJobs(java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobs> jobs) {
        this.jobs = jobs;
        return this;
    }
    public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobs> getJobs() {
        return this.jobs;
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListAiGenerationWithSuperResolutionJobResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets extends TeaModel {
        /**
         * <p>The asset index. Indexes under the same purpose are unique.</p>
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
         * <p>The purpose of this asset in the video generation process.</p>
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

        public static ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets build(java.util.Map<String, ?> map) throws Exception {
            ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets self = new ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets();
            return TeaModel.build(map, self);
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets setSlot(String slot) {
            this.slot = slot;
            return this;
        }
        public String getSlot() {
            return this.slot;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets setUploadRecordId(String uploadRecordId) {
            this.uploadRecordId = uploadRecordId;
            return this;
        }
        public String getUploadRecordId() {
            return this.uploadRecordId;
        }

    }

    public static class ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams extends TeaModel {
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

        public static ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams build(java.util.Map<String, ?> map) throws Exception {
            ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams self = new ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams();
            return TeaModel.build(map, self);
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams setEnableAudio(Boolean enableAudio) {
            this.enableAudio = enableAudio;
            return this;
        }
        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams setPromptExtend(Boolean promptExtend) {
            this.promptExtend = promptExtend;
            return this;
        }
        public Boolean getPromptExtend() {
            return this.promptExtend;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams setSeed(Long seed) {
            this.seed = seed;
            return this;
        }
        public Long getSeed() {
            return this.seed;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams setWatermark(Boolean watermark) {
            this.watermark = watermark;
            return this;
        }
        public Boolean getWatermark() {
            return this.watermark;
        }

    }

    public static class ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs extends TeaModel {
        /**
         * <p>The media asset ID of the video after super-resolution.</p>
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

        public static ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs build(java.util.Map<String, ?> map) throws Exception {
            ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs self = new ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs();
            return TeaModel.build(map, self);
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution extends TeaModel {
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
         * <p>The enhancement strength. This parameter has a value only for the pro algorithm.</p>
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

        public static ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution build(java.util.Map<String, ?> map) throws Exception {
            ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution self = new ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution();
            return TeaModel.build(map, self);
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution setAlgoType(String algoType) {
            this.algoType = algoType;
            return this;
        }
        public String getAlgoType() {
            return this.algoType;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution setStrength(String strength) {
            this.strength = strength;
            return this;
        }
        public String getStrength() {
            return this.strength;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution setTargetResolution(Integer targetResolution) {
            this.targetResolution = targetResolution;
            return this;
        }
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

    }

    public static class ListAiGenerationWithSuperResolutionJobResponseBodyJobs extends TeaModel {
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
         * <p>The time when the task was created, in ISO 8601 format with a time zone.</p>
         * <p>This parameter is required.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-17T06:45:35.068+00:00</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The assets used for this generation. An empty array is returned for text-to-video.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("InputAssets")
        public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets> inputAssets;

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
        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams jobParams;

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
         * <p>The list of final videos. It contains one video when the task status is Finished and an empty array in other states.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Outputs")
        public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs> outputs;

        /**
         * <p>The task prompt.</p>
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
         * <p>The task status. Created indicates that the task is created. Executing indicates that the task is being processed. Finished indicates that the task is completed. Failed indicates that the task has failed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The actual configuration used for this super-resolution.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SuperResolution")
        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution superResolution;

        public static ListAiGenerationWithSuperResolutionJobResponseBodyJobs build(java.util.Map<String, ?> map) throws Exception {
            ListAiGenerationWithSuperResolutionJobResponseBodyJobs self = new ListAiGenerationWithSuperResolutionJobResponseBodyJobs();
            return TeaModel.build(map, self);
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setAspectRatio(String aspectRatio) {
            this.aspectRatio = aspectRatio;
            return this;
        }
        public String getAspectRatio() {
            return this.aspectRatio;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setInputAssets(java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets> inputAssets) {
            this.inputAssets = inputAssets;
            return this;
        }
        public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsInputAssets> getInputAssets() {
            return this.inputAssets;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setJobParams(ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams jobParams) {
            this.jobParams = jobParams;
            return this;
        }
        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsJobParams getJobParams() {
            return this.jobParams;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setOutputs(java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs> outputs) {
            this.outputs = outputs;
            return this;
        }
        public java.util.List<ListAiGenerationWithSuperResolutionJobResponseBodyJobsOutputs> getOutputs() {
            return this.outputs;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBodyJobs setSuperResolution(ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution superResolution) {
            this.superResolution = superResolution;
            return this;
        }
        public ListAiGenerationWithSuperResolutionJobResponseBodyJobsSuperResolution getSuperResolution() {
            return this.superResolution;
        }

    }

}
