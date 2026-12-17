// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateVideoTaskRequest extends TeaModel {
    /**
     * <p>The input for video generation. You must provide at least one of the text prompt and the reference material, or provide both.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("input")
    public CreateVideoTaskRequestInput input;

    /**
     * <p>The identifier of the video generation model. Valid values: c_qwen_video, c_qwen_video_lite, and c_qwen_video_turbo. You must also specify parameters.resolution.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c_qwen_video</p>
     */
    @NameInMap("model")
    public String model;

    /**
     * <p>The optional video generation parameters used to set the target duration and the resolution supported by the model.</p>
     */
    @NameInMap("parameters")
    public CreateVideoTaskRequestParameters parameters;

    public static CreateVideoTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVideoTaskRequest self = new CreateVideoTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateVideoTaskRequest setInput(CreateVideoTaskRequestInput input) {
        this.input = input;
        return this;
    }
    public CreateVideoTaskRequestInput getInput() {
        return this.input;
    }

    public CreateVideoTaskRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public CreateVideoTaskRequest setParameters(CreateVideoTaskRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }
    public CreateVideoTaskRequestParameters getParameters() {
        return this.parameters;
    }

    public static class CreateVideoTaskRequestInputMedia extends TeaModel {
        /**
         * <p>The purpose of the material. Valid values: first_frame for the first frame image, last_frame for the last frame image, reference_image for the reference image, reference_video for the reference video, and reference_audio for the reference audio.</p>
         * 
         * <strong>example:</strong>
         * <p>first_frame</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The public HTTP or HTTPS URL of the reference material. The file content must match the material purpose specified by type.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/product.jpg">https://example.com/product.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateVideoTaskRequestInputMedia build(java.util.Map<String, ?> map) throws Exception {
            CreateVideoTaskRequestInputMedia self = new CreateVideoTaskRequestInputMedia();
            return TeaModel.build(map, self);
        }

        public CreateVideoTaskRequestInputMedia setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateVideoTaskRequestInputMedia setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateVideoTaskRequestInput extends TeaModel {
        /**
         * <p>The list of reference materials. For each item, use type to specify the material purpose and url to specify the file address. This parameter can be omitted when only text generation is used.</p>
         */
        @NameInMap("media")
        public java.util.List<CreateVideoTaskRequestInputMedia> media;

        /**
         * <p>The description of the desired scenes, actions, or shots to generate. The maximum length is 5,000 characters. This parameter is required when no reference material is provided.</p>
         * 
         * <strong>example:</strong>
         * <p>Showcase product appearance</p>
         */
        @NameInMap("prompt")
        public String prompt;

        public static CreateVideoTaskRequestInput build(java.util.Map<String, ?> map) throws Exception {
            CreateVideoTaskRequestInput self = new CreateVideoTaskRequestInput();
            return TeaModel.build(map, self);
        }

        public CreateVideoTaskRequestInput setMedia(java.util.List<CreateVideoTaskRequestInputMedia> media) {
            this.media = media;
            return this;
        }
        public java.util.List<CreateVideoTaskRequestInputMedia> getMedia() {
            return this.media;
        }

        public CreateVideoTaskRequestInput setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

    }

    public static class CreateVideoTaskRequestParameters extends TeaModel {
        /**
         * <p>Specifies whether to add an AI watermark to the output video. Set this parameter to true to enable the feature, or set it to false or leave it empty to disable the feature. This feature can be enabled together with brandWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("aiWatermark")
        public Boolean aiWatermark;

        /**
         * <p>Specifies whether to generate audio. Default value: true. A value of true indicates that audio is generated. A value of false indicates that audio is not generated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("audio")
        public Boolean audio;

        /**
         * <p>Specifies whether to add a brand watermark to the output video. Set this parameter to true to enable the feature, or set it to false or leave it empty to disable the feature. This feature can be enabled together with aiWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("brandWatermark")
        public Boolean brandWatermark;

        /**
         * <p>The target video duration in seconds. Default value: 5. You can specify an integer from 2 to 30, or specify -1 to let the model determine the duration.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("duration")
        public Integer duration;

        /**
         * <p>The video output format. Valid values: mp4 and mov. This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("outputFormat")
        public String outputFormat;

        /**
         * <p>The video aspect ratio. Valid values: adaptive, 16:9, 9:16, 4:3, 3:4, and 1:1. c_qwen_video_1.0 and c_qwen_video_turbo_1.0 also support 21:9.</p>
         * 
         * <strong>example:</strong>
         * <p>16:9</p>
         */
        @NameInMap("ratio")
        public String ratio;

        /**
         * <p>The reference task type. Valid values: auto (default), reference (reference generation), edit (editing), and extend (extension). This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("referenceTaskType")
        public String referenceTaskType;

        /**
         * <p>The target video resolution. This parameter is required by the server. c_qwen_video and c_qwen_video_turbo support 480P, 720P, and 1080P. c_qwen_video_lite supports 720P and 1080P.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        @NameInMap("resolution")
        public String resolution;

        /**
         * <p>Specifies whether to return the last frame image. Default value: false. This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("returnLastFrame")
        public Boolean returnLastFrame;

        /**
         * <p>The random seed. Valid values: integers from 0 to 2147483647.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("seed")
        public Integer seed;

        public static CreateVideoTaskRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateVideoTaskRequestParameters self = new CreateVideoTaskRequestParameters();
            return TeaModel.build(map, self);
        }

        public CreateVideoTaskRequestParameters setAiWatermark(Boolean aiWatermark) {
            this.aiWatermark = aiWatermark;
            return this;
        }
        public Boolean getAiWatermark() {
            return this.aiWatermark;
        }

        public CreateVideoTaskRequestParameters setAudio(Boolean audio) {
            this.audio = audio;
            return this;
        }
        public Boolean getAudio() {
            return this.audio;
        }

        public CreateVideoTaskRequestParameters setBrandWatermark(Boolean brandWatermark) {
            this.brandWatermark = brandWatermark;
            return this;
        }
        public Boolean getBrandWatermark() {
            return this.brandWatermark;
        }

        public CreateVideoTaskRequestParameters setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public CreateVideoTaskRequestParameters setOutputFormat(String outputFormat) {
            this.outputFormat = outputFormat;
            return this;
        }
        public String getOutputFormat() {
            return this.outputFormat;
        }

        public CreateVideoTaskRequestParameters setRatio(String ratio) {
            this.ratio = ratio;
            return this;
        }
        public String getRatio() {
            return this.ratio;
        }

        public CreateVideoTaskRequestParameters setReferenceTaskType(String referenceTaskType) {
            this.referenceTaskType = referenceTaskType;
            return this;
        }
        public String getReferenceTaskType() {
            return this.referenceTaskType;
        }

        public CreateVideoTaskRequestParameters setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

        public CreateVideoTaskRequestParameters setReturnLastFrame(Boolean returnLastFrame) {
            this.returnLastFrame = returnLastFrame;
            return this;
        }
        public Boolean getReturnLastFrame() {
            return this.returnLastFrame;
        }

        public CreateVideoTaskRequestParameters setSeed(Integer seed) {
            this.seed = seed;
            return this;
        }
        public Integer getSeed() {
            return this.seed;
        }

    }

}
