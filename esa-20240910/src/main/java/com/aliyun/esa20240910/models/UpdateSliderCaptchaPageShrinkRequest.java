// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateSliderCaptchaPageShrinkRequest extends TeaModel {
    /**
     * <p>The predefined configurations of the custom slider page.</p>
     */
    @NameInMap("Configs")
    public String configsShrink;

    /**
     * <p>The custom slider configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;language&quot;:&quot;ko&quot;,&quot;description&quot;:&quot;더 나은 경험을 위해 웹 페이지에 접속하기 전에 슬라이드하여 인증을 완료해 주세요.&quot;,&quot;captcha_color&quot;:&quot;#28870d&quot;,&quot;show_trace_id&quot;:true,&quot;show_footer&quot;:true,&quot;mandatory_lang&quot;:false}]</p>
     */
    @NameInMap("CustomContent")
    public String customContent;

    /**
     * <p>The forced language.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("ForceLanguage")
    public String forceLanguage;

    /**
     * <p>The ID of the custom slider page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50000001</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the custom slider page.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The IDs of the bound sites.</p>
     */
    @NameInMap("SiteIds")
    public String siteIdsShrink;

    public static UpdateSliderCaptchaPageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSliderCaptchaPageShrinkRequest self = new UpdateSliderCaptchaPageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSliderCaptchaPageShrinkRequest setConfigsShrink(String configsShrink) {
        this.configsShrink = configsShrink;
        return this;
    }
    public String getConfigsShrink() {
        return this.configsShrink;
    }

    public UpdateSliderCaptchaPageShrinkRequest setCustomContent(String customContent) {
        this.customContent = customContent;
        return this;
    }
    public String getCustomContent() {
        return this.customContent;
    }

    public UpdateSliderCaptchaPageShrinkRequest setForceLanguage(String forceLanguage) {
        this.forceLanguage = forceLanguage;
        return this;
    }
    public String getForceLanguage() {
        return this.forceLanguage;
    }

    public UpdateSliderCaptchaPageShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateSliderCaptchaPageShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateSliderCaptchaPageShrinkRequest setSiteIdsShrink(String siteIdsShrink) {
        this.siteIdsShrink = siteIdsShrink;
        return this;
    }
    public String getSiteIdsShrink() {
        return this.siteIdsShrink;
    }

}
