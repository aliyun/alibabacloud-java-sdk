// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class CreateAudioAppRequest extends TeaModel {
    @NameInMap("AppName")
    public String appName;

    @NameInMap("ModelConfig")
    public CreateAudioAppRequestModelConfig modelConfig;

    @NameInMap("Prompt")
    public String prompt;

    /**
     * <strong>example:</strong>
     * <p>llm-xxx</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateAudioAppRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAudioAppRequest self = new CreateAudioAppRequest();
        return TeaModel.build(map, self);
    }

    public CreateAudioAppRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public CreateAudioAppRequest setModelConfig(CreateAudioAppRequestModelConfig modelConfig) {
        this.modelConfig = modelConfig;
        return this;
    }
    public CreateAudioAppRequestModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public CreateAudioAppRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public CreateAudioAppRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters extends TeaModel {
        @NameInMap("Properties")
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @NameInMap("Required")
        public java.util.List<String> required;

        public static CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters self = new CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters setProperties(java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> getProperties() {
            return this.properties;
        }

        public CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters setRequired(java.util.List<String> required) {
            this.required = required;
            return this;
        }
        public java.util.List<String> getRequired() {
            return this.required;
        }

    }

    public static class CreateAudioAppRequestModelConfigFunctionCallingFunction extends TeaModel {
        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Parameters")
        public CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters parameters;

        public static CreateAudioAppRequestModelConfigFunctionCallingFunction build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfigFunctionCallingFunction self = new CreateAudioAppRequestModelConfigFunctionCallingFunction();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfigFunctionCallingFunction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateAudioAppRequestModelConfigFunctionCallingFunction setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateAudioAppRequestModelConfigFunctionCallingFunction setParameters(CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public CreateAudioAppRequestModelConfigFunctionCallingFunctionParameters getParameters() {
            return this.parameters;
        }

    }

    public static class CreateAudioAppRequestModelConfigFunctionCalling extends TeaModel {
        @NameInMap("Function")
        public CreateAudioAppRequestModelConfigFunctionCallingFunction function;

        public static CreateAudioAppRequestModelConfigFunctionCalling build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfigFunctionCalling self = new CreateAudioAppRequestModelConfigFunctionCalling();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfigFunctionCalling setFunction(CreateAudioAppRequestModelConfigFunctionCallingFunction function) {
            this.function = function;
            return this;
        }
        public CreateAudioAppRequestModelConfigFunctionCallingFunction getFunction() {
            return this.function;
        }

    }

    public static class CreateAudioAppRequestModelConfigMcpServers extends TeaModel {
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

        public static CreateAudioAppRequestModelConfigMcpServers build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfigMcpServers self = new CreateAudioAppRequestModelConfigMcpServers();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfigMcpServers setAllowedTools(java.util.List<String> allowedTools) {
            this.allowedTools = allowedTools;
            return this;
        }
        public java.util.List<String> getAllowedTools() {
            return this.allowedTools;
        }

        public CreateAudioAppRequestModelConfigMcpServers setAuthorization(String authorization) {
            this.authorization = authorization;
            return this;
        }
        public String getAuthorization() {
            return this.authorization;
        }

        public CreateAudioAppRequestModelConfigMcpServers setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateAudioAppRequestModelConfigMcpServers setServerLabel(String serverLabel) {
            this.serverLabel = serverLabel;
            return this;
        }
        public String getServerLabel() {
            return this.serverLabel;
        }

        public CreateAudioAppRequestModelConfigMcpServers setServerUrl(String serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }
        public String getServerUrl() {
            return this.serverUrl;
        }

    }

    public static class CreateAudioAppRequestModelConfigUserPromptParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static CreateAudioAppRequestModelConfigUserPromptParams build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfigUserPromptParams self = new CreateAudioAppRequestModelConfigUserPromptParams();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfigUserPromptParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public CreateAudioAppRequestModelConfigUserPromptParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateAudioAppRequestModelConfigUserPromptParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateAudioAppRequestModelConfigUserPromptParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateAudioAppRequestModelConfig extends TeaModel {
        @NameInMap("AudioModel")
        public String audioModel;

        @NameInMap("FunctionCalling")
        public java.util.List<CreateAudioAppRequestModelConfigFunctionCalling> functionCalling;

        @NameInMap("HistoryLimit")
        public Integer historyLimit;

        @NameInMap("Language")
        public String language;

        @NameInMap("McpServers")
        public java.util.List<CreateAudioAppRequestModelConfigMcpServers> mcpServers;

        @NameInMap("OpenFunctionCalling")
        public Boolean openFunctionCalling;

        @NameInMap("OpenMcp")
        public Boolean openMcp;

        @NameInMap("OpenWebSearch")
        public Boolean openWebSearch;

        @NameInMap("UserPromptParams")
        public java.util.List<CreateAudioAppRequestModelConfigUserPromptParams> userPromptParams;

        public static CreateAudioAppRequestModelConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateAudioAppRequestModelConfig self = new CreateAudioAppRequestModelConfig();
            return TeaModel.build(map, self);
        }

        public CreateAudioAppRequestModelConfig setAudioModel(String audioModel) {
            this.audioModel = audioModel;
            return this;
        }
        public String getAudioModel() {
            return this.audioModel;
        }

        public CreateAudioAppRequestModelConfig setFunctionCalling(java.util.List<CreateAudioAppRequestModelConfigFunctionCalling> functionCalling) {
            this.functionCalling = functionCalling;
            return this;
        }
        public java.util.List<CreateAudioAppRequestModelConfigFunctionCalling> getFunctionCalling() {
            return this.functionCalling;
        }

        public CreateAudioAppRequestModelConfig setHistoryLimit(Integer historyLimit) {
            this.historyLimit = historyLimit;
            return this;
        }
        public Integer getHistoryLimit() {
            return this.historyLimit;
        }

        public CreateAudioAppRequestModelConfig setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public CreateAudioAppRequestModelConfig setMcpServers(java.util.List<CreateAudioAppRequestModelConfigMcpServers> mcpServers) {
            this.mcpServers = mcpServers;
            return this;
        }
        public java.util.List<CreateAudioAppRequestModelConfigMcpServers> getMcpServers() {
            return this.mcpServers;
        }

        public CreateAudioAppRequestModelConfig setOpenFunctionCalling(Boolean openFunctionCalling) {
            this.openFunctionCalling = openFunctionCalling;
            return this;
        }
        public Boolean getOpenFunctionCalling() {
            return this.openFunctionCalling;
        }

        public CreateAudioAppRequestModelConfig setOpenMcp(Boolean openMcp) {
            this.openMcp = openMcp;
            return this;
        }
        public Boolean getOpenMcp() {
            return this.openMcp;
        }

        public CreateAudioAppRequestModelConfig setOpenWebSearch(Boolean openWebSearch) {
            this.openWebSearch = openWebSearch;
            return this;
        }
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        public CreateAudioAppRequestModelConfig setUserPromptParams(java.util.List<CreateAudioAppRequestModelConfigUserPromptParams> userPromptParams) {
            this.userPromptParams = userPromptParams;
            return this;
        }
        public java.util.List<CreateAudioAppRequestModelConfigUserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

    }

}
