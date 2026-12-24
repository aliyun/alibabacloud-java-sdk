// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class UpdateAppTranslateConfigShrinkRequest extends TeaModel {
    /**
     * <p>The business ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20250731233102000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The display mode of the frontend switcher. Valid values: floating (default), selector, and preset.</p>
     * 
     * <strong>example:</strong>
     * <p>floating</p>
     */
    @NameInMap("DisplayMode")
    public String displayMode;

    /**
     * <p>Specifies whether the translation feature is enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>Specifies whether to skip real-time translation when a crawler user agent is detected. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SkipBotTranslate")
    public Boolean skipBotTranslate;

    /**
     * <p>The standard code of the website source language, such as zh-CN. This parameter is required when translation is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("SourceLanguage")
    public String sourceLanguage;

    /**
     * <p>The list of standard codes for enabled target languages. This parameter is required when translation is enabled and must contain at least one item.</p>
     */
    @NameInMap("TargetLanguages")
    public String targetLanguagesShrink;

    /**
     * <p>The target DOM CSS selector when displayMode is set to selector.</p>
     * 
     * <strong>example:</strong>
     * <p>#lang-switch</p>
     */
    @NameInMap("TargetSelector")
    public String targetSelector;

    public static UpdateAppTranslateConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppTranslateConfigShrinkRequest self = new UpdateAppTranslateConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAppTranslateConfigShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public UpdateAppTranslateConfigShrinkRequest setDisplayMode(String displayMode) {
        this.displayMode = displayMode;
        return this;
    }
    public String getDisplayMode() {
        return this.displayMode;
    }

    public UpdateAppTranslateConfigShrinkRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateAppTranslateConfigShrinkRequest setSkipBotTranslate(Boolean skipBotTranslate) {
        this.skipBotTranslate = skipBotTranslate;
        return this;
    }
    public Boolean getSkipBotTranslate() {
        return this.skipBotTranslate;
    }

    public UpdateAppTranslateConfigShrinkRequest setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public UpdateAppTranslateConfigShrinkRequest setTargetLanguagesShrink(String targetLanguagesShrink) {
        this.targetLanguagesShrink = targetLanguagesShrink;
        return this;
    }
    public String getTargetLanguagesShrink() {
        return this.targetLanguagesShrink;
    }

    public UpdateAppTranslateConfigShrinkRequest setTargetSelector(String targetSelector) {
        this.targetSelector = targetSelector;
        return this;
    }
    public String getTargetSelector() {
        return this.targetSelector;
    }

}
