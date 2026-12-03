// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetSliderCaptchaPageResponseBody extends TeaModel {
    /**
     * <p>The predefined configurations for the custom slider page.</p>
     */
    @NameInMap("Configs")
    public GetSliderCaptchaPageResponseBodyConfigs configs;

    /**
     * <p>The custom slider configurations.</p>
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
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0AEDAF20-4DDF-4165-8750-47FF9C1929C9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of bound site IDs.</p>
     */
    @NameInMap("SiteIds")
    public java.util.List<Long> siteIds;

    public static GetSliderCaptchaPageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSliderCaptchaPageResponseBody self = new GetSliderCaptchaPageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSliderCaptchaPageResponseBody setConfigs(GetSliderCaptchaPageResponseBodyConfigs configs) {
        this.configs = configs;
        return this;
    }
    public GetSliderCaptchaPageResponseBodyConfigs getConfigs() {
        return this.configs;
    }

    public GetSliderCaptchaPageResponseBody setCustomContent(String customContent) {
        this.customContent = customContent;
        return this;
    }
    public String getCustomContent() {
        return this.customContent;
    }

    public GetSliderCaptchaPageResponseBody setForceLanguage(String forceLanguage) {
        this.forceLanguage = forceLanguage;
        return this;
    }
    public String getForceLanguage() {
        return this.forceLanguage;
    }

    public GetSliderCaptchaPageResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetSliderCaptchaPageResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetSliderCaptchaPageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSliderCaptchaPageResponseBody setSiteIds(java.util.List<Long> siteIds) {
        this.siteIds = siteIds;
        return this;
    }
    public java.util.List<Long> getSiteIds() {
        return this.siteIds;
    }

    public static class GetSliderCaptchaPageResponseBodyConfigsEn extends TeaModel {
        /**
         * <p>Specifies whether to display the footer.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to display the request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The color of the slider.</p>
         * 
         * <strong>example:</strong>
         * <p>#FFFFFF</p>
         */
        @NameInMap("SliderColor")
        public String sliderColor;

        /**
         * <p>The title.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetSliderCaptchaPageResponseBodyConfigsEn build(java.util.Map<String, ?> map) throws Exception {
            GetSliderCaptchaPageResponseBodyConfigsEn self = new GetSliderCaptchaPageResponseBodyConfigsEn();
            return TeaModel.build(map, self);
        }

        public GetSliderCaptchaPageResponseBodyConfigsEn setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public GetSliderCaptchaPageResponseBodyConfigsEn setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public GetSliderCaptchaPageResponseBodyConfigsEn setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public GetSliderCaptchaPageResponseBodyConfigsEn setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class GetSliderCaptchaPageResponseBodyConfigsZh extends TeaModel {
        /**
         * <p>Specifies whether to display the footer.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowFooter")
        public Boolean showFooter;

        /**
         * <p>Specifies whether to display the request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShowRequestId")
        public Boolean showRequestId;

        /**
         * <p>The color of the slider.</p>
         * 
         * <strong>example:</strong>
         * <p>#FFFFFF</p>
         */
        @NameInMap("SliderColor")
        public String sliderColor;

        /**
         * <p>The title.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetSliderCaptchaPageResponseBodyConfigsZh build(java.util.Map<String, ?> map) throws Exception {
            GetSliderCaptchaPageResponseBodyConfigsZh self = new GetSliderCaptchaPageResponseBodyConfigsZh();
            return TeaModel.build(map, self);
        }

        public GetSliderCaptchaPageResponseBodyConfigsZh setShowFooter(Boolean showFooter) {
            this.showFooter = showFooter;
            return this;
        }
        public Boolean getShowFooter() {
            return this.showFooter;
        }

        public GetSliderCaptchaPageResponseBodyConfigsZh setShowRequestId(Boolean showRequestId) {
            this.showRequestId = showRequestId;
            return this;
        }
        public Boolean getShowRequestId() {
            return this.showRequestId;
        }

        public GetSliderCaptchaPageResponseBodyConfigsZh setSliderColor(String sliderColor) {
            this.sliderColor = sliderColor;
            return this;
        }
        public String getSliderColor() {
            return this.sliderColor;
        }

        public GetSliderCaptchaPageResponseBodyConfigsZh setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class GetSliderCaptchaPageResponseBodyConfigs extends TeaModel {
        /**
         * <p>The predefined English style.</p>
         */
        @NameInMap("En")
        public GetSliderCaptchaPageResponseBodyConfigsEn en;

        /**
         * <p>The predefined Chinese style.</p>
         */
        @NameInMap("Zh")
        public GetSliderCaptchaPageResponseBodyConfigsZh zh;

        public static GetSliderCaptchaPageResponseBodyConfigs build(java.util.Map<String, ?> map) throws Exception {
            GetSliderCaptchaPageResponseBodyConfigs self = new GetSliderCaptchaPageResponseBodyConfigs();
            return TeaModel.build(map, self);
        }

        public GetSliderCaptchaPageResponseBodyConfigs setEn(GetSliderCaptchaPageResponseBodyConfigsEn en) {
            this.en = en;
            return this;
        }
        public GetSliderCaptchaPageResponseBodyConfigsEn getEn() {
            return this.en;
        }

        public GetSliderCaptchaPageResponseBodyConfigs setZh(GetSliderCaptchaPageResponseBodyConfigsZh zh) {
            this.zh = zh;
            return this;
        }
        public GetSliderCaptchaPageResponseBodyConfigsZh getZh() {
            return this.zh;
        }

    }

}
