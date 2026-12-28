// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909;

import com.aliyun.tea.*;
import com.aliyun.sfmmultimodalapp20250909.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "SfmMultiModalApp";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("sfmmultimodalapp", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
    }


    public String getEndpoint(String productId, String regionId, String endpointRule, String network, String suffix, java.util.Map<String, String> endpointMap, String endpoint) throws Exception {
        if (!com.aliyun.teautil.Common.empty(endpoint)) {
            return endpoint;
        }

        if (!com.aliyun.teautil.Common.isUnset(endpointMap) && !com.aliyun.teautil.Common.empty(endpointMap.get(regionId))) {
            return endpointMap.get(regionId);
        }

        return com.aliyun.endpointutil.Client.getEndpointRules(productId, regionId, endpointRule, network, suffix);
    }

    /**
     * <b>summary</b> : 
     * <p>创建端到端应用</p>
     * 
     * @param tmpReq CreateAudioAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAudioAppResponse
     */
    public CreateAudioAppResponse createAudioAppWithOptions(CreateAudioAppRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateAudioAppShrinkRequest request = new CreateAudioAppShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modelConfig)) {
            request.modelConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modelConfig, "ModelConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelConfigShrink)) {
            query.put("ModelConfig", request.modelConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAudioApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAudioAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>创建端到端应用</p>
     * 
     * @param request CreateAudioAppRequest
     * @return CreateAudioAppResponse
     */
    public CreateAudioAppResponse createAudioApp(CreateAudioAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAudioAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>指令创建</p>
     * 
     * @param tmpReq CreateCommandRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCommandResponse
     */
    public CreateCommandResponse createCommandWithOptions(CreateCommandRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCommandShrinkRequest request = new CreateCommandShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.toolExamples)) {
            request.toolExamplesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.toolExamples, "ToolExamples", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.toolParams)) {
            request.toolParamsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.toolParams, "ToolParams", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainCode)) {
            query.put("DomainCode", request.domainCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainName)) {
            query.put("DomainName", request.domainName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replyMode)) {
            query.put("ReplyMode", request.replyMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolDescription)) {
            query.put("ToolDescription", request.toolDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolExamplesShrink)) {
            query.put("ToolExamples", request.toolExamplesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolName)) {
            query.put("ToolName", request.toolName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolParamsShrink)) {
            query.put("ToolParams", request.toolParamsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCommand"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>指令创建</p>
     * 
     * @param request CreateCommandRequest
     * @return CreateCommandResponse
     */
    public CreateCommandResponse createCommand(CreateCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCommandWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>新增用户记忆</p>
     * 
     * @param tmpReq CreateMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMemoryResponse
     */
    public CreateMemoryResponse createMemoryWithOptions(CreateMemoryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateMemoryShrinkRequest request = new CreateMemoryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.metaData)) {
            request.metaDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.metaData, "MetaData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.autoUpdate)) {
            query.put("AutoUpdate", request.autoUpdate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expirationTime)) {
            query.put("ExpirationTime", request.expirationTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messagesJson)) {
            query.put("MessagesJson", request.messagesJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metaDataShrink)) {
            query.put("MetaData", request.metaDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMemory"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>新增用户记忆</p>
     * 
     * @param request CreateMemoryRequest
     * @return CreateMemoryResponse
     */
    public CreateMemoryResponse createMemory(CreateMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>创建多模态应用</p>
     * 
     * @param tmpReq CreateMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMmAppResponse
     */
    public CreateMmAppResponse createMmAppWithOptions(CreateMmAppRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateMmAppShrinkRequest request = new CreateMmAppShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.bindingConfig)) {
            request.bindingConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.bindingConfig, "BindingConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.conversationConfig)) {
            request.conversationConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.conversationConfig, "ConversationConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modelConfig)) {
            request.modelConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modelConfig, "ModelConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bindingConfigShrink)) {
            query.put("BindingConfig", request.bindingConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationConfigShrink)) {
            query.put("ConversationConfig", request.conversationConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelConfigShrink)) {
            query.put("ModelConfig", request.modelConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>创建多模态应用</p>
     * 
     * @param request CreateMmAppRequest
     * @return CreateMmAppResponse
     */
    public CreateMmAppResponse createMmApp(CreateMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>创建用户画像配置</p>
     * 
     * @param tmpReq CreateProfileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProfileResponse
     */
    public CreateProfileResponse createProfileWithOptions(CreateProfileRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateProfileShrinkRequest request = new CreateProfileShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.attributes)) {
            request.attributesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.attributes, "Attributes", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attributesShrink)) {
            query.put("Attributes", request.attributesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProfile"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProfileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>创建用户画像配置</p>
     * 
     * @param request CreateProfileRequest
     * @return CreateProfileResponse
     */
    public CreateProfileResponse createProfile(CreateProfileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createProfileWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除指令</p>
     * 
     * @param request DeleteCommandRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCommandResponse
     */
    public DeleteCommandResponse deleteCommandWithOptions(DeleteCommandRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainCode)) {
            query.put("DomainCode", request.domainCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolId)) {
            query.put("ToolId", request.toolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCommand"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除指令</p>
     * 
     * @param request DeleteCommandRequest
     * @return DeleteCommandResponse
     */
    public DeleteCommandResponse deleteCommand(DeleteCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCommandWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除用户记忆</p>
     * 
     * @param request DeleteMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMemoryResponse
     */
    public DeleteMemoryResponse deleteMemoryWithOptions(DeleteMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryNodeId)) {
            query.put("MemoryNodeId", request.memoryNodeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMemory"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除用户记忆</p>
     * 
     * @param request DeleteMemoryRequest
     * @return DeleteMemoryResponse
     */
    public DeleteMemoryResponse deleteMemory(DeleteMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除多模态应用</p>
     * 
     * @param request DeleteMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMmAppResponse
     */
    public DeleteMmAppResponse deleteMmAppWithOptions(DeleteMmAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除多模态应用</p>
     * 
     * @param request DeleteMmAppRequest
     * @return DeleteMmAppResponse
     */
    public DeleteMmAppResponse deleteMmApp(DeleteMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除用户画像配置</p>
     * 
     * @param request DeleteProfileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProfileResponse
     */
    public DeleteProfileResponse deleteProfileWithOptions(DeleteProfileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProfile"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProfileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除用户画像配置</p>
     * 
     * @param request DeleteProfileRequest
     * @return DeleteProfileResponse
     */
    public DeleteProfileResponse deleteProfile(DeleteProfileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteProfileWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>指令详情</p>
     * 
     * @param request DescribeCommandRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCommandResponse
     */
    public DescribeCommandResponse describeCommandWithOptions(DescribeCommandRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainCode)) {
            query.put("DomainCode", request.domainCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolId)) {
            query.put("ToolId", request.toolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCommand"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>指令详情</p>
     * 
     * @param request DescribeCommandRequest
     * @return DescribeCommandResponse
     */
    public DescribeCommandResponse describeCommand(DescribeCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCommandWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用详情</p>
     * 
     * @param request DescribeMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeMmAppResponse
     */
    public DescribeMmAppResponse describeMmAppWithOptions(DescribeMmAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用详情</p>
     * 
     * @param request DescribeMmAppRequest
     * @return DescribeMmAppResponse
     */
    public DescribeMmAppResponse describeMmApp(DescribeMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>设备信息查询</p>
     * 
     * @param request DevicePageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DevicePageResponse
     */
    public DevicePageResponse devicePageWithOptions(DevicePageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceName)) {
            query.put("DeviceName", request.deviceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DevicePage"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DevicePageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>设备信息查询</p>
     * 
     * @param request DevicePageRequest
     * @return DevicePageResponse
     */
    public DevicePageResponse devicePage(DevicePageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.devicePageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改设备状态</p>
     * 
     * @param request DeviceUpdateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeviceUpdateResponse
     */
    public DeviceUpdateResponse deviceUpdateWithOptions(DeviceUpdateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceName)) {
            query.put("DeviceName", request.deviceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeviceUpdate"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeviceUpdateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改设备状态</p>
     * 
     * @param request DeviceUpdateRequest
     * @return DeviceUpdateResponse
     */
    public DeviceUpdateResponse deviceUpdate(DeviceUpdateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deviceUpdateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>并行仲裁的仲裁结果上传</p>
     * 
     * @param tmpReq InterruptForArbitrationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return InterruptForArbitrationResponse
     */
    public InterruptForArbitrationResponse interruptForArbitrationWithOptions(InterruptForArbitrationRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        InterruptForArbitrationShrinkRequest request = new InterruptForArbitrationShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.interrupt)) {
            request.interruptShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.interrupt, "Interrupt", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chatId)) {
            query.put("ChatId", request.chatId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hubRequestId)) {
            query.put("HubRequestId", request.hubRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interruptShrink)) {
            query.put("Interrupt", request.interruptShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InterruptForArbitration"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InterruptForArbitrationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>并行仲裁的仲裁结果上传</p>
     * 
     * @param request InterruptForArbitrationRequest
     * @return InterruptForArbitrationResponse
     */
    public InterruptForArbitrationResponse interruptForArbitration(InterruptForArbitrationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.interruptForArbitrationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>指令列表</p>
     * 
     * @param request ListCommandRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCommandResponse
     */
    public ListCommandResponse listCommandWithOptions(ListCommandRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainCode)) {
            query.put("DomainCode", request.domainCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolName)) {
            query.put("ToolName", request.toolName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCommand"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>指令列表</p>
     * 
     * @param request ListCommandRequest
     * @return ListCommandResponse
     */
    public ListCommandResponse listCommand(ListCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listCommandWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>指令类型列表查询</p>
     * 
     * @param request ListDomainRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDomainResponse
     */
    public ListDomainResponse listDomainWithOptions(ListDomainRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDomain"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>指令类型列表查询</p>
     * 
     * @param request ListDomainRequest
     * @return ListDomainResponse
     */
    public ListDomainResponse listDomain(ListDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDomainWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取多模态应用列表</p>
     * 
     * @param request ListMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmAppResponse
     */
    public ListMmAppResponse listMmAppWithOptions(ListMmAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取多模态应用列表</p>
     * 
     * @param request ListMmAppRequest
     * @return ListMmAppResponse
     */
    public ListMmAppResponse listMmApp(ListMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>应用发布列表</p>
     * 
     * @param request ListPublishedMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPublishedMmAppResponse
     */
    public ListPublishedMmAppResponse listPublishedMmAppWithOptions(ListPublishedMmAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPublishedMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPublishedMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>应用发布列表</p>
     * 
     * @param request ListPublishedMmAppRequest
     * @return ListPublishedMmAppResponse
     */
    public ListPublishedMmAppResponse listPublishedMmApp(ListPublishedMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listPublishedMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询音色列表</p>
     * 
     * @param request ListVoiceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListVoiceResponse
     */
    public ListVoiceResponse listVoiceWithOptions(ListVoiceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.modelId)) {
            query.put("ModelId", request.modelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListVoice"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListVoiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询音色列表</p>
     * 
     * @param request ListVoiceRequest
     * @return ListVoiceResponse
     */
    public ListVoiceResponse listVoice(ListVoiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listVoiceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用绑定MCP</p>
     * 
     * @param tmpReq MmAppBindingMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MmAppBindingMcpResponse
     */
    public MmAppBindingMcpResponse mmAppBindingMcpWithOptions(MmAppBindingMcpRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        MmAppBindingMcpShrinkRequest request = new MmAppBindingMcpShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.mcps)) {
            request.mcpsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.mcps, "Mcps", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpsShrink)) {
            query.put("Mcps", request.mcpsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MmAppBindingMcp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MmAppBindingMcpResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用绑定MCP</p>
     * 
     * @param request MmAppBindingMcpRequest
     * @return MmAppBindingMcpResponse
     */
    public MmAppBindingMcpResponse mmAppBindingMcp(MmAppBindingMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.mmAppBindingMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用绑定知识库</p>
     * 
     * @param tmpReq MmAppBindingRagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MmAppBindingRagResponse
     */
    public MmAppBindingRagResponse mmAppBindingRagWithOptions(MmAppBindingRagRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        MmAppBindingRagShrinkRequest request = new MmAppBindingRagShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.knowledgeBaseCodeList)) {
            request.knowledgeBaseCodeListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.knowledgeBaseCodeList, "KnowledgeBaseCodeList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeBaseCodeListShrink)) {
            query.put("KnowledgeBaseCodeList", request.knowledgeBaseCodeListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MmAppBindingRag"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MmAppBindingRagResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用绑定知识库</p>
     * 
     * @param request MmAppBindingRagRequest
     * @return MmAppBindingRagResponse
     */
    public MmAppBindingRagResponse mmAppBindingRag(MmAppBindingRagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.mmAppBindingRagWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>变更用户记忆配置</p>
     * 
     * @param request PatchMemoryConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchMemoryConfigResponse
     */
    public PatchMemoryConfigResponse patchMemoryConfigWithOptions(PatchMemoryConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.autoUpdate)) {
            query.put("AutoUpdate", request.autoUpdate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expirationTime)) {
            query.put("ExpirationTime", request.expirationTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            query.put("Threshold", request.threshold);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topK)) {
            query.put("TopK", request.topK);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchMemoryConfig"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PatchMemoryConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>变更用户记忆配置</p>
     * 
     * @param request PatchMemoryConfigRequest
     * @return PatchMemoryConfigResponse
     */
    public PatchMemoryConfigResponse patchMemoryConfig(PatchMemoryConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.patchMemoryConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用发布</p>
     * 
     * @param request PublishMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PublishMmAppResponse
     */
    public PublishMmAppResponse publishMmAppWithOptions(PublishMmAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PublishMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PublishMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用发布</p>
     * 
     * @param request PublishMmAppRequest
     * @return PublishMmAppResponse
     */
    public PublishMmAppResponse publishMmApp(PublishMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.publishMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>额度使用量查询</p>
     * 
     * @param request QueryAppQuotaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryAppQuotaResponse
     */
    public QueryAppQuotaResponse queryAppQuotaWithOptions(QueryAppQuotaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryAppQuota"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryAppQuotaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>额度使用量查询</p>
     * 
     * @param request QueryAppQuotaRequest
     * @return QueryAppQuotaResponse
     */
    public QueryAppQuotaResponse queryAppQuota(QueryAppQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryAppQuotaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户记忆配置</p>
     * 
     * @param request QueryMemoryConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryMemoryConfigResponse
     */
    public QueryMemoryConfigResponse queryMemoryConfigWithOptions(QueryMemoryConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryMemoryConfig"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryMemoryConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户记忆配置</p>
     * 
     * @param request QueryMemoryConfigRequest
     * @return QueryMemoryConfigResponse
     */
    public QueryMemoryConfigResponse queryMemoryConfig(QueryMemoryConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryMemoryConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户记忆列表</p>
     * 
     * @param request QueryMemoryListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryMemoryListResponse
     */
    public QueryMemoryListResponse queryMemoryListWithOptions(QueryMemoryListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryMemoryList"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryMemoryListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户记忆列表</p>
     * 
     * @param request QueryMemoryListRequest
     * @return QueryMemoryListResponse
     */
    public QueryMemoryListResponse queryMemoryList(QueryMemoryListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryMemoryListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户画像配置</p>
     * 
     * @param request QueryProfileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryProfileResponse
     */
    public QueryProfileResponse queryProfileWithOptions(QueryProfileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryProfile"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryProfileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户画像配置</p>
     * 
     * @param request QueryProfileRequest
     * @return QueryProfileResponse
     */
    public QueryProfileResponse queryProfile(QueryProfileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryProfileWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询选项</p>
     * 
     * @param request QuerySelectOptionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySelectOptionsResponse
     */
    public QuerySelectOptionsResponse querySelectOptionsWithOptions(QuerySelectOptionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySelectOptions"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySelectOptionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询选项</p>
     * 
     * @param request QuerySelectOptionsRequest
     * @return QuerySelectOptionsResponse
     */
    public QuerySelectOptionsResponse querySelectOptions(QuerySelectOptionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySelectOptionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户画像</p>
     * 
     * @param request QueryUserProfileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryUserProfileResponse
     */
    public QueryUserProfileResponse queryUserProfileWithOptions(QueryUserProfileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryUserProfile"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryUserProfileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询用户画像</p>
     * 
     * @param request QueryUserProfileRequest
     * @return QueryUserProfileResponse
     */
    public QueryUserProfileResponse queryUserProfile(QueryUserProfileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryUserProfileWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>更新端到端应用和绑定信息</p>
     * 
     * @param tmpReq UpdateAudioAppAndBindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAudioAppAndBindingResponse
     */
    public UpdateAudioAppAndBindingResponse updateAudioAppAndBindingWithOptions(UpdateAudioAppAndBindingRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateAudioAppAndBindingShrinkRequest request = new UpdateAudioAppAndBindingShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modelConfig)) {
            request.modelConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modelConfig, "ModelConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelConfigShrink)) {
            query.put("ModelConfig", request.modelConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAudioAppAndBinding"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAudioAppAndBindingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>更新端到端应用和绑定信息</p>
     * 
     * @param request UpdateAudioAppAndBindingRequest
     * @return UpdateAudioAppAndBindingResponse
     */
    public UpdateAudioAppAndBindingResponse updateAudioAppAndBinding(UpdateAudioAppAndBindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAudioAppAndBindingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>指令更新</p>
     * 
     * @param tmpReq UpdateCommandRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateCommandResponse
     */
    public UpdateCommandResponse updateCommandWithOptions(UpdateCommandRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateCommandShrinkRequest request = new UpdateCommandShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.toolExamples)) {
            request.toolExamplesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.toolExamples, "ToolExamples", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.toolParams)) {
            request.toolParamsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.toolParams, "ToolParams", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainCode)) {
            query.put("DomainCode", request.domainCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainName)) {
            query.put("DomainName", request.domainName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replyMode)) {
            query.put("ReplyMode", request.replyMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolDescription)) {
            query.put("ToolDescription", request.toolDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolExamplesShrink)) {
            query.put("ToolExamples", request.toolExamplesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolId)) {
            query.put("ToolId", request.toolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolName)) {
            query.put("ToolName", request.toolName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolParamsShrink)) {
            query.put("ToolParams", request.toolParamsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateCommand"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>指令更新</p>
     * 
     * @param request UpdateCommandRequest
     * @return UpdateCommandResponse
     */
    public UpdateCommandResponse updateCommand(UpdateCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateCommandWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>更新用户记忆</p>
     * 
     * @param tmpReq UpdateMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMemoryResponse
     */
    public UpdateMemoryResponse updateMemoryWithOptions(UpdateMemoryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateMemoryShrinkRequest request = new UpdateMemoryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.metaData)) {
            request.metaDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.metaData, "MetaData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryNodeId)) {
            query.put("MemoryNodeId", request.memoryNodeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metaDataShrink)) {
            query.put("MetaData", request.metaDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMemory"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>更新用户记忆</p>
     * 
     * @param request UpdateMemoryRequest
     * @return UpdateMemoryResponse
     */
    public UpdateMemoryResponse updateMemory(UpdateMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用更新</p>
     * 
     * @param tmpReq UpdateMmAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppResponse
     */
    public UpdateMmAppResponse updateMmAppWithOptions(UpdateMmAppRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateMmAppShrinkRequest request = new UpdateMmAppShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.bindingConfig)) {
            request.bindingConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.bindingConfig, "BindingConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.conversationConfig)) {
            request.conversationConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.conversationConfig, "ConversationConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modelConfig)) {
            request.modelConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modelConfig, "ModelConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bindingConfigShrink)) {
            query.put("BindingConfig", request.bindingConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationConfigShrink)) {
            query.put("ConversationConfig", request.conversationConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelConfigShrink)) {
            query.put("ModelConfig", request.modelConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmApp"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>多模态应用更新</p>
     * 
     * @param request UpdateMmAppRequest
     * @return UpdateMmAppResponse
     */
    public UpdateMmAppResponse updateMmApp(UpdateMmAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>更新应用和绑定信息</p>
     * 
     * @param tmpReq UpdateMmAppAndBindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppAndBindingResponse
     */
    public UpdateMmAppAndBindingResponse updateMmAppAndBindingWithOptions(UpdateMmAppAndBindingRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateMmAppAndBindingShrinkRequest request = new UpdateMmAppAndBindingShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.bindingConfig)) {
            request.bindingConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.bindingConfig, "BindingConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.conversationConfig)) {
            request.conversationConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.conversationConfig, "ConversationConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.memoryConfig)) {
            request.memoryConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.memoryConfig, "MemoryConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modelConfig)) {
            request.modelConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modelConfig, "ModelConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bindingConfigShrink)) {
            query.put("BindingConfig", request.bindingConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationConfigShrink)) {
            query.put("ConversationConfig", request.conversationConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryConfigShrink)) {
            query.put("MemoryConfig", request.memoryConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelConfigShrink)) {
            query.put("ModelConfig", request.modelConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppAndBinding"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppAndBindingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>更新应用和绑定信息</p>
     * 
     * @param request UpdateMmAppAndBindingRequest
     * @return UpdateMmAppAndBindingResponse
     */
    public UpdateMmAppAndBindingResponse updateMmAppAndBinding(UpdateMmAppAndBindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppAndBindingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改多模态应用长期记忆开关</p>
     * 
     * @param request UpdateMmAppMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppMemoryResponse
     */
    public UpdateMmAppMemoryResponse updateMmAppMemoryWithOptions(UpdateMmAppMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppMemory"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改多模态应用长期记忆开关</p>
     * 
     * @param request UpdateMmAppMemoryRequest
     * @return UpdateMmAppMemoryResponse
     */
    public UpdateMmAppMemoryResponse updateMmAppMemory(UpdateMmAppMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库开关</p>
     * 
     * @param request UpdateMmAppRagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppRagResponse
     */
    public UpdateMmAppRagResponse updateMmAppRagWithOptions(UpdateMmAppRagRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppRag"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppRagResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库开关</p>
     * 
     * @param request UpdateMmAppRagRequest
     * @return UpdateMmAppRagResponse
     */
    public UpdateMmAppRagResponse updateMmAppRag(UpdateMmAppRagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppRagWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库配置</p>
     * 
     * @param request UpdateMmAppRagConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppRagConfigResponse
     */
    public UpdateMmAppRagConfigResponse updateMmAppRagConfigWithOptions(UpdateMmAppRagConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.promptStrategy)) {
            query.put("PromptStrategy", request.promptStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.retrieveMaxLength)) {
            query.put("RetrieveMaxLength", request.retrieveMaxLength);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topK)) {
            query.put("TopK", request.topK);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppRagConfig"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppRagConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库配置</p>
     * 
     * @param request UpdateMmAppRagConfigRequest
     * @return UpdateMmAppRagConfigResponse
     */
    public UpdateMmAppRagConfigResponse updateMmAppRagConfig(UpdateMmAppRagConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppRagConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库权重</p>
     * 
     * @param tmpReq UpdateMmAppRagWeightRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppRagWeightResponse
     */
    public UpdateMmAppRagWeightResponse updateMmAppRagWeightWithOptions(UpdateMmAppRagWeightRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateMmAppRagWeightShrinkRequest request = new UpdateMmAppRagWeightShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rankWeights)) {
            request.rankWeightsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rankWeights, "RankWeights", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rankWeightsShrink)) {
            query.put("RankWeights", request.rankWeightsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppRagWeight"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppRagWeightResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改知识库权重</p>
     * 
     * @param request UpdateMmAppRagWeightRequest
     * @return UpdateMmAppRagWeightResponse
     */
    public UpdateMmAppRagWeightResponse updateMmAppRagWeight(UpdateMmAppRagWeightRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppRagWeightWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改应用承接语开关</p>
     * 
     * @param request UpdateMmAppTransitionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmAppTransitionResponse
     */
    public UpdateMmAppTransitionResponse updateMmAppTransitionWithOptions(UpdateMmAppTransitionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmAppTransition"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmAppTransitionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改应用承接语开关</p>
     * 
     * @param request UpdateMmAppTransitionRequest
     * @return UpdateMmAppTransitionResponse
     */
    public UpdateMmAppTransitionResponse updateMmAppTransition(UpdateMmAppTransitionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMmAppTransitionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>变更用户画像配置</p>
     * 
     * @param tmpReq UpdateProfileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProfileResponse
     */
    public UpdateProfileResponse updateProfileWithOptions(UpdateProfileRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateProfileShrinkRequest request = new UpdateProfileShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.attributesOperations)) {
            request.attributesOperationsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.attributesOperations, "AttributesOperations", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attributesOperationsShrink)) {
            query.put("AttributesOperations", request.attributesOperationsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDefinedId)) {
            query.put("UserDefinedId", request.userDefinedId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProfile"),
            new TeaPair("version", "2025-09-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProfileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>变更用户画像配置</p>
     * 
     * @param request UpdateProfileRequest
     * @return UpdateProfileResponse
     */
    public UpdateProfileResponse updateProfile(UpdateProfileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateProfileWithOptions(request, runtime);
    }
}
