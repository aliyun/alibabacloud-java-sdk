// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class ListMmAppResponseBody extends TeaModel {
    @NameInMap("AppInfoList")
    public java.util.List<ListMmAppResponseBodyAppInfoList> appInfoList;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <strong>example:</strong>
     * <p>xxxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListMmAppResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMmAppResponseBody self = new ListMmAppResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMmAppResponseBody setAppInfoList(java.util.List<ListMmAppResponseBodyAppInfoList> appInfoList) {
        this.appInfoList = appInfoList;
        return this;
    }
    public java.util.List<ListMmAppResponseBodyAppInfoList> getAppInfoList() {
        return this.appInfoList;
    }

    public ListMmAppResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListMmAppResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListMmAppResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListMmAppResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListMmAppResponseBodyAppInfoListConversationConfig extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("AsrModel")
        public String asrModel;

        @NameInMap("OpenAsr")
        public Boolean openAsr;

        @NameInMap("OpenTts")
        public Boolean openTts;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("TtsModel")
        public String ttsModel;

        public static ListMmAppResponseBodyAppInfoListConversationConfig build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListConversationConfig self = new ListMmAppResponseBodyAppInfoListConversationConfig();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListConversationConfig setAsrModel(String asrModel) {
            this.asrModel = asrModel;
            return this;
        }
        public String getAsrModel() {
            return this.asrModel;
        }

        public ListMmAppResponseBodyAppInfoListConversationConfig setOpenAsr(Boolean openAsr) {
            this.openAsr = openAsr;
            return this;
        }
        public Boolean getOpenAsr() {
            return this.openAsr;
        }

        public ListMmAppResponseBodyAppInfoListConversationConfig setOpenTts(Boolean openTts) {
            this.openTts = openTts;
            return this;
        }
        public Boolean getOpenTts() {
            return this.openTts;
        }

        public ListMmAppResponseBodyAppInfoListConversationConfig setTtsModel(String ttsModel) {
            this.ttsModel = ttsModel;
            return this;
        }
        public String getTtsModel() {
            return this.ttsModel;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters extends TeaModel {
        @NameInMap("Properties")
        public java.util.Map<String, AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @NameInMap("Required")
        public String required;

        @NameInMap("Type")
        public String type;

        public static ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters self = new ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters setProperties(java.util.Map<String, AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue> getProperties() {
            return this.properties;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters setRequired(String required) {
            this.required = required;
            return this;
        }
        public String getRequired() {
            return this.required;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction extends TeaModel {
        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Parameters")
        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters parameters;

        public static ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction self = new ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction setParameters(ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunctionParameters getParameters() {
            return this.parameters;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling extends TeaModel {
        @NameInMap("Function")
        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction function;

        @NameInMap("Type")
        public String type;

        public static ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling self = new ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling setFunction(ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction function) {
            this.function = function;
            return this;
        }
        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCallingFunction getFunction() {
            return this.function;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigMcpServers extends TeaModel {
        @NameInMap("AllowedTools")
        public java.util.List<String> allowedTools;

        @NameInMap("Authorization")
        public String authorization;

        @NameInMap("Headers")
        public java.util.Map<String, String> headers;

        @NameInMap("ServerLabel")
        public String serverLabel;

        @NameInMap("ServerUrl")
        public String serverUrl;

        public static ListMmAppResponseBodyAppInfoListModelConfigMcpServers build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigMcpServers self = new ListMmAppResponseBodyAppInfoListModelConfigMcpServers();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigMcpServers setAllowedTools(java.util.List<String> allowedTools) {
            this.allowedTools = allowedTools;
            return this;
        }
        public java.util.List<String> getAllowedTools() {
            return this.allowedTools;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigMcpServers setAuthorization(String authorization) {
            this.authorization = authorization;
            return this;
        }
        public String getAuthorization() {
            return this.authorization;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigMcpServers setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigMcpServers setServerLabel(String serverLabel) {
            this.serverLabel = serverLabel;
            return this;
        }
        public String getServerLabel() {
            return this.serverLabel;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigMcpServers setServerUrl(String serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }
        public String getServerUrl() {
            return this.serverUrl;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams self = new ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams self = new ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMmAppResponseBodyAppInfoListModelConfig extends TeaModel {
        @NameInMap("AudioModel")
        public String audioModel;

        @NameInMap("EnableIntentRecognize")
        public Boolean enableIntentRecognize;

        @NameInMap("EnableTransition")
        public Boolean enableTransition;

        @NameInMap("FunctionCalling")
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling> functionCalling;

        /**
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("HistoryLimit")
        public String historyLimit;

        @NameInMap("IntentOnlySwitch")
        public Boolean intentOnlySwitch;

        @NameInMap("Language")
        public String language;

        @NameInMap("McpServers")
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigMcpServers> mcpServers;

        /**
         * <strong>example:</strong>
         * <p>MMH</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        @NameInMap("OpenFunctionCalling")
        public Boolean openFunctionCalling;

        @NameInMap("OpenMcp")
        public Boolean openMcp;

        @NameInMap("OpenMemory")
        public Boolean openMemory;

        @NameInMap("OpenWebSearch")
        public Boolean openWebSearch;

        @NameInMap("SearchModel")
        public String searchModel;

        @NameInMap("SearchStrategy")
        public String searchStrategy;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("TextModal")
        public String textModal;

        @NameInMap("UserPromptParams")
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams> userPromptParams;

        @NameInMap("UserQueryParams")
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams> userQueryParams;

        public static ListMmAppResponseBodyAppInfoListModelConfig build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoListModelConfig self = new ListMmAppResponseBodyAppInfoListModelConfig();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setAudioModel(String audioModel) {
            this.audioModel = audioModel;
            return this;
        }
        public String getAudioModel() {
            return this.audioModel;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setEnableIntentRecognize(Boolean enableIntentRecognize) {
            this.enableIntentRecognize = enableIntentRecognize;
            return this;
        }
        public Boolean getEnableIntentRecognize() {
            return this.enableIntentRecognize;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setEnableTransition(Boolean enableTransition) {
            this.enableTransition = enableTransition;
            return this;
        }
        public Boolean getEnableTransition() {
            return this.enableTransition;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setFunctionCalling(java.util.List<ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling> functionCalling) {
            this.functionCalling = functionCalling;
            return this;
        }
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigFunctionCalling> getFunctionCalling() {
            return this.functionCalling;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setHistoryLimit(String historyLimit) {
            this.historyLimit = historyLimit;
            return this;
        }
        public String getHistoryLimit() {
            return this.historyLimit;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setIntentOnlySwitch(Boolean intentOnlySwitch) {
            this.intentOnlySwitch = intentOnlySwitch;
            return this;
        }
        public Boolean getIntentOnlySwitch() {
            return this.intentOnlySwitch;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setMcpServers(java.util.List<ListMmAppResponseBodyAppInfoListModelConfigMcpServers> mcpServers) {
            this.mcpServers = mcpServers;
            return this;
        }
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigMcpServers> getMcpServers() {
            return this.mcpServers;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setOpenFunctionCalling(Boolean openFunctionCalling) {
            this.openFunctionCalling = openFunctionCalling;
            return this;
        }
        public Boolean getOpenFunctionCalling() {
            return this.openFunctionCalling;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setOpenMcp(Boolean openMcp) {
            this.openMcp = openMcp;
            return this;
        }
        public Boolean getOpenMcp() {
            return this.openMcp;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setOpenMemory(Boolean openMemory) {
            this.openMemory = openMemory;
            return this;
        }
        public Boolean getOpenMemory() {
            return this.openMemory;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setOpenWebSearch(Boolean openWebSearch) {
            this.openWebSearch = openWebSearch;
            return this;
        }
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setSearchModel(String searchModel) {
            this.searchModel = searchModel;
            return this;
        }
        public String getSearchModel() {
            return this.searchModel;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setSearchStrategy(String searchStrategy) {
            this.searchStrategy = searchStrategy;
            return this;
        }
        public String getSearchStrategy() {
            return this.searchStrategy;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setTextModal(String textModal) {
            this.textModal = textModal;
            return this;
        }
        public String getTextModal() {
            return this.textModal;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setUserPromptParams(java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams> userPromptParams) {
            this.userPromptParams = userPromptParams;
            return this;
        }
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

        public ListMmAppResponseBodyAppInfoListModelConfig setUserQueryParams(java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams> userQueryParams) {
            this.userQueryParams = userQueryParams;
            return this;
        }
        public java.util.List<ListMmAppResponseBodyAppInfoListModelConfigUserQueryParams> getUserQueryParams() {
            return this.userQueryParams;
        }

    }

    public static class ListMmAppResponseBodyAppInfoList extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>mm_xxxx</p>
         */
        @NameInMap("AppId")
        public String appId;

        /**
         * <strong>example:</strong>
         * <p>多模态</p>
         */
        @NameInMap("AppName")
        public String appName;

        @NameInMap("ConversationConfig")
        public ListMmAppResponseBodyAppInfoListConversationConfig conversationConfig;

        /**
         * <strong>example:</strong>
         * <p>454564</p>
         */
        @NameInMap("CreateUserId")
        public String createUserId;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("CreateUserName")
        public String createUserName;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        @NameInMap("ModelConfig")
        public ListMmAppResponseBodyAppInfoListModelConfig modelConfig;

        /**
         * <strong>example:</strong>
         * <p>56445</p>
         */
        @NameInMap("ModifyUserId")
        public String modifyUserId;

        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("ModifyUserName")
        public String modifyUserName;

        /**
         * <strong>example:</strong>
         * <p>提示词</p>
         */
        @NameInMap("Prompt")
        public String prompt;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PublishVersion")
        public Long publishVersion;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        public static ListMmAppResponseBodyAppInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListMmAppResponseBodyAppInfoList self = new ListMmAppResponseBodyAppInfoList();
            return TeaModel.build(map, self);
        }

        public ListMmAppResponseBodyAppInfoList setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public ListMmAppResponseBodyAppInfoList setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public ListMmAppResponseBodyAppInfoList setConversationConfig(ListMmAppResponseBodyAppInfoListConversationConfig conversationConfig) {
            this.conversationConfig = conversationConfig;
            return this;
        }
        public ListMmAppResponseBodyAppInfoListConversationConfig getConversationConfig() {
            return this.conversationConfig;
        }

        public ListMmAppResponseBodyAppInfoList setCreateUserId(String createUserId) {
            this.createUserId = createUserId;
            return this;
        }
        public String getCreateUserId() {
            return this.createUserId;
        }

        public ListMmAppResponseBodyAppInfoList setCreateUserName(String createUserName) {
            this.createUserName = createUserName;
            return this;
        }
        public String getCreateUserName() {
            return this.createUserName;
        }

        public ListMmAppResponseBodyAppInfoList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListMmAppResponseBodyAppInfoList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListMmAppResponseBodyAppInfoList setModelConfig(ListMmAppResponseBodyAppInfoListModelConfig modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }
        public ListMmAppResponseBodyAppInfoListModelConfig getModelConfig() {
            return this.modelConfig;
        }

        public ListMmAppResponseBodyAppInfoList setModifyUserId(String modifyUserId) {
            this.modifyUserId = modifyUserId;
            return this;
        }
        public String getModifyUserId() {
            return this.modifyUserId;
        }

        public ListMmAppResponseBodyAppInfoList setModifyUserName(String modifyUserName) {
            this.modifyUserName = modifyUserName;
            return this;
        }
        public String getModifyUserName() {
            return this.modifyUserName;
        }

        public ListMmAppResponseBodyAppInfoList setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public ListMmAppResponseBodyAppInfoList setPublishVersion(Long publishVersion) {
            this.publishVersion = publishVersion;
            return this;
        }
        public Long getPublishVersion() {
            return this.publishVersion;
        }

        public ListMmAppResponseBodyAppInfoList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

    }

}
