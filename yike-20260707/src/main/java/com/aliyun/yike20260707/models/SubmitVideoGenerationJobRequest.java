// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoGenerationJobRequest extends TeaModel {
    /**
     * <p>The aspect ratio. Valid values: 16:9 (default), 9:16, 4:3, 3:4, 1:1, 21:9, and adaptive. For Wonder-Select-*, adaptive is available only for video_edit and video_extend.</p>
     * 
     * <strong>example:</strong>
     * <p>9:16</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>The idempotency parameter. A unique, case-sensitive, 32-character random string. This parameter ensures that the request is completed only once, preventing duplicate operations caused by multiple retries.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>3e761e9d11edba640c42a1b7</strong></strong></p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The output duration. Valid values: 4 to 15 seconds. Default value: 5s.</p>
     * <ul>
     * <li>For the video_edit type, only -1 (adaptive) can be specified.</li>
     * <li>For Wonder-Ultra-* models, the supported duration is 4 to 30 seconds.</li>
     * <li>For Wonder-Select-* models, the supported duration is 2 to 45 seconds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Duration")
    public String duration;

    /**
     * <p>The task input. Required. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>Prompt: String. Required. The prompt. For the Wonder-Select series, this field is required only for text-to-video and is optional for other job types.</li>
     * <li>Medias: The media list.<ul>
     * <li>When JobType is set to image_to_video, this field is required and only one media file is needed.</li>
     * <li>When JobType is set to first_last_frame, this field is required and exactly two media files are needed.</li>
     * <li>When JobType is set to last_frame, this field is required and only one media file is needed.</li>
     * <li>When JobType is set to reference_to_video, this field is required. The maximum number of media files is 9 (up to 15 for Wonder-Pro and Wonder-Standard, up to 50 for Wonder-Ultra, up to 20 for Wonder-Ultra-Flash, and at least 1 for Wonder-Select-* with up to 50 images, 10 videos, and 10 audio files. The duration of a single video must be between 2 and 45 seconds).<blockquote>
     * <p>The Media structure contains the following fields: Type, the media type. String. Valid values: <code>image</code>, <code>video</code>, and <code>audio</code>. URL, the media download URL. String. MediaId, the media asset ID. String.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Prompt&quot;:&quot;Image 1 is on the basketball court, using Image 2 to perform a slam dunk&quot;,&quot;Medias&quot;:[{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;<a href="https://xxx/xxx.jpg%22%7D,%7B%22Type%22:%22image%22,%22Url%22:%22https://xxx/xxx.jpg%22%7D%5D%7D">https://xxx/xxx.jpg&quot;},{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;https://xxx/xxx.jpg&quot;}]}</a></p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The job feature parameters. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>EnableAudio: Boolean. Optional. Specifies whether to output audio. Valid values: true (yes) and false (no).</li>
     * <li>Watermark: Boolean. Optional. Specifies whether to include a watermark. Valid values: true (includes an &quot;AI-generated&quot; watermark in the bottom right corner of the video) and false (no watermark).</li>
     * <li>OutputFormat: String. Optional. Valid values: mov and mp4. Valid only for Wonder-Ultra-* and Wonder-Select-*.</li>
     * <li>ReturnLastFrame: Boolean. Optional. Specifies whether to return the last frame. Valid values: true (yes) and false (no). Valid only for the Wonder series.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("JobParameters")
    public String jobParameters;

    /**
     * <p>The job type. Required. Valid values:</p>
     * <ul>
     * <li>text_to_video: text-to-video</li>
     * <li>image_to_video: image-to-video</li>
     * <li>first_last_frame: first and last frame-to-video</li>
     * <li>reference_to_video: reference-to-video</li>
     * <li>video_extend: video extension (valid only for Wonder-Ultra-* and Wonder-Select-*)</li>
     * <li>video_edit: video editing (valid only for Wonder-Ultra-* and Wonder-Select-*)</li>
     * <li>last_frame: last frame-to-video (valid only for Wonder-Select-*)</li>
     * <li>auto: all-purpose reference model (valid only for Wonder-Select-*)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>text_to_video</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>The media processing configuration. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>EnableSubtitleRemoval: Boolean. Specifies whether to remove subtitles. Valid values: true (yes) and false (no, default).</li>
     * <li>EnableAudioRemoval: Array. Specifies whether to remove unexpected audio effects. Valid values: empty or <code>[]</code> (no processing), <code>[&quot;bgm&quot;]</code> (remove background music), and <code>[&quot;sfx&quot;]</code> (remove sound effects).</li>
     * <li>EnableVideoEnhanced: Boolean. Specifies whether to enable image enhancement. Valid values: true (yes) and false (no, default). Valid only for Wonder-Select-*.</li>
     * </ul>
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
     * <li>Wonder-Select-Standard</li>
     * <li>Wonder-Select-Prime</li>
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
     * <p>The output configuration JSON string. OssUri is the optional customer OSS output directory. If not specified, a signed URL for the service-generated artifact is returned.</p>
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
     * <p>The scene type. Enumerated type. Currently, only <code>general</code> is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>general</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The user-defined parameters. A JSON string that is returned as-is in the callback result. The system reserved field NotifyAddress specifies the callback URL. The system calls back this URL after the task is completed.</p>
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
