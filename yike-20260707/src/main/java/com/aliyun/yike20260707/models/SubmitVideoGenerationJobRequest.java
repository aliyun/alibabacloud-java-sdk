// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoGenerationJobRequest extends TeaModel {
    /**
     * <p>The aspect ratio. Valid values: 16:9 (default), 9:16, 4:3, 3:4, and 1:1.</p>
     * 
     * <strong>example:</strong>
     * <p>9:16</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>The idempotency parameter. A unique, case-sensitive, 32-character random string. This parameter ensures that the request is completed no more than once, preventing duplicate operations caused by multiple retries.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>3e761e9d11edba640c42a1b7</strong></strong></p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The output duration. Valid values: 4 to 30 seconds. Default value: 5 seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Duration")
    public String duration;

    /**
     * <p>The task input. Required. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>Prompt: string. Required. The prompt.</li>
     * <li>Medias: The media list.<ul>
     * <li>When JobType is set to image_to_video, this parameter is required and only one media item is needed.</li>
     * <li>When JobType is set to first_last_frame, this parameter is required and exactly two media items are needed.</li>
     * <li>When JobType is set to reference_to_video, this parameter is required and up to 9 media items are allowed (Wonder-Pro/Wonder-Standard: up to 15; Wonder-Ultra: up to 50; Wonder-Ultra: up to 20).<blockquote>
     * <p>The Media structure contains the following fields: Type, the media type, string, valid values are <code>image</code>, <code>video</code>, and <code>audio</code>; URL, the media download URL, string; MediaId, the media asset ID, string.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Prompt&quot;:&quot;Image 1 is on a basketball court, and Image 2 performs a slam dunk&quot;,&quot;Medias&quot;:[{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;<a href="https://xxx/xxx.jpg%22%7D,%7B%22Type%22:%22image%22,%22Url%22:%22https://xxx/xxx.jpg%22%7D%5D%7D">https://xxx/xxx.jpg&quot;},{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;https://xxx/xxx.jpg&quot;}]}</a></p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The task feature parameters. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>EnableAudio: boolean. Optional. Specifies whether to output audio. Valid values: true and false.</li>
     * <li>Watermark: boolean. Optional. Specifies whether to include a watermark. Valid values: true (the generated video contains an &quot;AI-generated&quot; watermark in the lower-right corner) and false (the generated video does not contain a watermark).</li>
     * <li>PostProcessing: object. The post-processing feature switch. This object contains the EnableSubtitleRemoval field, which is a boolean. Valid values for EnableSubtitleRemoval: true (enable subtitle removal) and false (disable subtitle removal).</li>
     * <li>OutputFormat: string. Optional. The output format. Valid values: mov and mp4 (valid only for Wonder-Ultra and Wonder-Ultra-Flash).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("JobParameters")
    public String jobParameters;

    /**
     * <p>The task type. Required. Valid values:</p>
     * <ul>
     * <li>text_to_video: text-to-video</li>
     * <li>image_to_video: image-to-video</li>
     * <li>first_last_frame: video generation from first and last frames</li>
     * <li>reference_to_video: reference-to-video</li>
     * <li>video_extend: video extension (valid only for Wonder-Ultra and Wonder-Ultra-Flash)</li>
     * <li>video_edit: video editing (valid only for Wonder-Ultra and Wonder-Ultra-Flash)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>text_to_video</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>The media processing configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;EnableSubtitleRemoval&quot;:true}</p>
     */
    @NameInMap("MediaProcessing")
    public String mediaProcessing;

    /**
     * <p>The model name. Required. Valid values:</p>
     * <ul>
     * <li>Wonder-Ultra</li>
     * <li>Wonder-Ultra-Flash</li>
     * <li>Wonder-Pro</li>
     * <li>Wonder-Standard</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Wonder-Ultra</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The number of outputs. Valid values: 1 to 4. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("N")
    public Integer n;

    /**
     * <p>The output configuration as a JSON string. OssUri specifies the optional OSS output directory for the customer. If this parameter is not specified, a signed URL for the service-generated artifact is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;OssUri&quot;:&quot;oss://example-bucket/video-translation/output/&quot;}</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The resolution. Valid values:</p>
     * <ul>
     * <li>1080P</li>
     * <li>720P (default)</li>
     * <li>480P</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>720P</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The scene type. Valid values: <code>general</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>general</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The user-defined parameter. A JSON-formatted string that is returned as-is in the callback result. The system reserves the NotifyAddress field, which specifies the callback URL. The system sends a callback to this URL after the task is completed.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;NotifyAddress&quot;: &quot;<a href="http://xxx.callback.url%22%7D">http://xxx.callback.url&quot;}</a></p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitVideoGenerationJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoGenerationJobRequest self = new SubmitVideoGenerationJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoGenerationJobRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public SubmitVideoGenerationJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitVideoGenerationJobRequest setDuration(String duration) {
        this.duration = duration;
        return this;
    }
    public String getDuration() {
        return this.duration;
    }

    public SubmitVideoGenerationJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitVideoGenerationJobRequest setJobParameters(String jobParameters) {
        this.jobParameters = jobParameters;
        return this;
    }
    public String getJobParameters() {
        return this.jobParameters;
    }

    public SubmitVideoGenerationJobRequest setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public SubmitVideoGenerationJobRequest setMediaProcessing(String mediaProcessing) {
        this.mediaProcessing = mediaProcessing;
        return this;
    }
    public String getMediaProcessing() {
        return this.mediaProcessing;
    }

    public SubmitVideoGenerationJobRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SubmitVideoGenerationJobRequest setN(Integer n) {
        this.n = n;
        return this;
    }
    public Integer getN() {
        return this.n;
    }

    public SubmitVideoGenerationJobRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitVideoGenerationJobRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public SubmitVideoGenerationJobRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public SubmitVideoGenerationJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
