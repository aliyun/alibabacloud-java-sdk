// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class UpdateAudioAppAndBindingRequest extends TeaModel {
    @NameInMap("AppId")
    public String appId;

    @NameInMap("AppName")
    public String appName;

    @NameInMap("ModelConfig")
    public UpdateAudioAppAndBindingRequestModelConfig modelConfig;

    @NameInMap("Prompt")
    public String prompt;

    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static UpdateAudioAppAndBindingRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAudioAppAndBindingRequest self = new UpdateAudioAppAndBindingRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAudioAppAndBindingRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public UpdateAudioAppAndBindingRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public UpdateAudioAppAndBindingRequest setModelConfig(UpdateAudioAppAndBindingRequestModelConfig modelConfig) {
        this.modelConfig = modelConfig;
        return this;
    }
    public UpdateAudioAppAndBindingRequestModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public UpdateAudioAppAndBindingRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public UpdateAudioAppAndBindingRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters extends TeaModel {
        @NameInMap("Properties")
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @NameInMap("Required")
        public java.util.List<String> required;

        public static UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters self = new UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters setProperties(java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> getProperties() {
            return this.properties;
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters setRequired(java.util.List<String> required) {
            this.required = required;
            return this;
        }
        public java.util.List<String> getRequired() {
            return this.required;
        }

    }

    public static class UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction extends TeaModel {
        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Parameters")
        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters parameters;

        public static UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction self = new UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction setParameters(UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunctionParameters getParameters() {
            return this.parameters;
        }

    }

    public static class UpdateAudioAppAndBindingRequestModelConfigFunctionCalling extends TeaModel {
        @NameInMap("Function")
        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction function;

        public static UpdateAudioAppAndBindingRequestModelConfigFunctionCalling build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfigFunctionCalling self = new UpdateAudioAppAndBindingRequestModelConfigFunctionCalling();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfigFunctionCalling setFunction(UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction function) {
            this.function = function;
            return this;
        }
        public UpdateAudioAppAndBindingRequestModelConfigFunctionCallingFunction getFunction() {
            return this.function;
        }

    }

    public static class UpdateAudioAppAndBindingRequestModelConfigMcpServers extends TeaModel {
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

        public static UpdateAudioAppAndBindingRequestModelConfigMcpServers build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfigMcpServers self = new UpdateAudioAppAndBindingRequestModelConfigMcpServers();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfigMcpServers setAllowedTools(java.util.List<String> allowedTools) {
            this.allowedTools = allowedTools;
            return this;
        }
        public java.util.List<String> getAllowedTools() {
            return this.allowedTools;
        }

        public UpdateAudioAppAndBindingRequestModelConfigMcpServers setAuthorization(String authorization) {
            this.authorization = authorization;
            return this;
        }
        public String getAuthorization() {
            return this.authorization;
        }

        public UpdateAudioAppAndBindingRequestModelConfigMcpServers setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public UpdateAudioAppAndBindingRequestModelConfigMcpServers setServerLabel(String serverLabel) {
            this.serverLabel = serverLabel;
            return this;
        }
        public String getServerLabel() {
            return this.serverLabel;
        }

        public UpdateAudioAppAndBindingRequestModelConfigMcpServers setServerUrl(String serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }
        public String getServerUrl() {
            return this.serverUrl;
        }

    }

    public static class UpdateAudioAppAndBindingRequestModelConfigUserPromptParams extends TeaModel {
        @NameInMap("DefaultValue")
        public String defaultValue;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("Type")
        public String type;

        public static UpdateAudioAppAndBindingRequestModelConfigUserPromptParams build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfigUserPromptParams self = new UpdateAudioAppAndBindingRequestModelConfigUserPromptParams();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfigUserPromptParams setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public UpdateAudioAppAndBindingRequestModelConfigUserPromptParams setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateAudioAppAndBindingRequestModelConfigUserPromptParams setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateAudioAppAndBindingRequestModelConfigUserPromptParams setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAudioAppAndBindingRequestModelConfig extends TeaModel {
        @NameInMap("AudioModel")
        public String audioModel;

        @NameInMap("FunctionCalling")
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigFunctionCalling> functionCalling;

        @NameInMap("HistoryLimit")
        public Integer historyLimit;

        @NameInMap("Language")
        public String language;

        @NameInMap("McpServers")
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigMcpServers> mcpServers;

        @NameInMap("OpenFunctionCalling")
        public Boolean openFunctionCalling;

        @NameInMap("OpenMcp")
        public Boolean openMcp;

        @NameInMap("OpenWebSearch")
        public Boolean openWebSearch;

        @NameInMap("UserPromptParams")
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigUserPromptParams> userPromptParams;

        public static UpdateAudioAppAndBindingRequestModelConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateAudioAppAndBindingRequestModelConfig self = new UpdateAudioAppAndBindingRequestModelConfig();
            return TeaModel.build(map, self);
        }

        public UpdateAudioAppAndBindingRequestModelConfig setAudioModel(String audioModel) {
            this.audioModel = audioModel;
            return this;
        }
        public String getAudioModel() {
            return this.audioModel;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setFunctionCalling(java.util.List<UpdateAudioAppAndBindingRequestModelConfigFunctionCalling> functionCalling) {
            this.functionCalling = functionCalling;
            return this;
        }
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigFunctionCalling> getFunctionCalling() {
            return this.functionCalling;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setHistoryLimit(Integer historyLimit) {
            this.historyLimit = historyLimit;
            return this;
        }
        public Integer getHistoryLimit() {
            return this.historyLimit;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setMcpServers(java.util.List<UpdateAudioAppAndBindingRequestModelConfigMcpServers> mcpServers) {
            this.mcpServers = mcpServers;
            return this;
        }
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigMcpServers> getMcpServers() {
            return this.mcpServers;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setOpenFunctionCalling(Boolean openFunctionCalling) {
            this.openFunctionCalling = openFunctionCalling;
            return this;
        }
        public Boolean getOpenFunctionCalling() {
            return this.openFunctionCalling;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setOpenMcp(Boolean openMcp) {
            this.openMcp = openMcp;
            return this;
        }
        public Boolean getOpenMcp() {
            return this.openMcp;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setOpenWebSearch(Boolean openWebSearch) {
            this.openWebSearch = openWebSearch;
            return this;
        }
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        public UpdateAudioAppAndBindingRequestModelConfig setUserPromptParams(java.util.List<UpdateAudioAppAndBindingRequestModelConfigUserPromptParams> userPromptParams) {
            this.userPromptParams = userPromptParams;
            return this;
        }
        public java.util.List<UpdateAudioAppAndBindingRequestModelConfigUserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

    }

}
