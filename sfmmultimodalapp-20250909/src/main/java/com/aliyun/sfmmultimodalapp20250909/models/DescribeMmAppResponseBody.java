// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class DescribeMmAppResponseBody extends TeaModel {
    @NameInMap("AppConfig")
    public DescribeMmAppResponseBodyAppConfig appConfig;

    /**
     * <strong>example:</strong>
     * <p>mm_xxxx</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <strong>example:</strong>
     * <p>多模态应用xxxx</p>
     */
    @NameInMap("AppName")
    public String appName;

    @NameInMap("BindingConfig")
    public DescribeMmAppResponseBodyBindingConfig bindingConfig;

    @NameInMap("ConversationConfig")
    public DescribeMmAppResponseBodyConversationConfig conversationConfig;

    /**
     * <strong>example:</strong>
     * <p>243433</p>
     */
    @NameInMap("CreateUserId")
    public String createUserId;

    /**
     * <strong>example:</strong>
     * <p>xxxx</p>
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
    public DescribeMmAppResponseBodyModelConfig modelConfig;

    /**
     * <strong>example:</strong>
     * <p>56673435</p>
     */
    @NameInMap("ModifyUserId")
    public String modifyUserId;

    /**
     * <strong>example:</strong>
     * <p>xxxx</p>
     */
    @NameInMap("ModifyUserName")
    public String modifyUserName;

    /**
     * <strong>example:</strong>
     * <p>提示词xxxx</p>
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
     * <p>xxxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public String status;

    public static DescribeMmAppResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeMmAppResponseBody self = new DescribeMmAppResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeMmAppResponseBody setAppConfig(DescribeMmAppResponseBodyAppConfig appConfig) {
        this.appConfig = appConfig;
        return this;
    }
    public DescribeMmAppResponseBodyAppConfig getAppConfig() {
        return this.appConfig;
    }

    public DescribeMmAppResponseBody setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public DescribeMmAppResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public DescribeMmAppResponseBody setBindingConfig(DescribeMmAppResponseBodyBindingConfig bindingConfig) {
        this.bindingConfig = bindingConfig;
        return this;
    }
    public DescribeMmAppResponseBodyBindingConfig getBindingConfig() {
        return this.bindingConfig;
    }

    public DescribeMmAppResponseBody setConversationConfig(DescribeMmAppResponseBodyConversationConfig conversationConfig) {
        this.conversationConfig = conversationConfig;
        return this;
    }
    public DescribeMmAppResponseBodyConversationConfig getConversationConfig() {
        return this.conversationConfig;
    }

    public DescribeMmAppResponseBody setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
        return this;
    }
    public String getCreateUserId() {
        return this.createUserId;
    }

    public DescribeMmAppResponseBody setCreateUserName(String createUserName) {
        this.createUserName = createUserName;
        return this;
    }
    public String getCreateUserName() {
        return this.createUserName;
    }

    public DescribeMmAppResponseBody setGmtCreate(String gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public DescribeMmAppResponseBody setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public DescribeMmAppResponseBody setModelConfig(DescribeMmAppResponseBodyModelConfig modelConfig) {
        this.modelConfig = modelConfig;
        return this;
    }
    public DescribeMmAppResponseBodyModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public DescribeMmAppResponseBody setModifyUserId(String modifyUserId) {
        this.modifyUserId = modifyUserId;
        return this;
    }
    public String getModifyUserId() {
        return this.modifyUserId;
    }

    public DescribeMmAppResponseBody setModifyUserName(String modifyUserName) {
        this.modifyUserName = modifyUserName;
        return this;
    }
    public String getModifyUserName() {
        return this.modifyUserName;
    }

    public DescribeMmAppResponseBody setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public DescribeMmAppResponseBody setPublishVersion(Long publishVersion) {
        this.publishVersion = publishVersion;
        return this;
    }
    public Long getPublishVersion() {
        return this.publishVersion;
    }

    public DescribeMmAppResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeMmAppResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public static class DescribeMmAppResponseBodyAppConfig extends TeaModel {
        @NameInMap("EnableTransition")
        public Boolean enableTransition;

        public static DescribeMmAppResponseBodyAppConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyAppConfig self = new DescribeMmAppResponseBodyAppConfig();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyAppConfig setEnableTransition(Boolean enableTransition) {
            this.enableTransition = enableTransition;
            return this;
        }
        public Boolean getEnableTransition() {
            return this.enableTransition;
        }

    }

    public static class DescribeMmAppResponseBodyBindingConfigCommands extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("DomainCode")
        public String domainCode;

        @NameInMap("Tools")
        public java.util.List<String> tools;

        /**
         * <strong>example:</strong>
         * <p>BAILIAN</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeMmAppResponseBodyBindingConfigCommands build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyBindingConfigCommands self = new DescribeMmAppResponseBodyBindingConfigCommands();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyBindingConfigCommands setDomainCode(String domainCode) {
            this.domainCode = domainCode;
            return this;
        }
        public String getDomainCode() {
            return this.domainCode;
        }

        public DescribeMmAppResponseBodyBindingConfigCommands setTools(java.util.List<String> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<String> getTools() {
            return this.tools;
        }

        public DescribeMmAppResponseBodyBindingConfigCommands setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeMmAppResponseBodyBindingConfigMcps extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("Code")
        public String code;

        @NameInMap("ToolList")
        public java.util.List<String> toolList;

        public static DescribeMmAppResponseBodyBindingConfigMcps build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyBindingConfigMcps self = new DescribeMmAppResponseBodyBindingConfigMcps();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyBindingConfigMcps setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DescribeMmAppResponseBodyBindingConfigMcps setToolList(java.util.List<String> toolList) {
            this.toolList = toolList;
            return this;
        }
        public java.util.List<String> getToolList() {
            return this.toolList;
        }

    }

    public static class DescribeMmAppResponseBodyBindingConfigRagConfig extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableSearch")
        public String enableSearch;

        @NameInMap("KnowledgeBaseCodeList")
        public java.util.List<String> knowledgeBaseCodeList;

        /**
         * <strong>example:</strong>
         * <p>top_k</p>
         */
        @NameInMap("PromptStrategy")
        public String promptStrategy;

        @NameInMap("RankWeights")
        public java.util.Map<String, Double> rankWeights;

        /**
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("RetrieveMaxLength")
        public Integer retrieveMaxLength;

        /**
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TopK")
        public Integer topK;

        public static DescribeMmAppResponseBodyBindingConfigRagConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyBindingConfigRagConfig self = new DescribeMmAppResponseBodyBindingConfigRagConfig();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setEnableSearch(String enableSearch) {
            this.enableSearch = enableSearch;
            return this;
        }
        public String getEnableSearch() {
            return this.enableSearch;
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setKnowledgeBaseCodeList(java.util.List<String> knowledgeBaseCodeList) {
            this.knowledgeBaseCodeList = knowledgeBaseCodeList;
            return this;
        }
        public java.util.List<String> getKnowledgeBaseCodeList() {
            return this.knowledgeBaseCodeList;
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setPromptStrategy(String promptStrategy) {
            this.promptStrategy = promptStrategy;
            return this;
        }
        public String getPromptStrategy() {
            return this.promptStrategy;
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setRankWeights(java.util.Map<String, Double> rankWeights) {
            this.rankWeights = rankWeights;
            return this;
        }
        public java.util.Map<String, Double> getRankWeights() {
            return this.rankWeights;
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setRetrieveMaxLength(Integer retrieveMaxLength) {
            this.retrieveMaxLength = retrieveMaxLength;
            return this;
        }
        public Integer getRetrieveMaxLength() {
            return this.retrieveMaxLength;
        }

        public DescribeMmAppResponseBodyBindingConfigRagConfig setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

    }

    public static class DescribeMmAppResponseBodyBindingConfig extends TeaModel {
        @NameInMap("Commands")
        public java.util.List<DescribeMmAppResponseBodyBindingConfigCommands> commands;

        @NameInMap("Mcps")
        public java.util.List<DescribeMmAppResponseBodyBindingConfigMcps> mcps;

        @NameInMap("RagConfig")
        public DescribeMmAppResponseBodyBindingConfigRagConfig ragConfig;

        public static DescribeMmAppResponseBodyBindingConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyBindingConfig self = new DescribeMmAppResponseBodyBindingConfig();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyBindingConfig setCommands(java.util.List<DescribeMmAppResponseBodyBindingConfigCommands> commands) {
            this.commands = commands;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyBindingConfigCommands> getCommands() {
            return this.commands;
        }

        public DescribeMmAppResponseBodyBindingConfig setMcps(java.util.List<DescribeMmAppResponseBodyBindingConfigMcps> mcps) {
            this.mcps = mcps;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyBindingConfigMcps> getMcps() {
            return this.mcps;
        }

        public DescribeMmAppResponseBodyBindingConfig setRagConfig(DescribeMmAppResponseBodyBindingConfigRagConfig ragConfig) {
            this.ragConfig = ragConfig;
            return this;
        }
        public DescribeMmAppResponseBodyBindingConfigRagConfig getRagConfig() {
            return this.ragConfig;
        }

    }

    public static class DescribeMmAppResponseBodyConversationConfig extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>xxxx</p>
         */
        @NameInMap("AsrModel")
        public String asrModel;

        @NameInMap("OpenAsr")
        public Boolean openAsr;

        @NameInMap("OpenTts")
        public Boolean openTts;

        /**
         * <strong>example:</strong>
         * <p>xxxx</p>
         */
        @NameInMap("TtsModel")
        public String ttsModel;

        public static DescribeMmAppResponseBodyConversationConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyConversationConfig self = new DescribeMmAppResponseBodyConversationConfig();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyConversationConfig setAsrModel(String asrModel) {
            this.asrModel = asrModel;
            return this;
        }
        public String getAsrModel() {
            return this.asrModel;
        }

        public DescribeMmAppResponseBodyConversationConfig setOpenAsr(Boolean openAsr) {
            this.openAsr = openAsr;
            return this;
        }
        public Boolean getOpenAsr() {
            return this.openAsr;
        }

        public DescribeMmAppResponseBodyConversationConfig setOpenTts(Boolean openTts) {
            this.openTts = openTts;
            return this;
        }
        public Boolean getOpenTts() {
            return this.openTts;
        }

        public DescribeMmAppResponseBodyConversationConfig setTtsModel(String ttsModel) {
            this.ttsModel = ttsModel;
            return this;
        }
        public String getTtsModel() {
            return this.ttsModel;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters extends TeaModel {
        @NameInMap("Properties")
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @NameInMap("Required")
        public java.util.List<String> required;

        @NameInMap("Type")
        public String type;

        public static DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters self = new DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters setProperties(java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> getProperties() {
            return this.properties;
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters setRequired(java.util.List<String> required) {
            this.required = required;
            return this;
        }
        public java.util.List<String> getRequired() {
            return this.required;
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigFunctionCallingFunction extends TeaModel {
        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Parameters")
        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters parameters;

        public static DescribeMmAppResponseBodyModelConfigFunctionCallingFunction build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigFunctionCallingFunction self = new DescribeMmAppResponseBodyModelConfigFunctionCallingFunction();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunction setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunction setParameters(DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunctionParameters getParameters() {
            return this.parameters;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigFunctionCalling extends TeaModel {
        @NameInMap("Function")
        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunction function;

        @NameInMap("Type")
        public String type;

        public static DescribeMmAppResponseBodyModelConfigFunctionCalling build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigFunctionCalling self = new DescribeMmAppResponseBodyModelConfigFunctionCalling();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCalling setFunction(DescribeMmAppResponseBodyModelConfigFunctionCallingFunction function) {
            this.function = function;
            return this;
        }
        public DescribeMmAppResponseBodyModelConfigFunctionCallingFunction getFunction() {
            return this.function;
        }

        public DescribeMmAppResponseBodyModelConfigFunctionCalling setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigMcpServers extends TeaModel {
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

        public static DescribeMmAppResponseBodyModelConfigMcpServers build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigMcpServers self = new DescribeMmAppResponseBodyModelConfigMcpServers();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigMcpServers setAllowedTools(java.util.List<String> allowedTools) {
            this.allowedTools = allowedTools;
            return this;
        }
        public java.util.List<String> getAllowedTools() {
            return this.allowedTools;
        }

        public DescribeMmAppResponseBodyModelConfigMcpServers setAuthorization(String authorization) {
            this.authorization = authorization;
            return this;
        }
        public String getAuthorization() {
            return this.authorization;
        }

        public DescribeMmAppResponseBodyModelConfigMcpServers setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public DescribeMmAppResponseBodyModelConfigMcpServers setServerLabel(String serverLabel) {
            this.serverLabel = serverLabel;
            return this;
        }
        public String getServerLabel() {
            return this.serverLabel;
        }

        public DescribeMmAppResponseBodyModelConfigMcpServers setServerUrl(String serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }
        public String getServerUrl() {
            return this.serverUrl;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigUserPromptParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static DescribeMmAppResponseBodyModelConfigUserPromptParams build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigUserPromptParams self = new DescribeMmAppResponseBodyModelConfigUserPromptParams();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigUserPromptParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public DescribeMmAppResponseBodyModelConfigUserPromptParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeMmAppResponseBodyModelConfigUserPromptParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeMmAppResponseBodyModelConfigUserPromptParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfigUserQueryParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static DescribeMmAppResponseBodyModelConfigUserQueryParams build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfigUserQueryParams self = new DescribeMmAppResponseBodyModelConfigUserQueryParams();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfigUserQueryParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public DescribeMmAppResponseBodyModelConfigUserQueryParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeMmAppResponseBodyModelConfigUserQueryParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeMmAppResponseBodyModelConfigUserQueryParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeMmAppResponseBodyModelConfig extends TeaModel {
        @NameInMap("AudioModel")
        public String audioModel;

        @NameInMap("EnableIntentRecognize")
        public Boolean enableIntentRecognize;

        @NameInMap("EnableTransition")
        public Boolean enableTransition;

        @NameInMap("FunctionCalling")
        public java.util.List<DescribeMmAppResponseBodyModelConfigFunctionCalling> functionCalling;

        /**
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("HistoryLimit")
        public Integer historyLimit;

        @NameInMap("IntentOnlySwitch")
        public Boolean intentOnlySwitch;

        @NameInMap("Language")
        public String language;

        @NameInMap("McpServers")
        public java.util.List<DescribeMmAppResponseBodyModelConfigMcpServers> mcpServers;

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
         * <p>xxxx</p>
         */
        @NameInMap("TextModal")
        public String textModal;

        @NameInMap("UserPromptParams")
        public java.util.List<DescribeMmAppResponseBodyModelConfigUserPromptParams> userPromptParams;

        @NameInMap("UserQueryParams")
        public java.util.List<DescribeMmAppResponseBodyModelConfigUserQueryParams> userQueryParams;

        public static DescribeMmAppResponseBodyModelConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeMmAppResponseBodyModelConfig self = new DescribeMmAppResponseBodyModelConfig();
            return TeaModel.build(map, self);
        }

        public DescribeMmAppResponseBodyModelConfig setAudioModel(String audioModel) {
            this.audioModel = audioModel;
            return this;
        }
        public String getAudioModel() {
            return this.audioModel;
        }

        public DescribeMmAppResponseBodyModelConfig setEnableIntentRecognize(Boolean enableIntentRecognize) {
            this.enableIntentRecognize = enableIntentRecognize;
            return this;
        }
        public Boolean getEnableIntentRecognize() {
            return this.enableIntentRecognize;
        }

        public DescribeMmAppResponseBodyModelConfig setEnableTransition(Boolean enableTransition) {
            this.enableTransition = enableTransition;
            return this;
        }
        public Boolean getEnableTransition() {
            return this.enableTransition;
        }

        public DescribeMmAppResponseBodyModelConfig setFunctionCalling(java.util.List<DescribeMmAppResponseBodyModelConfigFunctionCalling> functionCalling) {
            this.functionCalling = functionCalling;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyModelConfigFunctionCalling> getFunctionCalling() {
            return this.functionCalling;
        }

        public DescribeMmAppResponseBodyModelConfig setHistoryLimit(Integer historyLimit) {
            this.historyLimit = historyLimit;
            return this;
        }
        public Integer getHistoryLimit() {
            return this.historyLimit;
        }

        public DescribeMmAppResponseBodyModelConfig setIntentOnlySwitch(Boolean intentOnlySwitch) {
            this.intentOnlySwitch = intentOnlySwitch;
            return this;
        }
        public Boolean getIntentOnlySwitch() {
            return this.intentOnlySwitch;
        }

        public DescribeMmAppResponseBodyModelConfig setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public DescribeMmAppResponseBodyModelConfig setMcpServers(java.util.List<DescribeMmAppResponseBodyModelConfigMcpServers> mcpServers) {
            this.mcpServers = mcpServers;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyModelConfigMcpServers> getMcpServers() {
            return this.mcpServers;
        }

        public DescribeMmAppResponseBodyModelConfig setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public DescribeMmAppResponseBodyModelConfig setOpenFunctionCalling(Boolean openFunctionCalling) {
            this.openFunctionCalling = openFunctionCalling;
            return this;
        }
        public Boolean getOpenFunctionCalling() {
            return this.openFunctionCalling;
        }

        public DescribeMmAppResponseBodyModelConfig setOpenMcp(Boolean openMcp) {
            this.openMcp = openMcp;
            return this;
        }
        public Boolean getOpenMcp() {
            return this.openMcp;
        }

        public DescribeMmAppResponseBodyModelConfig setOpenMemory(Boolean openMemory) {
            this.openMemory = openMemory;
            return this;
        }
        public Boolean getOpenMemory() {
            return this.openMemory;
        }

        public DescribeMmAppResponseBodyModelConfig setOpenWebSearch(Boolean openWebSearch) {
            this.openWebSearch = openWebSearch;
            return this;
        }
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        public DescribeMmAppResponseBodyModelConfig setSearchModel(String searchModel) {
            this.searchModel = searchModel;
            return this;
        }
        public String getSearchModel() {
            return this.searchModel;
        }

        public DescribeMmAppResponseBodyModelConfig setSearchStrategy(String searchStrategy) {
            this.searchStrategy = searchStrategy;
            return this;
        }
        public String getSearchStrategy() {
            return this.searchStrategy;
        }

        public DescribeMmAppResponseBodyModelConfig setTextModal(String textModal) {
            this.textModal = textModal;
            return this;
        }
        public String getTextModal() {
            return this.textModal;
        }

        public DescribeMmAppResponseBodyModelConfig setUserPromptParams(java.util.List<DescribeMmAppResponseBodyModelConfigUserPromptParams> userPromptParams) {
            this.userPromptParams = userPromptParams;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyModelConfigUserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

        public DescribeMmAppResponseBodyModelConfig setUserQueryParams(java.util.List<DescribeMmAppResponseBodyModelConfigUserQueryParams> userQueryParams) {
            this.userQueryParams = userQueryParams;
            return this;
        }
        public java.util.List<DescribeMmAppResponseBodyModelConfigUserQueryParams> getUserQueryParams() {
            return this.userQueryParams;
        }

    }

}
