// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoCreativeGenerationJobRequest extends TeaModel {
    /**
     * <p>The aspect ratio. Valid values: 16:9 (default), 9:16, 4:3, and 3:4.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>4:3</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>The digital human information. It is a JSON string and is required for the creator-talk, creator-sales, and avatar-broadcast scenes. It contains the following fields:</p>
     * <ul>
     * <li>AvatarPortrait: the digital human portrait. Required. String. The media asset ID of the portrait image or the image URL.</li>
     * <li>AvatarVoice: the digital human voice. Optional. String. The audio ID of the human voice or the audio URL.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;AvatarPortrait&quot;:&quot;xxxxxxx&quot;,&quot;AvatarVoice&quot;:&quot;<a href="https://ice-ai-saas.oss-cn-shanghai.aliyuncs.com/ice-ai-saas-prd/xxxxxxx%5C%22%7D">https://ice-ai-saas.oss-cn-shanghai.aliyuncs.com/ice-ai-saas-prd/xxxxxxx\&quot;}</a></p>
     */
    @NameInMap("AvatarData")
    public String avatarData;

    /**
     * <p>The job parameters. It is a JSON string and contains the following fields:</p>
     * <ul>
     * <li>TextType: Integer. Required. The text type. Valid values: 1 (original draft, such as product or news information, which the system automatically converts into a voiceover script) and 2 (voiceover script).</li>
     * <li>TextContent: String. Required. The text content. Maximum length: 10,000 characters.</li>
     * <li>VoiceDuration: Integer. Optional. The expected voiceover duration. Set this field when TextType is 1. Unit: seconds. Default value: 60. The final video will be slightly shorter than the expected duration.</li>
     * <li>NarrationVoiceId: String. The narration voice ID. Only valid for briefing-voiceover.</li>
     * <li>SceneImage: Object. Optional. The scene image. Only the three creator marketing scenes (creator-sales, creator-talk, and product-showcase) can carry effective fields. If effective fields are passed in other scenes, an InvalidParameter error is returned. If both fields are empty (including not passed or an empty object {}), it is equivalent to not being provided, and the behavior is consistent with the existing pipeline without rejecting the job. Prompt and BackgroundMediaId or BackgroundMediaUrl are both optional, can coexist, and are not mutually exclusive. If only Prompt is passed, the text mode is used to generate a scene image. If only the background image is passed, the background image mode is used to fuse based on the background image. If both are passed, the background image prevails. If both BackgroundMediaId and BackgroundMediaUrl are passed, BackgroundMediaUrl takes precedence. It contains the following sub-fields:<ul>
     * <li>Prompt: String. Optional. The text description of the scene image. Maximum length: 2,000 characters. If the length exceeds the limit, an InvalidParameter error is returned. A blank string is considered as not provided.</li>
     * <li>BackgroundMediaId: String. Optional. The media asset ID of the background image. It is parsed into a URL by ice-media during submission. If the parsing fails, the job is rejected immediately.</li>
     * <li>BackgroundMediaUrl: String. Optional. The direct URL of the background image. It must be an HTTP or HTTPS URL. In this case, media asset parsing is not performed.</li>
     * </ul>
     * </li>
     * <li>Watermark: Boolean. Optional. Specifies whether to enable the AI watermark. Valid values: true and false.</li>
     * <li>SubtitleLayout: String. Optional. The subtitle layout strategy. Valid values: single-line (single line first) and auto-wrap (automatic line wrapping). Default value: auto-wrap. This field takes effect only when WithSubtitles is set to true.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TextType&quot;:2,&quot;TextContent&quot;:&quot;Today, Beijing held a press conference to announce plans to further optimize the city&quot;s transportation network, including adding three new subway lines within the next three years....&quot;,&quot;SceneImage&quot;:{&quot;Prompt&quot;:&quot;Real scene of a modern minimalist home kitchen, built-in steam oven and under-counter water purifier, warm white soft lighting, light gray marble countertop with white cabinets, clean and transparent image with a real-life atmosphere, vertical screen composition&quot;,&quot;BackgroundMediaId&quot;:&quot;<Media asset ID>&quot;,&quot;BackgroundMediaUrl&quot;:&quot;<a href="https://example.com/bg.jpg%22%7D%7D">https://example.com/bg.jpg&quot;}}</a></p>
     */
    @NameInMap("JobParams")
    public String jobParams;

    /**
     * <p>The output language. It is a JSON array string. Valid values: CN, EN, and YUE. avatar-broadcast and creator-sales only support Chinese.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;CN&quot;,&quot;EN&quot;,&quot;YUE&quot;]</p>
     */
    @NameInMap("OutputLanguages")
    public String outputLanguages;

    /**
     * <p>The resolution. Valid values:</p>
     * <ul>
     * <li>1080P</li>
     * <li>720P (default)</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>720P</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The scene type. Valid values:</p>
     * <ul>
     * <li>briefing-voiceover: News broadcast (supplements voiceover with B-roll footage or without a digital human).</li>
     * <li>creator-talk: Creator explanation (multi-shot, news, science, or finance).</li>
     * <li>creator-sales: Creator sales (three-part structure, sales, review, or store visit).</li>
     * <li>avatar-broadcast: Digital human broadcast (fixed single shot, broadcast, announcement, or template).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>creator-sales</p>
     */
    @NameInMap("SceneType")
    public String sceneType;

    /**
     * <p>The custom parameters. It is a JSON string and is returned as-is in query or callback results. Maximum length: 8,192 characters. System reserved words:</p>
     * <ul>
     * <li>NotifyAddress: the callback URL (must start with http(s)://, maximum length: 2,048 characters). The callback is triggered after the node reaches the desired state.</li>
     * <li>UserId: the UID of the actual resource ownership. If missing, it falls back to CallerUid.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>12374214127312673137132</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The list of user materials. It is a JSON array string and contains the following fields:</p>
     * <ul>
     * <li>MediaId: the media asset ID (images or videos uploaded to Wanjing Yike).</li>
     * <li>Type: the media type.</li>
     * <li>Action: the material usage method. Valid values: match (matches suitable clips from the video material based on the voiceover) and insert (inserts the video material before the CTA shot, which is intelligently analyzed after generating shots based on the voiceover, and is only valid for videos). Default value: match.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Type&quot;:&quot;video&quot;,&quot;MediaId&quot;:&quot;xxxxxxxx&quot;,&quot;Action&quot;:&quot;match&quot;}]</p>
     */
    @NameInMap("UserMaterials")
    public String userMaterials;

    /**
     * <p>Specifies whether to include subtitles. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("WithSubtitles")
    public Boolean withSubtitles;

    public static SubmitVideoCreativeGenerationJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoCreativeGenerationJobRequest self = new SubmitVideoCreativeGenerationJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoCreativeGenerationJobRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public SubmitVideoCreativeGenerationJobRequest setAvatarData(String avatarData) {
        this.avatarData = avatarData;
        return this;
    }
    public String getAvatarData() {
        return this.avatarData;
    }

    public SubmitVideoCreativeGenerationJobRequest setJobParams(String jobParams) {
        this.jobParams = jobParams;
        return this;
    }
    public String getJobParams() {
        return this.jobParams;
    }

    public SubmitVideoCreativeGenerationJobRequest setOutputLanguages(String outputLanguages) {
        this.outputLanguages = outputLanguages;
        return this;
    }
    public String getOutputLanguages() {
        return this.outputLanguages;
    }

    public SubmitVideoCreativeGenerationJobRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public SubmitVideoCreativeGenerationJobRequest setSceneType(String sceneType) {
        this.sceneType = sceneType;
        return this;
    }
    public String getSceneType() {
        return this.sceneType;
    }

    public SubmitVideoCreativeGenerationJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public SubmitVideoCreativeGenerationJobRequest setUserMaterials(String userMaterials) {
        this.userMaterials = userMaterials;
        return this;
    }
    public String getUserMaterials() {
        return this.userMaterials;
    }

    public SubmitVideoCreativeGenerationJobRequest setWithSubtitles(Boolean withSubtitles) {
        this.withSubtitles = withSubtitles;
        return this;
    }
    public Boolean getWithSubtitles() {
        return this.withSubtitles;
    }

}
