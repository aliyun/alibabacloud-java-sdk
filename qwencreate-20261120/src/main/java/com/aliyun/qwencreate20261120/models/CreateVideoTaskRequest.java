// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateVideoTaskRequest extends TeaModel {
    /**
     * <p>The input for video generation. You must provide at least the prompt parameter, the media parameter, or both.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("input")
    public CreateVideoTaskRequestInput input;

    /**
     * <p>The identifier of the video generation model. Valid values: <code>c_qwen_video</code>, <code>c_qwen_video_lite</code>, and <code>c_qwen_video_turbo</code>. You must also specify parameters.resolution.</p>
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
         * <p>The purpose of the media. Valid values: <code>first_frame</code> for the first frame image, <code>last_frame</code> for the last frame image, <code>reference_image</code> for the reference image, <code>reference_video</code> for the reference video, and <code>reference_audio</code> for the reference audio.</p>
         * 
         * <strong>example:</strong>
         * <p>first_frame</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The public HTTP or HTTPS URL of the reference media item. The file content must match the media purpose specified by the type parameter.</p>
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
         * <p>The list of reference media. For each item, use the type parameter to specify the media purpose and the url parameter to specify the file address. This parameter can be omitted when using text-only generation.</p>
         */
        @NameInMap("media")
        public java.util.List<CreateVideoTaskRequestInputMedia> media;

        /**
         * <p>The description of the desired scenes, actions, or shots to generate. The maximum length is 5,000 characters. This parameter is required if no reference media is provided.</p>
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
         * <p>Specifies whether to add an AI watermark to the output video. Set to <code>true</code> to enable, or set to <code>false</code> or omit to disable. This can be enabled simultaneously with brandWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("aiWatermark")
        public Boolean aiWatermark;

        /**
         * <p>Specifies whether to add a brand watermark to the output video. Set to <code>true</code> to enable, or set to <code>false</code> or omit to disable. This can be enabled simultaneously with aiWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("brandWatermark")
        public Boolean brandWatermark;

        /**
         * <p>The target video duration in seconds. Default value: 5. You can specify an integer from 2 to 30, or specify <code>-1</code> to let the model determine the duration.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("duration")
        public Integer duration;

        /**
         * <p>The target video resolution. This parameter is required by the server. <code>c_qwen_video</code> and <code>c_qwen_video_turbo</code> support <code>480P</code>, <code>720P</code>, and <code>1080P</code>. <code>c_qwen_video_lite</code> supports <code>720P</code> and <code>1080P</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        @NameInMap("resolution")
        public String resolution;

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

        public CreateVideoTaskRequestParameters setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

    }

}
