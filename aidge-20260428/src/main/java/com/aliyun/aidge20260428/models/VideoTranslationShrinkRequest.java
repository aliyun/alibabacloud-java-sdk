// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class VideoTranslationShrinkRequest extends TeaModel {
    /**
     * <p>The font business code.</p>
     * 
     * <strong>example:</strong>
     * <p>BizCode</p>
     */
    @NameInMap("BizCode")
    public String bizCode;

    /**
     * <p>The list of translation capabilities. Valid values: speech and visual. You can select both. At least one capability must be specified. Duplicate values are not accepted.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Capabilities")
    public String capabilitiesShrink;

    /**
     * <p>Specifies whether to enable lip sync. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableLipSync")
    public Boolean enableLipSync;

    /**
     * <p>Specifies whether to enable the quality check for on-screen text processing. This parameter takes effect only when the Capabilities parameter includes visual and is explicitly set to true. If only speech is selected, this parameter is ignored. The system does not perform quality checks, return quality check fields, or report errors due to this parameter. Enabling the quality check may increase the waiting time. Do not enable it unless necessary. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableQualityCheck")
    public Boolean enableQualityCheck;

    /**
     * <p>Specifies whether to enable speech clarity enhancement. Default value: false. This parameter takes effect only when Capabilities includes speech.</p>
     */
    @NameInMap("EnhanceSpeechClarity")
    public Boolean enhanceSpeechClarity;

    /**
     * <p>Specifies whether to only erase on-screen text without translation. This parameter is valid only when the Capabilities parameter includes visual. Valid values:</p>
     * <ul>
     * <li>true: Erases only the on-screen text without translation.</li>
     * <li>false: Translates the on-screen text.
     * Default value: false.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EraseOnly")
    public Boolean eraseOnly;

    /**
     * <p>Specifies whether to erase brand logos. This parameter is valid only when the Capabilities parameter includes visual. Valid values:</p>
     * <ul>
     * <li>true: Erases brand logos.</li>
     * <li>false: Retains brand logos.
     * Default value: false. This parameter is independent of the EraseOnly parameter.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RemoveLogo")
    public Boolean removeLogo;

    /**
     * <p>The language of the original video (source language). For supported languages, see Language support.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("SourceLanguage")
    public String sourceLanguage;

    /**
     * <p>Specifies the subtitle processing mode. This parameter is valid only when the Capabilities parameter includes speech. Valid values:</p>
     * <ul>
     * <li>erase: Erases only the original subtitles.</li>
     * <li>replace: Replaces the original subtitles with translated subtitles. The original subtitles are erased and subtitles synchronized with the translated speech are added.</li>
     * <li>If this parameter is not specified, the original subtitles are not processed. The original subtitles are not erased and no new subtitles are added.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>replace</p>
     */
    @NameInMap("SubtitleMode")
    public String subtitleMode;

    /**
     * <p>Required when the Capabilities parameter includes speech. If only visual is included and EraseOnly is set to true, this parameter is optional and is ignored if provided. Required in all other cases.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("TargetLanguage")
    public String targetLanguage;

    /**
     * <p>The URL of the video (MP4/MOV, ≤ 200 MB).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://cdn.example.com/product-demo.mp4">https://cdn.example.com/product-demo.mp4</a></p>
     */
    @NameInMap("VideoUrl")
    public String videoUrl;

    public static VideoTranslationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        VideoTranslationShrinkRequest self = new VideoTranslationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public VideoTranslationShrinkRequest setBizCode(String bizCode) {
        this.bizCode = bizCode;
        return this;
    }
    public String getBizCode() {
        return this.bizCode;
    }

    public VideoTranslationShrinkRequest setCapabilitiesShrink(String capabilitiesShrink) {
        this.capabilitiesShrink = capabilitiesShrink;
        return this;
    }
    public String getCapabilitiesShrink() {
        return this.capabilitiesShrink;
    }

    public VideoTranslationShrinkRequest setEnableLipSync(Boolean enableLipSync) {
        this.enableLipSync = enableLipSync;
        return this;
    }
    public Boolean getEnableLipSync() {
        return this.enableLipSync;
    }

    public VideoTranslationShrinkRequest setEnableQualityCheck(Boolean enableQualityCheck) {
        this.enableQualityCheck = enableQualityCheck;
        return this;
    }
    public Boolean getEnableQualityCheck() {
        return this.enableQualityCheck;
    }

    public VideoTranslationShrinkRequest setEnhanceSpeechClarity(Boolean enhanceSpeechClarity) {
        this.enhanceSpeechClarity = enhanceSpeechClarity;
        return this;
    }
    public Boolean getEnhanceSpeechClarity() {
        return this.enhanceSpeechClarity;
    }

    public VideoTranslationShrinkRequest setEraseOnly(Boolean eraseOnly) {
        this.eraseOnly = eraseOnly;
        return this;
    }
    public Boolean getEraseOnly() {
        return this.eraseOnly;
    }

    public VideoTranslationShrinkRequest setRemoveLogo(Boolean removeLogo) {
        this.removeLogo = removeLogo;
        return this;
    }
    public Boolean getRemoveLogo() {
        return this.removeLogo;
    }

    public VideoTranslationShrinkRequest setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public VideoTranslationShrinkRequest setSubtitleMode(String subtitleMode) {
        this.subtitleMode = subtitleMode;
        return this;
    }
    public String getSubtitleMode() {
        return this.subtitleMode;
    }

    public VideoTranslationShrinkRequest setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public VideoTranslationShrinkRequest setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
        return this;
    }
    public String getVideoUrl() {
        return this.videoUrl;
    }

}
