// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateSliderCaptchaPageRequest extends TeaModel {
    /**
     * <p>The predefined configurations for the custom slider page.</p>
     */
    @NameInMap("Configs")
    public CreateSliderCaptchaPageRequestConfigs configs;

    /**
     * <p>The custom slider configurations. The value is a JSON string.</p>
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
     * <p>The name of the custom slider page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The list of bound site IDs.</p>
     */
    @NameInMap("SiteIds")
    public java.util.List<Long> siteIds;

    public static CreateSliderCaptchaPageRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSliderCaptchaPageRequest self = new CreateSliderCaptchaPageRequest();
        return TeaModel.build(map, self);
    }

    public CreateSliderCaptchaPageRequest setConfigs(CreateSliderCaptchaPageRequestConfigs configs) {
        this.configs = configs;
        return this;
    }
    public CreateSliderCaptchaPageRequestConfigs getConfigs() {
        return this.configs;
    }

    public CreateSliderCaptchaPageRequest setCustomContent(String customContent) {
        this.customContent = customContent;
        return this;
    }
    public String getCustomContent() {
        return this.customContent;
    }

    public CreateSliderCaptchaPageRequest setForceLanguage(String forceLanguage) {
        this.forceLanguage = forceLanguage;
        return this;
    }
    public String getForceLanguage() {
        return this.forceLanguage;
    }

    public CreateSliderCaptchaPageRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateSliderCaptchaPageRequest setSiteIds(java.util.List<Long> siteIds) {
        this.siteIds = siteIds;
        return this;
    }
    public java.util.List<Long> getSiteIds() {
        return this.siteIds;
    }

    public static class CreateSliderCaptchaPageRequestConfigsEn extends TeaModel {
        /**
         * <p>Specifies whether to show the footer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to show the request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The color of the slider.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>#FFFFFF</p>
         */
        @NameInMap("SliderColor")
        public String sliderColor;

        /**
         * <p>The title.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Title")
        public String title;

        public static CreateSliderCaptchaPageRequestConfigsEn build(java.util.Map<String, ?> map) throws Exception {
            CreateSliderCaptchaPageRequestConfigsEn self = new CreateSliderCaptchaPageRequestConfigsEn();
            return TeaModel.build(map, self);
        }

        public CreateSliderCaptchaPageRequestConfigsEn setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public CreateSliderCaptchaPageRequestConfigsEn setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public CreateSliderCaptchaPageRequestConfigsEn setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public CreateSliderCaptchaPageRequestConfigsEn setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class CreateSliderCaptchaPageRequestConfigsZh extends TeaModel {
        /**
         * <p>Specifies whether to show the footer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to show the request ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The color of the slider.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>#FFFFFF</p>
         */
        @NameInMap("SliderColor")
        public String sliderColor;

        /**
         * <p>The title.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Title")
        public String title;

        public static CreateSliderCaptchaPageRequestConfigsZh build(java.util.Map<String, ?> map) throws Exception {
            CreateSliderCaptchaPageRequestConfigsZh self = new CreateSliderCaptchaPageRequestConfigsZh();
            return TeaModel.build(map, self);
        }

        public CreateSliderCaptchaPageRequestConfigsZh setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public CreateSliderCaptchaPageRequestConfigsZh setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public CreateSliderCaptchaPageRequestConfigsZh setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public CreateSliderCaptchaPageRequestConfigsZh setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class CreateSliderCaptchaPageRequestConfigs extends TeaModel {
        /**
         * <p>The predefined English style.</p>
         */
        @NameInMap("En")
        public CreateSliderCaptchaPageRequestConfigsEn en;

        /**
         * <p>The predefined Chinese style.</p>
         */
        @NameInMap("Zh")
        public CreateSliderCaptchaPageRequestConfigsZh zh;

        public static CreateSliderCaptchaPageRequestConfigs build(java.util.Map<String, ?> map) throws Exception {
            CreateSliderCaptchaPageRequestConfigs self = new CreateSliderCaptchaPageRequestConfigs();
            return TeaModel.build(map, self);
        }

        public CreateSliderCaptchaPageRequestConfigs setEn(CreateSliderCaptchaPageRequestConfigsEn en) {
            this.en = en;
            return this;
        }
        public CreateSliderCaptchaPageRequestConfigsEn getEn() {
            return this.en;
        }

        public CreateSliderCaptchaPageRequestConfigs setZh(CreateSliderCaptchaPageRequestConfigsZh zh) {
            this.zh = zh;
            return this;
        }
        public CreateSliderCaptchaPageRequestConfigsZh getZh() {
            return this.zh;
        }

    }

}
