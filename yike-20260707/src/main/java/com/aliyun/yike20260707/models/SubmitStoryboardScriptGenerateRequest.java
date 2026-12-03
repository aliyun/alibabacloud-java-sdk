// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardScriptGenerateRequest extends TeaModel {
    /**
     * <p>The virtual avatar.</p>
     * 
     * <strong>example:</strong>
     * <p>17813820e2f7***301</p>
     */
    @NameInMap("AvatarPortrait")
    public String avatarPortrait;

    /**
     * <p>The duration.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("DurationTargetSeconds")
    public String durationTargetSeconds;

    /**
     * <p>Specifies whether to enable the avatar.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableAvatar")
    public String enableAvatar;

    /**
     * <p>Specifies whether to completely replace the existing shots. This is a Boolean value. Default value: false. If this parameter is set to false and the existing shots are not empty, the request is rejected. If this parameter is set to true, the generated script completely replaces the shots[] array.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("OverwriteShots")
    public Boolean overwriteShots;

    /**
     * <p>The script generation parameters in JSON string format. Fields for the default policy include theme, sellingPoints (an array of selling points), shotCount (the expected number of shots), and styleOverride. If not specified, the system uses the storyboard metadata by default. Fields for the broadcast policy include TextType (the system rejects a value of 1. Version 1 only supports the voiceover script semantics, which is 2), TextContent (voiceover script text or an HTTP/HTTPS URL, up to 10,000 characters), SubjectAnchor, VisualComposition, and ShotlistSpec (whitelist: financial and creator-talk).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TextContent&quot;:&quot;Welcome to today&quot;s financial news briefing. xxx, that concludes today&quot;s financial news briefing. Thank you for watching.&quot;}</p>
     */
    @NameInMap("ScriptParams")
    public String scriptParams;

    /**
     * <p>The routing key for the script generation policy. If not specified, the default policy is used. Valid values: briefing-voiceover (news voiceover) and creator-talk (creator talk). Invalid values are rejected.</p>
     * 
     * <strong>example:</strong>
     * <p>briefing-voiceover</p>
     */
    @NameInMap("ScriptType")
    public String scriptType;

    /**
     * <p>The storyboard ID returned by CreateStoryboard.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    /**
     * <p>The text content entered by the user.</p>
     * 
     * <strong>example:</strong>
     * <p>script</p>
     */
    @NameInMap("TextContent")
    public String textContent;

    /**
     * <p>The text type.</p>
     * 
     * <strong>example:</strong>
     * <p>query</p>
     */
    @NameInMap("TextType")
    public String textType;

    /**
     * <p>The user materials.</p>
     * 
     * <strong>example:</strong>
     * <p>12312312***</p>
     */
    @NameInMap("UserMaterials")
    public String userMaterials;

    public static SubmitStoryboardScriptGenerateRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardScriptGenerateRequest self = new SubmitStoryboardScriptGenerateRequest();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardScriptGenerateRequest setAvatarPortrait(String avatarPortrait) {
        this.avatarPortrait = avatarPortrait;
        return this;
    }
    public String getAvatarPortrait() {
        return this.avatarPortrait;
    }

    public SubmitStoryboardScriptGenerateRequest setDurationTargetSeconds(String durationTargetSeconds) {
        this.durationTargetSeconds = durationTargetSeconds;
        return this;
    }
    public String getDurationTargetSeconds() {
        return this.durationTargetSeconds;
    }

    public SubmitStoryboardScriptGenerateRequest setEnableAvatar(String enableAvatar) {
        this.enableAvatar = enableAvatar;
        return this;
    }
    public String getEnableAvatar() {
        return this.enableAvatar;
    }

    public SubmitStoryboardScriptGenerateRequest setOverwriteShots(Boolean overwriteShots) {
        this.overwriteShots = overwriteShots;
        return this;
    }
    public Boolean getOverwriteShots() {
        return this.overwriteShots;
    }

    public SubmitStoryboardScriptGenerateRequest setScriptParams(String scriptParams) {
        this.scriptParams = scriptParams;
        return this;
    }
    public String getScriptParams() {
        return this.scriptParams;
    }

    public SubmitStoryboardScriptGenerateRequest setScriptType(String scriptType) {
        this.scriptType = scriptType;
        return this;
    }
    public String getScriptType() {
        return this.scriptType;
    }

    public SubmitStoryboardScriptGenerateRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public SubmitStoryboardScriptGenerateRequest setTextContent(String textContent) {
        this.textContent = textContent;
        return this;
    }
    public String getTextContent() {
        return this.textContent;
    }

    public SubmitStoryboardScriptGenerateRequest setTextType(String textType) {
        this.textType = textType;
        return this;
    }
    public String getTextType() {
        return this.textType;
    }

    public SubmitStoryboardScriptGenerateRequest setUserMaterials(String userMaterials) {
        this.userMaterials = userMaterials;
        return this;
    }
    public String getUserMaterials() {
        return this.userMaterials;
    }

}
