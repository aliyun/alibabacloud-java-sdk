// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitAiGenerationWithSuperResolutionJobRequest extends TeaModel {
    /**
     * <p>The aspect ratio of the original video. A value of adaptive indicates an adaptive aspect ratio. If omitted, the default value of the selected model is used.</p>
     * 
     * <strong>example:</strong>
     * <p>16:9</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>The idempotency token. It can contain up to 128 characters and cannot contain control characters. Reuse the original value when retrying. Even if other parameters change, the same token still returns the job ID of the first submission. Use a new value when creating a new job.</p>
     * 
     * <strong>example:</strong>
     * <p>e82480b0-a497-4c8c-a156-a96f44484ee1</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The duration of the original video, in seconds. The HappyWan series supports 2 to 45 seconds, and the Wan 3.0 series supports 2 to 30 seconds. The specific value range and default value depend on the selected model and generation method.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Duration")
    public Integer duration;

    /**
     * <p>The list of input materials. Do not pass this parameter for text_to_video. Pass one first-frame image for image_to_video. Pass one first-frame image and one last-frame image for first_last_frame. Pass 1 to 20 reference materials in total for reference_to_video. The maximum number of each type depends on the model.</p>
     */
    @NameInMap("InputAssets")
    public java.util.List<SubmitAiGenerationWithSuperResolutionJobRequestInputAssets> inputAssets;

    /**
     * <p>The generation parameters for the original video. The HappyWan series supports EnableAudio and Watermark. The Wan 3.0 series also supports Seed and PromptExtend.</p>
     */
    @NameInMap("JobParams")
    public SubmitAiGenerationWithSuperResolutionJobRequestJobParams jobParams;

    /**
     * <p>The generation method for the original video. Provide the corresponding InputAssets materials based on the selected method.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>image_to_video</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>The model used to generate the original video. Valid values: happywan, happywan-prime, wan3.0-video, and wan3.0-video-prime. The available models and their supported generation methods depend on the current environment.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>wan3.0-video-prime</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The prompt used to generate the video. It cannot be entirely blank and can contain up to 10,000 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>A blue paper boat drifts slowly on the water surface, with the camera moving steadily forward</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <p>The resolution of the original video. Valid values: 480P, 720P, and 1080P. If omitted, the default value for the selected model and generation method is used.</p>
     * 
     * <strong>example:</strong>
     * <p>720P</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The parameters for performing super-resolution on the generated video. TargetResolution must be specified.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("SuperResolution")
    public SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution superResolution;

    public static SubmitAiGenerationWithSuperResolutionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitAiGenerationWithSuperResolutionJobRequest self = new SubmitAiGenerationWithSuperResolutionJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setDuration(Integer duration) {
        this.duration = duration;
        return this;
    }
    public Integer getDuration() {
        return this.duration;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setInputAssets(java.util.List<SubmitAiGenerationWithSuperResolutionJobRequestInputAssets> inputAssets) {
        this.inputAssets = inputAssets;
        return this;
    }
    public java.util.List<SubmitAiGenerationWithSuperResolutionJobRequestInputAssets> getInputAssets() {
        return this.inputAssets;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setJobParams(SubmitAiGenerationWithSuperResolutionJobRequestJobParams jobParams) {
        this.jobParams = jobParams;
        return this;
    }
    public SubmitAiGenerationWithSuperResolutionJobRequestJobParams getJobParams() {
        return this.jobParams;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public SubmitAiGenerationWithSuperResolutionJobRequest setSuperResolution(SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution superResolution) {
        this.superResolution = superResolution;
        return this;
    }
    public SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution getSuperResolution() {
        return this.superResolution;
    }

    public static class SubmitAiGenerationWithSuperResolutionJobRequestInputAssets extends TeaModel {
        /**
         * <p>The serial number of the material, which must be a non-negative integer. Serial numbers under the same Slot cannot be duplicated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Index")
        public Integer index;

        /**
         * <p>The ID of the registered and accessible material. Pass the media asset ID. Do not use a URL instead.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>d4eb4610c6f271f1a20de6e6c4586301</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The purpose of the material. Use first_frame and last_frame for the first and last frames, respectively. Use reference_image, reference_video, and reference_audio for reference images, videos, and audio, respectively.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>first_frame</p>
         */
        @NameInMap("Slot")
        public String slot;

        /**
         * <p>The upload record ID. If specified, it must correspond to the MediaId of this item.</p>
         * 
         * <strong>example:</strong>
         * <p>upl_ed0a64b584be4f97911a252435e4f3aa</p>
         */
        @NameInMap("UploadRecordId")
        public String uploadRecordId;

        public static SubmitAiGenerationWithSuperResolutionJobRequestInputAssets build(java.util.Map<String, ?> map) throws Exception {
            SubmitAiGenerationWithSuperResolutionJobRequestInputAssets self = new SubmitAiGenerationWithSuperResolutionJobRequestInputAssets();
            return TeaModel.build(map, self);
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestInputAssets setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestInputAssets setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestInputAssets setSlot(String slot) {
            this.slot = slot;
            return this;
        }
        public String getSlot() {
            return this.slot;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestInputAssets setUploadRecordId(String uploadRecordId) {
            this.uploadRecordId = uploadRecordId;
            return this;
        }
        public String getUploadRecordId() {
            return this.uploadRecordId;
        }

    }

    public static class SubmitAiGenerationWithSuperResolutionJobRequestJobParams extends TeaModel {
        /**
         * <p>Specifies whether to generate audio.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableAudio")
        public Boolean enableAudio;

        /**
         * <p>Specifies whether to automatically expand the prompt. This parameter applies only to the Wan 3.0 series and is enabled by default.</p>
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
         * <p>Specifies whether to add the watermark of the generation model. This setting does not change the watermark rules of the platform.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Watermark")
        public Boolean watermark;

        public static SubmitAiGenerationWithSuperResolutionJobRequestJobParams build(java.util.Map<String, ?> map) throws Exception {
            SubmitAiGenerationWithSuperResolutionJobRequestJobParams self = new SubmitAiGenerationWithSuperResolutionJobRequestJobParams();
            return TeaModel.build(map, self);
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestJobParams setEnableAudio(Boolean enableAudio) {
            this.enableAudio = enableAudio;
            return this;
        }
        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestJobParams setPromptExtend(Boolean promptExtend) {
            this.promptExtend = promptExtend;
            return this;
        }
        public Boolean getPromptExtend() {
            return this.promptExtend;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestJobParams setSeed(Long seed) {
            this.seed = seed;
            return this;
        }
        public Long getSeed() {
            return this.seed;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestJobParams setWatermark(Boolean watermark) {
            this.watermark = watermark;
            return this;
        }
        public Boolean getWatermark() {
            return this.watermark;
        }

    }

    public static class SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution extends TeaModel {
        /**
         * <p>The super-resolution algorithm. A value of standard indicates the standard algorithm, and pro indicates the professional enhancement algorithm. Default value: pro.</p>
         * 
         * <strong>example:</strong>
         * <p>pro</p>
         */
        @NameInMap("AlgoType")
        public String algoType;

        /**
         * <p>The enhancement strength. This parameter is optional only when AlgoType is set to pro. Valid values: low, mid, and high. Default value: mid. Omit this parameter when standard is used.</p>
         * 
         * <strong>example:</strong>
         * <p>mid</p>
         */
        @NameInMap("Strength")
        public String strength;

        /**
         * <p>The number of pixels for the short side of the final video. This parameter is required. Valid values: 720, 1080, 1440, 2160, and 4320. For example, pass 2160 for a 16:9 4K video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2160</p>
         */
        @NameInMap("TargetResolution")
        public Integer targetResolution;

        public static SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution build(java.util.Map<String, ?> map) throws Exception {
            SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution self = new SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution();
            return TeaModel.build(map, self);
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution setAlgoType(String algoType) {
            this.algoType = algoType;
            return this;
        }
        public String getAlgoType() {
            return this.algoType;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution setStrength(String strength) {
            this.strength = strength;
            return this;
        }
        public String getStrength() {
            return this.strength;
        }

        public SubmitAiGenerationWithSuperResolutionJobRequestSuperResolution setTargetResolution(Integer targetResolution) {
            this.targetResolution = targetResolution;
            return this;
        }
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

    }

}
