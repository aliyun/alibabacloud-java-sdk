// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateSliderCaptchaPageRequest extends TeaModel {
    /**
     * <p>The predefined configurations of the custom slider page.</p>
     */
    @NameInMap("Configs")
    public UpdateSliderCaptchaPageRequestConfigs configs;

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
    public java.util.List<Long> siteIds;

    public static UpdateSliderCaptchaPageRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSliderCaptchaPageRequest self = new UpdateSliderCaptchaPageRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSliderCaptchaPageRequest setConfigs(UpdateSliderCaptchaPageRequestConfigs configs) {
        this.configs = configs;
        return this;
    }
    public UpdateSliderCaptchaPageRequestConfigs getConfigs() {
        return this.configs;
    }

    public UpdateSliderCaptchaPageRequest setCustomContent(String customContent) {
        this.customContent = customContent;
        return this;
    }
    public String getCustomContent() {
        return this.customContent;
    }

    public UpdateSliderCaptchaPageRequest setForceLanguage(String forceLanguage) {
        this.forceLanguage = forceLanguage;
        return this;
    }
    public String getForceLanguage() {
        return this.forceLanguage;
    }

    public UpdateSliderCaptchaPageRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateSliderCaptchaPageRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateSliderCaptchaPageRequest setSiteIds(java.util.List<Long> siteIds) {
        this.siteIds = siteIds;
        return this;
    }
    public java.util.List<Long> getSiteIds() {
        return this.siteIds;
    }

    public static class UpdateSliderCaptchaPageRequestConfigsEn extends TeaModel {
        /**
         * <p>Specifies whether to display the footer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to display the request ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The slider color.</p>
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

        public static UpdateSliderCaptchaPageRequestConfigsEn build(java.util.Map<String, ?> map) throws Exception {
            UpdateSliderCaptchaPageRequestConfigsEn self = new UpdateSliderCaptchaPageRequestConfigsEn();
            return TeaModel.build(map, self);
        }

        public UpdateSliderCaptchaPageRequestConfigsEn setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public UpdateSliderCaptchaPageRequestConfigsEn setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public UpdateSliderCaptchaPageRequestConfigsEn setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public UpdateSliderCaptchaPageRequestConfigsEn setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class UpdateSliderCaptchaPageRequestConfigsZh extends TeaModel {
        /**
         * <p>Specifies whether to display the footer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to display the request ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The slider color.</p>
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

        public static UpdateSliderCaptchaPageRequestConfigsZh build(java.util.Map<String, ?> map) throws Exception {
            UpdateSliderCaptchaPageRequestConfigsZh self = new UpdateSliderCaptchaPageRequestConfigsZh();
            return TeaModel.build(map, self);
        }

        public UpdateSliderCaptchaPageRequestConfigsZh setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public UpdateSliderCaptchaPageRequestConfigsZh setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public UpdateSliderCaptchaPageRequestConfigsZh setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public UpdateSliderCaptchaPageRequestConfigsZh setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class UpdateSliderCaptchaPageRequestConfigs extends TeaModel {
        /**
         * <p>The predefined English style.</p>
         */
        @NameInMap("En")
        public UpdateSliderCaptchaPageRequestConfigsEn en;

        /**
         * <p>The predefined Chinese style.</p>
         */
        @NameInMap("Zh")
        public UpdateSliderCaptchaPageRequestConfigsZh zh;

        public static UpdateSliderCaptchaPageRequestConfigs build(java.util.Map<String, ?> map) throws Exception {
            UpdateSliderCaptchaPageRequestConfigs self = new UpdateSliderCaptchaPageRequestConfigs();
            return TeaModel.build(map, self);
        }

        public UpdateSliderCaptchaPageRequestConfigs setEn(UpdateSliderCaptchaPageRequestConfigsEn en) {
            this.en = en;
            return this;
        }
        public UpdateSliderCaptchaPageRequestConfigsEn getEn() {
            return this.en;
        }

        public UpdateSliderCaptchaPageRequestConfigs setZh(UpdateSliderCaptchaPageRequestConfigsZh zh) {
            this.zh = zh;
            return this;
        }
        public UpdateSliderCaptchaPageRequestConfigsZh getZh() {
            return this.zh;
        }

    }

}
