// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class CreateStoryboardRequest extends TeaModel {
    /**
     * <p>The aspect ratio. Valid values: 16:9, 9:16, 4:3, and 3:4. Other values are rejected. Default value: 9:16.</p>
     * 
     * <strong>example:</strong>
     * <p>9:16</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>The optional configuration parameters used when running a custom action.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;paramKey&quot;:&quot;bizDate&quot;,&quot;paramType&quot;:&quot;STRING&quot;,&quot;paramValue&quot;:&quot;20260418&quot;}]</p>
     */
    @NameInMap("CustomParams")
    public String customParams;

    /**
     * <p>The language. Default value: zh.
     * Supported languages: ar, de, en, es, fr, hi, id, ja, ko, ms, pt, ru, th, vi, yue, zh, and zh-tw.</p>
     * <ul>
     * <li>ar: Arabic</li>
     * <li>de: German</li>
     * <li>en: English</li>
     * <li>es: Spanish</li>
     * <li>fr: French</li>
     * <li>hi: Hindi</li>
     * <li>id: Indonesian</li>
     * <li>ja: Japanese</li>
     * <li>ko: Korean</li>
     * <li>ms: Malay</li>
     * <li>pt: Portuguese</li>
     * <li>ru: Russian</li>
     * <li>th: Thai</li>
     * <li>vi: Vietnamese</li>
     * <li>yue: Cantonese</li>
     * <li>zh: Chinese</li>
     * <li>zh-tw: Traditional Chinese</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The name of the storyboard. The name can be up to 64 characters in length. This parameter is optional and used only for display purposes.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The resolution. Valid values: 720P and 1080P. Default value: 1080P.</p>
     * 
     * <strong>example:</strong>
     * <p>720P</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The scenario type. This is a scenario semantic declaration at the same level as StoryboardType, which determines the engine type used for delivering shot natural language semantics. This parameter is required when StoryboardType is set to marketing. Valid values: briefing-voiceover (news voiceover broadcasting) and creator-sales-oneshot (influencer sales one-shot). For other StoryboardType values, the default value is the StoryboardType itself. If explicitly specified, the value must match the StoryboardType. Otherwise, the request is rejected.</p>
     * 
     * <strong>example:</strong>
     * <p>briefing-voiceover</p>
     */
    @NameInMap("ScriptType")
    public String scriptType;

    /**
     * <p>The URL used to download the script content.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://aiacs.comm/verify">http://aiacs.comm/verify</a>***</p>
     */
    @NameInMap("ScriptUrl")
    public String scriptUrl;

    /**
     * <p>The storyboard type. Valid values: marketing (marketing scenarios), shortDrama (short drama scenarios), and general (general scenarios).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>marketing</p>
     */
    @NameInMap("StoryboardType")
    public String storyboardType;

    /**
     * <p>The description of the visual style. The description can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Minimalist tech style with bright colors</p>
     */
    @NameInMap("Style")
    public String style;

    /**
     * <p>The custom parameters. The value must be a JSON-formatted string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;test&quot;: &quot;test123&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The video model.</p>
     * 
     * <strong>example:</strong>
     * <p>Wonder-Pro</p>
     */
    @NameInMap("VideoModel")
    public String videoModel;

    public static CreateStoryboardRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateStoryboardRequest self = new CreateStoryboardRequest();
        return TeaModel.build(map, self);
    }

    public CreateStoryboardRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public CreateStoryboardRequest setCustomParams(String customParams) {
        this.customParams = customParams;
        return this;
    }
    public String getCustomParams() {
        return this.customParams;
    }

    public CreateStoryboardRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public CreateStoryboardRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateStoryboardRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public CreateStoryboardRequest setScriptType(String scriptType) {
        this.scriptType = scriptType;
        return this;
    }
    public String getScriptType() {
        return this.scriptType;
    }

    public CreateStoryboardRequest setScriptUrl(String scriptUrl) {
        this.scriptUrl = scriptUrl;
        return this;
    }
    public String getScriptUrl() {
        return this.scriptUrl;
    }

    public CreateStoryboardRequest setStoryboardType(String storyboardType) {
        this.storyboardType = storyboardType;
        return this;
    }
    public String getStoryboardType() {
        return this.storyboardType;
    }

    public CreateStoryboardRequest setStyle(String style) {
        this.style = style;
        return this;
    }
    public String getStyle() {
        return this.style;
    }

    public CreateStoryboardRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public CreateStoryboardRequest setVideoModel(String videoModel) {
        this.videoModel = videoModel;
        return this;
    }
    public String getVideoModel() {
        return this.videoModel;
    }

}
