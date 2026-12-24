// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppTranslateConfigResponseBody extends TeaModel {
    /**
     * <p>The access denied details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Indicates whether retries are allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The application name.</p>
     * 
     * <strong>example:</strong>
     * <p>dewuApp</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code.</p>
     * 
     * <strong>example:</strong>
     * <p>ERROR-oo1</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message, which is used to replace <code>%s</code> in the <strong>ErrMessage</strong> response parameter.</p>
     * <blockquote>
     * <p>If <strong>ErrMessage</strong> returns <strong>The Value of Input Parameter %s is not valid</strong> and <strong>DynamicMessage</strong> returns <strong>DtsJobId</strong>, it indicates that the <strong>DtsJobId</strong> request parameter is invalid.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM_ERROR</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The error arguments returned.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("Module")
    public GetAppTranslateConfigResponseBodyModule module;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The exception message.</p>
     * 
     * <strong>example:</strong>
     * <p>System exception</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The reserved parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static GetAppTranslateConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAppTranslateConfigResponseBody self = new GetAppTranslateConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAppTranslateConfigResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetAppTranslateConfigResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public GetAppTranslateConfigResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public GetAppTranslateConfigResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public GetAppTranslateConfigResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public GetAppTranslateConfigResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public GetAppTranslateConfigResponseBody setModule(GetAppTranslateConfigResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GetAppTranslateConfigResponseBodyModule getModule() {
        return this.module;
    }

    public GetAppTranslateConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAppTranslateConfigResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public GetAppTranslateConfigResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public GetAppTranslateConfigResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class GetAppTranslateConfigResponseBodyModuleBilling extends TeaModel {
        /**
         * <p>The maximum number of languages. A value of null indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("MaxLanguageCount")
        public Integer maxLanguageCount;

        /**
         * <p>The billing mode. Valid values: None, PerLanguageInspiration, and PerToken.</p>
         * 
         * <strong>example:</strong>
         * <p>PerToken</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>Specifies whether actual charges apply to newly enabled and unlocked languages in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShouldCharge")
        public Boolean shouldCharge;

        /**
         * <p>The list of unlocked or exempted language codes.</p>
         */
        @NameInMap("UnlockedLanguages")
        public java.util.List<String> unlockedLanguages;

        public static GetAppTranslateConfigResponseBodyModuleBilling build(java.util.Map<String, ?> map) throws Exception {
            GetAppTranslateConfigResponseBodyModuleBilling self = new GetAppTranslateConfigResponseBodyModuleBilling();
            return TeaModel.build(map, self);
        }

        public GetAppTranslateConfigResponseBodyModuleBilling setMaxLanguageCount(Integer maxLanguageCount) {
            this.maxLanguageCount = maxLanguageCount;
            return this;
        }
        public Integer getMaxLanguageCount() {
            return this.maxLanguageCount;
        }

        public GetAppTranslateConfigResponseBodyModuleBilling setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetAppTranslateConfigResponseBodyModuleBilling setShouldCharge(Boolean shouldCharge) {
            this.shouldCharge = shouldCharge;
            return this;
        }
        public Boolean getShouldCharge() {
            return this.shouldCharge;
        }

        public GetAppTranslateConfigResponseBodyModuleBilling setUnlockedLanguages(java.util.List<String> unlockedLanguages) {
            this.unlockedLanguages = unlockedLanguages;
            return this;
        }
        public java.util.List<String> getUnlockedLanguages() {
            return this.unlockedLanguages;
        }

    }

    public static class GetAppTranslateConfigResponseBodyModuleLanguages extends TeaModel {
        /**
         * <p>The compatible legacy codes or aliases.</p>
         */
        @NameInMap("Aliases")
        public java.util.List<String> aliases;

        /**
         * <p>The standard BCP-47 language code.</p>
         * 
         * <strong>example:</strong>
         * <p>en-US</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The English name of the language.</p>
         * 
         * <strong>example:</strong>
         * <p>English</p>
         */
        @NameInMap("EnglishName")
        public String englishName;

        /**
         * <p>Indicates whether the language is commonly used.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCommon")
        public Boolean isCommon;

        /**
         * <p>The native name of the language.</p>
         * 
         * <strong>example:</strong>
         * <p>English</p>
         */
        @NameInMap("NativeName")
        public String nativeName;

        /**
         * <p>The Chinese name of the language.</p>
         * 
         * <strong>example:</strong>
         * <p>英语</p>
         */
        @NameInMap("ZhName")
        public String zhName;

        public static GetAppTranslateConfigResponseBodyModuleLanguages build(java.util.Map<String, ?> map) throws Exception {
            GetAppTranslateConfigResponseBodyModuleLanguages self = new GetAppTranslateConfigResponseBodyModuleLanguages();
            return TeaModel.build(map, self);
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setAliases(java.util.List<String> aliases) {
            this.aliases = aliases;
            return this;
        }
        public java.util.List<String> getAliases() {
            return this.aliases;
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setEnglishName(String englishName) {
            this.englishName = englishName;
            return this;
        }
        public String getEnglishName() {
            return this.englishName;
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setIsCommon(Boolean isCommon) {
            this.isCommon = isCommon;
            return this;
        }
        public Boolean getIsCommon() {
            return this.isCommon;
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setNativeName(String nativeName) {
            this.nativeName = nativeName;
            return this;
        }
        public String getNativeName() {
            return this.nativeName;
        }

        public GetAppTranslateConfigResponseBodyModuleLanguages setZhName(String zhName) {
            this.zhName = zhName;
            return this;
        }
        public String getZhName() {
            return this.zhName;
        }

    }

    public static class GetAppTranslateConfigResponseBodyModule extends TeaModel {
        /**
         * <p>The translation billing pre-check information.</p>
         */
        @NameInMap("Billing")
        public GetAppTranslateConfigResponseBodyModuleBilling billing;

        /**
         * <p>The display mode of the frontend switcher. Valid values: floating, selector, and preset.</p>
         * 
         * <strong>example:</strong>
         * <p>floating</p>
         */
        @NameInMap("DisplayMode")
        public String displayMode;

        /**
         * <p>Indicates whether the translation feature is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The catalog of supported languages.</p>
         */
        @NameInMap("Languages")
        public java.util.List<GetAppTranslateConfigResponseBodyModuleLanguages> languages;

        /**
         * <p>Specifies whether to skip real-time translation when a crawler user agent (UA) is matched.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SkipBotTranslate")
        public Boolean skipBotTranslate;

        /**
         * <p>The standard code of the website source language.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        @NameInMap("SourceLanguage")
        public String sourceLanguage;

        /**
         * <p>The list of standard codes for enabled target languages.</p>
         */
        @NameInMap("TargetLanguages")
        public java.util.List<String> targetLanguages;

        /**
         * <p>The target DOM CSS selector when the displayMode is set to selector.</p>
         * 
         * <strong>example:</strong>
         * <p>#lang-switch</p>
         */
        @NameInMap("TargetSelector")
        public String targetSelector;

        public static GetAppTranslateConfigResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GetAppTranslateConfigResponseBodyModule self = new GetAppTranslateConfigResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GetAppTranslateConfigResponseBodyModule setBilling(GetAppTranslateConfigResponseBodyModuleBilling billing) {
            this.billing = billing;
            return this;
        }
        public GetAppTranslateConfigResponseBodyModuleBilling getBilling() {
            return this.billing;
        }

        public GetAppTranslateConfigResponseBodyModule setDisplayMode(String displayMode) {
            this.displayMode = displayMode;
            return this;
        }
        public String getDisplayMode() {
            return this.displayMode;
        }

        public GetAppTranslateConfigResponseBodyModule setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetAppTranslateConfigResponseBodyModule setLanguages(java.util.List<GetAppTranslateConfigResponseBodyModuleLanguages> languages) {
            this.languages = languages;
            return this;
        }
        public java.util.List<GetAppTranslateConfigResponseBodyModuleLanguages> getLanguages() {
            return this.languages;
        }

        public GetAppTranslateConfigResponseBodyModule setSkipBotTranslate(Boolean skipBotTranslate) {
            this.skipBotTranslate = skipBotTranslate;
            return this;
        }
        public Boolean getSkipBotTranslate() {
            return this.skipBotTranslate;
        }

        public GetAppTranslateConfigResponseBodyModule setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
            return this;
        }
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public GetAppTranslateConfigResponseBodyModule setTargetLanguages(java.util.List<String> targetLanguages) {
            this.targetLanguages = targetLanguages;
            return this;
        }
        public java.util.List<String> getTargetLanguages() {
            return this.targetLanguages;
        }

        public GetAppTranslateConfigResponseBodyModule setTargetSelector(String targetSelector) {
            this.targetSelector = targetSelector;
            return this;
        }
        public String getTargetSelector() {
            return this.targetSelector;
        }

    }

}
