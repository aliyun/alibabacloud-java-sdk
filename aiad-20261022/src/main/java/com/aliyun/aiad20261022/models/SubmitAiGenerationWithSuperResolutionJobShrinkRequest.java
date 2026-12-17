// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitAiGenerationWithSuperResolutionJobShrinkRequest extends TeaModel {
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
    public String inputAssetsShrink;

    /**
     * <p>The generation parameters for the original video. The HappyWan series supports EnableAudio and Watermark. The Wan 3.0 series also supports Seed and PromptExtend.</p>
     */
    @NameInMap("JobParams")
    public String jobParamsShrink;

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
    public String superResolutionShrink;

    public static SubmitAiGenerationWithSuperResolutionJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitAiGenerationWithSuperResolutionJobShrinkRequest self = new SubmitAiGenerationWithSuperResolutionJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setDuration(Integer duration) {
        this.duration = duration;
        return this;
    }
    public Integer getDuration() {
        return this.duration;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setInputAssetsShrink(String inputAssetsShrink) {
        this.inputAssetsShrink = inputAssetsShrink;
        return this;
    }
    public String getInputAssetsShrink() {
        return this.inputAssetsShrink;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setJobParamsShrink(String jobParamsShrink) {
        this.jobParamsShrink = jobParamsShrink;
        return this;
    }
    public String getJobParamsShrink() {
        return this.jobParamsShrink;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public SubmitAiGenerationWithSuperResolutionJobShrinkRequest setSuperResolutionShrink(String superResolutionShrink) {
        this.superResolutionShrink = superResolutionShrink;
        return this;
    }
    public String getSuperResolutionShrink() {
        return this.superResolutionShrink;
    }

}
