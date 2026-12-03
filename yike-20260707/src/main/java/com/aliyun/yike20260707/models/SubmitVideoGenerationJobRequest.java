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
     * <p>The idempotency parameter. A unique, case-sensitive, 32-character random string used to ensure that the request is completed only once and to avoid duplicate operations caused by multiple retries.</p>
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
     * <li>Prompt: String. Required. The prompt.</li>
     * <li>Medias: The media list.<ul>
     * <li>When JobType is set to image_to_video, this field is required and only one media file is needed.</li>
     * <li>When JobType is set to first_last_frame, this field is required and exactly two media files are needed.</li>
     * <li>When JobType is set to reference_to_video, this field is required and up to 9 media files are supported (Wonder-Pro and Wonder-Standard: up to 15; Wonder-Ultra: up to 50; Wonder-Ultra: up to 20).
     * The Media structure contains the following fields: Type (String, the media type, valid values are image, video, and audio), URL (String, the download URL of the media), and MediaId (String, the media asset ID).</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Prompt&quot;:&quot;Image 1 is on the basketball court, and Image 2 performs a slam dunk&quot;,&quot;Medias&quot;:[{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;<a href="https://xxx/xxx.jpg%22%7D,%7B%22Type%22:%22image%22,%22Url%22:%22https://xxx/xxx.jpg%22%7D%5D%7D">https://xxx/xxx.jpg&quot;},{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;https://xxx/xxx.jpg&quot;}]}</a></p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The job feature parameters. A JSON string that contains the following fields:</p>
     * <ul>
     * <li>EnableAudio: Boolean. Optional. Specifies whether to output audio. Valid values: true and false.</li>
     * <li>Watermark: Boolean. Optional. Specifies whether to include a watermark. Valid values: true (the video contains an &quot;AI-generated&quot; watermark in the lower-right corner) and false (the generated video does not contain a watermark).</li>
     * <li>PostProcessing: Object. The post-processing feature switch. It contains EnableSubtitleRemoval (Boolean, true to enable subtitle removal, and false to disable it).</li>
     * <li>OutputFormat: String. Optional. Valid values: mov and mp4 (valid only for Wonder-Ultra and Wonder-Ultra-Flash).</li>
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
     * <li>text_to_video: Text-to-video.</li>
     * <li>image_to_video: Image-to-video.</li>
     * <li>first_last_frame: First-and-last-frame-to-video.</li>
     * <li>reference_to_video: Reference-to-video.</li>
     * <li>video_extend: Video extension (valid only for Wonder-Ultra and Wonder-Ultra-Flash).</li>
     * <li>video_edit: Video editing (valid only for Wonder-Ultra and Wonder-Ultra-Flash).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>text_to_video</p>
     */
    @NameInMap("JobType")
    public String jobType;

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
     * <p>The output configuration JSON string. OssUri is the optional Object Storage Service (OSS) output directory for the customer. If not specified, a signed URL for the service-generated artifact is returned.</p>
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
     * <p>The scene type. Currently, only general is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>general</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The user-defined parameters. A JSON-formatted string that is returned as-is in the callback result. The system reserved field NotifyAddress specifies the callback URL. The system calls back this URL after the task is completed.</p>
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
