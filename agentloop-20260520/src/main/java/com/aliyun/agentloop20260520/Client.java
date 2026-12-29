// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520;

import com.aliyun.tea.*;
import com.aliyun.agentloop20260520.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "AgentLoop";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("agentloop", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <h2>Request description</h2>
     * <ul>
     * <li>PUT /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolation is based on the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only configJson.audit_enabled_gateway_instances is modified. If type is set to trace, only configJson.audit_enabled_trace_apps is modified. Other fields in the configuration are retained.</li>
     * <li>Each list can contain up to 100 different objects. The total number of UTF-8 bytes for all IDs after normalization cannot exceed 8,192. If the list limit is exceeded after the addition, a 400 InvalidParameter.Config error is returned. These limits are verified by the backend.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the selected state. The configuration is written upon the first addition. Repeated additions also return 204 without duplicate writes.</li>
     * <li>The addition only modifies the list membership and does not indicate the synchronous start of a transformation task. The coordinator subsequently processes task changes asynchronously. A 204 response does not mean that the task has started or is running normally.</li>
     * <li>The error response is an ErrorResponse object containing requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds an audit transformation object to the list.</p>
     * 
     * @param request AddAuditConversionSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddAuditConversionSourceResponse
     */
    public AddAuditConversionSourceResponse addAuditConversionSourceWithOptions(String agentSpace, String type, String instanceID, AddAuditConversionSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddAuditConversionSource"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/audit/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceID) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddAuditConversionSourceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>PUT /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolation is based on the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only configJson.audit_enabled_gateway_instances is modified. If type is set to trace, only configJson.audit_enabled_trace_apps is modified. Other fields in the configuration are retained.</li>
     * <li>Each list can contain up to 100 different objects. The total number of UTF-8 bytes for all IDs after normalization cannot exceed 8,192. If the list limit is exceeded after the addition, a 400 InvalidParameter.Config error is returned. These limits are verified by the backend.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the selected state. The configuration is written upon the first addition. Repeated additions also return 204 without duplicate writes.</li>
     * <li>The addition only modifies the list membership and does not indicate the synchronous start of a transformation task. The coordinator subsequently processes task changes asynchronously. A 204 response does not mean that the task has started or is running normally.</li>
     * <li>The error response is an ErrorResponse object containing requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds an audit transformation object to the list.</p>
     * 
     * @param request AddAuditConversionSourceRequest
     * @return AddAuditConversionSourceResponse
     */
    public AddAuditConversionSourceResponse addAuditConversionSource(String agentSpace, String type, String instanceID, AddAuditConversionSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addAuditConversionSourceWithOptions(agentSpace, type, instanceID, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Appends structured data rows to a specified dataset without requiring the client to construct SQL statements.</p>
     * 
     * @param request AddDatasetDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddDatasetDataResponse
     */
    public AddDatasetDataResponse addDatasetDataWithOptions(String agentSpace, String datasetName, AddDatasetDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataArray)) {
            body.put("dataArray", request.dataArray);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddDatasetData"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/rows"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddDatasetDataResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Appends structured data rows to a specified dataset without requiring the client to construct SQL statements.</p>
     * 
     * @param request AddDatasetDataRequest
     * @return AddDatasetDataResponse
     */
    public AddDatasetDataResponse addDatasetData(String agentSpace, String datasetName, AddDatasetDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addDatasetDataWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a pipeline run.</p>
     * 
     * @param request CancelPipelineRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelPipelineRunResponse
     */
    public CancelPipelineRunResponse cancelPipelineRunWithOptions(String agentSpace, String pipelineName, String runId, CancelPipelineRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelPipelineRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + "/cancel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelPipelineRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a pipeline run.</p>
     * 
     * @param request CancelPipelineRunRequest
     * @return CancelPipelineRunResponse
     */
    public CancelPipelineRunResponse cancelPipelineRun(String agentSpace, String pipelineName, String runId, CancelPipelineRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.cancelPipelineRunWithOptions(agentSpace, pipelineName, runId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an AgentSpace.</p>
     * 
     * @param request CreateAgentSpaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgentSpaceResponse
     */
    public CreateAgentSpaceResponse createAgentSpaceWithOptions(CreateAgentSpaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            body.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cmsWorkspace)) {
            body.put("cmsWorkspace", request.cmsWorkspace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mseNamespaceId)) {
            body.put("mseNamespaceId", request.mseNamespaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trajectoryEmbeddingEnabled)) {
            body.put("trajectoryEmbeddingEnabled", request.trajectoryEmbeddingEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trajectoryStoreEnabled)) {
            body.put("trajectoryStoreEnabled", request.trajectoryStoreEnabled);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgentSpace"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgentSpaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an AgentSpace.</p>
     * 
     * @param request CreateAgentSpaceRequest
     * @return CreateAgentSpaceResponse
     */
    public CreateAgentSpaceResponse createAgentSpace(CreateAgentSpaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAgentSpaceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, initialize <code>agentloop_bot</code> by using <code>CreateLoopieAgent</code> and call <code>CreateLoopieThread</code> to obtain the <code>threadId</code>. Use <code>action=create</code> for both the first question and follow-up questions. Read SSE events one by one, parse the JSON in <code>data</code>, and concatenate the text fragments in <code>messages[].contents[]</code> in order. Failures before the stream starts are returned as HTTP error responses. After the stream starts, you must handle <code>error</code> events.
     * Sending concurrent <code>create</code> requests in the same session aborts the previous generation. Disconnecting does not actively stop the conversation. To reconnect, set the action to <code>reconnect</code>. To stop, set the action to <code>stop</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a message to a Loopie session and receives responses through Server-Sent Events (SSE).</p>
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

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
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
            new TeaPair("version", "2026-05-20"),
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
     * <p>Before calling this operation, initialize <code>agentloop_bot</code> by using <code>CreateLoopieAgent</code> and call <code>CreateLoopieThread</code> to obtain the <code>threadId</code>. Use <code>action=create</code> for both the first question and follow-up questions. Read SSE events one by one, parse the JSON in <code>data</code>, and concatenate the text fragments in <code>messages[].contents[]</code> in order. Failures before the stream starts are returned as HTTP error responses. After the stream starts, you must handle <code>error</code> events.
     * Sending concurrent <code>create</code> requests in the same session aborts the previous generation. Disconnecting does not actively stop the conversation. To reconnect, set the action to <code>reconnect</code>. To stop, set the action to <code>stop</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a message to a Loopie session and receives responses through Server-Sent Events (SSE).</p>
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
     * <b>summary</b> : 
     * <p>Creates a context store.</p>
     * 
     * @param request CreateContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContextStoreResponse
     */
    public CreateContextStoreResponse createContextStoreWithOptions(String agentSpace, CreateContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextStoreName)) {
            body.put("contextStoreName", request.contextStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            body.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContextStore"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a context store.</p>
     * 
     * @param request CreateContextStoreRequest
     * @return CreateContextStoreResponse
     */
    public CreateContextStoreResponse createContextStore(String agentSpace, CreateContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContextStoreWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key.</p>
     * 
     * @param request CreateContextStoreAPIKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContextStoreAPIKeyResponse
     */
    public CreateContextStoreAPIKeyResponse createContextStoreAPIKeyWithOptions(String agentSpace, String contextStoreName, CreateContextStoreAPIKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContextStoreAPIKey"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContextStoreAPIKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key.</p>
     * 
     * @param request CreateContextStoreAPIKeyRequest
     * @return CreateContextStoreAPIKeyResponse
     */
    public CreateContextStoreAPIKeyResponse createContextStoreAPIKey(String agentSpace, String contextStoreName, CreateContextStoreAPIKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContextStoreAPIKeyWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a dataset and its field structure in a specified AgentSpace.</p>
     * 
     * @param request CreateDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDatasetWithOptions(String agentSpace, CreateDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("datasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            body.put("schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ttlDays)) {
            body.put("ttlDays", request.ttlDays);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataset"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a dataset and its field structure in a specified AgentSpace.</p>
     * 
     * @param request CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDataset(String agentSpace, CreateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDatasetWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a named historical version for a dataset in a specified agent workspace to preserve the historical state of the dataset. You can call ListDatasetVersions to query version information. When a version is no longer needed, you can call DeleteDatasetVersion to delete it.</p>
     * 
     * @param request CreateDatasetVersionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDatasetVersionResponse
     */
    public CreateDatasetVersionResponse createDatasetVersionWithOptions(String agentSpace, String datasetName, CreateDatasetVersionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDatasetVersion"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/version"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDatasetVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a named historical version for a dataset in a specified agent workspace to preserve the historical state of the dataset. You can call ListDatasetVersions to query version information. When a version is no longer needed, you can call DeleteDatasetVersion to delete it.</p>
     * 
     * @param request CreateDatasetVersionRequest
     * @return CreateDatasetVersionResponse
     */
    public CreateDatasetVersionResponse createDatasetVersion(String agentSpace, String datasetName, CreateDatasetVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDatasetVersionWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server verifies AgentSpace permissions, initializes evaluation result storage, checks the uniqueness of the task name, and asynchronously creates and executes an EvaluationRun based on taskMode and runStrategies.
     * This operation is applicable for running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an evaluation task.</p>
     * 
     * @param request CreateEvaluationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEvaluationTaskResponse
     */
    public CreateEvaluationTaskResponse createEvaluationTaskWithOptions(String agentSpace, CreateEvaluationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            body.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataFilter)) {
            body.put("dataFilter", request.dataFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataType)) {
            body.put("dataType", request.dataType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluators)) {
            body.put("evaluators", request.evaluators);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runStrategies)) {
            body.put("runStrategies", request.runStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskMode)) {
            body.put("taskMode", request.taskMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            body.put("taskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEvaluationTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEvaluationTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server verifies AgentSpace permissions, initializes evaluation result storage, checks the uniqueness of the task name, and asynchronously creates and executes an EvaluationRun based on taskMode and runStrategies.
     * This operation is applicable for running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an evaluation task.</p>
     * 
     * @param request CreateEvaluationTaskRequest
     * @return CreateEvaluationTaskResponse
     */
    public CreateEvaluationTaskResponse createEvaluationTask(String agentSpace, CreateEvaluationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEvaluationTaskWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an evaluator.</p>
     * 
     * @param request CreateEvaluatorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEvaluatorResponse
     */
    public CreateEvaluatorResponse createEvaluatorWithOptions(String agentSpace, CreateEvaluatorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotations)) {
            body.put("annotations", request.annotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricName)) {
            body.put("metricName", request.metricName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            body.put("properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skills)) {
            body.put("skills", request.skills);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionDescription)) {
            body.put("versionDescription", request.versionDescription);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEvaluator"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEvaluatorResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an evaluator.</p>
     * 
     * @param request CreateEvaluatorRequest
     * @return CreateEvaluatorResponse
     */
    public CreateEvaluatorResponse createEvaluator(String agentSpace, CreateEvaluatorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEvaluatorWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an evaluator skill.</p>
     * 
     * @param request CreateEvaluatorSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEvaluatorSkillResponse
     */
    public CreateEvaluatorSkillResponse createEvaluatorSkillWithOptions(String name, CreateEvaluatorSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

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

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorVersion)) {
            body.put("evaluatorVersion", request.evaluatorVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            body.put("skillName", request.skillName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEvaluatorSkill"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluator/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEvaluatorSkillResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an evaluator skill.</p>
     * 
     * @param request CreateEvaluatorSkillRequest
     * @return CreateEvaluatorSkillResponse
     */
    public CreateEvaluatorSkillResponse createEvaluatorSkill(String name, CreateEvaluatorSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEvaluatorSkillWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentPlan to create an experiment plan in a specified AgentSpace. This operation is used to define the configuration for an offline or online experiment, including the data source, optional evaluators, and experiment groups required for online experiments. After the plan is created, call CreateExperimentRun to initiate the execution.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an experiment plan.</p>
     * 
     * @param request CreateExperimentPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateExperimentPlanResponse
     */
    public CreateExperimentPlanResponse createExperimentPlanWithOptions(String agentSpace, CreateExperimentPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetId)) {
            body.put("datasetId", request.datasetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetVersion)) {
            body.put("datasetVersion", request.datasetVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluators)) {
            body.put("evaluators", request.evaluators);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experimentType)) {
            body.put("experimentType", request.experimentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experiments)) {
            body.put("experiments", request.experiments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            body.put("input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planName)) {
            body.put("planName", request.planName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.querySql)) {
            body.put("querySql", request.querySql);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.selectedItemIds)) {
            body.put("selectedItemIds", request.selectedItemIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateExperimentPlan"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experiments/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/plans"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateExperimentPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentPlan to create an experiment plan in a specified AgentSpace. This operation is used to define the configuration for an offline or online experiment, including the data source, optional evaluators, and experiment groups required for online experiments. After the plan is created, call CreateExperimentRun to initiate the execution.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an experiment plan.</p>
     * 
     * @param request CreateExperimentPlanRequest
     * @return CreateExperimentPlanResponse
     */
    public CreateExperimentPlanResponse createExperimentPlan(String agentSpace, CreateExperimentPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createExperimentPlanWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentRun to initiate an experiment run based on an existing experiment plan. For online experiments, you typically only need to pass <code>experimentPlanId</code>. For offline experiments, you must pass <code>offlineExperiments</code> (1 to 5).</p>
     * 
     * <b>summary</b> : 
     * <p>Executes an experiment.</p>
     * 
     * @param request CreateExperimentRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateExperimentRunResponse
     */
    public CreateExperimentRunResponse createExperimentRunWithOptions(String agentSpace, CreateExperimentRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.completedAt)) {
            body.put("completedAt", request.completedAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.completedTasks)) {
            body.put("completedTasks", request.completedTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executedAt)) {
            body.put("executedAt", request.executedAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experimentPlanId)) {
            body.put("experimentPlanId", request.experimentPlanId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.failedTasks)) {
            body.put("failedTasks", request.failedTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.offlineExperiments)) {
            body.put("offlineExperiments", request.offlineExperiments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recordName)) {
            body.put("recordName", request.recordName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.totalTasks)) {
            body.put("totalTasks", request.totalTasks);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateExperimentRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experimentruns/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/execute"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateExperimentRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentRun to initiate an experiment run based on an existing experiment plan. For online experiments, you typically only need to pass <code>experimentPlanId</code>. For offline experiments, you must pass <code>offlineExperiments</code> (1 to 5).</p>
     * 
     * <b>summary</b> : 
     * <p>Executes an experiment.</p>
     * 
     * @param request CreateExperimentRunRequest
     * @return CreateExperimentRunResponse
     */
    public CreateExperimentRunResponse createExperimentRun(String agentSpace, CreateExperimentRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createExperimentRunWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a gym.</p>
     * 
     * @param request CreateGymRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGymResponse
     */
    public CreateGymResponse createGymWithOptions(String agentSpace, CreateGymRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gymId)) {
            body.put("gymId", request.gymId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGym"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGymResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a gym.</p>
     * 
     * @param request CreateGymRequest
     * @return CreateGymResponse
     */
    public CreateGymResponse createGym(String agentSpace, CreateGymRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createGymWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Call this operation once before using the global assistant for the first time, and set name to agentloop_bot. Repeatedly creating an agent with the same name under the same Alibaba Cloud account returns a success response and retains the existing configurations. After creation, you can call GetLoopieAgent to query the agent or call CreateLoopieThread to create a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Loopie agent for the current Alibaba Cloud account.</p>
     * 
     * @param request CreateLoopieAgentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateLoopieAgentResponse
     */
    public CreateLoopieAgentResponse createLoopieAgentWithOptions(CreateLoopieAgentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateLoopieAgent"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateLoopieAgentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Call this operation once before using the global assistant for the first time, and set name to agentloop_bot. Repeatedly creating an agent with the same name under the same Alibaba Cloud account returns a success response and retains the existing configurations. After creation, you can call GetLoopieAgent to query the agent or call CreateLoopieThread to create a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Loopie agent for the current Alibaba Cloud account.</p>
     * 
     * @param request CreateLoopieAgentRequest
     * @return CreateLoopieAgentResponse
     */
    public CreateLoopieAgentResponse createLoopieAgent(CreateLoopieAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createLoopieAgentWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before the expire time, submit a form to the host by using OSS PostObject in multipart/form-data format, and ensure that the file field is placed at the end. The form key is the dir concatenated with the file name. The artifact path used for subsequent queries and downloads is the artifactPath concatenated with the file name. The file size cannot exceed maxSize. Files with the same name in the same directory are overwritten. Use a unique subdirectory or file name, keep the upload credentials secure, and do not write them to logs.</p>
     * 
     * <b>summary</b> : 
     * <p>Requests temporary upload credentials to directly upload files to the Loopie artifact directory.</p>
     * 
     * @param request CreateLoopieArtifactUploadTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateLoopieArtifactUploadTokenResponse
     */
    public CreateLoopieArtifactUploadTokenResponse createLoopieArtifactUploadTokenWithOptions(CreateLoopieArtifactUploadTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            body.put("artifactPath", request.artifactPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateLoopieArtifactUploadToken"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agent/artifact/uploadToken"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateLoopieArtifactUploadTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before the expire time, submit a form to the host by using OSS PostObject in multipart/form-data format, and ensure that the file field is placed at the end. The form key is the dir concatenated with the file name. The artifact path used for subsequent queries and downloads is the artifactPath concatenated with the file name. The file size cannot exceed maxSize. Files with the same name in the same directory are overwritten. Use a unique subdirectory or file name, keep the upload credentials secure, and do not write them to logs.</p>
     * 
     * <b>summary</b> : 
     * <p>Requests temporary upload credentials to directly upload files to the Loopie artifact directory.</p>
     * 
     * @param request CreateLoopieArtifactUploadTokenRequest
     * @return CreateLoopieArtifactUploadTokenResponse
     */
    public CreateLoopieArtifactUploadTokenResponse createLoopieArtifactUploadToken(CreateLoopieArtifactUploadTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createLoopieArtifactUploadTokenWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before using this operation for the first time, call <code>CreateLoopieAgent</code> to initialize <code>agentloop_bot</code>. In <code>attributes</code>, <code>agentspace</code>, <code>entry_type</code> (fixed to <code>global_assistant</code>), and <code>business_region</code> are required. Save the returned <code>threadId</code> and reuse it in subsequent conversations. Repeated calls create multiple sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Loopie session and returns the session ID used to send messages and query history.</p>
     * 
     * @param request CreateLoopieThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateLoopieThreadResponse
     */
    public CreateLoopieThreadResponse createLoopieThreadWithOptions(String name, CreateLoopieThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentspace)) {
            body.put("agentspace", request.agentspace);
        }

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
            new TeaPair("action", "CreateLoopieThread"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateLoopieThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before using this operation for the first time, call <code>CreateLoopieAgent</code> to initialize <code>agentloop_bot</code>. In <code>attributes</code>, <code>agentspace</code>, <code>entry_type</code> (fixed to <code>global_assistant</code>), and <code>business_region</code> are required. Save the returned <code>threadId</code> and reuse it in subsequent conversations. Repeated calls create multiple sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Loopie session and returns the session ID used to send messages and query history.</p>
     * 
     * @param request CreateLoopieThreadRequest
     * @return CreateLoopieThreadResponse
     */
    public CreateLoopieThreadResponse createLoopieThread(String name, CreateLoopieThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createLoopieThreadWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a synchronous multimodal evaluation on a single image or audio/video file and directly returns the score.</p>
     * 
     * @param request CreateMultiModalTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMultiModalTaskResponse
     */
    public CreateMultiModalTaskResponse createMultiModalTaskWithOptions(CreateMultiModalTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            body.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.args)) {
            body.put("args", request.args);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.arn)) {
            body.put("arn", request.arn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorRef)) {
            body.put("evaluatorRef", request.evaluatorRef);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossRegion)) {
            body.put("ossRegion", request.ossRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            body.put("prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            body.put("taskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMultiModalTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/media-processings"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMultiModalTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a synchronous multimodal evaluation on a single image or audio/video file and directly returns the score.</p>
     * 
     * @param request CreateMultiModalTaskRequest
     * @return CreateMultiModalTaskResponse
     */
    public CreateMultiModalTaskResponse createMultiModalTask(CreateMultiModalTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMultiModalTaskWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an optimization project and prepares associated resources. Returns 400 InvalidParameter if a parameter is invalid, 404 AgentSpaceNotExist if the space does not exist, and 409 OptimizationProjectAlreadyExist if the name or canonicalized dataset key is already in use. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, and 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an optimization project.</p>
     * 
     * @param request CreateOptimizationProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOptimizationProjectResponse
     */
    public CreateOptimizationProjectResponse createOptimizationProjectWithOptions(String agentSpace, CreateOptimizationProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("projectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOptimizationProject"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizationprojects"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOptimizationProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an optimization project and prepares associated resources. Returns 400 InvalidParameter if a parameter is invalid, 404 AgentSpaceNotExist if the space does not exist, and 409 OptimizationProjectAlreadyExist if the name or canonicalized dataset key is already in use. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, and 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an optimization project.</p>
     * 
     * @param request CreateOptimizationProjectRequest
     * @return CreateOptimizationProjectResponse
     */
    public CreateOptimizationProjectResponse createOptimizationProject(String agentSpace, CreateOptimizationProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createOptimizationProjectWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a run for the specified optimization task and returns the run ID. When preview is set to true, an independent preview run is executed to generate candidate results and evidence. The preview run does not publish candidate artifacts or advance the formal run history.</p>
     * 
     * @param request CreateOptimizeRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOptimizeRunResponse
     */
    public CreateOptimizeRunResponse createOptimizeRunWithOptions(String agentSpace, String optimizeTaskName, CreateOptimizeRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            body.put("input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.preview)) {
            body.put("preview", request.preview);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOptimizeRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + "/runs"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOptimizeRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a run for the specified optimization task and returns the run ID. When preview is set to true, an independent preview run is executed to generate candidate results and evidence. The preview run does not publish candidate artifacts or advance the formal run history.</p>
     * 
     * @param request CreateOptimizeRunRequest
     * @return CreateOptimizeRunResponse
     */
    public CreateOptimizeRunResponse createOptimizeRun(String agentSpace, String optimizeTaskName, CreateOptimizeRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createOptimizeRunWithOptions(agentSpace, optimizeTaskName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an optimization task in a specified AgentSpace, and configures the task type, status, and type-specific parameters. Optional prompts only support inline Markdown.</p>
     * 
     * @param request CreateOptimizeTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOptimizeTaskResponse
     */
    public CreateOptimizeTaskResponse createOptimizeTaskWithOptions(String agentSpace, CreateOptimizeTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.optimizeTaskName)) {
            body.put("optimizeTaskName", request.optimizeTaskName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOptimizeTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOptimizeTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an optimization task in a specified AgentSpace, and configures the task type, status, and type-specific parameters. Optional prompts only support inline Markdown.</p>
     * 
     * @param request CreateOptimizeTaskRequest
     * @return CreateOptimizeTaskResponse
     */
    public CreateOptimizeTaskResponse createOptimizeTask(String agentSpace, CreateOptimizeTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createOptimizeTaskWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>OSS import</h2>
     * <ul>
     * <li>Set <code>source.type</code> to <code>oss</code>, and specify <code>format</code>, <code>region</code>, <code>roleArn</code>, and <code>uri</code> in <code>source.oss</code>. Omit <code>source.inputFields</code>. For <code>formatOptions</code>, you can only omit it or pass an empty object <code>{}</code>.</li>
     * <li>Valid values for <code>format</code>: <code>media</code> (audio and video), <code>mcap</code> (MCAP), and <code>lerobot</code> (LeRobot). To import data directly, set <code>pipeline.nodes</code> to <code>[]</code>. Audio and video (<code>media</code>) and MCAP (<code>mcap</code>) only support the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The <code>id</code> of each node must be non-empty and unique within the same pipeline.</li>
     * <li>Set <code>sink.type</code> to <code>dataset</code>, and specify an existing dataset in the same agent space by using <code>sink.dataset</code>. The destination dataset must contain all output fields, and the field types must be compatible. You can call <code>PreviewPipeline</code> to view the output fields first.</li>
     * <li>Set <code>executePolicy.mode</code> to <code>RunOnce</code>. You can omit <code>runOnce</code>. OSS import ignores time windows. If a time field is passed, the value must be an integer.</li>
     * <li>The import scope is re-determined upon submission. During formal execution, the service first checks whether the audio, video, and MCAP files exist, are non-empty, and are readable, and then processes each record. A successful preview does not guarantee that the files can be imported.</li>
     * <li>A successful creation indicates that the asynchronous task has been accepted. Use the pipeline name to call <code>ListPipelineRuns</code> to query the import progress and results.</li>
     * </ul>
     * <h3>Sample OSS creation request</h3>
     * <pre><code class="language-json">{
     *   &quot;pipelineName&quot;: &quot;robot_import_example&quot;,
     *   &quot;pipeline&quot;: {&quot;nodes&quot;: []},
     *   &quot;source&quot;: {&quot;type&quot;: &quot;oss&quot;, &quot;oss&quot;: {&quot;format&quot;: &quot;lerobot&quot;, &quot;region&quot;: &quot;cn-beijing&quot;, &quot;roleArn&quot;: &quot;acs:ram::1234567890123456:role/oss-reader&quot;, &quot;uri&quot;: &quot;oss://example-bucket/robot-datasets/&quot;}},
     *   &quot;sink&quot;: {&quot;type&quot;: &quot;dataset&quot;, &quot;dataset&quot;: {&quot;agentSpace&quot;: &quot;my-agent-space&quot;, &quot;dataset&quot;: &quot;robot-import-target&quot;}},
     *   &quot;executePolicy&quot;: {&quot;mode&quot;: &quot;RunOnce&quot;}
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Creates a pipeline. When an OSS data source is used, an import task is asynchronously executed after the pipeline is created.</p>
     * 
     * @param request CreatePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePipelineResponse
     */
    public CreatePipelineResponse createPipelineWithOptions(String agentSpace, CreatePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executePolicy)) {
            body.put("executePolicy", request.executePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipeline)) {
            body.put("pipeline", request.pipeline);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineKind)) {
            body.put("pipelineKind", request.pipelineKind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sink)) {
            body.put("sink", request.sink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePipelineResponse());
    }

    /**
     * <b>description</b> :
     * <h2>OSS import</h2>
     * <ul>
     * <li>Set <code>source.type</code> to <code>oss</code>, and specify <code>format</code>, <code>region</code>, <code>roleArn</code>, and <code>uri</code> in <code>source.oss</code>. Omit <code>source.inputFields</code>. For <code>formatOptions</code>, you can only omit it or pass an empty object <code>{}</code>.</li>
     * <li>Valid values for <code>format</code>: <code>media</code> (audio and video), <code>mcap</code> (MCAP), and <code>lerobot</code> (LeRobot). To import data directly, set <code>pipeline.nodes</code> to <code>[]</code>. Audio and video (<code>media</code>) and MCAP (<code>mcap</code>) only support the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The <code>id</code> of each node must be non-empty and unique within the same pipeline.</li>
     * <li>Set <code>sink.type</code> to <code>dataset</code>, and specify an existing dataset in the same agent space by using <code>sink.dataset</code>. The destination dataset must contain all output fields, and the field types must be compatible. You can call <code>PreviewPipeline</code> to view the output fields first.</li>
     * <li>Set <code>executePolicy.mode</code> to <code>RunOnce</code>. You can omit <code>runOnce</code>. OSS import ignores time windows. If a time field is passed, the value must be an integer.</li>
     * <li>The import scope is re-determined upon submission. During formal execution, the service first checks whether the audio, video, and MCAP files exist, are non-empty, and are readable, and then processes each record. A successful preview does not guarantee that the files can be imported.</li>
     * <li>A successful creation indicates that the asynchronous task has been accepted. Use the pipeline name to call <code>ListPipelineRuns</code> to query the import progress and results.</li>
     * </ul>
     * <h3>Sample OSS creation request</h3>
     * <pre><code class="language-json">{
     *   &quot;pipelineName&quot;: &quot;robot_import_example&quot;,
     *   &quot;pipeline&quot;: {&quot;nodes&quot;: []},
     *   &quot;source&quot;: {&quot;type&quot;: &quot;oss&quot;, &quot;oss&quot;: {&quot;format&quot;: &quot;lerobot&quot;, &quot;region&quot;: &quot;cn-beijing&quot;, &quot;roleArn&quot;: &quot;acs:ram::1234567890123456:role/oss-reader&quot;, &quot;uri&quot;: &quot;oss://example-bucket/robot-datasets/&quot;}},
     *   &quot;sink&quot;: {&quot;type&quot;: &quot;dataset&quot;, &quot;dataset&quot;: {&quot;agentSpace&quot;: &quot;my-agent-space&quot;, &quot;dataset&quot;: &quot;robot-import-target&quot;}},
     *   &quot;executePolicy&quot;: {&quot;mode&quot;: &quot;RunOnce&quot;}
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Creates a pipeline. When an OSS data source is used, an import task is asynchronously executed after the pipeline is created.</p>
     * 
     * @param request CreatePipelineRequest
     * @return CreatePipelineResponse
     */
    public CreatePipelineResponse createPipeline(String agentSpace, CreatePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPipelineWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AgentSpace.</p>
     * 
     * @param request DeleteAgentSpaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgentSpaceResponse
     */
    public DeleteAgentSpaceResponse deleteAgentSpaceWithOptions(String agentSpace, DeleteAgentSpaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deleteCmsWorkspace)) {
            query.put("deleteCmsWorkspace", request.deleteCmsWorkspace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deleteMseNamespace)) {
            query.put("deleteMseNamespace", request.deleteMseNamespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deleteSlsProject)) {
            query.put("deleteSlsProject", request.deleteSlsProject);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgentSpace"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgentSpaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AgentSpace.</p>
     * 
     * @param request DeleteAgentSpaceRequest
     * @return DeleteAgentSpaceResponse
     */
    public DeleteAgentSpaceResponse deleteAgentSpace(String agentSpace, DeleteAgentSpaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAgentSpaceWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context store.</p>
     * 
     * @param request DeleteContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextStoreResponse
     */
    public DeleteContextStoreResponse deleteContextStoreWithOptions(String agentSpace, String contextStoreName, DeleteContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deleteOutputDataset)) {
            query.put("deleteOutputDataset", request.deleteOutputDataset);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContextStore"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context store.</p>
     * 
     * @param request DeleteContextStoreRequest
     * @return DeleteContextStoreResponse
     */
    public DeleteContextStoreResponse deleteContextStore(String agentSpace, String contextStoreName, DeleteContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextStoreWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Delete an API key</p>
     * 
     * @param request DeleteContextStoreAPIKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextStoreAPIKeyResponse
     */
    public DeleteContextStoreAPIKeyResponse deleteContextStoreAPIKeyWithOptions(String agentSpace, String contextStoreName, String name, DeleteContextStoreAPIKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContextStoreAPIKey"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextStoreAPIKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Delete an API key</p>
     * 
     * @param request DeleteContextStoreAPIKeyRequest
     * @return DeleteContextStoreAPIKeyResponse
     */
    public DeleteContextStoreAPIKeyResponse deleteContextStoreAPIKey(String agentSpace, String contextStoreName, String name, DeleteContextStoreAPIKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextStoreAPIKeyWithOptions(agentSpace, contextStoreName, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDatasetWithOptions(String agentSpace, String datasetName, DeleteDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataset"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDataset(String agentSpace, String datasetName, DeleteDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDatasetWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a historical version of a dataset in a specified agent space. After the deletion, the version no longer appears in the list returned by ListDatasetVersions. This operation does not delete the dataset itself, current data, or other historical versions.</p>
     * 
     * @param request DeleteDatasetVersionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDatasetVersionResponse
     */
    public DeleteDatasetVersionResponse deleteDatasetVersionWithOptions(String agentSpace, String datasetName, String version, DeleteDatasetVersionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDatasetVersion"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/version/" + com.aliyun.openapiutil.Client.getEncodeParam(version) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDatasetVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a historical version of a dataset in a specified agent space. After the deletion, the version no longer appears in the list returned by ListDatasetVersions. This operation does not delete the dataset itself, current data, or other historical versions.</p>
     * 
     * @param request DeleteDatasetVersionRequest
     * @return DeleteDatasetVersionResponse
     */
    public DeleteDatasetVersionResponse deleteDatasetVersion(String agentSpace, String datasetName, String version, DeleteDatasetVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDatasetVersionWithOptions(agentSpace, datasetName, version, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluation run.</p>
     * 
     * @param request DeleteEvaluationRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEvaluationRunResponse
     */
    public DeleteEvaluationRunResponse deleteEvaluationRunWithOptions(String agentSpace, String taskId, String runId, DeleteEvaluationRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEvaluationRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/run/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEvaluationRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluation run.</p>
     * 
     * @param request DeleteEvaluationRunRequest
     * @return DeleteEvaluationRunResponse
     */
    public DeleteEvaluationRunResponse deleteEvaluationRun(String agentSpace, String taskId, String runId, DeleteEvaluationRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEvaluationRunWithOptions(agentSpace, taskId, runId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluation task.</p>
     * 
     * @param request DeleteEvaluationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEvaluationTaskResponse
     */
    public DeleteEvaluationTaskResponse deleteEvaluationTaskWithOptions(String agentSpace, String taskId, DeleteEvaluationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEvaluationTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEvaluationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluation task.</p>
     * 
     * @param request DeleteEvaluationTaskRequest
     * @return DeleteEvaluationTaskResponse
     */
    public DeleteEvaluationTaskResponse deleteEvaluationTask(String agentSpace, String taskId, DeleteEvaluationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEvaluationTaskWithOptions(agentSpace, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluator.</p>
     * 
     * @param request DeleteEvaluatorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEvaluatorResponse
     */
    public DeleteEvaluatorResponse deleteEvaluatorWithOptions(String agentSpace, String name, DeleteEvaluatorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "DeleteEvaluator"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEvaluatorResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluator.</p>
     * 
     * @param request DeleteEvaluatorRequest
     * @return DeleteEvaluatorResponse
     */
    public DeleteEvaluatorResponse deleteEvaluator(String agentSpace, String name, DeleteEvaluatorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEvaluatorWithOptions(agentSpace, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluator skill.</p>
     * 
     * @param request DeleteEvaluatorSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEvaluatorSkillResponse
     */
    public DeleteEvaluatorSkillResponse deleteEvaluatorSkillWithOptions(String name, String skillName, DeleteEvaluatorSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorVersion)) {
            query.put("evaluatorVersion", request.evaluatorVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEvaluatorSkill"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluator/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEvaluatorSkillResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an evaluator skill.</p>
     * 
     * @param request DeleteEvaluatorSkillRequest
     * @return DeleteEvaluatorSkillResponse
     */
    public DeleteEvaluatorSkillResponse deleteEvaluatorSkill(String name, String skillName, DeleteEvaluatorSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEvaluatorSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentPlan to delete a specified experiment plan. After deletion, no new executions can be initiated based on this plan. Existing experiment records can still be queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an experiment plan.</p>
     * 
     * @param request DeleteExperimentPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteExperimentPlanResponse
     */
    public DeleteExperimentPlanResponse deleteExperimentPlanWithOptions(String agentSpace, String planId, DeleteExperimentPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteExperimentPlan"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experiments/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteExperimentPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentPlan to delete a specified experiment plan. After deletion, no new executions can be initiated based on this plan. Existing experiment records can still be queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an experiment plan.</p>
     * 
     * @param request DeleteExperimentPlanRequest
     * @return DeleteExperimentPlanResponse
     */
    public DeleteExperimentPlanResponse deleteExperimentPlan(String agentSpace, String planId, DeleteExperimentPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteExperimentPlanWithOptions(agentSpace, planId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentRun to delete a specified experiment run record. Deleting a record does not delete the experiment plan to which it belongs.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an experiment record.</p>
     * 
     * @param request DeleteExperimentRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteExperimentRunResponse
     */
    public DeleteExperimentRunResponse deleteExperimentRunWithOptions(String agentSpace, String recordId, DeleteExperimentRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteExperimentRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experimentruns/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/records/" + com.aliyun.openapiutil.Client.getEncodeParam(recordId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteExperimentRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentRun to delete a specified experiment run record. Deleting a record does not delete the experiment plan to which it belongs.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an experiment record.</p>
     * 
     * @param request DeleteExperimentRunRequest
     * @return DeleteExperimentRunResponse
     */
    public DeleteExperimentRunResponse deleteExperimentRun(String agentSpace, String recordId, DeleteExperimentRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteExperimentRunWithOptions(agentSpace, recordId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gym.</p>
     * 
     * @param request DeleteGymRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGymResponse
     */
    public DeleteGymResponse deleteGymWithOptions(String agentSpace, String gymId, DeleteGymRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.force)) {
            query.put("force", request.force);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGym"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms/" + com.aliyun.openapiutil.Client.getEncodeParam(gymId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGymResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gym.</p>
     * 
     * @param request DeleteGymRequest
     * @return DeleteGymResponse
     */
    public DeleteGymResponse deleteGym(String agentSpace, String gymId, DeleteGymRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteGymWithOptions(agentSpace, gymId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a project and its self-managed exclusive nodes by name. By default, self-managed exclusive datasets are also deleted. External or shared resources are retained. If a project with the same name is recreated, subsequent requests apply to the new project. Returns deleted=true even if the project is already deleted or does not exist. Returns 404 AgentSpaceNotExist if the AgentSpace does not exist. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, or 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an optimization project.</p>
     * 
     * @param request DeleteOptimizationProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOptimizationProjectResponse
     */
    public DeleteOptimizationProjectResponse deleteOptimizationProjectWithOptions(String agentSpace, String projectName, DeleteOptimizationProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.retainData)) {
            query.put("retainData", request.retainData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOptimizationProject"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizationprojects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOptimizationProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a project and its self-managed exclusive nodes by name. By default, self-managed exclusive datasets are also deleted. External or shared resources are retained. If a project with the same name is recreated, subsequent requests apply to the new project. Returns deleted=true even if the project is already deleted or does not exist. Returns 404 AgentSpaceNotExist if the AgentSpace does not exist. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, or 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an optimization project.</p>
     * 
     * @param request DeleteOptimizationProjectRequest
     * @return DeleteOptimizationProjectResponse
     */
    public DeleteOptimizationProjectResponse deleteOptimizationProject(String agentSpace, String projectName, DeleteOptimizationProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteOptimizationProjectWithOptions(agentSpace, projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an optimization task in a specified AgentSpace.</p>
     * 
     * @param request DeleteOptimizeTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOptimizeTaskResponse
     */
    public DeleteOptimizeTaskResponse deleteOptimizeTaskWithOptions(String agentSpace, String optimizeTaskName, DeleteOptimizeTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOptimizeTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOptimizeTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an optimization task in a specified AgentSpace.</p>
     * 
     * @param request DeleteOptimizeTaskRequest
     * @return DeleteOptimizeTaskResponse
     */
    public DeleteOptimizeTaskResponse deleteOptimizeTask(String agentSpace, String optimizeTaskName, DeleteOptimizeTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteOptimizeTaskWithOptions(agentSpace, optimizeTaskName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a pipeline.</p>
     * 
     * @param request DeletePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePipelineResponse
     */
    public DeletePipelineResponse deletePipelineWithOptions(String agentSpace, String pipelineName, DeletePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a pipeline.</p>
     * 
     * @param request DeletePipelineRequest
     * @return DeletePipelineResponse
     */
    public DeletePipelineResponse deletePipeline(String agentSpace, String pipelineName, DeletePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a single draft or published snapshot of a specified AgentSpace by draft ID. If the draft does not exist, the operation still returns a success response, and the deleted field indicates whether a record was actually deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a historical user pipeline draft.</p>
     * 
     * @param request DeletePipelineDraftRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePipelineDraftResponse
     */
    public DeletePipelineDraftResponse deletePipelineDraftWithOptions(String agentSpace, String draftId, DeletePipelineDraftRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePipelineDraft"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(draftId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePipelineDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a single draft or published snapshot of a specified AgentSpace by draft ID. If the draft does not exist, the operation still returns a success response, and the deleted field indicates whether a record was actually deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a historical user pipeline draft.</p>
     * 
     * @param request DeletePipelineDraftRequest
     * @return DeletePipelineDraftResponse
     */
    public DeletePipelineDraftResponse deletePipelineDraft(String agentSpace, String draftId, DeletePipelineDraftRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePipelineDraftWithOptions(agentSpace, draftId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(DescribeRegionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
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
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/regions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeRegionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server validates AgentSpace permissions, initializes evaluation result storage, checks task name uniqueness, and asynchronously creates and executes an EvaluationRun based on <code>taskMode</code> and <code>runStrategies</code>.
     * This operation is applicable to running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * <b>summary</b> : 
     * <p>Executes a query statement.</p>
     * 
     * @param request ExecuteQueryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExecuteQueryResponse
     */
    public ExecuteQueryResponse executeQueryWithOptions(String agentSpace, String datasetName, ExecuteQueryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotationFilter)) {
            body.put("annotationFilter", request.annotationFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            body.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.length)) {
            body.put("length", request.length);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxOutputLength)) {
            body.put("maxOutputLength", request.maxOutputLength);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.offset)) {
            body.put("offset", request.offset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            body.put("to", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExecuteQuery"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExecuteQueryResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server validates AgentSpace permissions, initializes evaluation result storage, checks task name uniqueness, and asynchronously creates and executes an EvaluationRun based on <code>taskMode</code> and <code>runStrategies</code>.
     * This operation is applicable to running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * <b>summary</b> : 
     * <p>Executes a query statement.</p>
     * 
     * @param request ExecuteQueryRequest
     * @return ExecuteQueryResponse
     */
    public ExecuteQueryResponse executeQuery(String agentSpace, String datasetName, ExecuteQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.executeQueryWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an AgentSpace.</p>
     * 
     * @param request GetAgentSpaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgentSpaceResponse
     */
    public GetAgentSpaceResponse getAgentSpaceWithOptions(String agentSpace, GetAgentSpaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgentSpace"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgentSpaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an AgentSpace.</p>
     * 
     * @param request GetAgentSpaceRequest
     * @return GetAgentSpaceResponse
     */
    public GetAgentSpaceResponse getAgentSpace(String agentSpace, GetAgentSpaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAgentSpaceWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>GET /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolates data by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>Reads only the conversion list of the corresponding type. It does not create audit configurations or check whether the conversion object is online or the conversion task is healthy.</li>
     * <li>An HTTP 200 response returns the id and selected fields, excluding requestId. If the object is not selected or the current AgentSpace does not have an audit configuration, selected is set to false instead of returning a 404 error.</li>
     * <li>An error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether an audit conversion object is selected.</p>
     * 
     * @param request GetAuditConversionSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAuditConversionSourceResponse
     */
    public GetAuditConversionSourceResponse getAuditConversionSourceWithOptions(String agentSpace, String type, String instanceID, GetAuditConversionSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAuditConversionSource"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/audit/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceID) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAuditConversionSourceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>GET /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolates data by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>Reads only the conversion list of the corresponding type. It does not create audit configurations or check whether the conversion object is online or the conversion task is healthy.</li>
     * <li>An HTTP 200 response returns the id and selected fields, excluding requestId. If the object is not selected or the current AgentSpace does not have an audit configuration, selected is set to false instead of returning a 404 error.</li>
     * <li>An error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether an audit conversion object is selected.</p>
     * 
     * @param request GetAuditConversionSourceRequest
     * @return GetAuditConversionSourceResponse
     */
    public GetAuditConversionSourceResponse getAuditConversionSource(String agentSpace, String type, String instanceID, GetAuditConversionSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAuditConversionSourceWithOptions(agentSpace, type, instanceID, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the context store.</p>
     * 
     * @param request GetContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetContextStoreResponse
     */
    public GetContextStoreResponse getContextStoreWithOptions(String agentSpace, String contextStoreName, GetContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetContextStore"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the context store.</p>
     * 
     * @param request GetContextStoreRequest
     * @return GetContextStoreResponse
     */
    public GetContextStoreResponse getContextStore(String agentSpace, String contextStoreName, GetContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getContextStoreWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an API key.</p>
     * 
     * @param request GetContextStoreAPIKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetContextStoreAPIKeyResponse
     */
    public GetContextStoreAPIKeyResponse getContextStoreAPIKeyWithOptions(String agentSpace, String contextStoreName, String name, GetContextStoreAPIKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetContextStoreAPIKey"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetContextStoreAPIKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an API key.</p>
     * 
     * @param request GetContextStoreAPIKeyRequest
     * @return GetContextStoreAPIKeyResponse
     */
    public GetContextStoreAPIKeyResponse getContextStoreAPIKey(String agentSpace, String contextStoreName, String name, GetContextStoreAPIKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getContextStoreAPIKeyWithOptions(agentSpace, contextStoreName, name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>If no version is specified, this operation queries the current dataset. If a created version number is provided, it queries the corresponding historical version. You can obtain the version list by calling ListDatasetVersions. The returned schema describes the field structure of the dataset. To read the data content, call ExecuteQuery.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the description, field structure, labels, and favorite status of a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDatasetWithOptions(String agentSpace, String datasetName, GetDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "GetDataset"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <p>If no version is specified, this operation queries the current dataset. If a created version number is provided, it queries the corresponding historical version. You can obtain the version list by calling ListDatasetVersions. The returned schema describes the field structure of the dataset. To read the data content, call ExecuteQuery.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the description, field structure, labels, and favorite status of a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDataset(String agentSpace, String datasetName, GetDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDatasetWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluation run.</p>
     * 
     * @param request GetEvaluationRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEvaluationRunResponse
     */
    public GetEvaluationRunResponse getEvaluationRunWithOptions(String agentSpace, String taskId, String runId, GetEvaluationRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEvaluationRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/run/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEvaluationRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluation run.</p>
     * 
     * @param request GetEvaluationRunRequest
     * @return GetEvaluationRunResponse
     */
    public GetEvaluationRunResponse getEvaluationRun(String agentSpace, String taskId, String runId, GetEvaluationRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEvaluationRunWithOptions(agentSpace, taskId, runId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluation task.</p>
     * 
     * @param request GetEvaluationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEvaluationTaskResponse
     */
    public GetEvaluationTaskResponse getEvaluationTaskWithOptions(String agentSpace, String taskId, GetEvaluationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEvaluationTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEvaluationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluation task.</p>
     * 
     * @param request GetEvaluationTaskRequest
     * @return GetEvaluationTaskResponse
     */
    public GetEvaluationTaskResponse getEvaluationTask(String agentSpace, String taskId, GetEvaluationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEvaluationTaskWithOptions(agentSpace, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluator.</p>
     * 
     * @param request GetEvaluatorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEvaluatorResponse
     */
    public GetEvaluatorResponse getEvaluatorWithOptions(String agentSpace, String name, GetEvaluatorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "GetEvaluator"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEvaluatorResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluator.</p>
     * 
     * @param request GetEvaluatorRequest
     * @return GetEvaluatorResponse
     */
    public GetEvaluatorResponse getEvaluator(String agentSpace, String name, GetEvaluatorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEvaluatorWithOptions(agentSpace, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluator skill.</p>
     * 
     * @param request GetEvaluatorSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEvaluatorSkillResponse
     */
    public GetEvaluatorSkillResponse getEvaluatorSkillWithOptions(String name, String skillName, GetEvaluatorSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorVersion)) {
            query.put("evaluatorVersion", request.evaluatorVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEvaluatorSkill"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluator/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEvaluatorSkillResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an evaluator skill.</p>
     * 
     * @param request GetEvaluatorSkillRequest
     * @return GetEvaluatorSkillResponse
     */
    public GetEvaluatorSkillResponse getEvaluatorSkill(String name, String skillName, GetEvaluatorSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEvaluatorSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the complete configuration of a specified experiment plan, including experiment groups, data sources, evaluators, and timestamps.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an experiment plan.</p>
     * 
     * @param request GetExperimentPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetExperimentPlanResponse
     */
    public GetExperimentPlanResponse getExperimentPlanWithOptions(String agentSpace, String planId, GetExperimentPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetExperimentPlan"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experiments/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetExperimentPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the complete configuration of a specified experiment plan, including experiment groups, data sources, evaluators, and timestamps.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an experiment plan.</p>
     * 
     * @param request GetExperimentPlanRequest
     * @return GetExperimentPlanResponse
     */
    public GetExperimentPlanResponse getExperimentPlan(String agentSpace, String planId, GetExperimentPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getExperimentPlanWithOptions(agentSpace, planId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls GetExperimentRun to query the details of an experiment run, including the status, progress, configuration snapshot, and associated evaluation task ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an experiment run.</p>
     * 
     * @param request GetExperimentRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetExperimentRunResponse
     */
    public GetExperimentRunResponse getExperimentRunWithOptions(String agentSpace, String recordId, GetExperimentRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetExperimentRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experimentruns/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/records/" + com.aliyun.openapiutil.Client.getEncodeParam(recordId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetExperimentRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls GetExperimentRun to query the details of an experiment run, including the status, progress, configuration snapshot, and associated evaluation task ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an experiment run.</p>
     * 
     * @param request GetExperimentRunRequest
     * @return GetExperimentRunResponse
     */
    public GetExperimentRunResponse getExperimentRun(String agentSpace, String recordId, GetExperimentRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getExperimentRunWithOptions(agentSpace, recordId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a gym.</p>
     * 
     * @param request GetGymRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGymResponse
     */
    public GetGymResponse getGymWithOptions(String agentSpace, String gymId, GetGymRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.includeAssets)) {
            query.put("includeAssets", request.includeAssets);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGym"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms/" + com.aliyun.openapiutil.Client.getEncodeParam(gymId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGymResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a gym.</p>
     * 
     * @param request GetGymRequest
     * @return GetGymResponse
     */
    public GetGymResponse getGym(String agentSpace, String gymId, GetGymRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGymWithOptions(agentSpace, gymId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Currently, the <code>name</code> parameter is fixed to <code>agentloop_bot</code>. Call <code>CreateLoopieAgent</code> to initialize the agent before the first use.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie agent of the current Alibaba Cloud account by business name.</p>
     * 
     * @param request GetLoopieAgentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLoopieAgentResponse
     */
    public GetLoopieAgentResponse getLoopieAgentWithOptions(String name, GetLoopieAgentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLoopieAgent"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLoopieAgentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Currently, the <code>name</code> parameter is fixed to <code>agentloop_bot</code>. Call <code>CreateLoopieAgent</code> to initialize the agent before the first use.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie agent of the current Alibaba Cloud account by business name.</p>
     * 
     * @param request GetLoopieAgentRequest
     * @return GetLoopieAgentResponse
     */
    public GetLoopieAgentResponse getLoopieAgent(String name, GetLoopieAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLoopieAgentWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use the download URL before the returned <code>expire</code> time. The <code>artifactPath</code> must point to a specific file and cannot end with a slash (<code>/</code>). The URL contains signature information. Do not write it to logs or forward it to unauthorized personnel. If the URL expires, you can request a new one.</p>
     * 
     * <b>summary</b> : 
     * <p>Generates a temporary download URL for a specified Loopie artifact file.</p>
     * 
     * @param request GetLoopieArtifactDownloadUrlRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLoopieArtifactDownloadUrlResponse
     */
    public GetLoopieArtifactDownloadUrlResponse getLoopieArtifactDownloadUrlWithOptions(GetLoopieArtifactDownloadUrlRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLoopieArtifactDownloadUrl"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agent/artifact/downloadUrl"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLoopieArtifactDownloadUrlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use the download URL before the returned <code>expire</code> time. The <code>artifactPath</code> must point to a specific file and cannot end with a slash (<code>/</code>). The URL contains signature information. Do not write it to logs or forward it to unauthorized personnel. If the URL expires, you can request a new one.</p>
     * 
     * <b>summary</b> : 
     * <p>Generates a temporary download URL for a specified Loopie artifact file.</p>
     * 
     * @param request GetLoopieArtifactDownloadUrlRequest
     * @return GetLoopieArtifactDownloadUrlResponse
     */
    public GetLoopieArtifactDownloadUrlResponse getLoopieArtifactDownloadUrl(GetLoopieArtifactDownloadUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLoopieArtifactDownloadUrlWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Obtain the threadId from CreateLoopieThread or ListLoopieThreads. To read historical messages, call GetLoopieThreadData.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the title, status, and context of a Loopie thread based on the thread ID.</p>
     * 
     * @param request GetLoopieThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLoopieThreadResponse
     */
    public GetLoopieThreadResponse getLoopieThreadWithOptions(String name, String threadId, GetLoopieThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLoopieThread"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLoopieThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Obtain the threadId from CreateLoopieThread or ListLoopieThreads. To read historical messages, call GetLoopieThreadData.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the title, status, and context of a Loopie thread based on the thread ID.</p>
     * 
     * @param request GetLoopieThreadRequest
     * @return GetLoopieThreadResponse
     */
    public GetLoopieThreadResponse getLoopieThread(String name, String threadId, GetLoopieThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLoopieThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use the <code>threadId</code> returned by <code>CreateLoopieThread</code> or <code>ListLoopieThreads</code>. Omit <code>nextToken</code> in the first request. If a non-empty <code>nextToken</code> is returned, use it to query the next page of the same session. The structure of a single message is consistent with the <code>CreateChat</code> response. The text of a user\&quot;s historical message may start with the <code>&lt;entry_context&gt;...&lt;/entry_context&gt;</code> system context tag, which can be stripped during display as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the historical messages of a Loopie session by session ID by using paging.</p>
     * 
     * @param request GetLoopieThreadDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLoopieThreadDataResponse
     */
    public GetLoopieThreadDataResponse getLoopieThreadDataWithOptions(String name, String threadId, GetLoopieThreadDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "GetLoopieThreadData"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + "/data"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLoopieThreadDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use the <code>threadId</code> returned by <code>CreateLoopieThread</code> or <code>ListLoopieThreads</code>. Omit <code>nextToken</code> in the first request. If a non-empty <code>nextToken</code> is returned, use it to query the next page of the same session. The structure of a single message is consistent with the <code>CreateChat</code> response. The text of a user\&quot;s historical message may start with the <code>&lt;entry_context&gt;...&lt;/entry_context&gt;</code> system context tag, which can be stripped during display as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the historical messages of a Loopie session by session ID by using paging.</p>
     * 
     * @param request GetLoopieThreadDataRequest
     * @return GetLoopieThreadDataResponse
     */
    public GetLoopieThreadDataResponse getLoopieThreadData(String name, String threadId, GetLoopieThreadDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLoopieThreadDataWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified optimization project and its associated datasets, nodes, and evaluation configurations. If the workspace or project does not exist, the system returns a 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist error, respectively. The error response includes the requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an optimization project.</p>
     * 
     * @param request GetOptimizationProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOptimizationProjectResponse
     */
    public GetOptimizationProjectResponse getOptimizationProjectWithOptions(String agentSpace, String projectName, GetOptimizationProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOptimizationProject"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizationprojects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOptimizationProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified optimization project and its associated datasets, nodes, and evaluation configurations. If the workspace or project does not exist, the system returns a 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist error, respectively. The error response includes the requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an optimization project.</p>
     * 
     * @param request GetOptimizationProjectRequest
     * @return GetOptimizationProjectResponse
     */
    public GetOptimizationProjectResponse getOptimizationProject(String agentSpace, String projectName, GetOptimizationProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOptimizationProjectWithOptions(agentSpace, projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status, errors, execution progress, type-related results, and artifact references of a specified run.</p>
     * 
     * @param request GetOptimizeRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOptimizeRunResponse
     */
    public GetOptimizeRunResponse getOptimizeRunWithOptions(String agentSpace, String optimizeTaskName, String optimizeRunId, GetOptimizeRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOptimizeRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeRunId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOptimizeRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status, errors, execution progress, type-related results, and artifact references of a specified run.</p>
     * 
     * @param request GetOptimizeRunRequest
     * @return GetOptimizeRunResponse
     */
    public GetOptimizeRunResponse getOptimizeRun(String agentSpace, String optimizeTaskName, String optimizeRunId, GetOptimizeRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOptimizeRunWithOptions(agentSpace, optimizeTaskName, optimizeRunId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the type, status, configuration, and scheduling checkpoint of a specified optimization task.</p>
     * 
     * @param request GetOptimizeTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOptimizeTaskResponse
     */
    public GetOptimizeTaskResponse getOptimizeTaskWithOptions(String agentSpace, String optimizeTaskName, GetOptimizeTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOptimizeTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOptimizeTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the type, status, configuration, and scheduling checkpoint of a specified optimization task.</p>
     * 
     * @param request GetOptimizeTaskRequest
     * @return GetOptimizeTaskResponse
     */
    public GetOptimizeTaskResponse getOptimizeTask(String agentSpace, String optimizeTaskName, GetOptimizeTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOptimizeTaskWithOptions(agentSpace, optimizeTaskName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a pipeline.</p>
     * 
     * @param request GetPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPipelineResponse
     */
    public GetPipelineResponse getPipelineWithOptions(String agentSpace, String pipelineName, GetPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a pipeline.</p>
     * 
     * @param request GetPipelineRequest
     * @return GetPipelineResponse
     */
    public GetPipelineResponse getPipeline(String agentSpace, String pipelineName, GetPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a single draft or published snapshot in a specified AgentSpace by draft ID, and returns the summary and full draft content. Returns a 404 error if the draft does not exist.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a single pipeline draft, including the full payload.</p>
     * 
     * @param request GetPipelineDraftRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPipelineDraftResponse
     */
    public GetPipelineDraftResponse getPipelineDraftWithOptions(String agentSpace, String draftId, GetPipelineDraftRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPipelineDraft"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(draftId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPipelineDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a single draft or published snapshot in a specified AgentSpace by draft ID, and returns the summary and full draft content. Returns a 404 error if the draft does not exist.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a single pipeline draft, including the full payload.</p>
     * 
     * @param request GetPipelineDraftRequest
     * @return GetPipelineDraftResponse
     */
    public GetPipelineDraftResponse getPipelineDraft(String agentSpace, String draftId, GetPipelineDraftRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPipelineDraftWithOptions(agentSpace, draftId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Invoke GetPipelineRun to query the details of a single pipeline run, including the data window, execute status, retry information, run statistics, and error message of the fault.</p>
     * <ul>
     * <li>For OSS imports, use <code>status</code> to query the run status, and use <code>work_total</code>, <code>work_success</code>, <code>work_failed</code>, and <code>work_skipped</code> under <code>stats</code> to view the processed row counts and results.</li>
     * <li>When an import fails, check <code>errorCode</code> and <code>errorMessage</code>. The <code>errorMessage</code> can contain the package path or object path, the cause, and up to three failure examples. In the case of package-level failures only, <code>work_failed</code> can still be 0.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single run, including the data window, execute status, retry information, run statistics, and error message of the fault.</p>
     * 
     * @param request GetPipelineRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPipelineRunResponse
     */
    public GetPipelineRunResponse getPipelineRunWithOptions(String agentSpace, String pipelineName, String runId, GetPipelineRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPipelineRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPipelineRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Invoke GetPipelineRun to query the details of a single pipeline run, including the data window, execute status, retry information, run statistics, and error message of the fault.</p>
     * <ul>
     * <li>For OSS imports, use <code>status</code> to query the run status, and use <code>work_total</code>, <code>work_success</code>, <code>work_failed</code>, and <code>work_skipped</code> under <code>stats</code> to view the processed row counts and results.</li>
     * <li>When an import fails, check <code>errorCode</code> and <code>errorMessage</code>. The <code>errorMessage</code> can contain the package path or object path, the cause, and up to three failure examples. In the case of package-level failures only, <code>work_failed</code> can still be 0.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single run, including the data window, execute status, retry information, run statistics, and error message of the fault.</p>
     * 
     * @param request GetPipelineRunRequest
     * @return GetPipelineRunResponse
     */
    public GetPipelineRunResponse getPipelineRun(String agentSpace, String pipelineName, String runId, GetPipelineRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPipelineRunWithOptions(agentSpace, pipelineName, runId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries pipeline run statistics.</p>
     * 
     * @param request GetPipelineStatsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPipelineStatsResponse
     */
    public GetPipelineStatsResponse getPipelineStatsWithOptions(String agentSpace, String pipelineName, GetPipelineStatsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPipelineStats"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/stats"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPipelineStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries pipeline run statistics.</p>
     * 
     * @param request GetPipelineStatsRequest
     * @return GetPipelineStatsResponse
     */
    public GetPipelineStatsResponse getPipelineStats(String agentSpace, String pipelineName, GetPipelineStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPipelineStatsWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Invoke a gym action</p>
     * 
     * @param request InvokeGymActionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InvokeGymActionResponse
     */
    public InvokeGymActionResponse invokeGymActionWithOptions(String agentSpace, String gymId, InvokeGymActionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("params", request.params);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.triggerId)) {
            body.put("triggerId", request.triggerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InvokeGymAction"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms/" + com.aliyun.openapiutil.Client.getEncodeParam(gymId) + "/actions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InvokeGymActionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Invoke a gym action</p>
     * 
     * @param request InvokeGymActionRequest
     * @return InvokeGymActionResponse
     */
    public InvokeGymActionResponse invokeGymAction(String agentSpace, String gymId, InvokeGymActionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.invokeGymActionWithOptions(agentSpace, gymId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Supports filtering by region.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of AgentSpaces.</p>
     * 
     * @param tmpReq ListAgentSpacesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgentSpacesResponse
     */
    public ListAgentSpacesResponse listAgentSpacesWithOptions(ListAgentSpacesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAgentSpacesShrinkRequest request = new ListAgentSpacesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("regionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgentSpaces"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgentSpacesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Supports filtering by region.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of AgentSpaces.</p>
     * 
     * @param request ListAgentSpacesRequest
     * @return ListAgentSpacesResponse
     */
    public ListAgentSpacesResponse listAgentSpaces(ListAgentSpacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAgentSpacesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of API keys.</p>
     * 
     * @param request ListContextStoreAPIKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContextStoreAPIKeysResponse
     */
    public ListContextStoreAPIKeysResponse listContextStoreAPIKeysWithOptions(String agentSpace, String contextStoreName, ListContextStoreAPIKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "ListContextStoreAPIKeys"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContextStoreAPIKeysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of API keys.</p>
     * 
     * @param request ListContextStoreAPIKeysRequest
     * @return ListContextStoreAPIKeysResponse
     */
    public ListContextStoreAPIKeysResponse listContextStoreAPIKeys(String agentSpace, String contextStoreName, ListContextStoreAPIKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContextStoreAPIKeysWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of context stores.</p>
     * 
     * @param request ListContextStoresRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContextStoresResponse
     */
    public ListContextStoresResponse listContextStoresWithOptions(String agentSpace, ListContextStoresRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contextStoreName)) {
            query.put("contextStoreName", request.contextStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            query.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("sourceType", request.sourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListContextStores"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContextStoresResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of context stores.</p>
     * 
     * @param request ListContextStoresRequest
     * @return ListContextStoresResponse
     */
    public ListContextStoresResponse listContextStores(String agentSpace, ListContextStoresRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContextStoresWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the historical versions of a dataset in a specified agent space and returns the version names, descriptions, and creation time. Deleted versions are not returned in the list. Do not specify nextToken in the first request. For subsequent requests, use the nextToken from the previous response to continue paging.</p>
     * 
     * @param request ListDatasetVersionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatasetVersionsResponse
     */
    public ListDatasetVersionsResponse listDatasetVersionsWithOptions(String agentSpace, String datasetName, ListDatasetVersionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "ListDatasetVersions"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/version"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatasetVersionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the historical versions of a dataset in a specified agent space and returns the version names, descriptions, and creation time. Deleted versions are not returned in the list. Do not specify nextToken in the first request. For subsequent requests, use the nextToken from the previous response to continue paging.</p>
     * 
     * @param request ListDatasetVersionsRequest
     * @return ListDatasetVersionsResponse
     */
    public ListDatasetVersionsResponse listDatasetVersions(String agentSpace, String datasetName, ListDatasetVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDatasetVersionsWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can filter datasets by a substring of the dataset name and by labels. The results prioritize favorited datasets and are sorted in descending order of creation time. Do not pass nextToken in the first request. For subsequent requests, use the nextToken returned in the response and keep the filter conditions and page size consistent. Pagination ends when an empty token is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for datasets in a specified AgentSpace.</p>
     * 
     * @param tmpReq ListDatasetsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasetsWithOptions(String agentSpace, ListDatasetsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListDatasetsShrinkRequest request = new ListDatasetsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labels)) {
            request.labelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labels, "labels", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("datasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelsShrink)) {
            query.put("labels", request.labelsShrink);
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
            new TeaPair("action", "ListDatasets"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatasetsResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can filter datasets by a substring of the dataset name and by labels. The results prioritize favorited datasets and are sorted in descending order of creation time. Do not pass nextToken in the first request. For subsequent requests, use the nextToken returned in the response and keep the filter conditions and page size consistent. Pagination ends when an empty token is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for datasets in a specified AgentSpace.</p>
     * 
     * @param request ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasets(String agentSpace, ListDatasetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDatasetsWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluation runs.</p>
     * 
     * @param request ListEvaluationRunsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEvaluationRunsResponse
     */
    public ListEvaluationRunsResponse listEvaluationRunsWithOptions(String agentSpace, String taskId, ListEvaluationRunsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runType)) {
            query.put("runType", request.runType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEvaluationRuns"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/runs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEvaluationRunsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluation runs.</p>
     * 
     * @param request ListEvaluationRunsRequest
     * @return ListEvaluationRunsResponse
     */
    public ListEvaluationRunsResponse listEvaluationRuns(String agentSpace, String taskId, ListEvaluationRunsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEvaluationRunsWithOptions(agentSpace, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the evaluation task list.</p>
     * 
     * @param request ListEvaluationTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEvaluationTasksResponse
     */
    public ListEvaluationTasksResponse listEvaluationTasksWithOptions(ListEvaluationTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataType)) {
            query.put("dataType", request.dataType);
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

        if (!com.aliyun.teautil.Common.isUnset(request.taskMode)) {
            query.put("taskMode", request.taskMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            query.put("taskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEvaluationTasks"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEvaluationTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the evaluation task list.</p>
     * 
     * @param request ListEvaluationTasksRequest
     * @return ListEvaluationTasksResponse
     */
    public ListEvaluationTasksResponse listEvaluationTasks(ListEvaluationTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEvaluationTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluator skills.</p>
     * 
     * @param request ListEvaluatorSkillsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEvaluatorSkillsResponse
     */
    public ListEvaluatorSkillsResponse listEvaluatorSkillsWithOptions(String name, ListEvaluatorSkillsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorVersion)) {
            query.put("evaluatorVersion", request.evaluatorVersion);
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
            new TeaPair("action", "ListEvaluatorSkills"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluator/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skills"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEvaluatorSkillsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluator skills.</p>
     * 
     * @param request ListEvaluatorSkillsRequest
     * @return ListEvaluatorSkillsResponse
     */
    public ListEvaluatorSkillsResponse listEvaluatorSkills(String name, ListEvaluatorSkillsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEvaluatorSkillsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluators.</p>
     * 
     * @param request ListEvaluatorsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEvaluatorsResponse
     */
    public ListEvaluatorsResponse listEvaluatorsWithOptions(ListEvaluatorsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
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

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEvaluators"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEvaluatorsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of evaluators.</p>
     * 
     * @param request ListEvaluatorsRequest
     * @return ListEvaluatorsResponse
     */
    public ListEvaluatorsResponse listEvaluators(ListEvaluatorsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEvaluatorsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentPlans to query the list of experiment plans under a specified AgentSpace for the current account. This operation supports fuzzy match by plan name, filtering by status, and pagination by using <code>offset</code> and <code>limit</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of experiment plans.</p>
     * 
     * @param request ListExperimentPlansRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListExperimentPlansResponse
     */
    public ListExperimentPlansResponse listExperimentPlansWithOptions(String agentSpace, ListExperimentPlansRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            query.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.offset)) {
            query.put("offset", request.offset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planName)) {
            query.put("planName", request.planName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListExperimentPlans"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experiments/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/plans"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListExperimentPlansResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentPlans to query the list of experiment plans under a specified AgentSpace for the current account. This operation supports fuzzy match by plan name, filtering by status, and pagination by using <code>offset</code> and <code>limit</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of experiment plans.</p>
     * 
     * @param request ListExperimentPlansRequest
     * @return ListExperimentPlansResponse
     */
    public ListExperimentPlansResponse listExperimentPlans(String agentSpace, ListExperimentPlansRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listExperimentPlansWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentRuns to query the experiment execution records of the current account in a specified AgentSpace. You can filter records by status, dataset, plan name, and experiment name, and use <code>page</code> and <code>pageSize</code> for pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of experiment runs.</p>
     * 
     * @param request ListExperimentRunsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListExperimentRunsResponse
     */
    public ListExperimentRunsResponse listExperimentRunsWithOptions(String agentSpace, ListExperimentRunsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetId)) {
            query.put("datasetId", request.datasetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experimentName)) {
            query.put("experimentName", request.experimentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planName)) {
            query.put("planName", request.planName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListExperimentRuns"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experimentruns/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/records"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListExperimentRunsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentRuns to query the experiment execution records of the current account in a specified AgentSpace. You can filter records by status, dataset, plan name, and experiment name, and use <code>page</code> and <code>pageSize</code> for pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of experiment runs.</p>
     * 
     * @param request ListExperimentRunsRequest
     * @return ListExperimentRunsResponse
     */
    public ListExperimentRunsResponse listExperimentRuns(String agentSpace, ListExperimentRunsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listExperimentRunsWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gyms.</p>
     * 
     * @param request ListGymsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGymsResponse
     */
    public ListGymsResponse listGymsWithOptions(String agentSpace, ListGymsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.desiredState)) {
            query.put("desiredState", request.desiredState);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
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

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGyms"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGymsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gyms.</p>
     * 
     * @param request ListGymsRequest
     * @return ListGymsResponse
     */
    public ListGymsResponse listGyms(String agentSpace, ListGymsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGymsWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The session artifact directory uses <code>threads/{threadId}/</code>, and the upload directory uses <code>upload/</code> (replace the placeholder with the actual session ID). The path must not contain <code>..</code>, backslashes, or control characters. When downloading a file, pass the returned file <code>path</code> to <code>GetLoopieArtifactDownloadUrl</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie artifact files and subdirectory in a specified folder by using paging.</p>
     * 
     * @param request ListLoopieArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListLoopieArtifactsResponse
     */
    public ListLoopieArtifactsResponse listLoopieArtifactsWithOptions(String name, ListLoopieArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "ListLoopieArtifacts"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListLoopieArtifactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>The session artifact directory uses <code>threads/{threadId}/</code>, and the upload directory uses <code>upload/</code> (replace the placeholder with the actual session ID). The path must not contain <code>..</code>, backslashes, or control characters. When downloading a file, pass the returned file <code>path</code> to <code>GetLoopieArtifactDownloadUrl</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie artifact files and subdirectory in a specified folder by using paging.</p>
     * 
     * @param request ListLoopieArtifactsRequest
     * @return ListLoopieArtifactsResponse
     */
    public ListLoopieArtifactsResponse listLoopieArtifacts(String name, ListLoopieArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listLoopieArtifactsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Omit nextToken in the first request. If a non-empty nextToken is returned, continue pagination with the same filter conditions, even if the threads array on the current page is empty. When filtering for global assistant sessions, filter by attributes.entry_type equal to global_assistant in the returned items.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie session list by paging to retrieve information such as session IDs, titles, and statuses.</p>
     * 
     * @param request ListLoopieThreadsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListLoopieThreadsResponse
     */
    public ListLoopieThreadsResponse listLoopieThreadsWithOptions(String name, ListLoopieThreadsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentspace)) {
            query.put("agentspace", request.agentspace);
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

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("objectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectType)) {
            query.put("objectType", request.objectType);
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
            new TeaPair("action", "ListLoopieThreads"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/agents/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListLoopieThreadsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Omit nextToken in the first request. If a non-empty nextToken is returned, continue pagination with the same filter conditions, even if the threads array on the current page is empty. When filtering for global assistant sessions, filter by attributes.entry_type equal to global_assistant in the returned items.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the Loopie session list by paging to retrieve information such as session IDs, titles, and statuses.</p>
     * 
     * @param request ListLoopieThreadsRequest
     * @return ListLoopieThreadsResponse
     */
    public ListLoopieThreadsResponse listLoopieThreads(String name, ListLoopieThreadsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listLoopieThreadsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of optimization projects in the Active state within an AgentSpace in ascending order by project name. Returns a 400 InvalidParameter fault if the paging parameters are invalid, and a 404 AgentSpaceNotExist fault if the space does not exist. The fault response includes the requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists optimization projects.</p>
     * 
     * @param request ListOptimizationProjectsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOptimizationProjectsResponse
     */
    public ListOptimizationProjectsResponse listOptimizationProjectsWithOptions(String agentSpace, ListOptimizationProjectsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "ListOptimizationProjects"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizationprojects"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOptimizationProjectsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of optimization projects in the Active state within an AgentSpace in ascending order by project name. Returns a 400 InvalidParameter fault if the paging parameters are invalid, and a 404 AgentSpaceNotExist fault if the space does not exist. The fault response includes the requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists optimization projects.</p>
     * 
     * @param request ListOptimizationProjectsRequest
     * @return ListOptimizationProjectsResponse
     */
    public ListOptimizationProjectsResponse listOptimizationProjects(String agentSpace, ListOptimizationProjectsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOptimizationProjectsWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the run records of a specified optimization task. Full result references and frozen outputs are queried by calling GetOptimizeRun.</p>
     * 
     * @param tmpReq ListOptimizeRunsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOptimizeRunsResponse
     */
    public ListOptimizeRunsResponse listOptimizeRunsWithOptions(String agentSpace, String optimizeTaskName, ListOptimizeRunsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListOptimizeRunsShrinkRequest request = new ListOptimizeRunsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filters)) {
            request.filtersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filters, "filters", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filtersShrink)) {
            query.put("filters", request.filtersShrink);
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

        if (!com.aliyun.teautil.Common.isUnset(request.windowStartTimeBegin)) {
            query.put("windowStartTimeBegin", request.windowStartTimeBegin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.windowStartTimeEnd)) {
            query.put("windowStartTimeEnd", request.windowStartTimeEnd);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOptimizeRuns"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + "/runs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOptimizeRunsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the run records of a specified optimization task. Full result references and frozen outputs are queried by calling GetOptimizeRun.</p>
     * 
     * @param request ListOptimizeRunsRequest
     * @return ListOptimizeRunsResponse
     */
    public ListOptimizeRunsResponse listOptimizeRuns(String agentSpace, String optimizeTaskName, ListOptimizeRunsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOptimizeRunsWithOptions(agentSpace, optimizeTaskName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for optimization tasks in a specified AgentSpace and returns the task status, configuration, and scheduling checkpoints.</p>
     * 
     * @param request ListOptimizeTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOptimizeTasksResponse
     */
    public ListOptimizeTasksResponse listOptimizeTasksWithOptions(String agentSpace, ListOptimizeTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.hasActiveRun)) {
            query.put("hasActiveRun", request.hasActiveRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namePrefix)) {
            query.put("namePrefix", request.namePrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOptimizeTasks"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOptimizeTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for optimization tasks in a specified AgentSpace and returns the task status, configuration, and scheduling checkpoints.</p>
     * 
     * @param request ListOptimizeTasksRequest
     * @return ListOptimizeTasksResponse
     */
    public ListOptimizeTasksResponse listOptimizeTasks(String agentSpace, ListOptimizeTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOptimizeTasksWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries draft or published snapshot summaries for a specified AgentSpace by associated pipeline name and draft type. The list does not return the full draft content.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of pipeline draft summaries. Supports filtering by associated pipeline name and draft type.</p>
     * 
     * @param request ListPipelineDraftsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPipelineDraftsResponse
     */
    public ListPipelineDraftsResponse listPipelineDraftsWithOptions(String agentSpace, ListPipelineDraftsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.draftType)) {
            query.put("draftType", request.draftType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            query.put("pipelineName", request.pipelineName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPipelineDrafts"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline-drafts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPipelineDraftsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries draft or published snapshot summaries for a specified AgentSpace by associated pipeline name and draft type. The list does not return the full draft content.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of pipeline draft summaries. Supports filtering by associated pipeline name and draft type.</p>
     * 
     * @param request ListPipelineDraftsRequest
     * @return ListPipelineDraftsResponse
     */
    public ListPipelineDraftsResponse listPipelineDrafts(String agentSpace, ListPipelineDraftsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPipelineDraftsWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls the ListPipelineRuns operation to query the pipeline run history. You can filter the results by status, trigger type, and time range, and use cursor-based pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the pipeline run history. This operation supports filtering by status, trigger type, and time range, and uses cursor-based pagination.</p>
     * 
     * @param request ListPipelineRunsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPipelineRunsResponse
     */
    public ListPipelineRunsResponse listPipelineRunsWithOptions(String agentSpace, String pipelineName, ListPipelineRunsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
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

        if (!com.aliyun.teautil.Common.isUnset(request.triggerType)) {
            query.put("triggerType", request.triggerType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPipelineRuns"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/runs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPipelineRunsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls the ListPipelineRuns operation to query the pipeline run history. You can filter the results by status, trigger type, and time range, and use cursor-based pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the pipeline run history. This operation supports filtering by status, trigger type, and time range, and uses cursor-based pagination.</p>
     * 
     * @param request ListPipelineRunsRequest
     * @return ListPipelineRunsResponse
     */
    public ListPipelineRunsResponse listPipelineRuns(String agentSpace, String pipelineName, ListPipelineRunsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPipelineRunsWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls ListPipelines to query a list of pipelines. Supports filtering by name, schedule type, and schedule status, and uses cursor-based pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of pipelines. Supports filtering by name, schedule type, and schedule status, and uses cursor-based pagination.</p>
     * 
     * @param request ListPipelinesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPipelinesResponse
     */
    public ListPipelinesResponse listPipelinesWithOptions(String agentSpace, ListPipelinesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineKind)) {
            query.put("pipelineKind", request.pipelineKind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            query.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleStatus)) {
            query.put("scheduleStatus", request.scheduleStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleType)) {
            query.put("scheduleType", request.scheduleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinkName)) {
            query.put("sinkName", request.sinkName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPipelines"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPipelinesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls ListPipelines to query a list of pipelines. Supports filtering by name, schedule type, and schedule status, and uses cursor-based pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of pipelines. Supports filtering by name, schedule type, and schedule status, and uses cursor-based pagination.</p>
     * 
     * @param request ListPipelinesRequest
     * @return ListPipelinesResponse
     */
    public ListPipelinesResponse listPipelines(String agentSpace, ListPipelinesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPipelinesWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the resources associated with tags.</p>
     * 
     * @param tmpReq ListTagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListTagResourcesShrinkRequest request = new ListTagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "resourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("resourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the resources associated with tags.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Pauses a pipeline.</p>
     * 
     * @param request PausePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PausePipelineResponse
     */
    public PausePipelineResponse pausePipelineWithOptions(String agentSpace, String pipelineName, PausePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.reason)) {
            body.put("reason", request.reason);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PausePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/pause"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PausePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Pauses a pipeline.</p>
     * 
     * @param request PausePipelineRequest
     * @return PausePipelineResponse
     */
    public PausePipelineResponse pausePipeline(String agentSpace, String pipelineName, PausePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.pausePipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>agentSpace must be an AgentSpace created under the current account.</li>
     * <li>source.type supports <code>logstore</code>, <code>dataset</code>, <code>trace</code>, and <code>oss</code>. If you select <code>logstore</code>, the project and Logstore used must be authorized in the AgentSpace and reside in the same region.</li>
     * <li>If you select <code>oss</code>, specify source.oss and omit source.inputFields. The server infers the input fields and ignores fromTime and toTime. To preview directly, set pipeline.nodes to <code>[]</code>. Audio, video (<code>media</code>), and MCAP (<code>mcap</code>) support only the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The id of each node must be non-empty and unique within the same pipeline.</li>
     * <li>When previewing audio, video, and MCAP, the directory still lists objects, but no HEAD requests are sent to candidate files. A successful preview does not guarantee that the files can be imported. During formal execution, the service checks whether the files exist, are non-empty, and are readable before processing records.</li>
     * <li>For other sources, you must pass a non-empty pipeline.nodes array and provide fromTime and toTime in Unix seconds. fromTime must be less than toTime.</li>
     * <li>The preview returns up to 5 samples and filters out internal fields of the data source. OSS tries up to 5 candidate records per batch. Records that fail to be processed or are filtered out also count towards the limit, and no additional samples are provided. If the sample is empty but the schema can be inferred, meta.schema is still returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Previews a pipeline. Runs a trial query based on the specified data source, node orchestration, and time range without creating pipeline resources, and returns a small amount of sample data to authenticate parameter settings and preview processing results.</p>
     * 
     * @param request PreviewPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PreviewPipelineResponse
     */
    public PreviewPipelineResponse previewPipelineWithOptions(String agentSpace, PreviewPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fromTime)) {
            body.put("fromTime", request.fromTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipeline)) {
            body.put("pipeline", request.pipeline);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toTime)) {
            body.put("toTime", request.toTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PreviewPipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/preview"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PreviewPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>agentSpace must be an AgentSpace created under the current account.</li>
     * <li>source.type supports <code>logstore</code>, <code>dataset</code>, <code>trace</code>, and <code>oss</code>. If you select <code>logstore</code>, the project and Logstore used must be authorized in the AgentSpace and reside in the same region.</li>
     * <li>If you select <code>oss</code>, specify source.oss and omit source.inputFields. The server infers the input fields and ignores fromTime and toTime. To preview directly, set pipeline.nodes to <code>[]</code>. Audio, video (<code>media</code>), and MCAP (<code>mcap</code>) support only the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The id of each node must be non-empty and unique within the same pipeline.</li>
     * <li>When previewing audio, video, and MCAP, the directory still lists objects, but no HEAD requests are sent to candidate files. A successful preview does not guarantee that the files can be imported. During formal execution, the service checks whether the files exist, are non-empty, and are readable before processing records.</li>
     * <li>For other sources, you must pass a non-empty pipeline.nodes array and provide fromTime and toTime in Unix seconds. fromTime must be less than toTime.</li>
     * <li>The preview returns up to 5 samples and filters out internal fields of the data source. OSS tries up to 5 candidate records per batch. Records that fail to be processed or are filtered out also count towards the limit, and no additional samples are provided. If the sample is empty but the schema can be inferred, meta.schema is still returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Previews a pipeline. Runs a trial query based on the specified data source, node orchestration, and time range without creating pipeline resources, and returns a small amount of sample data to authenticate parameter settings and preview processing results.</p>
     * 
     * @param request PreviewPipelineRequest
     * @return PreviewPipelineResponse
     */
    public PreviewPipelineResponse previewPipeline(String agentSpace, PreviewPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.previewPipelineWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates or updates a draft by draft ID in the specified AgentSpace. To save a published snapshot, provide the pipeline name and use published:<pipelineName> as the draft ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves or updates a single pipeline draft or published snapshot.</p>
     * 
     * @param request PutPipelineDraftRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PutPipelineDraftResponse
     */
    public PutPipelineDraftResponse putPipelineDraftWithOptions(String agentSpace, String draftId, PutPipelineDraftRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.draftType)) {
            body.put("draftType", request.draftType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payload)) {
            body.put("payload", request.payload);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.summary)) {
            body.put("summary", request.summary);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PutPipelineDraft"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(draftId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PutPipelineDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates or updates a draft by draft ID in the specified AgentSpace. To save a published snapshot, provide the pipeline name and use published:<pipelineName> as the draft ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves or updates a single pipeline draft or published snapshot.</p>
     * 
     * @param request PutPipelineDraftRequest
     * @return PutPipelineDraftResponse
     */
    public PutPipelineDraftResponse putPipelineDraft(String agentSpace, String draftId, PutPipelineDraftRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.putPipelineDraftWithOptions(agentSpace, draftId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>DELETE /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} includes only three required path parameters and does not include a JSON request body or query parameters.</li>
     * <li>Data is isolated by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only the ID in configJson.audit_enabled_gateway_instances is removed. If type is set to trace, only the ID in configJson.audit_enabled_trace_apps is removed. Other configuration fields are retained.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the unselected state. Repeated calls when the member is unselected also return 204 instead of 404. If the current AgentSpace does not have an audit configuration, a new configuration is not created for the delete operation.</li>
     * <li>The removal operation only modifies the list membership and does not synchronously stop the transformation task. After the change takes effect, the coordinator asynchronously processes the task changes.</li>
     * <li>The error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through from the backend as-is.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Removes an audit transformation object from the list.</p>
     * 
     * @param request RemoveAuditConversionSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveAuditConversionSourceResponse
     */
    public RemoveAuditConversionSourceResponse removeAuditConversionSourceWithOptions(String agentSpace, String type, String instanceID, RemoveAuditConversionSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveAuditConversionSource"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/audit/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceID) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveAuditConversionSourceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>DELETE /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} includes only three required path parameters and does not include a JSON request body or query parameters.</li>
     * <li>Data is isolated by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only the ID in configJson.audit_enabled_gateway_instances is removed. If type is set to trace, only the ID in configJson.audit_enabled_trace_apps is removed. Other configuration fields are retained.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the unselected state. Repeated calls when the member is unselected also return 204 instead of 404. If the current AgentSpace does not have an audit configuration, a new configuration is not created for the delete operation.</li>
     * <li>The removal operation only modifies the list membership and does not synchronously stop the transformation task. After the change takes effect, the coordinator asynchronously processes the task changes.</li>
     * <li>The error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through from the backend as-is.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Removes an audit transformation object from the list.</p>
     * 
     * @param request RemoveAuditConversionSourceRequest
     * @return RemoveAuditConversionSourceResponse
     */
    public RemoveAuditConversionSourceResponse removeAuditConversionSource(String agentSpace, String type, String instanceID, RemoveAuditConversionSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.removeAuditConversionSourceWithOptions(agentSpace, type, instanceID, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Resumes a pipeline.</p>
     * 
     * @param request ResumePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResumePipelineResponse
     */
    public ResumePipelineResponse resumePipelineWithOptions(String agentSpace, String pipelineName, ResumePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResumePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/resume"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResumePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Resumes a pipeline.</p>
     * 
     * @param request ResumePipelineRequest
     * @return ResumePipelineResponse
     */
    public ResumePipelineResponse resumePipeline(String agentSpace, String pipelineName, ResumePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.resumePipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Manually triggers a pipeline execution.</p>
     * 
     * @param request RunPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RunPipelineResponse
     */
    public RunPipelineResponse runPipelineWithOptions(String agentSpace, String pipelineName, RunPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backfill)) {
            body.put("backfill", request.backfill);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromTime)) {
            body.put("fromTime", request.fromTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.output)) {
            body.put("output", request.output);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toTime)) {
            body.put("toTime", request.toTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RunPipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/run"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RunPipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Manually triggers a pipeline execution.</p>
     * 
     * @param request RunPipelineRequest
     * @return RunPipelineResponse
     */
    public RunPipelineResponse runPipeline(String agentSpace, String pipelineName, RunPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.runPipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Searches the context.</p>
     * 
     * @param request SearchContextRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchContextResponse
     */
    public SearchContextResponse searchContextWithOptions(String agentSpace, String contextStoreName, SearchContextRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            body.put("filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.formatted)) {
            body.put("formatted", request.formatted);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeInactive)) {
            body.put("includeInactive", request.includeInactive);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            body.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.retrievalOption)) {
            body.put("retrievalOption", request.retrievalOption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategyIds)) {
            body.put("strategyIds", request.strategyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            body.put("threshold", request.threshold);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchContext"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context/search"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchContextResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Searches the context.</p>
     * 
     * @param request SearchContextRequest
     * @return SearchContextResponse
     */
    public SearchContextResponse searchContext(String agentSpace, String contextStoreName, SearchContextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.searchContextWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or updates tags.</p>
     * 
     * @param request TagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            body.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            body.put("tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or updates tags.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.tagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Terminates a pipeline.</p>
     * 
     * @param request TerminatePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return TerminatePipelineResponse
     */
    public TerminatePipelineResponse terminatePipelineWithOptions(String agentSpace, String pipelineName, TerminatePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.reason)) {
            body.put("reason", request.reason);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TerminatePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + "/terminate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TerminatePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Terminates a pipeline.</p>
     * 
     * @param request TerminatePipelineRequest
     * @return TerminatePipelineResponse
     */
    public TerminatePipelineResponse terminatePipeline(String agentSpace, String pipelineName, TerminatePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.terminatePipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disassociates tags.</p>
     * 
     * @param tmpReq UntagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UntagResourcesShrinkRequest request = new UntagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "resourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagKey)) {
            request.tagKeyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagKey, "tagKey", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("all", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("resourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKeyShrink)) {
            query.put("tagKey", request.tagKeyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disassociates tags.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.untagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an AgentSpace.</p>
     * 
     * @param request UpdateAgentSpaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAgentSpaceResponse
     */
    public UpdateAgentSpaceResponse updateAgentSpaceWithOptions(String agentSpace, UpdateAgentSpaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cmsWorkspace)) {
            body.put("cmsWorkspace", request.cmsWorkspace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAgentSpace"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAgentSpaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an AgentSpace.</p>
     * 
     * @param request UpdateAgentSpaceRequest
     * @return UpdateAgentSpaceResponse
     */
    public UpdateAgentSpaceResponse updateAgentSpace(String agentSpace, UpdateAgentSpaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAgentSpaceWithOptions(agentSpace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the context store configuration.</p>
     * 
     * @param request UpdateContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateContextStoreResponse
     */
    public UpdateContextStoreResponse updateContextStoreWithOptions(String agentSpace, String contextStoreName, UpdateContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.changeNote)) {
            body.put("changeNote", request.changeNote);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            body.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRuntimeRecallRevision)) {
            body.put("expectedRuntimeRecallRevision", request.expectedRuntimeRecallRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reason)) {
            body.put("reason", request.reason);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateContextStore"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the context store configuration.</p>
     * 
     * @param request UpdateContextStoreRequest
     * @return UpdateContextStoreResponse
     */
    public UpdateContextStoreResponse updateContextStore(String agentSpace, String contextStoreName, UpdateContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateContextStoreWithOptions(agentSpace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the description of a dataset and adds, renames, or deletes fields based on the target schema.</p>
     * 
     * @param request UpdateDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDatasetWithOptions(String agentSpace, String datasetName, UpdateDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.renames)) {
            body.put("renames", request.renames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            body.put("schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ttlDays)) {
            body.put("ttlDays", request.ttlDays);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataset"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the description of a dataset and adds, renames, or deletes fields based on the target schema.</p>
     * 
     * @param request UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDataset(String agentSpace, String datasetName, UpdateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDatasetWithOptions(agentSpace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluation run.</p>
     * 
     * @param request UpdateEvaluationRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEvaluationRunResponse
     */
    public UpdateEvaluationRunResponse updateEvaluationRunWithOptions(String agentSpace, String taskId, String runId, UpdateEvaluationRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEvaluationRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/run/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEvaluationRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluation run.</p>
     * 
     * @param request UpdateEvaluationRunRequest
     * @return UpdateEvaluationRunResponse
     */
    public UpdateEvaluationRunResponse updateEvaluationRun(String agentSpace, String taskId, String runId, UpdateEvaluationRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEvaluationRunWithOptions(agentSpace, taskId, runId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluation task.</p>
     * 
     * @param request UpdateEvaluationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEvaluationTaskResponse
     */
    public UpdateEvaluationTaskResponse updateEvaluationTaskWithOptions(String agentSpace, String taskId, UpdateEvaluationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataFilter)) {
            body.put("dataFilter", request.dataFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluators)) {
            body.put("evaluators", request.evaluators);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runStrategies)) {
            body.put("runStrategies", request.runStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEvaluationTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluation-task/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEvaluationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluation task.</p>
     * 
     * @param request UpdateEvaluationTaskRequest
     * @return UpdateEvaluationTaskResponse
     */
    public UpdateEvaluationTaskResponse updateEvaluationTask(String agentSpace, String taskId, UpdateEvaluationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEvaluationTaskWithOptions(agentSpace, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluator.</p>
     * 
     * @param request UpdateEvaluatorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEvaluatorResponse
     */
    public UpdateEvaluatorResponse updateEvaluatorWithOptions(String agentSpace, String name, UpdateEvaluatorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotations)) {
            body.put("annotations", request.annotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createVersion)) {
            body.put("createVersion", request.createVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            body.put("properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skills)) {
            body.put("skills", request.skills);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionDescription)) {
            body.put("versionDescription", request.versionDescription);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEvaluator"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEvaluatorResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluator.</p>
     * 
     * @param request UpdateEvaluatorRequest
     * @return UpdateEvaluatorResponse
     */
    public UpdateEvaluatorResponse updateEvaluator(String agentSpace, String name, UpdateEvaluatorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEvaluatorWithOptions(agentSpace, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluator skill.</p>
     * 
     * @param request UpdateEvaluatorSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEvaluatorSkillResponse
     */
    public UpdateEvaluatorSkillResponse updateEvaluatorSkillWithOptions(String name, String skillName, UpdateEvaluatorSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentSpace)) {
            query.put("agentSpace", request.agentSpace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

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

        if (!com.aliyun.teautil.Common.isUnset(request.evaluatorVersion)) {
            body.put("evaluatorVersion", request.evaluatorVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEvaluatorSkill"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluator/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEvaluatorSkillResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an evaluator skill.</p>
     * 
     * @param request UpdateEvaluatorSkillRequest
     * @return UpdateEvaluatorSkillResponse
     */
    public UpdateEvaluatorSkillResponse updateEvaluatorSkill(String name, String skillName, UpdateEvaluatorSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEvaluatorSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Publishes a saved evaluator draft, takes a published version offline, or brings an offline version back online.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the status of an evaluator version.</p>
     * 
     * @param request UpdateEvaluatorVersionStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEvaluatorVersionStatusResponse
     */
    public UpdateEvaluatorVersionStatusResponse updateEvaluatorVersionStatusWithOptions(String agentSpace, String name, UpdateEvaluatorVersionStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expectedStatus)) {
            body.put("expectedStatus", request.expectedStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionDescription)) {
            body.put("versionDescription", request.versionDescription);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEvaluatorVersionStatus"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/evaluators/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/version-status"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEvaluatorVersionStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>Publishes a saved evaluator draft, takes a published version offline, or brings an offline version back online.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the status of an evaluator version.</p>
     * 
     * @param request UpdateEvaluatorVersionStatusRequest
     * @return UpdateEvaluatorVersionStatusResponse
     */
    public UpdateEvaluatorVersionStatusResponse updateEvaluatorVersionStatus(String agentSpace, String name, UpdateEvaluatorVersionStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEvaluatorVersionStatusWithOptions(agentSpace, name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a specified experiment plan by calling UpdateExperimentPlan. Unpassed fields remain unchanged. Only plans created by the current account can be updated.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an experiment plan.</p>
     * 
     * @param request UpdateExperimentPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateExperimentPlanResponse
     */
    public UpdateExperimentPlanResponse updateExperimentPlanWithOptions(String agentSpace, String planId, UpdateExperimentPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetId)) {
            body.put("datasetId", request.datasetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetProject)) {
            body.put("datasetProject", request.datasetProject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetVersion)) {
            body.put("datasetVersion", request.datasetVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluators)) {
            body.put("evaluators", request.evaluators);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experimentType)) {
            body.put("experimentType", request.experimentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experiments)) {
            body.put("experiments", request.experiments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            body.put("input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planName)) {
            body.put("planName", request.planName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.querySql)) {
            body.put("querySql", request.querySql);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.selectedItemIds)) {
            body.put("selectedItemIds", request.selectedItemIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateExperimentPlan"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experiments/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateExperimentPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a specified experiment plan by calling UpdateExperimentPlan. Unpassed fields remain unchanged. Only plans created by the current account can be updated.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an experiment plan.</p>
     * 
     * @param request UpdateExperimentPlanRequest
     * @return UpdateExperimentPlanResponse
     */
    public UpdateExperimentPlanResponse updateExperimentPlan(String agentSpace, String planId, UpdateExperimentPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateExperimentPlanWithOptions(agentSpace, planId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls UpdateExperimentRun to update the name, status, and task counts of an experiment record. Fields that are not specified remain unchanged. Typical sequence for an offline experiment: running → progress writeback → completed.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an experiment run.</p>
     * 
     * @param request UpdateExperimentRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateExperimentRunResponse
     */
    public UpdateExperimentRunResponse updateExperimentRunWithOptions(String agentSpace, String recordId, UpdateExperimentRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.completedAt)) {
            body.put("completedAt", request.completedAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.completedTasks)) {
            body.put("completedTasks", request.completedTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executedAt)) {
            body.put("executedAt", request.executedAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.failedTasks)) {
            body.put("failedTasks", request.failedTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recordName)) {
            body.put("recordName", request.recordName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.totalTasks)) {
            body.put("totalTasks", request.totalTasks);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateExperimentRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/experimentruns/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/records/" + com.aliyun.openapiutil.Client.getEncodeParam(recordId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateExperimentRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls UpdateExperimentRun to update the name, status, and task counts of an experiment record. Fields that are not specified remain unchanged. Typical sequence for an offline experiment: running → progress writeback → completed.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an experiment run.</p>
     * 
     * @param request UpdateExperimentRunRequest
     * @return UpdateExperimentRunResponse
     */
    public UpdateExperimentRunResponse updateExperimentRun(String agentSpace, String recordId, UpdateExperimentRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateExperimentRunWithOptions(agentSpace, recordId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a gym.</p>
     * 
     * @param request UpdateGymRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGymResponse
     */
    public UpdateGymResponse updateGymWithOptions(String agentSpace, String gymId, UpdateGymRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.desiredState)) {
            body.put("desiredState", request.desiredState);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGym"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/gyms/" + com.aliyun.openapiutil.Client.getEncodeParam(gymId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGymResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a gym.</p>
     * 
     * @param request UpdateGymRequest
     * @return UpdateGymResponse
     */
    public UpdateGymResponse updateGym(String agentSpace, String gymId, UpdateGymRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGymWithOptions(agentSpace, gymId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configurations explicitly passed in the request body and synchronizes only the task policies affected by the changes. Returns 400 InvalidParameter if a parameter is invalid. Returns 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist if the space or project does not exist. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs. Returns 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an optimization project.</p>
     * 
     * @param request UpdateOptimizationProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOptimizationProjectResponse
     */
    public UpdateOptimizationProjectResponse updateOptimizationProjectWithOptions(String agentSpace, String projectName, UpdateOptimizationProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOptimizationProject"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizationprojects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOptimizationProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configurations explicitly passed in the request body and synchronizes only the task policies affected by the changes. Returns 400 InvalidParameter if a parameter is invalid. Returns 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist if the space or project does not exist. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs. Returns 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an optimization project.</p>
     * 
     * @param request UpdateOptimizationProjectRequest
     * @return UpdateOptimizationProjectResponse
     */
    public UpdateOptimizationProjectResponse updateOptimizationProject(String agentSpace, String projectName, UpdateOptimizationProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOptimizationProjectWithOptions(agentSpace, projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a run by setting status to Cancelled, or retries a failed artifact application by setting extra.application.action to retry without specifying status.</p>
     * 
     * @param request UpdateOptimizeRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOptimizeRunResponse
     */
    public UpdateOptimizeRunResponse updateOptimizeRunWithOptions(String agentSpace, String optimizeTaskName, String optimizeRunId, UpdateOptimizeRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extra)) {
            body.put("extra", request.extra);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOptimizeRun"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeRunId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOptimizeRunResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a run by setting status to Cancelled, or retries a failed artifact application by setting extra.application.action to retry without specifying status.</p>
     * 
     * @param request UpdateOptimizeRunRequest
     * @return UpdateOptimizeRunResponse
     */
    public UpdateOptimizeRunResponse updateOptimizeRun(String agentSpace, String optimizeTaskName, String optimizeRunId, UpdateOptimizeRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOptimizeRunWithOptions(agentSpace, optimizeTaskName, optimizeRunId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status and type-specific configurations of a specified optimization task.</p>
     * 
     * @param request UpdateOptimizeTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOptimizeTaskResponse
     */
    public UpdateOptimizeTaskResponse updateOptimizeTaskWithOptions(String agentSpace, String optimizeTaskName, UpdateOptimizeTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedUpdateTime)) {
            body.put("expectedUpdateTime", request.expectedUpdateTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOptimizeTask"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/optimizetasks/" + com.aliyun.openapiutil.Client.getEncodeParam(optimizeTaskName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOptimizeTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status and type-specific configurations of a specified optimization task.</p>
     * 
     * @param request UpdateOptimizeTaskRequest
     * @return UpdateOptimizeTaskResponse
     */
    public UpdateOptimizeTaskResponse updateOptimizeTask(String agentSpace, String optimizeTaskName, UpdateOptimizeTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOptimizeTaskWithOptions(agentSpace, optimizeTaskName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a pipeline.</p>
     * 
     * @param request UpdatePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePipelineResponse
     */
    public UpdatePipelineResponse updatePipelineWithOptions(String agentSpace, String pipelineName, UpdatePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executePolicy)) {
            body.put("executePolicy", request.executePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipeline)) {
            body.put("pipeline", request.pipeline);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sink)) {
            body.put("sink", request.sink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePipeline"),
            new TeaPair("version", "2026-05-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/agentspace/" + com.aliyun.openapiutil.Client.getEncodeParam(agentSpace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a pipeline.</p>
     * 
     * @param request UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    public UpdatePipelineResponse updatePipeline(String agentSpace, String pipelineName, UpdatePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePipelineWithOptions(agentSpace, pipelineName, request, headers, runtime);
    }
}
