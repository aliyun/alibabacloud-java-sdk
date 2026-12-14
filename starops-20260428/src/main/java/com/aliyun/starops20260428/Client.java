// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428;

import com.aliyun.tea.*;
import com.aliyun.starops20260428.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "STAROps";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("starops", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <b>description</b> :
     * <p>Obtains the link required to upload content. This operation is applicable to large files.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an artifact upload credential.</p>
     * 
     * @param request CreateArtifactUploadTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateArtifactUploadTokenResponse
     */
    public CreateArtifactUploadTokenResponse createArtifactUploadTokenWithOptions(String name, CreateArtifactUploadTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateArtifactUploadToken"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifacts/uploadToken"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateArtifactUploadTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>Obtains the link required to upload content. This operation is applicable to large files.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an artifact upload credential.</p>
     * 
     * @param request CreateArtifactUploadTokenRequest
     * @return CreateArtifactUploadTokenResponse
     */
    public CreateArtifactUploadTokenResponse createArtifactUploadToken(String name, CreateArtifactUploadTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createArtifactUploadTokenWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a conversation.</p>
     * 
     * @param request CreateChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateChatResponse
     */
    public CreateChatResponse createChatWithOptions(CreateChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messages)) {
            body.put("messages", request.messages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            body.put("threadId", request.threadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateChat"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/chat"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateChatResponse());
    }

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a conversation.</p>
     * 
     * @param request CreateChatRequest
     * @return CreateChatResponse
     */
    public CreateChatResponse createChat(CreateChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createChatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a digital employee.</p>
     * 
     * @param request CreateDigitalEmployeeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDigitalEmployeeResponse
     */
    public CreateDigitalEmployeeResponse createDigitalEmployeeWithOptions(CreateDigitalEmployeeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            body.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.defaultRule)) {
            body.put("defaultRule", request.defaultRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledges)) {
            body.put("knowledges", request.knowledges);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleArn)) {
            body.put("roleArn", request.roleArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sandboxNetworkPolicy)) {
            body.put("sandboxNetworkPolicy", request.sandboxNetworkPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolPolicy)) {
            body.put("toolPolicy", request.toolPolicy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDigitalEmployee"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDigitalEmployeeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a digital employee.</p>
     * 
     * @param request CreateDigitalEmployeeRequest
     * @return CreateDigitalEmployeeResponse
     */
    public CreateDigitalEmployeeResponse createDigitalEmployee(CreateDigitalEmployeeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDigitalEmployeeWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a new skill for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill for a digital employee.</p>
     * 
     * @param request CreateDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDigitalEmployeeSkillResponse
     */
    public CreateDigitalEmployeeSkillResponse createDigitalEmployeeSkillWithOptions(String name, CreateDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            body.put("skillName", request.skillName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDigitalEmployeeSkill"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a new skill for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill for a digital employee.</p>
     * 
     * @param request CreateDigitalEmployeeSkillRequest
     * @return CreateDigitalEmployeeSkillResponse
     */
    public CreateDigitalEmployeeSkillResponse createDigitalEmployeeSkill(String name, CreateDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDigitalEmployeeSkillWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an MCP service.</p>
     * 
     * @param request CreateMcpServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMcpServiceResponse
     */
    public CreateMcpServiceResponse createMcpServiceWithOptions(String name, CreateMcpServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connection)) {
            body.put("connection", request.connection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServiceName)) {
            body.put("mcpServiceName", request.mcpServiceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            body.put("network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tools)) {
            body.put("tools", request.tools);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMcpService"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/mcpService"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMcpServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an MCP service.</p>
     * 
     * @param request CreateMcpServiceRequest
     * @return CreateMcpServiceResponse
     */
    public CreateMcpServiceResponse createMcpService(String name, CreateMcpServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMcpServiceWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a mission under a specified digital employee. You can configure cron-based or event-triggered blueprint scheduling, runtime parameters, and notification channels.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a mission and its scheduling and notification configurations.</p>
     * 
     * @param request CreateMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMissionResponse
     */
    public CreateMissionResponse createMissionWithOptions(CreateMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.blueprint)) {
            body.put("blueprint", request.blueprint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configuration)) {
            body.put("configuration", request.configuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notification)) {
            body.put("notification", request.notification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationPolicy)) {
            body.put("notificationPolicy", request.notificationPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMission"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMissionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a mission under a specified digital employee. You can configure cron-based or event-triggered blueprint scheduling, runtime parameters, and notification channels.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a mission and its scheduling and notification configurations.</p>
     * 
     * @param request CreateMissionRequest
     * @return CreateMissionResponse
     */
    public CreateMissionResponse createMission(CreateMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMissionWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an environment agent (Satellite) under a specified digital worker and returns a token used to bind a machine.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an environment agent.</p>
     * 
     * @param request CreateSatelliteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSatelliteResponse
     */
    public CreateSatelliteResponse createSatelliteWithOptions(String name, CreateSatelliteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.satelliteName)) {
            body.put("satelliteName", request.satelliteName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSatellite"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSatelliteResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an environment agent (Satellite) under a specified digital worker and returns a token used to bind a machine.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an environment agent.</p>
     * 
     * @param request CreateSatelliteRequest
     * @return CreateSatelliteResponse
     */
    public CreateSatelliteResponse createSatellite(String name, CreateSatelliteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createSatelliteWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an extension configuration, such as a private HTTP MCP server, and a tool execution policy under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an environment agent extension.</p>
     * 
     * @param request CreateSatelliteExtensionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSatelliteExtensionResponse
     */
    public CreateSatelliteExtensionResponse createSatelliteExtensionWithOptions(String name, String satelliteId, CreateSatelliteExtensionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultToolMode)) {
            body.put("defaultToolMode", request.defaultToolMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extensionName)) {
            body.put("extensionName", request.extensionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcp)) {
            body.put("mcp", request.mcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolPolicies)) {
            body.put("toolPolicies", request.toolPolicies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSatelliteExtension"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extensions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSatelliteExtensionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an extension configuration, such as a private HTTP MCP server, and a tool execution policy under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an environment agent extension.</p>
     * 
     * @param request CreateSatelliteExtensionRequest
     * @return CreateSatelliteExtensionResponse
     */
    public CreateSatelliteExtensionResponse createSatelliteExtension(String name, String satelliteId, CreateSatelliteExtensionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createSatelliteExtensionWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a thread for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a thread.</p>
     * 
     * @param request CreateThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateThreadResponse
     */
    public CreateThreadResponse createThreadWithOptions(String name, CreateThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateThread"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a thread for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a thread.</p>
     * 
     * @param request CreateThreadRequest
     * @return CreateThreadResponse
     */
    public CreateThreadResponse createThread(String name, CreateThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createThreadWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a ticket.</p>
     * 
     * @param request CreateTicketRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTicketResponse
     */
    public CreateTicketResponse createTicketWithOptions(CreateTicketRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessTokenExpirationTime)) {
            query.put("accessTokenExpirationTime", request.accessTokenExpirationTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expirationTime)) {
            query.put("expirationTime", request.expirationTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTicket"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tickets"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTicketResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a ticket.</p>
     * 
     * @param request CreateTicketRequest
     * @return CreateTicketResponse
     */
    public CreateTicketResponse createTicket(CreateTicketRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTicketWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDigitalEmployeeResponse
     */
    public DeleteDigitalEmployeeResponse deleteDigitalEmployeeWithOptions(String name, DeleteDigitalEmployeeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDigitalEmployee"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDigitalEmployeeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeRequest
     * @return DeleteDigitalEmployeeResponse
     */
    public DeleteDigitalEmployeeResponse deleteDigitalEmployee(String name, DeleteDigitalEmployeeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDigitalEmployeeWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a skill from the specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a skill from a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDigitalEmployeeSkillResponse
     */
    public DeleteDigitalEmployeeSkillResponse deleteDigitalEmployeeSkillWithOptions(String name, String skillName, DeleteDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDigitalEmployeeSkill"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a skill from the specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a skill from a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeSkillRequest
     * @return DeleteDigitalEmployeeSkillResponse
     */
    public DeleteDigitalEmployeeSkillResponse deleteDigitalEmployeeSkill(String name, String skillName, DeleteDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a public schema reference from a digital employee UModel.</p>
     * 
     * @param request DeleteDigitalEmployeeUmodelCommonSchemaRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    public DeleteDigitalEmployeeUmodelCommonSchemaRefResponse deleteDigitalEmployeeUmodelCommonSchemaRefWithOptions(String name, String group, DeleteDigitalEmployeeUmodelCommonSchemaRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDigitalEmployeeUmodelCommonSchemaRef"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/umodel/commonSchemaRefs/" + com.aliyun.openapiutil.Client.getEncodeParam(group) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDigitalEmployeeUmodelCommonSchemaRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a public schema reference from a digital employee UModel.</p>
     * 
     * @param request DeleteDigitalEmployeeUmodelCommonSchemaRefRequest
     * @return DeleteDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    public DeleteDigitalEmployeeUmodelCommonSchemaRefResponse deleteDigitalEmployeeUmodelCommonSchemaRef(String name, String group, DeleteDigitalEmployeeUmodelCommonSchemaRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDigitalEmployeeUmodelCommonSchemaRefWithOptions(name, group, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MCP service.</p>
     * 
     * @param request DeleteMcpServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMcpServiceResponse
     */
    public DeleteMcpServiceResponse deleteMcpServiceWithOptions(String name, String mcpServiceName, DeleteMcpServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMcpService"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/mcpService/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServiceName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMcpServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MCP service.</p>
     * 
     * @param request DeleteMcpServiceRequest
     * @return DeleteMcpServiceResponse
     */
    public DeleteMcpServiceResponse deleteMcpService(String name, String mcpServiceName, DeleteMcpServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMcpServiceWithOptions(name, mcpServiceName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes the specified mission and its associated scheduling configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a mission.</p>
     * 
     * @param request DeleteMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMissionResponse
     */
    public DeleteMissionResponse deleteMissionWithOptions(String name, DeleteMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMission"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMissionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes the specified mission and its associated scheduling configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a mission.</p>
     * 
     * @param request DeleteMissionRequest
     * @return DeleteMissionResponse
     */
    public DeleteMissionResponse deleteMission(String name, DeleteMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an environment agent under a specified digital employee, dissociates the bound machines, and clears the associated extension configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an environment agent.</p>
     * 
     * @param request DeleteSatelliteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSatelliteResponse
     */
    public DeleteSatelliteResponse deleteSatelliteWithOptions(String name, String satelliteId, DeleteSatelliteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSatellite"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSatelliteResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an environment agent under a specified digital employee, dissociates the bound machines, and clears the associated extension configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an environment agent.</p>
     * 
     * @param request DeleteSatelliteRequest
     * @return DeleteSatelliteResponse
     */
    public DeleteSatelliteResponse deleteSatellite(String name, String satelliteId, DeleteSatelliteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSatelliteWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes the extension configuration and tool policies under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an environment agent extension.</p>
     * 
     * @param request DeleteSatelliteExtensionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSatelliteExtensionResponse
     */
    public DeleteSatelliteExtensionResponse deleteSatelliteExtensionWithOptions(String name, String satelliteId, String extensionName, DeleteSatelliteExtensionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSatelliteExtension"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extension/" + com.aliyun.openapiutil.Client.getEncodeParam(extensionName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSatelliteExtensionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes the extension configuration and tool policies under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an environment agent extension.</p>
     * 
     * @param request DeleteSatelliteExtensionRequest
     * @return DeleteSatelliteExtensionResponse
     */
    public DeleteSatelliteExtensionResponse deleteSatelliteExtension(String name, String satelliteId, String extensionName, DeleteSatelliteExtensionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSatelliteExtensionWithOptions(name, satelliteId, extensionName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation deletes a specified thread.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation deletes a thread.</p>
     * 
     * @param request DeleteThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteThreadResponse
     */
    public DeleteThreadResponse deleteThreadWithOptions(String name, String threadId, DeleteThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteThread"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation deletes a specified thread.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation deletes a thread.</p>
     * 
     * @param request DeleteThreadRequest
     * @return DeleteThreadResponse
     */
    public DeleteThreadResponse deleteThread(String name, String threadId, DeleteThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the tool list from a remote MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the tool list from a remote MCP service.</p>
     * 
     * @param request FetchRemoteMcpToolsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchRemoteMcpToolsResponse
     */
    public FetchRemoteMcpToolsResponse fetchRemoteMcpToolsWithOptions(FetchRemoteMcpToolsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connection)) {
            body.put("connection", request.connection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            body.put("network", request.network);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchRemoteMcpTools"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mcptools"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FetchRemoteMcpToolsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the tool list from a remote MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the tool list from a remote MCP service.</p>
     * 
     * @param request FetchRemoteMcpToolsRequest
     * @return FetchRemoteMcpToolsResponse
     */
    public FetchRemoteMcpToolsResponse fetchRemoteMcpTools(FetchRemoteMcpToolsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.fetchRemoteMcpToolsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Temporarily connects to a private MCP server and reads the available tool catalog by using the specified connection parameters before saving the configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the tool catalog of the environment agent extension by using the connection configuration.</p>
     * 
     * @param request FetchSatelliteExtensionToolsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchSatelliteExtensionToolsResponse
     */
    public FetchSatelliteExtensionToolsResponse fetchSatelliteExtensionToolsWithOptions(String name, String satelliteId, FetchSatelliteExtensionToolsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mcp)) {
            body.put("mcp", request.mcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchSatelliteExtensionTools"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extensionTools"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FetchSatelliteExtensionToolsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Temporarily connects to a private MCP server and reads the available tool catalog by using the specified connection parameters before saving the configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the tool catalog of the environment agent extension by using the connection configuration.</p>
     * 
     * @param request FetchSatelliteExtensionToolsRequest
     * @return FetchSatelliteExtensionToolsResponse
     */
    public FetchSatelliteExtensionToolsResponse fetchSatelliteExtensionTools(String name, String satelliteId, FetchSatelliteExtensionToolsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.fetchSatelliteExtensionToolsWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the content of an artifact.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the content of an artifact.</p>
     * 
     * @param request GetArtifactRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetArtifactResponse
     */
    public GetArtifactResponse getArtifactWithOptions(String name, GetArtifactRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetArtifact"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifact"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "binary")
        ));
        GetArtifactResponse res = new GetArtifactResponse();
        java.util.Map<String, Object> tmp = com.aliyun.teautil.Common.assertAsMap(this.callApi(params, req, runtime));
        if (!com.aliyun.teautil.Common.isUnset(tmp.get("body"))) {
            java.io.InputStream respBody = com.aliyun.teautil.Common.assertAsReadable(tmp.get("body"));
            res.body = respBody;
        }

        if (!com.aliyun.teautil.Common.isUnset(tmp.get("headers"))) {
            java.util.Map<String, Object> respHeaders = com.aliyun.teautil.Common.assertAsMap(tmp.get("headers"));
            res.headers = com.aliyun.teautil.Common.stringifyMapValue(respHeaders);
        }

        if (!com.aliyun.teautil.Common.isUnset(tmp.get("statusCode"))) {
            Integer statusCode = com.aliyun.teautil.Common.assertAsInteger(tmp.get("statusCode"));
            res.statusCode = statusCode;
        }

        return res;
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the content of an artifact.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the content of an artifact.</p>
     * 
     * @param request GetArtifactRequest
     * @return GetArtifactResponse
     */
    public GetArtifactResponse getArtifact(String name, GetArtifactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getArtifactWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the download URL for artifact content. This operation is suitable for large files.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download URL for an artifact.</p>
     * 
     * @param request GetArtifactDownloadUrlRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetArtifactDownloadUrlResponse
     */
    public GetArtifactDownloadUrlResponse getArtifactDownloadUrlWithOptions(String name, GetArtifactDownloadUrlRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetArtifactDownloadUrl"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifacts/downloadUrl"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetArtifactDownloadUrlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the download URL for artifact content. This operation is suitable for large files.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download URL for an artifact.</p>
     * 
     * @param request GetArtifactDownloadUrlRequest
     * @return GetArtifactDownloadUrlResponse
     */
    public GetArtifactDownloadUrlResponse getArtifactDownloadUrl(String name, GetArtifactDownloadUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getArtifactDownloadUrlWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a digital employee.</p>
     * 
     * @param request GetDigitalEmployeeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDigitalEmployeeResponse
     */
    public GetDigitalEmployeeResponse getDigitalEmployeeWithOptions(String name, GetDigitalEmployeeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDigitalEmployee"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDigitalEmployeeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a digital employee.</p>
     * 
     * @param request GetDigitalEmployeeRequest
     * @return GetDigitalEmployeeResponse
     */
    public GetDigitalEmployeeResponse getDigitalEmployee(String name, GetDigitalEmployeeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDigitalEmployeeWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the entity data of a digital human.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the entity data of a digital human.</p>
     * 
     * @param request GetDigitalEmployeeEntityDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDigitalEmployeeEntityDataResponse
     */
    public GetDigitalEmployeeEntityDataResponse getDigitalEmployeeEntityDataWithOptions(String name, GetDigitalEmployeeEntityDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            body.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            body.put("to", request.to);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDigitalEmployeeEntityData"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/entities/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDigitalEmployeeEntityDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the entity data of a digital human.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the entity data of a digital human.</p>
     * 
     * @param request GetDigitalEmployeeEntityDataRequest
     * @return GetDigitalEmployeeEntityDataResponse
     */
    public GetDigitalEmployeeEntityDataResponse getDigitalEmployeeEntityData(String name, GetDigitalEmployeeEntityDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDigitalEmployeeEntityDataWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a skill.</p>
     * 
     * @param request GetDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDigitalEmployeeSkillResponse
     */
    public GetDigitalEmployeeSkillResponse getDigitalEmployeeSkillWithOptions(String name, String skillName, GetDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDigitalEmployeeSkill"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a skill.</p>
     * 
     * @param request GetDigitalEmployeeSkillRequest
     * @return GetDigitalEmployeeSkillResponse
     */
    public GetDigitalEmployeeSkillResponse getDigitalEmployeeSkill(String name, String skillName, GetDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the UModel of a digital employee.</p>
     * 
     * @param request GetDigitalEmployeeUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDigitalEmployeeUmodelResponse
     */
    public GetDigitalEmployeeUmodelResponse getDigitalEmployeeUmodelWithOptions(String name, GetDigitalEmployeeUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDigitalEmployeeUmodel"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/umodel"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDigitalEmployeeUmodelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the UModel of a digital employee.</p>
     * 
     * @param request GetDigitalEmployeeUmodelRequest
     * @return GetDigitalEmployeeUmodelResponse
     */
    public GetDigitalEmployeeUmodelResponse getDigitalEmployeeUmodel(String name, GetDigitalEmployeeUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDigitalEmployeeUmodelWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration of an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an MCP service.</p>
     * 
     * @param request GetMcpServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMcpServiceResponse
     */
    public GetMcpServiceResponse getMcpServiceWithOptions(String name, String mcpServiceName, GetMcpServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMcpService"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/mcpService/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServiceName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMcpServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration of an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an MCP service.</p>
     * 
     * @param request GetMcpServiceRequest
     * @return GetMcpServiceResponse
     */
    public GetMcpServiceResponse getMcpService(String name, String mcpServiceName, GetMcpServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMcpServiceWithOptions(name, mcpServiceName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the complete definition of a mission by its name, including the basic information, scheduling blueprint, runtime configuration, variables, and notification policies.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the full configuration of a specified mission.</p>
     * 
     * @param request GetMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMissionResponse
     */
    public GetMissionResponse getMissionWithOptions(String name, GetMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMission"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMissionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the complete definition of a mission by its name, including the basic information, scheduling blueprint, runtime configuration, variables, and notification policies.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the full configuration of a specified mission.</p>
     * 
     * @param request GetMissionRequest
     * @return GetMissionResponse
     */
    public GetMissionResponse getMission(String name, GetMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration information and binding token of an environment agent under a specified digital worker.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified environment agent.</p>
     * 
     * @param request GetSatelliteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSatelliteResponse
     */
    public GetSatelliteResponse getSatelliteWithOptions(String name, String satelliteId, GetSatelliteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSatellite"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSatelliteResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration information and binding token of an environment agent under a specified digital worker.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified environment agent.</p>
     * 
     * @param request GetSatelliteRequest
     * @return GetSatelliteResponse
     */
    public GetSatelliteResponse getSatellite(String name, String satelliteId, GetSatelliteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSatelliteWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration information, synchronization status, and runtime reported tool catalog of a specified environment agent extension.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an environment agent extension.</p>
     * 
     * @param request GetSatelliteExtensionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSatelliteExtensionResponse
     */
    public GetSatelliteExtensionResponse getSatelliteExtensionWithOptions(String name, String satelliteId, String extensionName, GetSatelliteExtensionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSatelliteExtension"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extension/" + com.aliyun.openapiutil.Client.getEncodeParam(extensionName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSatelliteExtensionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration information, synchronization status, and runtime reported tool catalog of a specified environment agent extension.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an environment agent extension.</p>
     * 
     * @param request GetSatelliteExtensionRequest
     * @return GetSatelliteExtensionResponse
     */
    public GetSatelliteExtensionResponse getSatelliteExtension(String name, String satelliteId, String extensionName, GetSatelliteExtensionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSatelliteExtensionWithOptions(name, satelliteId, extensionName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session.</p>
     * 
     * @param request GetThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetThreadResponse
     */
    public GetThreadResponse getThreadWithOptions(String name, String threadId, GetThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetThread"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session.</p>
     * 
     * @param request GetThreadRequest
     * @return GetThreadResponse
     */
    public GetThreadResponse getThread(String name, String threadId, GetThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves session data.</p>
     * 
     * @param request GetThreadDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetThreadDataResponse
     */
    public GetThreadDataResponse getThreadDataWithOptions(String name, String threadId, GetThreadDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetThreadData"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + "/data"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetThreadDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves session data.</p>
     * 
     * @param request GetThreadDataRequest
     * @return GetThreadDataResponse
     */
    public GetThreadDataResponse getThreadData(String name, String threadId, GetThreadDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getThreadDataWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists the artifacts.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the artifacts.</p>
     * 
     * @param request ListArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifactsWithOptions(String name, ListArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListArtifacts"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListArtifactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists the artifacts.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the artifacts.</p>
     * 
     * @param request ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifacts(String name, ListArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listArtifactsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists historical versions of a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skill versions.</p>
     * 
     * @param request ListDigitalEmployeeSkillVersionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    public ListDigitalEmployeeSkillVersionsResponse listDigitalEmployeeSkillVersionsWithOptions(String name, String skillName, ListDigitalEmployeeSkillVersionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDigitalEmployeeSkillVersions"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + "/versions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDigitalEmployeeSkillVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists historical versions of a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skill versions.</p>
     * 
     * @param request ListDigitalEmployeeSkillVersionsRequest
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    public ListDigitalEmployeeSkillVersionsResponse listDigitalEmployeeSkillVersions(String name, String skillName, ListDigitalEmployeeSkillVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDigitalEmployeeSkillVersionsWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skills.</p>
     * 
     * @param request ListDigitalEmployeeSkillsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDigitalEmployeeSkillsResponse
     */
    public ListDigitalEmployeeSkillsResponse listDigitalEmployeeSkillsWithOptions(String name, ListDigitalEmployeeSkillsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            query.put("skillName", request.skillName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDigitalEmployeeSkills"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skills"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDigitalEmployeeSkillsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skills.</p>
     * 
     * @param request ListDigitalEmployeeSkillsRequest
     * @return ListDigitalEmployeeSkillsResponse
     */
    public ListDigitalEmployeeSkillsResponse listDigitalEmployeeSkills(String name, ListDigitalEmployeeSkillsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDigitalEmployeeSkillsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists digital employees.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists digital employees.</p>
     * 
     * @param tmpReq ListDigitalEmployeesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDigitalEmployeesResponse
     */
    public ListDigitalEmployeesResponse listDigitalEmployeesWithOptions(ListDigitalEmployeesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListDigitalEmployeesShrinkRequest request = new ListDigitalEmployeesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            query.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.employeeType)) {
            query.put("employeeType", request.employeeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDigitalEmployees"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDigitalEmployeesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists digital employees.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists digital employees.</p>
     * 
     * @param request ListDigitalEmployeesRequest
     * @return ListDigitalEmployeesResponse
     */
    public ListDigitalEmployeesResponse listDigitalEmployees(ListDigitalEmployeesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDigitalEmployeesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of MCP services.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of MCP services.</p>
     * 
     * @param request ListMcpServicesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMcpServicesResponse
     */
    public ListMcpServicesResponse listMcpServicesWithOptions(String name, ListMcpServicesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMcpServices"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/mcpServices"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMcpServicesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of MCP services.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of MCP services.</p>
     * 
     * @param request ListMcpServicesRequest
     * @return ListMcpServicesResponse
     */
    public ListMcpServicesResponse listMcpServices(String name, ListMcpServicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMcpServicesWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list missions under the current account. Supports paging and filtering by digital employee name.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists missions.</p>
     * 
     * @param request ListMissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMissionsResponse
     */
    public ListMissionsResponse listMissionsWithOptions(ListMissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            query.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMissions"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/missions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMissionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list missions under the current account. Supports paging and filtering by digital employee name.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists missions.</p>
     * 
     * @param request ListMissionsRequest
     * @return ListMissionsResponse
     */
    public ListMissionsResponse listMissions(ListMissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMissionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the configurations, synchronization progress, and running statuses of all extensions under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists all extensions under the environment agent.</p>
     * 
     * @param request ListSatelliteExtensionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSatelliteExtensionsResponse
     */
    public ListSatelliteExtensionsResponse listSatelliteExtensionsWithOptions(String name, String satelliteId, ListSatelliteExtensionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSatelliteExtensions"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extensions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSatelliteExtensionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the configurations, synchronization progress, and running statuses of all extensions under a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists all extensions under the environment agent.</p>
     * 
     * @param request ListSatelliteExtensionsRequest
     * @return ListSatelliteExtensionsResponse
     */
    public ListSatelliteExtensionsResponse listSatelliteExtensions(String name, String satelliteId, ListSatelliteExtensionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSatelliteExtensionsWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the information, capabilities, and online status of the machines bound to a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the machines bound to an environment agent.</p>
     * 
     * @param request ListSatelliteMachinesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSatelliteMachinesResponse
     */
    public ListSatelliteMachinesResponse listSatelliteMachinesWithOptions(String name, String satelliteId, ListSatelliteMachinesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSatelliteMachines"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/machines"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSatelliteMachinesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the information, capabilities, and online status of the machines bound to a specified environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the machines bound to an environment agent.</p>
     * 
     * @param request ListSatelliteMachinesRequest
     * @return ListSatelliteMachinesResponse
     */
    public ListSatelliteMachinesResponse listSatelliteMachines(String name, String satelliteId, ListSatelliteMachinesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSatelliteMachinesWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list the satellites for a specified digital employee. The list response does not return bound tokens.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the satellites of a digital employee.</p>
     * 
     * @param request ListSatellitesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSatellitesResponse
     */
    public ListSatellitesResponse listSatellitesWithOptions(String name, ListSatellitesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSatellites"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSatellitesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list the satellites for a specified digital employee. The list response does not return bound tokens.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the satellites of a digital employee.</p>
     * 
     * @param request ListSatellitesRequest
     * @return ListSatellitesResponse
     */
    public ListSatellitesResponse listSatellites(String name, ListSatellitesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSatellitesWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for tasks under a specified mission. Supports filtering by blueprint ID, task status, and trigger time range, and summarizes the number of tasks by status. Tasks are returned in descending order of trigger time.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the tasks of a mission.</p>
     * 
     * @param request ListTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTasksResponse
     */
    public ListTasksResponse listTasksWithOptions(String name, ListTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.blueprintId)) {
            query.put("blueprintId", request.blueprintId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTasks"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTasksResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for tasks under a specified mission. Supports filtering by blueprint ID, task status, and trigger time range, and summarizes the number of tasks by status. Tasks are returned in descending order of trigger time.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the tasks of a mission.</p>
     * 
     * @param request ListTasksRequest
     * @return ListTasksResponse
     */
    public ListTasksResponse listTasks(String name, ListTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTasksWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists sessions.</p>
     * 
     * @param tmpReq ListThreadsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListThreadsResponse
     */
    public ListThreadsResponse listThreadsWithOptions(String name, ListThreadsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListThreadsShrinkRequest request = new ListThreadsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "filter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeMission)) {
            query.put("includeMission", request.includeMission);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            query.put("threadId", request.threadId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListThreads"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListThreadsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists sessions.</p>
     * 
     * @param request ListThreadsRequest
     * @return ListThreadsResponse
     */
    public ListThreadsResponse listThreads(String name, ListThreadsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listThreadsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Notifies the machine to immediately reconnect to the specified environment agent extension, refresh the tool catalog, and report the latest status.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers a recheck of the environment agent extension.</p>
     * 
     * @param request RecheckSatelliteExtensionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RecheckSatelliteExtensionResponse
     */
    public RecheckSatelliteExtensionResponse recheckSatelliteExtensionWithOptions(String name, String satelliteId, String extensionName, RecheckSatelliteExtensionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RecheckSatelliteExtension"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extension/" + com.aliyun.openapiutil.Client.getEncodeParam(extensionName) + "/recheck"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RecheckSatelliteExtensionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Notifies the machine to immediately reconnect to the specified environment agent extension, refresh the tool catalog, and report the latest status.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers a recheck of the environment agent extension.</p>
     * 
     * @param request RecheckSatelliteExtensionRequest
     * @return RecheckSatelliteExtensionResponse
     */
    public RecheckSatelliteExtensionResponse recheckSatelliteExtension(String name, String satelliteId, String extensionName, RecheckSatelliteExtensionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.recheckSatelliteExtensionWithOptions(name, satelliteId, extensionName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Immediately triggers a task execution for an enabled blueprint under the specified Mission and returns the generated session ID and task ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Runs a Mission blueprint.</p>
     * 
     * @param request RunMissionTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RunMissionTaskResponse
     */
    public RunMissionTaskResponse runMissionTaskWithOptions(String name, String blueprintId, RunMissionTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RunMissionTask"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/blueprint/" + com.aliyun.openapiutil.Client.getEncodeParam(blueprintId) + "/run"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RunMissionTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Immediately triggers a task execution for an enabled blueprint under the specified Mission and returns the generated session ID and task ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Runs a Mission blueprint.</p>
     * 
     * @param request RunMissionTaskRequest
     * @return RunMissionTaskResponse
     */
    public RunMissionTaskResponse runMissionTask(String name, String blueprintId, RunMissionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.runMissionTaskWithOptions(name, blueprintId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Dissociates a specified machine from an environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Dissociates a machine from an environment agent.</p>
     * 
     * @param request UnbindSatelliteMachineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindSatelliteMachineResponse
     */
    public UnbindSatelliteMachineResponse unbindSatelliteMachineWithOptions(String name, String satelliteId, String machineId, UnbindSatelliteMachineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindSatelliteMachine"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/machine/" + com.aliyun.openapiutil.Client.getEncodeParam(machineId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindSatelliteMachineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Dissociates a specified machine from an environment agent.</p>
     * 
     * <b>summary</b> : 
     * <p>Dissociates a machine from an environment agent.</p>
     * 
     * @param request UnbindSatelliteMachineRequest
     * @return UnbindSatelliteMachineResponse
     */
    public UnbindSatelliteMachineResponse unbindSatelliteMachine(String name, String satelliteId, String machineId, UnbindSatelliteMachineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.unbindSatelliteMachineWithOptions(name, satelliteId, machineId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a digital employee.</p>
     * 
     * @param request UpdateDigitalEmployeeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDigitalEmployeeResponse
     */
    public UpdateDigitalEmployeeResponse updateDigitalEmployeeWithOptions(String name, UpdateDigitalEmployeeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.defaultRule)) {
            body.put("defaultRule", request.defaultRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledges)) {
            body.put("knowledges", request.knowledges);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleArn)) {
            body.put("roleArn", request.roleArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sandboxNetworkPolicy)) {
            body.put("sandboxNetworkPolicy", request.sandboxNetworkPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolPolicy)) {
            body.put("toolPolicy", request.toolPolicy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDigitalEmployee"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDigitalEmployeeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a digital employee.</p>
     * 
     * @param request UpdateDigitalEmployeeRequest
     * @return UpdateDigitalEmployeeResponse
     */
    public UpdateDigitalEmployeeResponse updateDigitalEmployee(String name, UpdateDigitalEmployeeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDigitalEmployeeWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation updates a skill for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill for a digital employee.</p>
     * 
     * @param request UpdateDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDigitalEmployeeSkillResponse
     */
    public UpdateDigitalEmployeeSkillResponse updateDigitalEmployeeSkillWithOptions(String name, String skillName, UpdateDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("remark", request.remark);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDigitalEmployeeSkill"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation updates a skill for a specified digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill for a digital employee.</p>
     * 
     * @param request UpdateDigitalEmployeeSkillRequest
     * @return UpdateDigitalEmployeeSkillResponse
     */
    public UpdateDigitalEmployeeSkillResponse updateDigitalEmployeeSkill(String name, String skillName, UpdateDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the UModel of a digital human.</p>
     * 
     * @param request UpdateDigitalEmployeeUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDigitalEmployeeUmodelResponse
     */
    public UpdateDigitalEmployeeUmodelResponse updateDigitalEmployeeUmodelWithOptions(String name, UpdateDigitalEmployeeUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDigitalEmployeeUmodel"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/umodel"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDigitalEmployeeUmodelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the UModel of a digital human.</p>
     * 
     * @param request UpdateDigitalEmployeeUmodelRequest
     * @return UpdateDigitalEmployeeUmodelResponse
     */
    public UpdateDigitalEmployeeUmodelResponse updateDigitalEmployeeUmodel(String name, UpdateDigitalEmployeeUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDigitalEmployeeUmodelWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an MCP service.</p>
     * 
     * @param request UpdateMcpServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMcpServiceResponse
     */
    public UpdateMcpServiceResponse updateMcpServiceWithOptions(String name, String mcpServiceName, UpdateMcpServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connection)) {
            body.put("connection", request.connection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            body.put("network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tools)) {
            body.put("tools", request.tools);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMcpService"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/mcpService/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServiceName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMcpServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of an MCP service.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an MCP service.</p>
     * 
     * @param request UpdateMcpServiceRequest
     * @return UpdateMcpServiceResponse
     */
    public UpdateMcpServiceResponse updateMcpService(String name, String mcpServiceName, UpdateMcpServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMcpServiceWithOptions(name, mcpServiceName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the display name, description, enablement status, scheduling blueprint, runtime configuration, and notification configuration of a specified mission. Top-level configuration objects and subfields under configuration that are not provided retain their original values. The digitalEmployeeName and variables fields cannot be modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a specified mission.</p>
     * 
     * @param request UpdateMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMissionResponse
     */
    public UpdateMissionResponse updateMissionWithOptions(String name, UpdateMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.blueprint)) {
            body.put("blueprint", request.blueprint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configuration)) {
            body.put("configuration", request.configuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notification)) {
            body.put("notification", request.notification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationPolicy)) {
            body.put("notificationPolicy", request.notificationPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMission"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMissionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the display name, description, enablement status, scheduling blueprint, runtime configuration, and notification configuration of a specified mission. Top-level configuration objects and subfields under configuration that are not provided retain their original values. The digitalEmployeeName and variables fields cannot be modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a specified mission.</p>
     * 
     * @param request UpdateMissionRequest
     * @return UpdateMissionResponse
     */
    public UpdateMissionResponse updateMission(String name, UpdateMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the name or description of a specified environment agent. Fields that are not specified remain unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the name and description of an environment agent.</p>
     * 
     * @param request UpdateSatelliteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSatelliteResponse
     */
    public UpdateSatelliteResponse updateSatelliteWithOptions(String name, String satelliteId, UpdateSatelliteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.satelliteName)) {
            body.put("satelliteName", request.satelliteName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSatellite"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSatelliteResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the name or description of a specified environment agent. Fields that are not specified remain unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the name and description of an environment agent.</p>
     * 
     * @param request UpdateSatelliteRequest
     * @return UpdateSatelliteResponse
     */
    public UpdateSatelliteResponse updateSatellite(String name, String satelliteId, UpdateSatelliteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateSatelliteWithOptions(name, satelliteId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Replaces the entire configuration and tool policies of a specified satellite extension. Optional fields that are not provided are restored to their default values.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the entire configuration of a satellite extension.</p>
     * 
     * @param request UpdateSatelliteExtensionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSatelliteExtensionResponse
     */
    public UpdateSatelliteExtensionResponse updateSatelliteExtensionWithOptions(String name, String satelliteId, String extensionName, UpdateSatelliteExtensionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultToolMode)) {
            body.put("defaultToolMode", request.defaultToolMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extensionName)) {
            body.put("extensionName", request.extensionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcp)) {
            body.put("mcp", request.mcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toolPolicies)) {
            body.put("toolPolicies", request.toolPolicies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSatelliteExtension"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/satellites/" + com.aliyun.openapiutil.Client.getEncodeParam(satelliteId) + "/extension/" + com.aliyun.openapiutil.Client.getEncodeParam(extensionName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSatelliteExtensionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Replaces the entire configuration and tool policies of a specified satellite extension. Optional fields that are not provided are restored to their default values.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the entire configuration of a satellite extension.</p>
     * 
     * @param request UpdateSatelliteExtensionRequest
     * @return UpdateSatelliteExtensionResponse
     */
    public UpdateSatelliteExtensionResponse updateSatelliteExtension(String name, String satelliteId, String extensionName, UpdateSatelliteExtensionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateSatelliteExtensionWithOptions(name, satelliteId, extensionName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateThreadResponse
     */
    public UpdateThreadResponse updateThreadWithOptions(String name, String threadId, UpdateThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateThread"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateThreadRequest
     * @return UpdateThreadResponse
     */
    public UpdateThreadResponse updateThread(String name, String threadId, UpdateThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates or updates a public schema reference for a digital employee UModel.</p>
     * 
     * @param request UpsertDigitalEmployeeUmodelCommonSchemaRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpsertDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    public UpsertDigitalEmployeeUmodelCommonSchemaRefResponse upsertDigitalEmployeeUmodelCommonSchemaRefWithOptions(String name, String group, UpsertDigitalEmployeeUmodelCommonSchemaRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpsertDigitalEmployeeUmodelCommonSchemaRef"),
            new TeaPair("version", "2026-04-28"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/umodel/commonSchemaRefs/" + com.aliyun.openapiutil.Client.getEncodeParam(group) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpsertDigitalEmployeeUmodelCommonSchemaRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates or updates a public schema reference for a digital employee UModel.</p>
     * 
     * @param request UpsertDigitalEmployeeUmodelCommonSchemaRefRequest
     * @return UpsertDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    public UpsertDigitalEmployeeUmodelCommonSchemaRefResponse upsertDigitalEmployeeUmodelCommonSchemaRef(String name, String group, UpsertDigitalEmployeeUmodelCommonSchemaRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.upsertDigitalEmployeeUmodelCommonSchemaRefWithOptions(name, group, request, headers, runtime);
    }
}
