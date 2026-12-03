// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718;

import com.aliyun.tea.*;
import com.aliyun.ververica20220718.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "ververica";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("ververica", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Executes a scheduled plan.</p>
     * 
     * @param headers ApplyScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ApplyScheduledPlanResponse
     */
    public ApplyScheduledPlanResponse applyScheduledPlanWithOptions(String namespace, String scheduledPlanId, ApplyScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ApplyScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans/" + com.aliyun.openapiutil.Client.getEncodeParam(scheduledPlanId) + "%3Aapply"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ApplyScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes a scheduled plan.</p>
     * @return ApplyScheduledPlanResponse
     */
    public ApplyScheduledPlanResponse applyScheduledPlan(String namespace, String scheduledPlanId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ApplyScheduledPlanHeaders headers = new ApplyScheduledPlanHeaders();
        return this.applyScheduledPlanWithOptions(namespace, scheduledPlanId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>取消调试</p>
     * 
     * @param request CancelSqlPreviewRequest
     * @param headers CancelSqlPreviewHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelSqlPreviewResponse
     */
    public CancelSqlPreviewResponse cancelSqlPreviewWithOptions(String namespace, CancelSqlPreviewRequest request, CancelSqlPreviewHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.queryId)) {
            query.put("queryId", request.queryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionClusterName)) {
            query.put("sessionClusterName", request.sessionClusterName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("sessionId", request.sessionId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelSqlPreview"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-preview/cancel"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelSqlPreviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>取消调试</p>
     * 
     * @param request CancelSqlPreviewRequest
     * @return CancelSqlPreviewResponse
     */
    public CancelSqlPreviewResponse cancelSqlPreview(String namespace, CancelSqlPreviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CancelSqlPreviewHeaders headers = new CancelSqlPreviewHeaders();
        return this.cancelSqlPreviewWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Initiates a streaming conversation with an AI agent.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Initiates a streaming conversation with an AI agent.</p>
     * 
     * @param request ChatAiAgentRequest
     * @param headers ChatAiAgentHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChatAiAgentResponse
     */
    public ChatAiAgentResponse chatAiAgentWithOptions(String namespace, ChatAiAgentRequest request, ChatAiAgentHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.hitlDecisions)) {
            body.put("hitlDecisions", request.hitlDecisions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refs)) {
            body.put("refs", request.refs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            body.put("sessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userMessage)) {
            body.put("userMessage", request.userMessage);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChatAiAgent"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/advisor/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/ai-agent/stream/agent/v2/chat"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChatAiAgentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Initiates a streaming conversation with an AI agent.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Initiates a streaming conversation with an AI agent.</p>
     * 
     * @param request ChatAiAgentRequest
     * @return ChatAiAgentResponse
     */
    public ChatAiAgentResponse chatAiAgent(String namespace, ChatAiAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ChatAiAgentHeaders headers = new ChatAiAgentHeaders();
        return this.chatAiAgentWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a custom role in a specified project workspace and specifies the directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a custom role in a specified project workspace and specifies the directly granted and denied permissions.</p>
     * 
     * @param request CreateCustomRoleRequest
     * @param headers CreateCustomRoleHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCustomRoleResponse
     */
    public CreateCustomRoleResponse createCustomRoleWithOptions(String namespace, CreateCustomRoleRequest request, CreateCustomRoleHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deniedPolicyIds)) {
            body.put("deniedPolicyIds", request.deniedPolicyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyIds)) {
            body.put("policyIds", request.policyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleName)) {
            body.put("roleName", request.roleName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCustomRole"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/rbac/custom-role/full"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCustomRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a custom role in a specified project workspace and specifies the directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a custom role in a specified project workspace and specifies the directly granted and denied permissions.</p>
     * 
     * @param request CreateCustomRoleRequest
     * @return CreateCustomRoleResponse
     */
    public CreateCustomRoleResponse createCustomRole(String namespace, CreateCustomRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateCustomRoleHeaders headers = new CreateCustomRoleHeaders();
        return this.createCustomRoleWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client to make direct calls, append the <code>AlibabaCloud-Agent-Skills/custom</code> identifier to the <code>User-Agent</code> request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a deployed job.</p>
     * 
     * @param request CreateDeploymentRequest
     * @param headers CreateDeploymentHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeploymentResponse
     */
    public CreateDeploymentResponse createDeploymentWithOptions(String namespace, CreateDeploymentRequest request, CreateDeploymentHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeployment"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeploymentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client to make direct calls, append the <code>AlibabaCloud-Agent-Skills/custom</code> identifier to the <code>User-Agent</code> request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a deployed job.</p>
     * 
     * @param request CreateDeploymentRequest
     * @return CreateDeploymentResponse
     */
    public CreateDeploymentResponse createDeployment(String namespace, CreateDeploymentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateDeploymentHeaders headers = new CreateDeploymentHeaders();
        return this.createDeploymentWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a draft for an SQL or data ingestion job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a draft for an SQL or data ingestion job.</p>
     * 
     * @param request CreateDeploymentDraftRequest
     * @param headers CreateDeploymentDraftHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeploymentDraftResponse
     */
    public CreateDeploymentDraftResponse createDeploymentDraftWithOptions(String namespace, CreateDeploymentDraftRequest request, CreateDeploymentDraftHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeploymentDraft"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeploymentDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a draft for an SQL or data ingestion job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a draft for an SQL or data ingestion job.</p>
     * 
     * @param request CreateDeploymentDraftRequest
     * @return CreateDeploymentDraftResponse
     */
    public CreateDeploymentDraftResponse createDeploymentDraft(String namespace, CreateDeploymentDraftRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateDeploymentDraftHeaders headers = new CreateDeploymentDraftHeaders();
        return this.createDeploymentDraftWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a deployment target.</p>
     * 
     * @param request CreateDeploymentTargetRequest
     * @param headers CreateDeploymentTargetHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeploymentTargetResponse
     */
    public CreateDeploymentTargetResponse createDeploymentTargetWithOptions(String namespace, CreateDeploymentTargetRequest request, CreateDeploymentTargetHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentTargetName)) {
            query.put("deploymentTargetName", request.deploymentTargetName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeploymentTarget"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeploymentTargetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a deployment target.</p>
     * 
     * @param request CreateDeploymentTargetRequest
     * @return CreateDeploymentTargetResponse
     */
    public CreateDeploymentTargetResponse createDeploymentTarget(String namespace, CreateDeploymentTargetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateDeploymentTargetHeaders headers = new CreateDeploymentTargetHeaders();
        return this.createDeploymentTargetWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for creating a deployment target only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or a mixed pattern.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">platform\&quot;s official skill encapsulation</a>. If you integrate the OpenAPI client to invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a deployment target.</p>
     * 
     * @param request CreateDeploymentTargetV2Request
     * @param headers CreateDeploymentTargetV2Headers
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeploymentTargetV2Response
     */
    public CreateDeploymentTargetV2Response createDeploymentTargetV2WithOptions(String namespace, CreateDeploymentTargetV2Request request, CreateDeploymentTargetV2Headers headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentTargetName)) {
            query.put("deploymentTargetName", request.deploymentTargetName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeploymentTargetV2"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets/support-elastic"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeploymentTargetV2Response());
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for creating a deployment target only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or a mixed pattern.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">platform\&quot;s official skill encapsulation</a>. If you integrate the OpenAPI client to invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a deployment target.</p>
     * 
     * @param request CreateDeploymentTargetV2Request
     * @return CreateDeploymentTargetV2Response
     */
    public CreateDeploymentTargetV2Response createDeploymentTargetV2(String namespace, CreateDeploymentTargetV2Request request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateDeploymentTargetV2Headers headers = new CreateDeploymentTargetV2Headers();
        return this.createDeploymentTargetV2WithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a folder.</p>
     * 
     * @param request CreateFolderRequest
     * @param headers CreateFolderHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFolderResponse
     */
    public CreateFolderResponse createFolderWithOptions(String namespace, CreateFolderRequest request, CreateFolderHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFolder"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/folder"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFolderResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a folder.</p>
     * 
     * @param request CreateFolderRequest
     * @return CreateFolderResponse
     */
    public CreateFolderResponse createFolder(String namespace, CreateFolderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateFolderHeaders headers = new CreateFolderHeaders();
        return this.createFolderWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Adds a user to a specified workspace and grants the corresponding permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Adds a user to a specified workspace and grants the corresponding permissions.</p>
     * 
     * @param request CreateMemberRequest
     * @param headers CreateMemberHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMemberResponse
     */
    public CreateMemberResponse createMemberWithOptions(String namespace, CreateMemberRequest request, CreateMemberHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMember"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/members"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMemberResponse());
    }

    /**
     * <b>description</b> :
     * <p>Adds a user to a specified workspace and grants the corresponding permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Adds a user to a specified workspace and grants the corresponding permissions.</p>
     * 
     * @param request CreateMemberRequest
     * @return CreateMemberResponse
     */
    public CreateMemberResponse createMember(String namespace, CreateMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateMemberHeaders headers = new CreateMemberHeaders();
        return this.createMemberWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a snapshot.</p>
     * 
     * @param request CreateSavepointRequest
     * @param headers CreateSavepointHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSavepointResponse
     */
    public CreateSavepointResponse createSavepointWithOptions(String namespace, CreateSavepointRequest request, CreateSavepointHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            body.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nativeFormat)) {
            body.put("nativeFormat", request.nativeFormat);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSavepoint"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/savepoints"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSavepointResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a snapshot.</p>
     * 
     * @param request CreateSavepointRequest
     * @return CreateSavepointResponse
     */
    public CreateSavepointResponse createSavepoint(String namespace, CreateSavepointRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateSavepointHeaders headers = new CreateSavepointHeaders();
        return this.createSavepointWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a scheduled plan.</p>
     * 
     * @param request CreateScheduledPlanRequest
     * @param headers CreateScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateScheduledPlanResponse
     */
    public CreateScheduledPlanResponse createScheduledPlanWithOptions(String namespace, CreateScheduledPlanRequest request, CreateScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a scheduled plan.</p>
     * 
     * @param request CreateScheduledPlanRequest
     * @return CreateScheduledPlanResponse
     */
    public CreateScheduledPlanResponse createScheduledPlan(String namespace, CreateScheduledPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateScheduledPlanHeaders headers = new CreateScheduledPlanHeaders();
        return this.createScheduledPlanWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a session cluster.</p>
     * 
     * @param request CreateSessionClusterRequest
     * @param headers CreateSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSessionClusterResponse
     */
    public CreateSessionClusterResponse createSessionClusterWithOptions(String namespace, CreateSessionClusterRequest request, CreateSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a session cluster.</p>
     * 
     * @param request CreateSessionClusterRequest
     * @return CreateSessionClusterResponse
     */
    public CreateSessionClusterResponse createSessionCluster(String namespace, CreateSessionClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateSessionClusterHeaders headers = new CreateSessionClusterHeaders();
        return this.createSessionClusterWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for creating deployment targets only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or mixed pattern.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a SQL query script job file.</p>
     * 
     * @param request CreateSqlFileRequest
     * @param headers CreateSqlFileHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSqlFileResponse
     */
    public CreateSqlFileResponse createSqlFileWithOptions(String namespace, CreateSqlFileRequest request, CreateSqlFileHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSqlFile"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-file"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSqlFileResponse());
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for creating deployment targets only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or mixed pattern.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a SQL query script job file.</p>
     * 
     * @param request CreateSqlFileRequest
     * @return CreateSqlFileResponse
     */
    public CreateSqlFileResponse createSqlFile(String namespace, CreateSqlFileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateSqlFileHeaders headers = new CreateSqlFileHeaders();
        return this.createSqlFileWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Parses all UDF methods in the uploaded JAR or Python package and creates a custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Parses all UDF methods in the uploaded JAR or Python package and creates a custom function file.</p>
     * 
     * @param request CreateUdfArtifactRequest
     * @param headers CreateUdfArtifactHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUdfArtifactResponse
     */
    public CreateUdfArtifactResponse createUdfArtifactWithOptions(String namespace, CreateUdfArtifactRequest request, CreateUdfArtifactHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUdfArtifact"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateUdfArtifactResponse());
    }

    /**
     * <b>description</b> :
     * <p>Parses all UDF methods in the uploaded JAR or Python package and creates a custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Parses all UDF methods in the uploaded JAR or Python package and creates a custom function file.</p>
     * 
     * @param request CreateUdfArtifactRequest
     * @return CreateUdfArtifactResponse
     */
    public CreateUdfArtifactResponse createUdfArtifact(String namespace, CreateUdfArtifactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateUdfArtifactHeaders headers = new CreateUdfArtifactHeaders();
        return this.createUdfArtifactWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a variable.</p>
     * 
     * @param request CreateVariableRequest
     * @param headers CreateVariableHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateVariableResponse
     */
    public CreateVariableResponse createVariableWithOptions(String namespace, CreateVariableRequest request, CreateVariableHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateVariable"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/variables"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateVariableResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a variable.</p>
     * 
     * @param request CreateVariableRequest
     * @return CreateVariableResponse
     */
    public CreateVariableResponse createVariable(String namespace, CreateVariableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateVariableHeaders headers = new CreateVariableHeaders();
        return this.createVariableWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom connector.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a registered custom connector.</p>
     * 
     * @param headers DeleteCustomConnectorHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCustomConnectorResponse
     */
    public DeleteCustomConnectorResponse deleteCustomConnectorWithOptions(String namespace, String connectorName, DeleteCustomConnectorHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCustomConnector"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/connectors/" + com.aliyun.openapiutil.Client.getEncodeParam(connectorName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCustomConnectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom connector.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a registered custom connector.</p>
     * @return DeleteCustomConnectorResponse
     */
    public DeleteCustomConnectorResponse deleteCustomConnector(String namespace, String connectorName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteCustomConnectorHeaders headers = new DeleteCustomConnectorHeaders();
        return this.deleteCustomConnectorWithOptions(namespace, connectorName, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified custom role.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified custom role.</p>
     * 
     * @param request DeleteCustomRoleRequest
     * @param headers DeleteCustomRoleHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCustomRoleResponse
     */
    public DeleteCustomRoleResponse deleteCustomRoleWithOptions(String namespace, String roleId, DeleteCustomRoleRequest request, DeleteCustomRoleHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCustomRole"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/rbac/custom-role/" + com.aliyun.openapiutil.Client.getEncodeParam(roleId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCustomRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified custom role.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified custom role.</p>
     * 
     * @param request DeleteCustomRoleRequest
     * @return DeleteCustomRoleResponse
     */
    public DeleteCustomRoleResponse deleteCustomRole(String namespace, String roleId, DeleteCustomRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteCustomRoleHeaders headers = new DeleteCustomRoleHeaders();
        return this.deleteCustomRoleWithOptions(namespace, roleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a deployed job by job ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a deployed job by job ID.</p>
     * 
     * @param headers DeleteDeploymentHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDeploymentResponse
     */
    public DeleteDeploymentResponse deleteDeploymentWithOptions(String namespace, String deploymentId, DeleteDeploymentHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDeployment"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDeploymentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a deployed job by job ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a deployed job by job ID.</p>
     * @return DeleteDeploymentResponse
     */
    public DeleteDeploymentResponse deleteDeployment(String namespace, String deploymentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteDeploymentHeaders headers = new DeleteDeploymentHeaders();
        return this.deleteDeploymentWithOptions(namespace, deploymentId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes the deployment instance information of a job in a specified workspace and namespace based on the deployed job name. This operation is applicable to scenarios where you want to quickly locate job details by deployment identifier.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the deployment instance information of a job in a specified workspace and namespace based on the deployed job name.</p>
     * 
     * @param request DeleteDeploymentByNameRequest
     * @param headers DeleteDeploymentByNameHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDeploymentByNameResponse
     */
    public DeleteDeploymentByNameResponse deleteDeploymentByNameWithOptions(String namespace, DeleteDeploymentByNameRequest request, DeleteDeploymentByNameHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentName)) {
            query.put("deploymentName", request.deploymentName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDeploymentByName"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/deleteDeployment/byName"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDeploymentByNameResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes the deployment instance information of a job in a specified workspace and namespace based on the deployed job name. This operation is applicable to scenarios where you want to quickly locate job details by deployment identifier.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the deployment instance information of a job in a specified workspace and namespace based on the deployed job name.</p>
     * 
     * @param request DeleteDeploymentByNameRequest
     * @return DeleteDeploymentByNameResponse
     */
    public DeleteDeploymentByNameResponse deleteDeploymentByName(String namespace, DeleteDeploymentByNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteDeploymentByNameHeaders headers = new DeleteDeploymentByNameHeaders();
        return this.deleteDeploymentByNameWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an SQL or data ingestion job draft. You cannot delete the draft if it has an online or running deployment job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SQL or data ingestion job draft. You cannot delete the draft if it has an online or running deployment job.</p>
     * 
     * @param headers DeleteDeploymentDraftHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDeploymentDraftResponse
     */
    public DeleteDeploymentDraftResponse deleteDeploymentDraftWithOptions(String namespace, String deploymentDraftId, DeleteDeploymentDraftHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDeploymentDraft"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentDraftId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDeploymentDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an SQL or data ingestion job draft. You cannot delete the draft if it has an online or running deployment job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SQL or data ingestion job draft. You cannot delete the draft if it has an online or running deployment job.</p>
     * @return DeleteDeploymentDraftResponse
     */
    public DeleteDeploymentDraftResponse deleteDeploymentDraft(String namespace, String deploymentDraftId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteDeploymentDraftHeaders headers = new DeleteDeploymentDraftHeaders();
        return this.deleteDeploymentDraftWithOptions(namespace, deploymentDraftId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a deployment target.
     * Before calling this operation, prepare a valid workspace ID and namespace. To view the workspace ID, click More &gt; Workspace Details for the target workspace in the Realtime Compute for Apache Flink console. The default namespace is WorkspaceName-default (or WorkspaceName-default-ha for cross-zone workspaces). You can also call the ListEditableNamespace operation to query namespaces that you have permissions to edit. This operation returns the WorkspaceId and Namespace parameters.</p>
     * <blockquote>
     * <p><strong>AI and agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a deployment target.</p>
     * 
     * @param headers DeleteDeploymentTargetHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDeploymentTargetResponse
     */
    public DeleteDeploymentTargetResponse deleteDeploymentTargetWithOptions(String namespace, String deploymentTargetName, DeleteDeploymentTargetHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDeploymentTarget"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentTargetName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDeploymentTargetResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a deployment target.
     * Before calling this operation, prepare a valid workspace ID and namespace. To view the workspace ID, click More &gt; Workspace Details for the target workspace in the Realtime Compute for Apache Flink console. The default namespace is WorkspaceName-default (or WorkspaceName-default-ha for cross-zone workspaces). You can also call the ListEditableNamespace operation to query namespaces that you have permissions to edit. This operation returns the WorkspaceId and Namespace parameters.</p>
     * <blockquote>
     * <p><strong>AI and agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a deployment target.</p>
     * @return DeleteDeploymentTargetResponse
     */
    public DeleteDeploymentTargetResponse deleteDeploymentTarget(String namespace, String deploymentTargetName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteDeploymentTargetHeaders headers = new DeleteDeploymentTargetHeaders();
        return this.deleteDeploymentTargetWithOptions(namespace, deploymentTargetName, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an empty folder. The folder cannot be deleted if it contains other files or folders.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes an empty folder. The folder cannot be deleted if it contains other files or folders.</p>
     * 
     * @param headers DeleteFolderHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteFolderResponse
     */
    public DeleteFolderResponse deleteFolderWithOptions(String namespace, String folderId, DeleteFolderHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteFolder"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/folder/" + com.aliyun.openapiutil.Client.getEncodeParam(folderId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteFolderResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an empty folder. The folder cannot be deleted if it contains other files or folders.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes an empty folder. The folder cannot be deleted if it contains other files or folders.</p>
     * @return DeleteFolderResponse
     */
    public DeleteFolderResponse deleteFolder(String namespace, String folderId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteFolderHeaders headers = new DeleteFolderHeaders();
        return this.deleteFolderWithOptions(namespace, folderId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can call the DeleteJob operation to delete non-running job instances for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes non-running job instances for a job.</p>
     * 
     * @param headers DeleteJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteJobResponse
     */
    public DeleteJobResponse deleteJobWithOptions(String namespace, String jobId, DeleteJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can call the DeleteJob operation to delete non-running job instances for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes non-running job instances for a job.</p>
     * @return DeleteJobResponse
     */
    public DeleteJobResponse deleteJob(String namespace, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteJobHeaders headers = new DeleteJobHeaders();
        return this.deleteJobWithOptions(namespace, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can call DeleteLatestJob to delete the information about the most recently started non-running job instance of a deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes the most recently started job instance of a deployment.</p>
     * 
     * @param request DeleteLatestJobRequest
     * @param headers DeleteLatestJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteLatestJobResponse
     */
    public DeleteLatestJobResponse deleteLatestJobWithOptions(String namespace, String deploymentId, DeleteLatestJobRequest request, DeleteLatestJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteLatestJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/latest-job"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteLatestJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can call DeleteLatestJob to delete the information about the most recently started non-running job instance of a deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes the most recently started job instance of a deployment.</p>
     * 
     * @param request DeleteLatestJobRequest
     * @return DeleteLatestJobResponse
     */
    public DeleteLatestJobResponse deleteLatestJob(String namespace, String deploymentId, DeleteLatestJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteLatestJobHeaders headers = new DeleteLatestJobHeaders();
        return this.deleteLatestJobWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes the specified user permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes the specified user permissions.</p>
     * 
     * @param headers DeleteMemberHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMemberResponse
     */
    public DeleteMemberResponse deleteMemberWithOptions(String namespace, String member, DeleteMemberHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMember"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/members/" + com.aliyun.openapiutil.Client.getEncodeParam(member) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMemberResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes the specified user permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes the specified user permissions.</p>
     * @return DeleteMemberResponse
     */
    public DeleteMemberResponse deleteMember(String namespace, String member) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteMemberHeaders headers = new DeleteMemberHeaders();
        return this.deleteMemberWithOptions(namespace, member, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a snapshot.</p>
     * 
     * @param headers DeleteSavepointHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSavepointResponse
     */
    public DeleteSavepointResponse deleteSavepointWithOptions(String namespace, String savepointId, DeleteSavepointHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSavepoint"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/savepoints/" + com.aliyun.openapiutil.Client.getEncodeParam(savepointId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSavepointResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a snapshot.</p>
     * @return DeleteSavepointResponse
     */
    public DeleteSavepointResponse deleteSavepoint(String namespace, String savepointId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteSavepointHeaders headers = new DeleteSavepointHeaders();
        return this.deleteSavepointWithOptions(namespace, savepointId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a scheduled plan.</p>
     * 
     * @param headers DeleteScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteScheduledPlanResponse
     */
    public DeleteScheduledPlanResponse deleteScheduledPlanWithOptions(String namespace, String scheduledPlanId, DeleteScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans/" + com.aliyun.openapiutil.Client.getEncodeParam(scheduledPlanId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a scheduled plan.</p>
     * @return DeleteScheduledPlanResponse
     */
    public DeleteScheduledPlanResponse deleteScheduledPlan(String namespace, String scheduledPlanId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteScheduledPlanHeaders headers = new DeleteScheduledPlanHeaders();
        return this.deleteScheduledPlanWithOptions(namespace, scheduledPlanId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session cluster.</p>
     * 
     * @param headers DeleteSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSessionClusterResponse
     */
    public DeleteSessionClusterResponse deleteSessionClusterWithOptions(String namespace, String sessionClusterName, DeleteSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionClusterName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session cluster.</p>
     * @return DeleteSessionClusterResponse
     */
    public DeleteSessionClusterResponse deleteSessionCluster(String namespace, String sessionClusterName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteSessionClusterHeaders headers = new DeleteSessionClusterHeaders();
        return this.deleteSessionClusterWithOptions(namespace, sessionClusterName, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of deployed jobs that are associated with a specified job label and their details. Exact matching by labelKey and labelValue is supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a created SQL query script file.</p>
     * 
     * @param request DeleteSqlFileRequest
     * @param headers DeleteSqlFileHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSqlFileResponse
     */
    public DeleteSqlFileResponse deleteSqlFileWithOptions(String namespace, String sqlFileId, DeleteSqlFileRequest request, DeleteSqlFileHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSqlFile"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-file/" + com.aliyun.openapiutil.Client.getEncodeParam(sqlFileId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSqlFileResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of deployed jobs that are associated with a specified job label and their details. Exact matching by labelKey and labelValue is supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a created SQL query script file.</p>
     * 
     * @param request DeleteSqlFileRequest
     * @return DeleteSqlFileResponse
     */
    public DeleteSqlFileResponse deleteSqlFile(String namespace, String sqlFileId, DeleteSqlFileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteSqlFileHeaders headers = new DeleteSqlFileHeaders();
        return this.deleteSqlFileWithOptions(namespace, sqlFileId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a custom function resource. Before you delete the resource, you must delete all custom functions registered under it.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a custom function resource. Before you delete the resource, you must delete all custom functions registered under it.</p>
     * 
     * @param headers DeleteUdfArtifactHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUdfArtifactResponse
     */
    public DeleteUdfArtifactResponse deleteUdfArtifactWithOptions(String namespace, String udfArtifactName, DeleteUdfArtifactHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUdfArtifact"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts/" + com.aliyun.openapiutil.Client.getEncodeParam(udfArtifactName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUdfArtifactResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a custom function resource. Before you delete the resource, you must delete all custom functions registered under it.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a custom function resource. Before you delete the resource, you must delete all custom functions registered under it.</p>
     * @return DeleteUdfArtifactResponse
     */
    public DeleteUdfArtifactResponse deleteUdfArtifact(String namespace, String udfArtifactName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteUdfArtifactHeaders headers = new DeleteUdfArtifactHeaders();
        return this.deleteUdfArtifactWithOptions(namespace, udfArtifactName, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom function.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a registered custom function.</p>
     * 
     * @param request DeleteUdfFunctionRequest
     * @param headers DeleteUdfFunctionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUdfFunctionResponse
     */
    public DeleteUdfFunctionResponse deleteUdfFunctionWithOptions(String namespace, String functionName, DeleteUdfFunctionRequest request, DeleteUdfFunctionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.className)) {
            query.put("className", request.className);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.udfArtifactName)) {
            query.put("udfArtifactName", request.udfArtifactName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUdfFunction"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts/function/" + com.aliyun.openapiutil.Client.getEncodeParam(functionName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUdfFunctionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom function.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a registered custom function.</p>
     * 
     * @param request DeleteUdfFunctionRequest
     * @return DeleteUdfFunctionResponse
     */
    public DeleteUdfFunctionResponse deleteUdfFunction(String namespace, String functionName, DeleteUdfFunctionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteUdfFunctionHeaders headers = new DeleteUdfFunctionHeaders();
        return this.deleteUdfFunctionWithOptions(namespace, functionName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a variable.</p>
     * 
     * @param headers DeleteVariableHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteVariableResponse
     */
    public DeleteVariableResponse deleteVariableWithOptions(String namespace, String name, DeleteVariableHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteVariable"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/variables/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteVariableResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deletes a variable.</p>
     * @return DeleteVariableResponse
     */
    public DeleteVariableResponse deleteVariable(String namespace, String name) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteVariableHeaders headers = new DeleteVariableHeaders();
        return this.deleteVariableWithOptions(namespace, name, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deploys an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deploys an SQL job draft.</p>
     * 
     * @param request DeployDeploymentDraftAsyncRequest
     * @param headers DeployDeploymentDraftAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeployDeploymentDraftAsyncResponse
     */
    public DeployDeploymentDraftAsyncResponse deployDeploymentDraftAsyncWithOptions(String namespace, DeployDeploymentDraftAsyncRequest request, DeployDeploymentDraftAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeployDeploymentDraftAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/async-deploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeployDeploymentDraftAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deploys an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Deploys an SQL job draft.</p>
     * 
     * @param request DeployDeploymentDraftAsyncRequest
     * @return DeployDeploymentDraftAsyncResponse
     */
    public DeployDeploymentDraftAsyncResponse deployDeploymentDraftAsync(String namespace, DeployDeploymentDraftAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeployDeploymentDraftAsyncHeaders headers = new DeployDeploymentDraftAsyncHeaders();
        return this.deployDeploymentDraftAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified custom role, including the effective permission view.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified custom role, including the effective permission view.</p>
     * 
     * @param request DescribeCustomRoleRequest
     * @param headers DescribeCustomRoleHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCustomRoleResponse
     */
    public DescribeCustomRoleResponse describeCustomRoleWithOptions(String namespace, String roleId, DescribeCustomRoleRequest request, DescribeCustomRoleHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCustomRole"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/rbac/custom-role/" + com.aliyun.openapiutil.Client.getEncodeParam(roleId) + "/full"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCustomRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified custom role, including the effective permission view.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified custom role, including the effective permission view.</p>
     * 
     * @param request DescribeCustomRoleRequest
     * @return DescribeCustomRoleResponse
     */
    public DescribeCustomRoleResponse describeCustomRole(String namespace, String roleId, DescribeCustomRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DescribeCustomRoleHeaders headers = new DescribeCustomRoleHeaders();
        return this.describeCustomRoleWithOptions(namespace, roleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Executes metadata-related SQL statements. Only DDL and DML statements are supported. DQL statements are not supported.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Executes metadata-related SQL statements. Only DDL and DML statements are supported. DQL statements are not supported.</p>
     * 
     * @param request ExecuteSqlStatementRequest
     * @param headers ExecuteSqlStatementHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExecuteSqlStatementResponse
     */
    public ExecuteSqlStatementResponse executeSqlStatementWithOptions(String namespace, ExecuteSqlStatementRequest request, ExecuteSqlStatementHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExecuteSqlStatement"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-statement/execute"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExecuteSqlStatementResponse());
    }

    /**
     * <b>description</b> :
     * <p>Executes metadata-related SQL statements. Only DDL and DML statements are supported. DQL statements are not supported.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Executes metadata-related SQL statements. Only DDL and DML statements are supported. DQL statements are not supported.</p>
     * 
     * @param request ExecuteSqlStatementRequest
     * @return ExecuteSqlStatementResponse
     */
    public ExecuteSqlStatementResponse executeSqlStatement(String namespace, ExecuteSqlStatementRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ExecuteSqlStatementHeaders headers = new ExecuteSqlStatementHeaders();
        return this.executeSqlStatementWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Fetches the latest data from a remote Git repository to the local repository without merging changes, and returns whether the remote repository has updates and its latest commit ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Fetches the latest data from a remote Git repository to the local repository without merging changes, and returns whether the remote repository has updates and its latest commit ID.</p>
     * 
     * @param request FetchGitRequest
     * @param headers FetchGitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchGitResponse
     */
    public FetchGitResponse fetchGitWithOptions(String namespace, FetchGitRequest request, FetchGitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchGit"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/fetch"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FetchGitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Fetches the latest data from a remote Git repository to the local repository without merging changes, and returns whether the remote repository has updates and its latest commit ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Fetches the latest data from a remote Git repository to the local repository without merging changes, and returns whether the remote repository has updates and its latest commit ID.</p>
     * 
     * @param request FetchGitRequest
     * @return FetchGitResponse
     */
    public FetchGitResponse fetchGit(String namespace, FetchGitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        FetchGitHeaders headers = new FetchGitHeaders();
        return this.fetchGitWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of SQL data queries submitted on the platform.
     * Before calling this operation, prepare the query script and its execution record. First, prepare a folder. You can call CreateFolder to create a folder. The Folder.folderId parameter in the response is the folder ID. Then, call CreateSqlFile to create a query script. Set parentId to the folder ID, sessionClusterName to the name of the session cluster where the query script runs, and sqlScript to the script content. Obtain the query script ID from the SqlFile.sqlFileId parameter in the response. Next, call StartSqlExecution to submit the execution task. Use the StartSqlExecutionResult.sqlExecutionId parameter returned by StartSqlExecution as the path parameter for this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the execution results of SQL data queries submitted on the platform.</p>
     * 
     * @param request FetchSqlExecutionResultRequest
     * @param headers FetchSqlExecutionResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchSqlExecutionResultResponse
     */
    public FetchSqlExecutionResultResponse fetchSqlExecutionResultWithOptions(String namespace, String sqlExecutionId, FetchSqlExecutionResultRequest request, FetchSqlExecutionResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchSqlExecutionResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-execution/" + com.aliyun.openapiutil.Client.getEncodeParam(sqlExecutionId) + "%3AfetchSqlExecutionResult"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FetchSqlExecutionResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of SQL data queries submitted on the platform.
     * Before calling this operation, prepare the query script and its execution record. First, prepare a folder. You can call CreateFolder to create a folder. The Folder.folderId parameter in the response is the folder ID. Then, call CreateSqlFile to create a query script. Set parentId to the folder ID, sessionClusterName to the name of the session cluster where the query script runs, and sqlScript to the script content. Obtain the query script ID from the SqlFile.sqlFileId parameter in the response. Next, call StartSqlExecution to submit the execution task. Use the StartSqlExecutionResult.sqlExecutionId parameter returned by StartSqlExecution as the path parameter for this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the execution results of SQL data queries submitted on the platform.</p>
     * 
     * @param request FetchSqlExecutionResultRequest
     * @return FetchSqlExecutionResultResponse
     */
    public FetchSqlExecutionResultResponse fetchSqlExecutionResult(String namespace, String sqlExecutionId, FetchSqlExecutionResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        FetchSqlExecutionResultHeaders headers = new FetchSqlExecutionResultHeaders();
        return this.fetchSqlExecutionResultWithOptions(namespace, sqlExecutionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取调试结果</p>
     * 
     * @param request FetchSqlPreviewResultsRequest
     * @param headers FetchSqlPreviewResultsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchSqlPreviewResultsResponse
     */
    public FetchSqlPreviewResultsResponse fetchSqlPreviewResultsWithOptions(String namespace, FetchSqlPreviewResultsRequest request, FetchSqlPreviewResultsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.queryId)) {
            query.put("queryId", request.queryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionClusterName)) {
            query.put("sessionClusterName", request.sessionClusterName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("sessionId", request.sessionId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchSqlPreviewResults"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-preview/fetchResults"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FetchSqlPreviewResultsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取调试结果</p>
     * 
     * @param request FetchSqlPreviewResultsRequest
     * @return FetchSqlPreviewResultsResponse
     */
    public FetchSqlPreviewResultsResponse fetchSqlPreviewResults(String namespace, FetchSqlPreviewResultsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        FetchSqlPreviewResultsHeaders headers = new FetchSqlPreviewResultsHeaders();
        return this.fetchSqlPreviewResultsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can call this operation to retrieve information about session clusters or running jobs through the Flink REST API. Note that this operation only supports retrieving information and does not support operating or managing session clusters and jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about session clusters or running jobs through the Flink REST API. Note that this operation only supports retrieving information and does not support operating or managing session clusters and jobs.</p>
     * 
     * @param request FlinkApiProxyRequest
     * @param headers FlinkApiProxyHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return FlinkApiProxyResponse
     */
    public FlinkApiProxyResponse flinkApiProxyWithOptions(FlinkApiProxyRequest request, FlinkApiProxyHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.flinkApiPath)) {
            query.put("flinkApiPath", request.flinkApiPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FlinkApiProxy"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/flink-ui/v2/proxy"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FlinkApiProxyResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can call this operation to retrieve information about session clusters or running jobs through the Flink REST API. Note that this operation only supports retrieving information and does not support operating or managing session clusters and jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about session clusters or running jobs through the Flink REST API. Note that this operation only supports retrieving information and does not support operating or managing session clusters and jobs.</p>
     * 
     * @param request FlinkApiProxyRequest
     * @return FlinkApiProxyResponse
     */
    public FlinkApiProxyResponse flinkApiProxy(FlinkApiProxyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        FlinkApiProxyHeaders headers = new FlinkApiProxyHeaders();
        return this.flinkApiProxyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous ticket to generate a resource plan and returns an asynchronous ticket ID for querying the ticket result.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous ticket to generate a resource plan and returns an asynchronous ticket ID for querying the ticket result.</p>
     * 
     * @param request GenerateResourcePlanWithFlinkConfAsyncRequest
     * @param headers GenerateResourcePlanWithFlinkConfAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateResourcePlanWithFlinkConfAsyncResponse
     */
    public GenerateResourcePlanWithFlinkConfAsyncResponse generateResourcePlanWithFlinkConfAsyncWithOptions(String namespace, String deploymentId, GenerateResourcePlanWithFlinkConfAsyncRequest request, GenerateResourcePlanWithFlinkConfAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateResourcePlanWithFlinkConfAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/resource-plan%3AasyncGenerate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GenerateResourcePlanWithFlinkConfAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous ticket to generate a resource plan and returns an asynchronous ticket ID for querying the ticket result.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous ticket to generate a resource plan and returns an asynchronous ticket ID for querying the ticket result.</p>
     * 
     * @param request GenerateResourcePlanWithFlinkConfAsyncRequest
     * @return GenerateResourcePlanWithFlinkConfAsyncResponse
     */
    public GenerateResourcePlanWithFlinkConfAsyncResponse generateResourcePlanWithFlinkConfAsync(String namespace, String deploymentId, GenerateResourcePlanWithFlinkConfAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GenerateResourcePlanWithFlinkConfAsyncHeaders headers = new GenerateResourcePlanWithFlinkConfAsyncHeaders();
        return this.generateResourcePlanWithFlinkConfAsyncWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询指定 AI Function 任务的执行状态和结果。success 表示本次查询是否成功，函数是否执行成功以 data.status 为准。</p>
     * 
     * <b>summary</b> : 
     * <p>查询 AI Function 执行结果</p>
     * 
     * @param request GetAiFunctionResultRequest
     * @param headers GetAiFunctionResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiFunctionResultResponse
     */
    public GetAiFunctionResultResponse getAiFunctionResultWithOptions(String namespace, String functionName, String requestId, GetAiFunctionResultRequest request, GetAiFunctionResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dt)) {
            query.put("dt", request.dt);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiFunctionResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/aifunction/" + com.aliyun.openapiutil.Client.getEncodeParam(functionName) + "/results/" + com.aliyun.openapiutil.Client.getEncodeParam(requestId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiFunctionResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询指定 AI Function 任务的执行状态和结果。success 表示本次查询是否成功，函数是否执行成功以 data.status 为准。</p>
     * 
     * <b>summary</b> : 
     * <p>查询 AI Function 执行结果</p>
     * 
     * @param request GetAiFunctionResultRequest
     * @return GetAiFunctionResultResponse
     */
    public GetAiFunctionResultResponse getAiFunctionResult(String namespace, String functionName, String requestId, GetAiFunctionResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetAiFunctionResultHeaders headers = new GetAiFunctionResultHeaders();
        return this.getAiFunctionResultWithOptions(namespace, functionName, requestId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution plan of an application.</p>
     * 
     * @param request GetAppliedScheduledPlanRequest
     * @param headers GetAppliedScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAppliedScheduledPlanResponse
     */
    public GetAppliedScheduledPlanResponse getAppliedScheduledPlanWithOptions(String namespace, GetAppliedScheduledPlanRequest request, GetAppliedScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAppliedScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans%3AgetExecutedScheduledPlan"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAppliedScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution plan of an application.</p>
     * 
     * @param request GetAppliedScheduledPlanRequest
     * @return GetAppliedScheduledPlanResponse
     */
    public GetAppliedScheduledPlanResponse getAppliedScheduledPlan(String namespace, GetAppliedScheduledPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetAppliedScheduledPlanHeaders headers = new GetAppliedScheduledPlanHeaders();
        return this.getAppliedScheduledPlanWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Autopilot tuning configuration.</p>
     * 
     * @param request GetAutopilotPolicyRequest
     * @param headers GetAutopilotPolicyHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAutopilotPolicyResponse
     */
    public GetAutopilotPolicyResponse getAutopilotPolicyWithOptions(String namespace, String deploymentId, GetAutopilotPolicyRequest request, GetAutopilotPolicyHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAutopilotPolicy"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/autopilotpolicy-describe"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAutopilotPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Autopilot tuning configuration.</p>
     * 
     * @param request GetAutopilotPolicyRequest
     * @return GetAutopilotPolicyResponse
     */
    public GetAutopilotPolicyResponse getAutopilotPolicy(String namespace, String deploymentId, GetAutopilotPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetAutopilotPolicyHeaders headers = new GetAutopilotPolicyHeaders();
        return this.getAutopilotPolicyWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified catalog or all catalogs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified catalog or all catalogs.</p>
     * 
     * @param request GetCatalogsRequest
     * @param headers GetCatalogsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogsResponse
     */
    public GetCatalogsResponse getCatalogsWithOptions(String namespace, GetCatalogsRequest request, GetCatalogsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogName)) {
            query.put("catalogName", request.catalogName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogs"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/catalogs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified catalog or all catalogs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified catalog or all catalogs.</p>
     * 
     * @param request GetCatalogsRequest
     * @return GetCatalogsResponse
     */
    public GetCatalogsResponse getCatalogs(String namespace, GetCatalogsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetCatalogsHeaders headers = new GetCatalogsHeaders();
        return this.getCatalogsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the information of databases in a specified catalog or lists all databases.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the API client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the information of databases in a specified catalog or lists all databases.</p>
     * 
     * @param request GetDatabasesRequest
     * @param headers GetDatabasesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatabasesResponse
     */
    public GetDatabasesResponse getDatabasesWithOptions(String namespace, String catalogName, GetDatabasesRequest request, GetDatabasesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseName)) {
            query.put("databaseName", request.databaseName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDatabases"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogName) + "/databases"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatabasesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the information of databases in a specified catalog or lists all databases.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the API client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the information of databases in a specified catalog or lists all databases.</p>
     * 
     * @param request GetDatabasesRequest
     * @return GetDatabasesResponse
     */
    public GetDatabasesResponse getDatabases(String namespace, String catalogName, GetDatabasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDatabasesHeaders headers = new GetDatabasesHeaders();
        return this.getDatabasesWithOptions(namespace, catalogName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the deployment result of a job draft based on the ID of the asynchronous ticket.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the deployment result of a job draft based on the ID of the asynchronous ticket.</p>
     * 
     * @param headers GetDeployDeploymentDraftResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeployDeploymentDraftResultResponse
     */
    public GetDeployDeploymentDraftResultResponse getDeployDeploymentDraftResultWithOptions(String namespace, String ticketId, GetDeployDeploymentDraftResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeployDeploymentDraftResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + "/async-deploy"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeployDeploymentDraftResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the deployment result of a job draft based on the ID of the asynchronous ticket.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the deployment result of a job draft based on the ID of the asynchronous ticket.</p>
     * @return GetDeployDeploymentDraftResultResponse
     */
    public GetDeployDeploymentDraftResultResponse getDeployDeploymentDraftResult(String namespace, String ticketId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeployDeploymentDraftResultHeaders headers = new GetDeployDeploymentDraftResultHeaders();
        return this.getDeployDeploymentDraftResultWithOptions(namespace, ticketId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a deployed job.</p>
     * 
     * @param headers GetDeploymentHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentResponse
     */
    public GetDeploymentResponse getDeploymentWithOptions(String namespace, String deploymentId, GetDeploymentHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeployment"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a deployed job.</p>
     * @return GetDeploymentResponse
     */
    public GetDeploymentResponse getDeployment(String namespace, String deploymentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentHeaders headers = new GetDeploymentHeaders();
        return this.getDeploymentWithOptions(namespace, deploymentId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the API client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an SQL job draft.</p>
     * 
     * @param headers GetDeploymentDraftHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentDraftResponse
     */
    public GetDeploymentDraftResponse getDeploymentDraftWithOptions(String namespace, String deploymentDraftId, GetDeploymentDraftHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeploymentDraft"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentDraftId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the API client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an SQL job draft.</p>
     * @return GetDeploymentDraftResponse
     */
    public GetDeploymentDraftResponse getDeploymentDraft(String namespace, String deploymentDraftId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentDraftHeaders headers = new GetDeploymentDraftHeaders();
        return this.getDeploymentDraftWithOptions(namespace, deploymentDraftId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call the API to edit a job draft, you must first acquire the edit lock to prevent conflicts between console operations and API operations.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Acquires the edit lock for a job draft to prevent conflicts between console and API operations.</p>
     * 
     * @param request GetDeploymentDraftLockRequest
     * @param headers GetDeploymentDraftLockHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentDraftLockResponse
     */
    public GetDeploymentDraftLockResponse getDeploymentDraftLockWithOptions(String namespace, GetDeploymentDraftLockRequest request, GetDeploymentDraftLockHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentDraftId)) {
            query.put("deploymentDraftId", request.deploymentDraftId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeploymentDraftLock"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/getLock"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentDraftLockResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call the API to edit a job draft, you must first acquire the edit lock to prevent conflicts between console operations and API operations.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Acquires the edit lock for a job draft to prevent conflicts between console and API operations.</p>
     * 
     * @param request GetDeploymentDraftLockRequest
     * @return GetDeploymentDraftLockResponse
     */
    public GetDeploymentDraftLockResponse getDeploymentDraftLock(String namespace, GetDeploymentDraftLockRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentDraftLockHeaders headers = new GetDeploymentDraftLockHeaders();
        return this.getDeploymentDraftLockWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries associated deployed Flink jobs by using the source IP address and port or the destination IP address and port in a network connection.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list and details of deployed jobs on a node by specifying an IP address.</p>
     * 
     * @param request GetDeploymentsByIpRequest
     * @param headers GetDeploymentsByIpHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentsByIpResponse
     */
    public GetDeploymentsByIpResponse getDeploymentsByIpWithOptions(String namespace, GetDeploymentsByIpRequest request, GetDeploymentsByIpHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dstIp)) {
            query.put("dstIp", request.dstIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstPort)) {
            query.put("dstPort", request.dstPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreJobSummary)) {
            query.put("ignoreJobSummary", request.ignoreJobSummary);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreResourceSetting)) {
            query.put("ignoreResourceSetting", request.ignoreResourceSetting);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcIp)) {
            query.put("srcIp", request.srcIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcPort)) {
            query.put("srcPort", request.srcPort);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeploymentsByIp"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/getDeployments/byIp"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentsByIpResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries associated deployed Flink jobs by using the source IP address and port or the destination IP address and port in a network connection.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list and details of deployed jobs on a node by specifying an IP address.</p>
     * 
     * @param request GetDeploymentsByIpRequest
     * @return GetDeploymentsByIpResponse
     */
    public GetDeploymentsByIpResponse getDeploymentsByIp(String namespace, GetDeploymentsByIpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentsByIpHeaders headers = new GetDeploymentsByIpHeaders();
        return this.getDeploymentsByIpWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the list of deployed jobs and their details associated with specified job labels. It supports exact matching by labelKey and labelValue.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of deployed jobs and job information associated with specified labels.</p>
     * 
     * @param request GetDeploymentsByLabelRequest
     * @param headers GetDeploymentsByLabelHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentsByLabelResponse
     */
    public GetDeploymentsByLabelResponse getDeploymentsByLabelWithOptions(String namespace, GetDeploymentsByLabelRequest request, GetDeploymentsByLabelHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ignoreJobSummary)) {
            query.put("ignoreJobSummary", request.ignoreJobSummary);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreResourceSetting)) {
            query.put("ignoreResourceSetting", request.ignoreResourceSetting);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelKey)) {
            query.put("labelKey", request.labelKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelValue)) {
            query.put("labelValue", request.labelValue);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeploymentsByLabel"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/getDeployments/byLabel"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentsByLabelResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the list of deployed jobs and their details associated with specified job labels. It supports exact matching by labelKey and labelValue.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of deployed jobs and job information associated with specified labels.</p>
     * 
     * @param request GetDeploymentsByLabelRequest
     * @return GetDeploymentsByLabelResponse
     */
    public GetDeploymentsByLabelResponse getDeploymentsByLabel(String namespace, GetDeploymentsByLabelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentsByLabelHeaders headers = new GetDeploymentsByLabelHeaders();
        return this.getDeploymentsByLabelWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves deployed job instances that match a specified deployment name in a given workspace and project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves deployed job instances that match a specified deployment name in a given workspace and project.</p>
     * 
     * @param request GetDeploymentsByNameRequest
     * @param headers GetDeploymentsByNameHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeploymentsByNameResponse
     */
    public GetDeploymentsByNameResponse getDeploymentsByNameWithOptions(String namespace, String deploymentName, GetDeploymentsByNameRequest request, GetDeploymentsByNameHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ignoreJobSummary)) {
            query.put("ignoreJobSummary", request.ignoreJobSummary);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreResourceSetting)) {
            query.put("ignoreResourceSetting", request.ignoreResourceSetting);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeploymentsByName"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/name/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeploymentsByNameResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves deployed job instances that match a specified deployment name in a given workspace and project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves deployed job instances that match a specified deployment name in a given workspace and project.</p>
     * 
     * @param request GetDeploymentsByNameRequest
     * @return GetDeploymentsByNameResponse
     */
    public GetDeploymentsByNameResponse getDeploymentsByName(String namespace, String deploymentName, GetDeploymentsByNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetDeploymentsByNameHeaders headers = new GetDeploymentsByNameHeaders();
        return this.getDeploymentsByNameWithOptions(namespace, deploymentName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves run events.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves run events.</p>
     * 
     * @param request GetEventsRequest
     * @param headers GetEventsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEventsResponse
     */
    public GetEventsResponse getEventsWithOptions(String namespace, GetEventsRequest request, GetEventsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deploymentName)) {
            query.put("deploymentName", request.deploymentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEvents"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/events"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEventsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves run events.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves run events.</p>
     * 
     * @param request GetEventsRequest
     * @return GetEventsResponse
     */
    public GetEventsResponse getEvents(String namespace, GetEventsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetEventsHeaders headers = new GetEventsHeaders();
        return this.getEventsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a folder.</p>
     * 
     * @param request GetFolderRequest
     * @param headers GetFolderHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFolderResponse
     */
    public GetFolderResponse getFolderWithOptions(String namespace, GetFolderRequest request, GetFolderHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.folderId)) {
            query.put("folderId", request.folderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rootType)) {
            query.put("rootType", request.rootType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFolder"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/folder"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFolderResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a folder.</p>
     * 
     * @param request GetFolderRequest
     * @return GetFolderResponse
     */
    public GetFolderResponse getFolder(String namespace, GetFolderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetFolderHeaders headers = new GetFolderHeaders();
        return this.getFolderWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the results of asynchronously generating fine-grained resources based on the asynchronous ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the results of asynchronously generating fine-grained resources based on the asynchronous ticket ID.</p>
     * 
     * @param headers GetGenerateResourcePlanResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGenerateResourcePlanResultResponse
     */
    public GetGenerateResourcePlanResultResponse getGenerateResourcePlanResultWithOptions(String namespace, String ticketId, GetGenerateResourcePlanResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGenerateResourcePlanResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + "/resource-plan%3AasyncGenerate"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGenerateResourcePlanResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the results of asynchronously generating fine-grained resources based on the asynchronous ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the results of asynchronously generating fine-grained resources based on the asynchronous ticket ID.</p>
     * @return GetGenerateResourcePlanResultResponse
     */
    public GetGenerateResourcePlanResultResponse getGenerateResourcePlanResult(String namespace, String ticketId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetGenerateResourcePlanResultHeaders headers = new GetGenerateResourcePlanResultHeaders();
        return this.getGenerateResourcePlanResultWithOptions(namespace, ticketId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the differences between the local draft of a project workspace and the remote Git repository asynchronously. Returns an asynchronous ticket ID. You can call GetGitStatusResult to query the differences.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the differences between the local draft of a project workspace and the remote Git repository asynchronously. Returns an asynchronous ticket ID. You can call GetGitStatusResult to query the differences.</p>
     * 
     * @param request GetGitStatusAsyncRequest
     * @param headers GetGitStatusAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGitStatusAsyncResponse
     */
    public GetGitStatusAsyncResponse getGitStatusAsyncWithOptions(String namespace, GetGitStatusAsyncRequest request, GetGitStatusAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGitStatusAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-status"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGitStatusAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the differences between the local draft of a project workspace and the remote Git repository asynchronously. Returns an asynchronous ticket ID. You can call GetGitStatusResult to query the differences.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the differences between the local draft of a project workspace and the remote Git repository asynchronously. Returns an asynchronous ticket ID. You can call GetGitStatusResult to query the differences.</p>
     * 
     * @param request GetGitStatusAsyncRequest
     * @return GetGitStatusAsyncResponse
     */
    public GetGitStatusAsyncResponse getGitStatusAsync(String namespace, GetGitStatusAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetGitStatusAsyncHeaders headers = new GetGitStatusAsyncHeaders();
        return this.getGitStatusAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the repository diff status by asynchronous ticket ID and returns the ticket status, query success status, and file diff details grouped by diff type (ADD, MODIFY, DELETE, RENAME, or COPY).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the repository diff status by asynchronous ticket ID and returns the ticket status, query success status, and file diff details grouped by diff type (ADD, MODIFY, DELETE, RENAME, or COPY).</p>
     * 
     * @param request GetGitStatusResultRequest
     * @param headers GetGitStatusResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGitStatusResultResponse
     */
    public GetGitStatusResultResponse getGitStatusResultWithOptions(String namespace, String ticketId, GetGitStatusResultRequest request, GetGitStatusResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGitStatusResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-status/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGitStatusResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the repository diff status by asynchronous ticket ID and returns the ticket status, query success status, and file diff details grouped by diff type (ADD, MODIFY, DELETE, RENAME, or COPY).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the repository diff status by asynchronous ticket ID and returns the ticket status, query success status, and file diff details grouped by diff type (ADD, MODIFY, DELETE, RENAME, or COPY).</p>
     * 
     * @param request GetGitStatusResultRequest
     * @return GetGitStatusResultResponse
     */
    public GetGitStatusResultResponse getGitStatusResult(String namespace, String ticketId, GetGitStatusResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetGitStatusResultHeaders headers = new GetGitStatusResultHeaders();
        return this.getGitStatusResultWithOptions(namespace, ticketId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the result of a dynamic update for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the result of a dynamic update for a job.</p>
     * 
     * @param headers GetHotUpdateJobResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHotUpdateJobResultResponse
     */
    public GetHotUpdateJobResultResponse getHotUpdateJobResultWithOptions(String namespace, String jobHotUpdateId, GetHotUpdateJobResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHotUpdateJobResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs/hot-updates/" + com.aliyun.openapiutil.Client.getEncodeParam(jobHotUpdateId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHotUpdateJobResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the result of a dynamic update for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the result of a dynamic update for a job.</p>
     * @return GetHotUpdateJobResultResponse
     */
    public GetHotUpdateJobResultResponse getHotUpdateJobResult(String namespace, String jobHotUpdateId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetHotUpdateJobResultHeaders headers = new GetHotUpdateJobResultHeaders();
        return this.getHotUpdateJobResultWithOptions(namespace, jobHotUpdateId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a job instance.</p>
     * 
     * @param headers GetJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobResponse
     */
    public GetJobResponse getJobWithOptions(String namespace, String jobId, GetJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a job instance.</p>
     * @return GetJobResponse
     */
    public GetJobResponse getJob(String namespace, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetJobHeaders headers = new GetJobHeaders();
        return this.getJobWithOptions(namespace, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Diagnoses a job and retrieves information about abnormal diagnostic items.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-packaged skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Diagnoses a job and retrieves information about abnormal diagnostic items.</p>
     * 
     * @param headers GetJobDiagnosisHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobDiagnosisResponse
     */
    public GetJobDiagnosisResponse getJobDiagnosisWithOptions(String namespace, String deploymentId, String jobId, GetJobDiagnosisHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJobDiagnosis"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "/job-diagnoses/lite"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobDiagnosisResponse());
    }

    /**
     * <b>description</b> :
     * <p>Diagnoses a job and retrieves information about abnormal diagnostic items.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-packaged skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Diagnoses a job and retrieves information about abnormal diagnostic items.</p>
     * @return GetJobDiagnosisResponse
     */
    public GetJobDiagnosisResponse getJobDiagnosis(String namespace, String deploymentId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetJobDiagnosisHeaders headers = new GetJobDiagnosisHeaders();
        return this.getJobDiagnosisWithOptions(namespace, deploymentId, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the most recently started job instance for a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. If the deployment has not started any instance, a business error indicating that the instance does not exist is returned.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially packaged skill of the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of the most recently started job instance for a deployment.</p>
     * 
     * @param request GetLatestJobRequest
     * @param headers GetLatestJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLatestJobResponse
     */
    public GetLatestJobResponse getLatestJobWithOptions(String namespace, String deploymentId, GetLatestJobRequest request, GetLatestJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLatestJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/latest-job"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLatestJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the most recently started job instance for a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. If the deployment has not started any instance, a business error indicating that the instance does not exist is returned.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially packaged skill of the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of the most recently started job instance for a deployment.</p>
     * 
     * @param request GetLatestJobRequest
     * @return GetLatestJobResponse
     */
    public GetLatestJobResponse getLatestJob(String namespace, String deploymentId, GetLatestJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetLatestJobHeaders headers = new GetLatestJobHeaders();
        return this.getLatestJobWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the latest startup log of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate and call the OpenAPI client directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the latest startup log of a job instance.</p>
     * 
     * @param headers GetLatestJobStartLogHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLatestJobStartLogResponse
     */
    public GetLatestJobStartLogResponse getLatestJobStartLogWithOptions(String namespace, String deploymentId, GetLatestJobStartLogHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLatestJobStartLog"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/latest_jobmanager_start_log"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLatestJobStartLogResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the latest startup log of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate and call the OpenAPI client directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the latest startup log of a job instance.</p>
     * @return GetLatestJobStartLogResponse
     */
    public GetLatestJobStartLogResponse getLatestJobStartLog(String namespace, String deploymentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetLatestJobStartLogHeaders headers = new GetLatestJobStartLogHeaders();
        return this.getLatestJobStartLogWithOptions(namespace, deploymentId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the lineage information of jobs and data.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the lineage information of jobs and data.</p>
     * 
     * @param request GetLineageInfoRequest
     * @param headers GetLineageInfoHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLineageInfoResponse
     */
    public GetLineageInfoResponse getLineageInfoWithOptions(GetLineageInfoRequest request, GetLineageInfoHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLineageInfo"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/meta/v2/lineage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLineageInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the lineage information of jobs and data.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the lineage information of jobs and data.</p>
     * 
     * @param request GetLineageInfoRequest
     * @return GetLineageInfoResponse
     */
    public GetLineageInfoResponse getLineageInfo(GetLineageInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetLineageInfoHeaders headers = new GetLineageInfoHeaders();
        return this.getLineageInfoWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the member information of a project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of user authorization.</p>
     * 
     * @param headers GetMemberHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMemberResponse
     */
    public GetMemberResponse getMemberWithOptions(String namespace, String member, GetMemberHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMember"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/members/" + com.aliyun.openapiutil.Client.getEncodeParam(member) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMemberResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the member information of a project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of user authorization.</p>
     * @return GetMemberResponse
     */
    public GetMemberResponse getMember(String namespace, String member) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetMemberHeaders headers = new GetMemberHeaders();
        return this.getMemberWithOptions(namespace, member, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the inspection configuration.</p>
     * 
     * @param request GetPatrolConfigRequest
     * @param headers GetPatrolConfigHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPatrolConfigResponse
     */
    public GetPatrolConfigResponse getPatrolConfigWithOptions(String namespace, GetPatrolConfigRequest request, GetPatrolConfigHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPatrolConfig"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/patrol-config"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPatrolConfigResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the inspection configuration.</p>
     * 
     * @param request GetPatrolConfigRequest
     * @return GetPatrolConfigResponse
     */
    public GetPatrolConfigResponse getPatrolConfig(String namespace, GetPatrolConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetPatrolConfigHeaders headers = new GetPatrolConfigHeaders();
        return this.getPatrolConfigWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an inspection report.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an inspection report.</p>
     * 
     * @param request GetPatrolReportDetailRequest
     * @param headers GetPatrolReportDetailHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPatrolReportDetailResponse
     */
    public GetPatrolReportDetailResponse getPatrolReportDetailWithOptions(String namespace, GetPatrolReportDetailRequest request, GetPatrolReportDetailHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportId)) {
            query.put("reportId", request.reportId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timezone)) {
            query.put("timezone", request.timezone);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPatrolReportDetail"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/patrol-reports/details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPatrolReportDetailResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an inspection report.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an inspection report.</p>
     * 
     * @param request GetPatrolReportDetailRequest
     * @return GetPatrolReportDetailResponse
     */
    public GetPatrolReportDetailResponse getPatrolReportDetail(String namespace, GetPatrolReportDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetPatrolReportDetailHeaders headers = new GetPatrolReportDetailHeaders();
        return this.getPatrolReportDetailWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After you call this operation to obtain the preSignedUrl (a one-time upload URL with temporary authentication) and the jarUrl (the storage path of the uploaded file for references in job definitions), use an HTTP PUT request to directly upload a local file to the preSignedUrl. The request does not require an AccessKey.
     * Core Java SDK example (you can use any HTTP client for the upload. Apache HttpClient is used in this example):</p>
     * <pre><code class="language-java">// Step 1: Obtain the pre-signed upload URL and the file storage path.
     * GetPreSignedUrlForPutObjectResponse response = client.getPreSignedUrlForPutObjectWithOptions(
     *     &quot;&lt;namespace&gt;&quot;,
     *     new GetPreSignedUrlForPutObjectRequest().setFileName(&quot;&lt;fileName&gt;&quot;),
     *     new GetPreSignedUrlForPutObjectHeaders().setWorkspace(&quot;&lt;workspace&gt;&quot;),
     *     new RuntimeOptions());
     * String preSignedUrl = response.getBody().getData().getPreSignedUrl();
     * String jarUrl = response.getBody().getData().getJarUrl();
     * // Step 2: Directly upload the local file to the pre-signed URL.
     * try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
     *     HttpPut putRequest = new HttpPut(preSignedUrl);
     *     putRequest.setEntity(new FileEntity(new File(&quot;&lt;localFilePath&gt;&quot;)));
     *     httpClient.execute(putRequest);
     * }
     * // After the upload is complete, use the jarUrl to reference the file.
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a pre-signed URL (preSignedUrl) for uploading files to Object Storage Service (OSS) and returns the storage path (jarUrl) of the uploaded file. This operation is used to upload resource files such as custom JAR packages.</p>
     * 
     * @param request GetPreSignedUrlForPutObjectRequest
     * @param headers GetPreSignedUrlForPutObjectHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPreSignedUrlForPutObjectResponse
     */
    public GetPreSignedUrlForPutObjectResponse getPreSignedUrlForPutObjectWithOptions(String namespace, GetPreSignedUrlForPutObjectRequest request, GetPreSignedUrlForPutObjectHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileName)) {
            query.put("fileName", request.fileName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPreSignedUrlForPutObject"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/artifacts/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/getPreSignedUrlForPutObject"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPreSignedUrlForPutObjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>After you call this operation to obtain the preSignedUrl (a one-time upload URL with temporary authentication) and the jarUrl (the storage path of the uploaded file for references in job definitions), use an HTTP PUT request to directly upload a local file to the preSignedUrl. The request does not require an AccessKey.
     * Core Java SDK example (you can use any HTTP client for the upload. Apache HttpClient is used in this example):</p>
     * <pre><code class="language-java">// Step 1: Obtain the pre-signed upload URL and the file storage path.
     * GetPreSignedUrlForPutObjectResponse response = client.getPreSignedUrlForPutObjectWithOptions(
     *     &quot;&lt;namespace&gt;&quot;,
     *     new GetPreSignedUrlForPutObjectRequest().setFileName(&quot;&lt;fileName&gt;&quot;),
     *     new GetPreSignedUrlForPutObjectHeaders().setWorkspace(&quot;&lt;workspace&gt;&quot;),
     *     new RuntimeOptions());
     * String preSignedUrl = response.getBody().getData().getPreSignedUrl();
     * String jarUrl = response.getBody().getData().getJarUrl();
     * // Step 2: Directly upload the local file to the pre-signed URL.
     * try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
     *     HttpPut putRequest = new HttpPut(preSignedUrl);
     *     putRequest.setEntity(new FileEntity(new File(&quot;&lt;localFilePath&gt;&quot;)));
     *     httpClient.execute(putRequest);
     * }
     * // After the upload is complete, use the jarUrl to reference the file.
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a pre-signed URL (preSignedUrl) for uploading files to Object Storage Service (OSS) and returns the storage path (jarUrl) of the uploaded file. This operation is used to upload resource files such as custom JAR packages.</p>
     * 
     * @param request GetPreSignedUrlForPutObjectRequest
     * @return GetPreSignedUrlForPutObjectResponse
     */
    public GetPreSignedUrlForPutObjectResponse getPreSignedUrlForPutObject(String namespace, GetPreSignedUrlForPutObjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetPreSignedUrlForPutObjectHeaders headers = new GetPreSignedUrlForPutObjectHeaders();
        return this.getPreSignedUrlForPutObjectWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a pull operation by asynchronous ticket ID. The response includes the ticket status, pull success status, list of conflicting files, latest repository commit ID, and fault information encountered when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform encapsulation skill</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a pull operation by asynchronous ticket ID. The response includes the ticket status, pull success status, list of conflicting files, latest repository commit ID, and fault information encountered when applying changes to the draft.</p>
     * 
     * @param request GetPullGitResultRequest
     * @param headers GetPullGitResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPullGitResultResponse
     */
    public GetPullGitResultResponse getPullGitResultWithOptions(String namespace, String ticketId, GetPullGitResultRequest request, GetPullGitResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPullGitResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-pull/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPullGitResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a pull operation by asynchronous ticket ID. The response includes the ticket status, pull success status, list of conflicting files, latest repository commit ID, and fault information encountered when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform encapsulation skill</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a pull operation by asynchronous ticket ID. The response includes the ticket status, pull success status, list of conflicting files, latest repository commit ID, and fault information encountered when applying changes to the draft.</p>
     * 
     * @param request GetPullGitResultRequest
     * @return GetPullGitResultResponse
     */
    public GetPullGitResultResponse getPullGitResult(String namespace, String ticketId, GetPullGitResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetPullGitResultHeaders headers = new GetPullGitResultHeaders();
        return this.getPullGitResultWithOptions(namespace, ticketId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a push operation by using an asynchronous ticket ID, and returns the ticket status, whether the push is successful, the operation information, and the latest commit ID after the push is completed.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a push operation by using an asynchronous ticket ID, and returns the ticket status, whether the push is successful, the operation information, and the latest commit ID after the push is completed.</p>
     * 
     * @param request GetPushGitResultRequest
     * @param headers GetPushGitResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPushGitResultResponse
     */
    public GetPushGitResultResponse getPushGitResultWithOptions(String namespace, String ticketId, GetPushGitResultRequest request, GetPushGitResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPushGitResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-push/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPushGitResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a push operation by using an asynchronous ticket ID, and returns the ticket status, whether the push is successful, the operation information, and the latest commit ID after the push is completed.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a push operation by using an asynchronous ticket ID, and returns the ticket status, whether the push is successful, the operation information, and the latest commit ID after the push is completed.</p>
     * 
     * @param request GetPushGitResultRequest
     * @return GetPushGitResultResponse
     */
    public GetPushGitResultResponse getPushGitResult(String namespace, String ticketId, GetPushGitResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetPushGitResultHeaders headers = new GetPushGitResultHeaders();
        return this.getPushGitResultWithOptions(namespace, ticketId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a conflict resolution operation by using an asynchronous ticket ID, and returns the ticket status, whether the resolution is successful, operation information, and the fault messages when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a conflict resolution operation by using an asynchronous ticket ID, and returns the ticket status, whether the resolution is successful, operation information, and the fault messages when applying changes to the draft.</p>
     * 
     * @param request GetResolveGitConflictResultRequest
     * @param headers GetResolveGitConflictResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetResolveGitConflictResultResponse
     */
    public GetResolveGitConflictResultResponse getResolveGitConflictResultWithOptions(String namespace, String ticketId, GetResolveGitConflictResultRequest request, GetResolveGitConflictResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetResolveGitConflictResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-resolve-conflict/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetResolveGitConflictResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the result of a conflict resolution operation by using an asynchronous ticket ID, and returns the ticket status, whether the resolution is successful, operation information, and the fault messages when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of a conflict resolution operation by using an asynchronous ticket ID, and returns the ticket status, whether the resolution is successful, operation information, and the fault messages when applying changes to the draft.</p>
     * 
     * @param request GetResolveGitConflictResultRequest
     * @return GetResolveGitConflictResultResponse
     */
    public GetResolveGitConflictResultResponse getResolveGitConflictResult(String namespace, String ticketId, GetResolveGitConflictResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetResolveGitConflictResultHeaders headers = new GetResolveGitConflictResultHeaders();
        return this.getResolveGitConflictResultWithOptions(namespace, ticketId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of savepoints and system checkpoints.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of savepoints and system checkpoints.</p>
     * 
     * @param headers GetSavepointHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSavepointResponse
     */
    public GetSavepointResponse getSavepointWithOptions(String namespace, String savepointId, GetSavepointHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSavepoint"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/savepoints/" + com.aliyun.openapiutil.Client.getEncodeParam(savepointId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSavepointResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of savepoints and system checkpoints.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of savepoints and system checkpoints.</p>
     * @return GetSavepointResponse
     */
    public GetSavepointResponse getSavepoint(String namespace, String savepointId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetSavepointHeaders headers = new GetSavepointHeaders();
        return this.getSavepointWithOptions(namespace, savepointId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session cluster.</p>
     * 
     * @param headers GetSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSessionClusterResponse
     */
    public GetSessionClusterResponse getSessionClusterWithOptions(String namespace, String sessionClusterName, GetSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionClusterName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session cluster.</p>
     * @return GetSessionClusterResponse
     */
    public GetSessionClusterResponse getSessionCluster(String namespace, String sessionClusterName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetSessionClusterHeaders headers = new GetSessionClusterHeaders();
        return this.getSessionClusterWithOptions(namespace, sessionClusterName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a created SQL query script.</p>
     * 
     * @param request GetSqlFileRequest
     * @param headers GetSqlFileHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSqlFileResponse
     */
    public GetSqlFileResponse getSqlFileWithOptions(String namespace, String sqlFileId, GetSqlFileRequest request, GetSqlFileHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSqlFile"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-file/" + com.aliyun.openapiutil.Client.getEncodeParam(sqlFileId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSqlFileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a created SQL query script.</p>
     * 
     * @param request GetSqlFileRequest
     * @return GetSqlFileResponse
     */
    public GetSqlFileResponse getSqlFile(String namespace, String sqlFileId, GetSqlFileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetSqlFileHeaders headers = new GetSqlFileHeaders();
        return this.getSqlFileWithOptions(namespace, sqlFileId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specific table or the information of all tables in a database under a specified catalog.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific table or the information of all tables in a database under a specified catalog.</p>
     * 
     * @param request GetTablesRequest
     * @param headers GetTablesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTablesResponse
     */
    public GetTablesResponse getTablesWithOptions(String namespace, String catalogName, String databaseName, GetTablesRequest request, GetTablesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("tableName", request.tableName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTables"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogName) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(databaseName) + "/tables"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTablesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specific table or the information of all tables in a database under a specified catalog.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific table or the information of all tables in a database under a specified catalog.</p>
     * 
     * @param request GetTablesRequest
     * @return GetTablesResponse
     */
    public GetTablesResponse getTables(String namespace, String catalogName, String databaseName, GetTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetTablesHeaders headers = new GetTablesHeaders();
        return this.getTablesWithOptions(namespace, catalogName, databaseName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the JAR or Python file containing UDFs that you uploaded and created.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of the JAR or Python file containing UDFs that you uploaded and created.</p>
     * 
     * @param request GetUdfArtifactsRequest
     * @param headers GetUdfArtifactsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUdfArtifactsResponse
     */
    public GetUdfArtifactsResponse getUdfArtifactsWithOptions(String namespace, GetUdfArtifactsRequest request, GetUdfArtifactsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.udfArtifactName)) {
            query.put("udfArtifactName", request.udfArtifactName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUdfArtifacts"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUdfArtifactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the JAR or Python file containing UDFs that you uploaded and created.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of the JAR or Python file containing UDFs that you uploaded and created.</p>
     * 
     * @param request GetUdfArtifactsRequest
     * @return GetUdfArtifactsResponse
     */
    public GetUdfArtifactsResponse getUdfArtifacts(String namespace, GetUdfArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUdfArtifactsHeaders headers = new GetUdfArtifactsHeaders();
        return this.getUdfArtifactsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the deep check results of a stream draft by ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the deep check results of a stream draft by ticket ID.</p>
     * 
     * @param headers GetValidateDeploymentDraftResultHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetValidateDeploymentDraftResultResponse
     */
    public GetValidateDeploymentDraftResultResponse getValidateDeploymentDraftResultWithOptions(String namespace, String ticketId, GetValidateDeploymentDraftResultHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetValidateDeploymentDraftResult"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/tickets/" + com.aliyun.openapiutil.Client.getEncodeParam(ticketId) + "/async-validate"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetValidateDeploymentDraftResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the deep check results of a stream draft by ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the deep check results of a stream draft by ticket ID.</p>
     * @return GetValidateDeploymentDraftResultResponse
     */
    public GetValidateDeploymentDraftResultResponse getValidateDeploymentDraftResult(String namespace, String ticketId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetValidateDeploymentDraftResultHeaders headers = new GetValidateDeploymentDraftResultHeaders();
        return this.getValidateDeploymentDraftResultWithOptions(namespace, ticketId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Dynamically updates the parameters or resources of a running job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Dynamically updates the parameters or resources of a running job.</p>
     * 
     * @param headers HotUpdateJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return HotUpdateJobResponse
     */
    public HotUpdateJobResponse hotUpdateJobWithOptions(String namespace, String jobId, HotUpdateJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "HotUpdateJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "%3AhotUpdate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new HotUpdateJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Dynamically updates the parameters or resources of a running job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Dynamically updates the parameters or resources of a running job.</p>
     * @return HotUpdateJobResponse
     */
    public HotUpdateJobResponse hotUpdateJob(String namespace, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        HotUpdateJobHeaders headers = new HotUpdateJobHeaders();
        return this.hotUpdateJobWithOptions(namespace, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>每次提交创建一个新请求，重试不幂等。错误码 023708 表示提交结果未知，可使用返回的 data.requestId 与 data.dt 轮询查询；立即查询不到不代表写入失败。</p>
     * 
     * <b>summary</b> : 
     * <p>提交 AI Function 执行请求</p>
     * 
     * @param request InvokeAiFunctionAsyncRequest
     * @param headers InvokeAiFunctionAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return InvokeAiFunctionAsyncResponse
     */
    public InvokeAiFunctionAsyncResponse invokeAiFunctionAsyncWithOptions(String namespace, String functionName, InvokeAiFunctionAsyncRequest request, InvokeAiFunctionAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.functionVersion)) {
            body.put("functionVersion", request.functionVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputs)) {
            body.put("inputs", request.inputs);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InvokeAiFunctionAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/aifunction/" + com.aliyun.openapiutil.Client.getEncodeParam(functionName) + "/async-invoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InvokeAiFunctionAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>每次提交创建一个新请求，重试不幂等。错误码 023708 表示提交结果未知，可使用返回的 data.requestId 与 data.dt 轮询查询；立即查询不到不代表写入失败。</p>
     * 
     * <b>summary</b> : 
     * <p>提交 AI Function 执行请求</p>
     * 
     * @param request InvokeAiFunctionAsyncRequest
     * @return InvokeAiFunctionAsyncResponse
     */
    public InvokeAiFunctionAsyncResponse invokeAiFunctionAsync(String namespace, String functionName, InvokeAiFunctionAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        InvokeAiFunctionAsyncHeaders headers = new InvokeAiFunctionAsyncHeaders();
        return this.invokeAiFunctionAsyncWithOptions(namespace, functionName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Autopilot tuning history records.</p>
     * 
     * @param request ListAutopilotTuningHistoriesRequest
     * @param headers ListAutopilotTuningHistoriesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAutopilotTuningHistoriesResponse
     */
    public ListAutopilotTuningHistoriesResponse listAutopilotTuningHistoriesWithOptions(String namespace, String deploymentId, ListAutopilotTuningHistoriesRequest request, ListAutopilotTuningHistoriesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.acceptLanguage)) {
            realHeaders.put("Accept-Language", com.aliyun.teautil.Common.toJSONString(headers.acceptLanguage));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAutopilotTuningHistories"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/tuninghistories"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAutopilotTuningHistoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Autopilot tuning history records.</p>
     * 
     * @param request ListAutopilotTuningHistoriesRequest
     * @return ListAutopilotTuningHistoriesResponse
     */
    public ListAutopilotTuningHistoriesResponse listAutopilotTuningHistories(String namespace, String deploymentId, ListAutopilotTuningHistoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListAutopilotTuningHistoriesHeaders headers = new ListAutopilotTuningHistoriesHeaders();
        return this.listAutopilotTuningHistoriesWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of registered custom connectors.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of registered custom connectors.</p>
     * 
     * @param headers ListCustomConnectorsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCustomConnectorsResponse
     */
    public ListCustomConnectorsResponse listCustomConnectorsWithOptions(String namespace, ListCustomConnectorsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCustomConnectors"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/connectors"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCustomConnectorsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of registered custom connectors.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of registered custom connectors.</p>
     * @return ListCustomConnectorsResponse
     */
    public ListCustomConnectorsResponse listCustomConnectors(String namespace) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListCustomConnectorsHeaders headers = new ListCustomConnectorsHeaders();
        return this.listCustomConnectorsWithOptions(namespace, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of custom roles in the specified project, excluding permission information.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of custom roles in the specified project, excluding permission information.</p>
     * 
     * @param request ListCustomRolesRequest
     * @param headers ListCustomRolesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCustomRolesResponse
     */
    public ListCustomRolesResponse listCustomRolesWithOptions(String namespace, ListCustomRolesRequest request, ListCustomRolesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCustomRoles"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/rbac/custom-role"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCustomRolesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of custom roles in the specified project, excluding permission information.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of custom roles in the specified project, excluding permission information.</p>
     * 
     * @param request ListCustomRolesRequest
     * @return ListCustomRolesResponse
     */
    public ListCustomRolesResponse listCustomRoles(String namespace, ListCustomRolesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListCustomRolesHeaders headers = new ListCustomRolesHeaders();
        return this.listCustomRolesWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of SQL and data ingestion job drafts.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of SQL and data ingestion job drafts.</p>
     * 
     * @param request ListDeploymentDraftsRequest
     * @param headers ListDeploymentDraftsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDeploymentDraftsResponse
     */
    public ListDeploymentDraftsResponse listDeploymentDraftsWithOptions(String namespace, ListDeploymentDraftsRequest request, ListDeploymentDraftsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDeploymentDrafts"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDeploymentDraftsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of SQL and data ingestion job drafts.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of SQL and data ingestion job drafts.</p>
     * 
     * @param request ListDeploymentDraftsRequest
     * @return ListDeploymentDraftsResponse
     */
    public ListDeploymentDraftsResponse listDeploymentDrafts(String namespace, ListDeploymentDraftsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListDeploymentDraftsHeaders headers = new ListDeploymentDraftsHeaders();
        return this.listDeploymentDraftsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of deployment targets for a job. A deployment target is a session cluster or a per-job cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of deployment targets for a job. A deployment target is a session cluster or a per-job cluster.</p>
     * 
     * @param request ListDeploymentTargetsRequest
     * @param headers ListDeploymentTargetsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDeploymentTargetsResponse
     */
    public ListDeploymentTargetsResponse listDeploymentTargetsWithOptions(String namespace, ListDeploymentTargetsRequest request, ListDeploymentTargetsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDeploymentTargets"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDeploymentTargetsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of deployment targets for a job. A deployment target is a session cluster or a per-job cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of deployment targets for a job. A deployment target is a session cluster or a per-job cluster.</p>
     * 
     * @param request ListDeploymentTargetsRequest
     * @return ListDeploymentTargetsResponse
     */
    public ListDeploymentTargetsResponse listDeploymentTargets(String namespace, ListDeploymentTargetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListDeploymentTargetsHeaders headers = new ListDeploymentTargetsHeaders();
        return this.listDeploymentTargetsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves information about all deployed jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about all deployed jobs.</p>
     * 
     * @param request ListDeploymentsRequest
     * @param headers ListDeploymentsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDeploymentsResponse
     */
    public ListDeploymentsResponse listDeploymentsWithOptions(String namespace, ListDeploymentsRequest request, ListDeploymentsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.creator)) {
            query.put("creator", request.creator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionMode)) {
            query.put("executionMode", request.executionMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelKey)) {
            query.put("labelKey", request.labelKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelValueArray)) {
            query.put("labelValueArray", request.labelValueArray);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modifier)) {
            query.put("modifier", request.modifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortName)) {
            query.put("sortName", request.sortName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDeployments"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDeploymentsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves information about all deployed jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about all deployed jobs.</p>
     * 
     * @param request ListDeploymentsRequest
     * @return ListDeploymentsResponse
     */
    public ListDeploymentsResponse listDeployments(String namespace, ListDeploymentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListDeploymentsHeaders headers = new ListDeploymentsHeaders();
        return this.listDeploymentsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>列出有编辑权限的项目空间。</p>
     * 
     * @param request ListEditableNamespaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEditableNamespaceResponse
     */
    public ListEditableNamespaceResponse listEditableNamespaceWithOptions(ListEditableNamespaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("regionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEditableNamespace"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/editable"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEditableNamespaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>列出有编辑权限的项目空间。</p>
     * 
     * @param request ListEditableNamespaceRequest
     * @return ListEditableNamespaceResponse
     */
    public ListEditableNamespaceResponse listEditableNamespace(ListEditableNamespaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEditableNamespaceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of DPI engine versions supported by the system.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client to invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of DPI engine versions supported by the system.</p>
     * 
     * @param headers ListEngineVersionMetadataHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEngineVersionMetadataResponse
     */
    public ListEngineVersionMetadataResponse listEngineVersionMetadataWithOptions(ListEngineVersionMetadataHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEngineVersionMetadata"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/engine-version-meta.json"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEngineVersionMetadataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of DPI engine versions supported by the system.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client to invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of DPI engine versions supported by the system.</p>
     * @return ListEngineVersionMetadataResponse
     */
    public ListEngineVersionMetadataResponse listEngineVersionMetadata() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListEngineVersionMetadataHeaders headers = new ListEngineVersionMetadataHeaders();
        return this.listEngineVersionMetadataWithOptions(headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves information about all job instances of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about all job instances of a deployed job.</p>
     * 
     * @param request ListJobsRequest
     * @param headers ListJobsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListJobsResponse
     */
    public ListJobsResponse listJobsWithOptions(String namespace, ListJobsRequest request, ListJobsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortName)) {
            query.put("sortName", request.sortName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("sortOrder", request.sortOrder);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListJobs"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListJobsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves information about all job instances of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves information about all job instances of a deployed job.</p>
     * 
     * @param request ListJobsRequest
     * @return ListJobsResponse
     */
    public ListJobsResponse listJobs(String namespace, ListJobsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListJobsHeaders headers = new ListJobsHeaders();
        return this.listJobsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the mapping between user UIDs and authorizations in a specific project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the API client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the mapping between user UIDs and authorizations in a specific project.</p>
     * 
     * @param request ListMembersRequest
     * @param headers ListMembersHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMembersResponse
     */
    public ListMembersResponse listMembersWithOptions(String namespace, ListMembersRequest request, ListMembersHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMembers"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/members"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMembersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the mapping between user UIDs and authorizations in a specific project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the API client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the mapping between user UIDs and authorizations in a specific project.</p>
     * 
     * @param request ListMembersRequest
     * @return ListMembersResponse
     */
    public ListMembersResponse listMembers(String namespace, ListMembersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListMembersHeaders headers = new ListMembersHeaders();
        return this.listMembersWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries inspection reports.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries inspection reports.</p>
     * 
     * @param request ListPatrolReportsRequest
     * @param headers ListPatrolReportsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPatrolReportsResponse
     */
    public ListPatrolReportsResponse listPatrolReportsWithOptions(String namespace, ListPatrolReportsRequest request, ListPatrolReportsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scopeType)) {
            query.put("scopeType", request.scopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("size", request.size);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.triggerType)) {
            query.put("triggerType", request.triggerType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPatrolReports"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/patrol-reports"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPatrolReportsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries inspection reports.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries inspection reports.</p>
     * 
     * @param request ListPatrolReportsRequest
     * @return ListPatrolReportsResponse
     */
    public ListPatrolReportsResponse listPatrolReports(String namespace, ListPatrolReportsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListPatrolReportsHeaders headers = new ListPatrolReportsHeaders();
        return this.listPatrolReportsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of all active access policy items in the current workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of all active access policy items in the current workspace.</p>
     * 
     * @param request ListPoliciesRequest
     * @param headers ListPoliciesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPoliciesResponse
     */
    public ListPoliciesResponse listPoliciesWithOptions(ListPoliciesRequest request, ListPoliciesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPolicies"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/rbac/policies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of all active access policy items in the current workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of all active access policy items in the current workspace.</p>
     * 
     * @param request ListPoliciesRequest
     * @return ListPoliciesResponse
     */
    public ListPoliciesResponse listPolicies(ListPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListPoliciesHeaders headers = new ListPoliciesHeaders();
        return this.listPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of job snapshots.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of job snapshots.</p>
     * 
     * @param request ListSavepointsRequest
     * @param headers ListSavepointsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSavepointsResponse
     */
    public ListSavepointsResponse listSavepointsWithOptions(String namespace, ListSavepointsRequest request, ListSavepointsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("jobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSavepoints"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/savepoints"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSavepointsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of job snapshots.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of job snapshots.</p>
     * 
     * @param request ListSavepointsRequest
     * @return ListSavepointsResponse
     */
    public ListSavepointsResponse listSavepoints(String namespace, ListSavepointsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListSavepointsHeaders headers = new ListSavepointsHeaders();
        return this.listSavepointsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists scheduled plans.</p>
     * 
     * @param request ListScheduledPlanRequest
     * @param headers ListScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListScheduledPlanResponse
     */
    public ListScheduledPlanResponse listScheduledPlanWithOptions(String namespace, ListScheduledPlanRequest request, ListScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists scheduled plans.</p>
     * 
     * @param request ListScheduledPlanRequest
     * @return ListScheduledPlanResponse
     */
    public ListScheduledPlanResponse listScheduledPlan(String namespace, ListScheduledPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListScheduledPlanHeaders headers = new ListScheduledPlanHeaders();
        return this.listScheduledPlanWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution history of scheduled plans.</p>
     * 
     * @param request ListScheduledPlanExecutedHistoryRequest
     * @param headers ListScheduledPlanExecutedHistoryHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListScheduledPlanExecutedHistoryResponse
     */
    public ListScheduledPlanExecutedHistoryResponse listScheduledPlanExecutedHistoryWithOptions(String namespace, ListScheduledPlanExecutedHistoryRequest request, ListScheduledPlanExecutedHistoryHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentId)) {
            query.put("deploymentId", request.deploymentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.origin)) {
            query.put("origin", request.origin);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListScheduledPlanExecutedHistory"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/job-resource-upgradings"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListScheduledPlanExecutedHistoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution history of scheduled plans.</p>
     * 
     * @param request ListScheduledPlanExecutedHistoryRequest
     * @return ListScheduledPlanExecutedHistoryResponse
     */
    public ListScheduledPlanExecutedHistoryResponse listScheduledPlanExecutedHistory(String namespace, ListScheduledPlanExecutedHistoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListScheduledPlanExecutedHistoryHeaders headers = new ListScheduledPlanExecutedHistoryHeaders();
        return this.listScheduledPlanExecutedHistoryWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of session clusters.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the API client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of session clusters.</p>
     * 
     * @param headers ListSessionClustersHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSessionClustersResponse
     */
    public ListSessionClustersResponse listSessionClustersWithOptions(String namespace, ListSessionClustersHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSessionClusters"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSessionClustersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of session clusters.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the API client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of session clusters.</p>
     * @return ListSessionClustersResponse
     */
    public ListSessionClustersResponse listSessionClusters(String namespace) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListSessionClustersHeaders headers = new ListSessionClustersHeaders();
        return this.listSessionClustersWithOptions(namespace, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of SQL query scripts in a project. Supports fuzzy matching by script name and filtering by parent folder.</p>
     * 
     * @param request ListSqlFilesRequest
     * @param headers ListSqlFilesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSqlFilesResponse
     */
    public ListSqlFilesResponse listSqlFilesWithOptions(String namespace, ListSqlFilesRequest request, ListSqlFilesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fuzzySqlFileName)) {
            query.put("fuzzySqlFileName", request.fuzzySqlFileName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentId)) {
            query.put("parentId", request.parentId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSqlFiles"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-file"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSqlFilesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of SQL query scripts in a project. Supports fuzzy matching by script name and filtering by parent folder.</p>
     * 
     * @param request ListSqlFilesRequest
     * @return ListSqlFilesResponse
     */
    public ListSqlFilesResponse listSqlFiles(String namespace, ListSqlFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListSqlFilesHeaders headers = new ListSqlFilesHeaders();
        return this.listSqlFilesWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of uploaded artifacts in a project workspace, including the file name, remark, creation time, and storage URI.</p>
     * 
     * @param request ListUploadedArtifactsRequest
     * @param headers ListUploadedArtifactsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUploadedArtifactsResponse
     */
    public ListUploadedArtifactsResponse listUploadedArtifactsWithOptions(String namespace, ListUploadedArtifactsRequest request, ListUploadedArtifactsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUploadedArtifacts"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/artifacts/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUploadedArtifactsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of uploaded artifacts in a project workspace, including the file name, remark, creation time, and storage URI.</p>
     * 
     * @param request ListUploadedArtifactsRequest
     * @return ListUploadedArtifactsResponse
     */
    public ListUploadedArtifactsResponse listUploadedArtifacts(String namespace, ListUploadedArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListUploadedArtifactsHeaders headers = new ListUploadedArtifactsHeaders();
        return this.listUploadedArtifactsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of variables.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of variables.</p>
     * 
     * @param request ListVariablesRequest
     * @param headers ListVariablesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListVariablesResponse
     */
    public ListVariablesResponse listVariablesWithOptions(String namespace, ListVariablesRequest request, ListVariablesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("pageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListVariables"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/variables"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListVariablesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of variables.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of variables.</p>
     * 
     * @param request ListVariablesRequest
     * @return ListVariablesResponse
     */
    public ListVariablesResponse listVariables(String namespace, ListVariablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListVariablesHeaders headers = new ListVariablesHeaders();
        return this.listVariablesWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pulls the latest changes from a remote Git repository asynchronously and merges them with local draft changes. Returns an asynchronous ticket ID. You can call GetPullGitResult to query the pull result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Pulls the latest changes from a remote Git repository asynchronously and merges them with local draft changes. Returns an asynchronous ticket ID. You can call GetPullGitResult to query the pull result.</p>
     * 
     * @param request PullGitAsyncRequest
     * @param headers PullGitAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PullGitAsyncResponse
     */
    public PullGitAsyncResponse pullGitAsyncWithOptions(String namespace, PullGitAsyncRequest request, PullGitAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PullGitAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-pull"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PullGitAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pulls the latest changes from a remote Git repository asynchronously and merges them with local draft changes. Returns an asynchronous ticket ID. You can call GetPullGitResult to query the pull result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Pulls the latest changes from a remote Git repository asynchronously and merges them with local draft changes. Returns an asynchronous ticket ID. You can call GetPullGitResult to query the pull result.</p>
     * 
     * @param request PullGitAsyncRequest
     * @return PullGitAsyncResponse
     */
    public PullGitAsyncResponse pullGitAsync(String namespace, PullGitAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PullGitAsyncHeaders headers = new PullGitAsyncHeaders();
        return this.pullGitAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pushes local draft changes of a project workspace to a remote Git repository asynchronously with a specified commit message, and returns an asynchronous ticket ID. You can call GetPushGitResult to query the push result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Pushes local draft changes of a project workspace to a remote Git repository asynchronously with a specified commit message, and returns an asynchronous ticket ID. You can call GetPushGitResult to query the push result.</p>
     * 
     * @param request PushGitAsyncRequest
     * @param headers PushGitAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PushGitAsyncResponse
     */
    public PushGitAsyncResponse pushGitAsyncWithOptions(String namespace, PushGitAsyncRequest request, PushGitAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commitMessage)) {
            body.put("commitMessage", request.commitMessage);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PushGitAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-push"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PushGitAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pushes local draft changes of a project workspace to a remote Git repository asynchronously with a specified commit message, and returns an asynchronous ticket ID. You can call GetPushGitResult to query the push result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Pushes local draft changes of a project workspace to a remote Git repository asynchronously with a specified commit message, and returns an asynchronous ticket ID. You can call GetPushGitResult to query the push result.</p>
     * 
     * @param request PushGitAsyncRequest
     * @return PushGitAsyncResponse
     */
    public PushGitAsyncResponse pushGitAsync(String namespace, PushGitAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PushGitAsyncHeaders headers = new PushGitAsyncHeaders();
        return this.pushGitAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Registers a custom connector in a project. The registered custom connector can be used in SQL.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Registers a custom connector in a project. The registered custom connector can be used in SQL.</p>
     * 
     * @param request RegisterCustomConnectorRequest
     * @param headers RegisterCustomConnectorHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RegisterCustomConnectorResponse
     */
    public RegisterCustomConnectorResponse registerCustomConnectorWithOptions(String namespace, RegisterCustomConnectorRequest request, RegisterCustomConnectorHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jarUrl)) {
            query.put("jarUrl", request.jarUrl);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RegisterCustomConnector"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/connectors%3Aregister"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RegisterCustomConnectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Registers a custom connector in a project. The registered custom connector can be used in SQL.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Registers a custom connector in a project. The registered custom connector can be used in SQL.</p>
     * 
     * @param request RegisterCustomConnectorRequest
     * @return RegisterCustomConnectorResponse
     */
    public RegisterCustomConnectorResponse registerCustomConnector(String namespace, RegisterCustomConnectorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RegisterCustomConnectorHeaders headers = new RegisterCustomConnectorHeaders();
        return this.registerCustomConnectorWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Registers one or more user-defined functions parsed from an existing user-defined function file for use in SQL statements.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Registers one or more user-defined functions parsed from an existing user-defined function file for use in SQL statements.</p>
     * 
     * @param request RegisterUdfFunctionRequest
     * @param headers RegisterUdfFunctionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RegisterUdfFunctionResponse
     */
    public RegisterUdfFunctionResponse registerUdfFunctionWithOptions(String namespace, RegisterUdfFunctionRequest request, RegisterUdfFunctionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.className)) {
            query.put("className", request.className);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.functionName)) {
            query.put("functionName", request.functionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.udfArtifactName)) {
            query.put("udfArtifactName", request.udfArtifactName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RegisterUdfFunction"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts/function%3AregisterUdfFunction"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RegisterUdfFunctionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Registers one or more user-defined functions parsed from an existing user-defined function file for use in SQL statements.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Registers one or more user-defined functions parsed from an existing user-defined function file for use in SQL statements.</p>
     * 
     * @param request RegisterUdfFunctionRequest
     * @return RegisterUdfFunctionResponse
     */
    public RegisterUdfFunctionResponse registerUdfFunction(String namespace, RegisterUdfFunctionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RegisterUdfFunctionHeaders headers = new RegisterUdfFunctionHeaders();
        return this.registerUdfFunctionWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits the resolved content of conflicting files and asynchronously pulls remote changes. Returns an asynchronous ticket ID that can be used to query the result by calling GetResolveGitConflictResult.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Submits the resolved content of conflicting files and asynchronously pulls remote changes. Returns an asynchronous ticket ID that can be used to query the result by calling GetResolveGitConflictResult.</p>
     * 
     * @param request ResolveGitConflictAsyncRequest
     * @param headers ResolveGitConflictAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResolveGitConflictAsyncResponse
     */
    public ResolveGitConflictAsyncResponse resolveGitConflictAsyncWithOptions(String namespace, ResolveGitConflictAsyncRequest request, ResolveGitConflictAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conflicts)) {
            body.put("conflicts", request.conflicts);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latestCommitId)) {
            body.put("latestCommitId", request.latestCommitId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResolveGitConflictAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/git-operations/async-resolve-conflict"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResolveGitConflictAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits the resolved content of conflicting files and asynchronously pulls remote changes. Returns an asynchronous ticket ID that can be used to query the result by calling GetResolveGitConflictResult.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Submits the resolved content of conflicting files and asynchronously pulls remote changes. Returns an asynchronous ticket ID that can be used to query the result by calling GetResolveGitConflictResult.</p>
     * 
     * @param request ResolveGitConflictAsyncRequest
     * @return ResolveGitConflictAsyncResponse
     */
    public ResolveGitConflictAsyncResponse resolveGitConflictAsync(String namespace, ResolveGitConflictAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ResolveGitConflictAsyncHeaders headers = new ResolveGitConflictAsyncHeaders();
        return this.resolveGitConflictAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and starts a job instance.</p>
     * 
     * @deprecated OpenAPI StartJob is deprecated
     * 
     * @param request StartJobRequest
     * @param headers StartJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartJobResponse
     */
    @Deprecated
    // Deprecated
    public StartJobResponse startJobWithOptions(String namespace, StartJobRequest request, StartJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and starts a job instance.</p>
     * 
     * @deprecated OpenAPI StartJob is deprecated
     * 
     * @param request StartJobRequest
     * @return StartJobResponse
     */
    @Deprecated
    // Deprecated
    public StartJobResponse startJob(String namespace, StartJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StartJobHeaders headers = new StartJobHeaders();
        return this.startJobWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Starts a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Starts a job instance.</p>
     * 
     * @param request StartJobWithParamsRequest
     * @param headers StartJobWithParamsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartJobWithParamsResponse
     */
    public StartJobWithParamsResponse startJobWithParamsWithOptions(String namespace, StartJobWithParamsRequest request, StartJobWithParamsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartJobWithParams"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs%3Astart"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartJobWithParamsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Starts a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Starts a job instance.</p>
     * 
     * @param request StartJobWithParamsRequest
     * @return StartJobWithParamsResponse
     */
    public StartJobWithParamsResponse startJobWithParams(String namespace, StartJobWithParamsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StartJobWithParamsHeaders headers = new StartJobWithParamsHeaders();
        return this.startJobWithParamsWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Starts a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Starts a session cluster.</p>
     * 
     * @param headers StartSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartSessionClusterResponse
     */
    public StartSessionClusterResponse startSessionClusterWithOptions(String namespace, String sessionClusterName, StartSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionClusterName) + "%3Astart"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Starts a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Starts a session cluster.</p>
     * @return StartSessionClusterResponse
     */
    public StartSessionClusterResponse startSessionCluster(String namespace, String sessionClusterName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StartSessionClusterHeaders headers = new StartSessionClusterHeaders();
        return this.startSessionClusterWithOptions(namespace, sessionClusterName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Executes an SQL data query script task.</p>
     * 
     * @param request StartSqlExecutionRequest
     * @param headers StartSqlExecutionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartSqlExecutionResponse
     */
    public StartSqlExecutionResponse startSqlExecutionWithOptions(String namespace, StartSqlExecutionRequest request, StartSqlExecutionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartSqlExecution"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-execution"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartSqlExecutionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes an SQL data query script task.</p>
     * 
     * @param request StartSqlExecutionRequest
     * @return StartSqlExecutionResponse
     */
    public StartSqlExecutionResponse startSqlExecution(String namespace, StartSqlExecutionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StartSqlExecutionHeaders headers = new StartSqlExecutionHeaders();
        return this.startSqlExecutionWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops the scheduled plan of an application.</p>
     * 
     * @param headers StopApplyScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopApplyScheduledPlanResponse
     */
    public StopApplyScheduledPlanResponse stopApplyScheduledPlanWithOptions(String namespace, String scheduledPlanId, StopApplyScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopApplyScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans/" + com.aliyun.openapiutil.Client.getEncodeParam(scheduledPlanId) + "%3Astop"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopApplyScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops the scheduled plan of an application.</p>
     * @return StopApplyScheduledPlanResponse
     */
    public StopApplyScheduledPlanResponse stopApplyScheduledPlan(String namespace, String scheduledPlanId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StopApplyScheduledPlanHeaders headers = new StopApplyScheduledPlanHeaders();
        return this.stopApplyScheduledPlanWithOptions(namespace, scheduledPlanId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Stops a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops a job instance.</p>
     * 
     * @param request StopJobRequest
     * @param headers StopJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopJobResponse
     */
    public StopJobResponse stopJobWithOptions(String namespace, String jobId, StopJobRequest request, StopJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "%3Astop"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Stops a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops a job instance.</p>
     * 
     * @param request StopJobRequest
     * @return StopJobResponse
     */
    public StopJobResponse stopJob(String namespace, String jobId, StopJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StopJobHeaders headers = new StopJobHeaders();
        return this.stopJobWithOptions(namespace, jobId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Stops the most recently started job instance of a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated, while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. The stop behavior is exactly the same as calling StopJob with the instance ID (jobId).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops the most recently started job instance of a deployment.</p>
     * 
     * @param request StopLatestJobRequest
     * @param headers StopLatestJobHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopLatestJobResponse
     */
    public StopLatestJobResponse stopLatestJobWithOptions(String namespace, String deploymentId, StopLatestJobRequest request, StopLatestJobHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopLatestJob"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/latest-job/stop"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopLatestJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Stops the most recently started job instance of a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated, while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. The stop behavior is exactly the same as calling StopJob with the instance ID (jobId).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops the most recently started job instance of a deployment.</p>
     * 
     * @param request StopLatestJobRequest
     * @return StopLatestJobResponse
     */
    public StopLatestJobResponse stopLatestJob(String namespace, String deploymentId, StopLatestJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StopLatestJobHeaders headers = new StopLatestJobHeaders();
        return this.stopLatestJobWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Stops a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops a session cluster.</p>
     * 
     * @param headers StopSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopSessionClusterResponse
     */
    public StopSessionClusterResponse stopSessionClusterWithOptions(String namespace, String sessionClusterName, StopSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionClusterName) + "%3Astop"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Stops a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Stops a session cluster.</p>
     * @return StopSessionClusterResponse
     */
    public StopSessionClusterResponse stopSessionCluster(String namespace, String sessionClusterName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StopSessionClusterHeaders headers = new StopSessionClusterHeaders();
        return this.stopSessionClusterWithOptions(namespace, sessionClusterName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops an SQL data query script task.</p>
     * 
     * @param request StopSqlExecutionRequest
     * @param headers StopSqlExecutionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopSqlExecutionResponse
     */
    public StopSqlExecutionResponse stopSqlExecutionWithOptions(String namespace, String sqlExecutionId, StopSqlExecutionRequest request, StopSqlExecutionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopSqlExecution"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-execution/" + com.aliyun.openapiutil.Client.getEncodeParam(sqlExecutionId) + "%3Astop"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopSqlExecutionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops an SQL data query script task.</p>
     * 
     * @param request StopSqlExecutionRequest
     * @return StopSqlExecutionResponse
     */
    public StopSqlExecutionResponse stopSqlExecution(String namespace, String sqlExecutionId, StopSqlExecutionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StopSqlExecutionHeaders headers = new StopSqlExecutionHeaders();
        return this.stopSqlExecutionWithOptions(namespace, sqlExecutionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>提交sql调试</p>
     * 
     * @param request SubmitSqlPreviewRequest
     * @param headers SubmitSqlPreviewHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitSqlPreviewResponse
     */
    public SubmitSqlPreviewResponse submitSqlPreviewWithOptions(String namespace, SubmitSqlPreviewRequest request, SubmitSqlPreviewHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sessionClusterName)) {
            query.put("sessionClusterName", request.sessionClusterName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitSqlPreview"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-preview/submit"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitSqlPreviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>提交sql调试</p>
     * 
     * @param request SubmitSqlPreviewRequest
     * @return SubmitSqlPreviewResponse
     */
    public SubmitSqlPreviewResponse submitSqlPreview(String namespace, SubmitSqlPreviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        SubmitSqlPreviewHeaders headers = new SubmitSqlPreviewHeaders();
        return this.submitSqlPreviewWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Triggers an inspection.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Triggers an inspection.</p>
     * 
     * @param request TriggerPatrolRequest
     * @param headers TriggerPatrolHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return TriggerPatrolResponse
     */
    public TriggerPatrolResponse triggerPatrolWithOptions(String namespace, TriggerPatrolRequest request, TriggerPatrolHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.scopeConfig)) {
            body.put("scopeConfig", request.scopeConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scopeType)) {
            body.put("scopeType", request.scopeType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TriggerPatrol"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/patrol-reports/trigger"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TriggerPatrolResponse());
    }

    /**
     * <b>description</b> :
     * <p>Triggers an inspection.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Triggers an inspection.</p>
     * 
     * @param request TriggerPatrolRequest
     * @return TriggerPatrolResponse
     */
    public TriggerPatrolResponse triggerPatrol(String namespace, TriggerPatrolRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        TriggerPatrolHeaders headers = new TriggerPatrolHeaders();
        return this.triggerPatrolWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an Autopilot tuning policy.</p>
     * 
     * @param request UpdateAutopilotPolicyRequest
     * @param headers UpdateAutopilotPolicyHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAutopilotPolicyResponse
     */
    public UpdateAutopilotPolicyResponse updateAutopilotPolicyWithOptions(String namespace, String deploymentId, UpdateAutopilotPolicyRequest request, UpdateAutopilotPolicyHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyConfig)) {
            body.put("policyConfig", request.policyConfig);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAutopilotPolicy"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + "/autopilotpolicy-update"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAutopilotPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an Autopilot tuning policy.</p>
     * 
     * @param request UpdateAutopilotPolicyRequest
     * @return UpdateAutopilotPolicyResponse
     */
    public UpdateAutopilotPolicyResponse updateAutopilotPolicy(String namespace, String deploymentId, UpdateAutopilotPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateAutopilotPolicyHeaders headers = new UpdateAutopilotPolicyHeaders();
        return this.updateAutopilotPolicyWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the description of a specified custom role and its directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the description of a specified custom role and its directly granted and denied permissions.</p>
     * 
     * @param request UpdateCustomRoleRequest
     * @param headers UpdateCustomRoleHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateCustomRoleResponse
     */
    public UpdateCustomRoleResponse updateCustomRoleWithOptions(String namespace, String roleId, UpdateCustomRoleRequest request, UpdateCustomRoleHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deniedPolicyIds)) {
            body.put("deniedPolicyIds", request.deniedPolicyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyIds)) {
            body.put("policyIds", request.policyIds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateCustomRole"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/rbac/custom-role/" + com.aliyun.openapiutil.Client.getEncodeParam(roleId) + "/full"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateCustomRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the description of a specified custom role and its directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the description of a specified custom role and its directly granted and denied permissions.</p>
     * 
     * @param request UpdateCustomRoleRequest
     * @return UpdateCustomRoleResponse
     */
    public UpdateCustomRoleResponse updateCustomRole(String namespace, String roleId, UpdateCustomRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateCustomRoleHeaders headers = new UpdateCustomRoleHeaders();
        return this.updateCustomRoleWithOptions(namespace, roleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a deployed job.</p>
     * 
     * @param request UpdateDeploymentRequest
     * @param headers UpdateDeploymentHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeploymentResponse
     */
    public UpdateDeploymentResponse updateDeploymentWithOptions(String namespace, String deploymentId, UpdateDeploymentRequest request, UpdateDeploymentHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeployment"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeploymentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a deployed job.</p>
     * 
     * @param request UpdateDeploymentRequest
     * @return UpdateDeploymentResponse
     */
    public UpdateDeploymentResponse updateDeployment(String namespace, String deploymentId, UpdateDeploymentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateDeploymentHeaders headers = new UpdateDeploymentHeaders();
        return this.updateDeploymentWithOptions(namespace, deploymentId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the details and configuration parameters of a deployment job by its name.</p>
     * 
     * @param request UpdateDeploymentByNameRequest
     * @param headers UpdateDeploymentByNameHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeploymentByNameResponse
     */
    public UpdateDeploymentByNameResponse updateDeploymentByNameWithOptions(String namespace, UpdateDeploymentByNameRequest request, UpdateDeploymentByNameHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deploymentName)) {
            query.put("deploymentName", request.deploymentName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeploymentByName"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployments/updateDeployment/byName"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeploymentByNameResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the details and configuration parameters of a deployment job by its name.</p>
     * 
     * @param request UpdateDeploymentByNameRequest
     * @return UpdateDeploymentByNameResponse
     */
    public UpdateDeploymentByNameResponse updateDeploymentByName(String namespace, UpdateDeploymentByNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateDeploymentByNameHeaders headers = new UpdateDeploymentByNameHeaders();
        return this.updateDeploymentByNameWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates an SQL or data ingestion job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates an SQL or data ingestion job draft.</p>
     * 
     * @param request UpdateDeploymentDraftRequest
     * @param headers UpdateDeploymentDraftHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeploymentDraftResponse
     */
    public UpdateDeploymentDraftResponse updateDeploymentDraftWithOptions(String namespace, String deploymentDraftId, UpdateDeploymentDraftRequest request, UpdateDeploymentDraftHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeploymentDraft"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentDraftId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeploymentDraftResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates an SQL or data ingestion job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates an SQL or data ingestion job draft.</p>
     * 
     * @param request UpdateDeploymentDraftRequest
     * @return UpdateDeploymentDraftResponse
     */
    public UpdateDeploymentDraftResponse updateDeploymentDraft(String namespace, String deploymentDraftId, UpdateDeploymentDraftRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateDeploymentDraftHeaders headers = new UpdateDeploymentDraftHeaders();
        return this.updateDeploymentDraftWithOptions(namespace, deploymentDraftId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a deployment target.</p>
     * 
     * @param request UpdateDeploymentTargetRequest
     * @param headers UpdateDeploymentTargetHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeploymentTargetResponse
     */
    public UpdateDeploymentTargetResponse updateDeploymentTargetWithOptions(String namespace, String deploymentTargetName, UpdateDeploymentTargetRequest request, UpdateDeploymentTargetHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeploymentTarget"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentTargetName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeploymentTargetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a deployment target.</p>
     * 
     * @param request UpdateDeploymentTargetRequest
     * @return UpdateDeploymentTargetResponse
     */
    public UpdateDeploymentTargetResponse updateDeploymentTarget(String namespace, String deploymentTargetName, UpdateDeploymentTargetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateDeploymentTargetHeaders headers = new UpdateDeploymentTargetHeaders();
        return this.updateDeploymentTargetWithOptions(namespace, deploymentTargetName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for updating deployment targets only supported creating deployment targets for fixed or elastic resources. The new API operation supports updating deployment targets for fixed resources, elastic resources, or mixed pattern deployment targets.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a deployment target.</p>
     * 
     * @param request UpdateDeploymentTargetV2Request
     * @param headers UpdateDeploymentTargetV2Headers
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeploymentTargetV2Response
     */
    public UpdateDeploymentTargetV2Response updateDeploymentTargetV2WithOptions(String namespace, String deploymentTargetName, UpdateDeploymentTargetV2Request request, UpdateDeploymentTargetV2Headers headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeploymentTargetV2"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-targets/support-elastic/" + com.aliyun.openapiutil.Client.getEncodeParam(deploymentTargetName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeploymentTargetV2Response());
    }

    /**
     * <b>description</b> :
     * <p>The original API operation for updating deployment targets only supported creating deployment targets for fixed or elastic resources. The new API operation supports updating deployment targets for fixed resources, elastic resources, or mixed pattern deployment targets.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a deployment target.</p>
     * 
     * @param request UpdateDeploymentTargetV2Request
     * @return UpdateDeploymentTargetV2Response
     */
    public UpdateDeploymentTargetV2Response updateDeploymentTargetV2(String namespace, String deploymentTargetName, UpdateDeploymentTargetV2Request request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateDeploymentTargetV2Headers headers = new UpdateDeploymentTargetV2Headers();
        return this.updateDeploymentTargetV2WithOptions(namespace, deploymentTargetName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a folder.</p>
     * 
     * @param request UpdateFolderRequest
     * @param headers UpdateFolderHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateFolderResponse
     */
    public UpdateFolderResponse updateFolderWithOptions(String namespace, String folderId, UpdateFolderRequest request, UpdateFolderHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateFolder"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/folder/" + com.aliyun.openapiutil.Client.getEncodeParam(folderId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateFolderResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a folder.</p>
     * 
     * @param request UpdateFolderRequest
     * @return UpdateFolderResponse
     */
    public UpdateFolderResponse updateFolder(String namespace, String folderId, UpdateFolderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateFolderHeaders headers = new UpdateFolderHeaders();
        return this.updateFolderWithOptions(namespace, folderId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the permissions of one or more users in a specific project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the permissions of one or more users in a specific project workspace.</p>
     * 
     * @param request UpdateMemberRequest
     * @param headers UpdateMemberHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMemberResponse
     */
    public UpdateMemberResponse updateMemberWithOptions(String namespace, UpdateMemberRequest request, UpdateMemberHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMember"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/gateway/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/members"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMemberResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the permissions of one or more users in a specific project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the permissions of one or more users in a specific project workspace.</p>
     * 
     * @param request UpdateMemberRequest
     * @return UpdateMemberResponse
     */
    public UpdateMemberResponse updateMember(String namespace, UpdateMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateMemberHeaders headers = new UpdateMemberHeaders();
        return this.updateMemberWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated Skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the inspection configuration.</p>
     * 
     * @param request UpdatePatrolConfigRequest
     * @param headers UpdatePatrolConfigHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePatrolConfigResponse
     */
    public UpdatePatrolConfigResponse updatePatrolConfigWithOptions(String namespace, UpdatePatrolConfigRequest request, UpdatePatrolConfigHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cron)) {
            body.put("cron", request.cron);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scopeConfig)) {
            body.put("scopeConfig", request.scopeConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scopeType)) {
            body.put("scopeType", request.scopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timezone)) {
            body.put("timezone", request.timezone);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePatrolConfig"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/autopilot/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/patrol-config"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePatrolConfigResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated Skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates the inspection configuration.</p>
     * 
     * @param request UpdatePatrolConfigRequest
     * @return UpdatePatrolConfigResponse
     */
    public UpdatePatrolConfigResponse updatePatrolConfig(String namespace, UpdatePatrolConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdatePatrolConfigHeaders headers = new UpdatePatrolConfigHeaders();
        return this.updatePatrolConfigWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a scheduled plan.</p>
     * 
     * @param request UpdateScheduledPlanRequest
     * @param headers UpdateScheduledPlanHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateScheduledPlanResponse
     */
    public UpdateScheduledPlanResponse updateScheduledPlanWithOptions(String namespace, String scheduledPlanId, UpdateScheduledPlanRequest request, UpdateScheduledPlanHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateScheduledPlan"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/scheduled-plans/" + com.aliyun.openapiutil.Client.getEncodeParam(scheduledPlanId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateScheduledPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a scheduled plan.</p>
     * 
     * @param request UpdateScheduledPlanRequest
     * @return UpdateScheduledPlanResponse
     */
    public UpdateScheduledPlanResponse updateScheduledPlan(String namespace, String scheduledPlanId, UpdateScheduledPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateScheduledPlanHeaders headers = new UpdateScheduledPlanHeaders();
        return this.updateScheduledPlanWithOptions(namespace, scheduledPlanId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a session cluster.</p>
     * 
     * @param request UpdateSessionClusterRequest
     * @param headers UpdateSessionClusterHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSessionClusterResponse
     */
    public UpdateSessionClusterResponse updateSessionClusterWithOptions(String namespace, String sessionClusterName, UpdateSessionClusterRequest request, UpdateSessionClusterHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSessionCluster"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sessionclusters/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionClusterName) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSessionClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a session cluster.</p>
     * 
     * @param request UpdateSessionClusterRequest
     * @return UpdateSessionClusterResponse
     */
    public UpdateSessionClusterResponse updateSessionCluster(String namespace, String sessionClusterName, UpdateSessionClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateSessionClusterHeaders headers = new UpdateSessionClusterHeaders();
        return this.updateSessionClusterWithOptions(namespace, sessionClusterName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a created SQL query script.</p>
     * 
     * @param request UpdateSqlFileRequest
     * @param headers UpdateSqlFileHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSqlFileResponse
     */
    public UpdateSqlFileResponse updateSqlFileWithOptions(String namespace, String sqlFileId, UpdateSqlFileRequest request, UpdateSqlFileHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSqlFile"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-file/" + com.aliyun.openapiutil.Client.getEncodeParam(sqlFileId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSqlFileResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a created SQL query script.</p>
     * 
     * @param request UpdateSqlFileRequest
     * @return UpdateSqlFileResponse
     */
    public UpdateSqlFileResponse updateSqlFile(String namespace, String sqlFileId, UpdateSqlFileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateSqlFileHeaders headers = new UpdateSqlFileHeaders();
        return this.updateSqlFileWithOptions(namespace, sqlFileId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates an existing custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates an existing custom function file.</p>
     * 
     * @param request UpdateUdfArtifactRequest
     * @param headers UpdateUdfArtifactHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateUdfArtifactResponse
     */
    public UpdateUdfArtifactResponse updateUdfArtifactWithOptions(String namespace, String udfArtifactName, UpdateUdfArtifactRequest request, UpdateUdfArtifactHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateUdfArtifact"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/udfartifacts/" + com.aliyun.openapiutil.Client.getEncodeParam(udfArtifactName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateUdfArtifactResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates an existing custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates an existing custom function file.</p>
     * 
     * @param request UpdateUdfArtifactRequest
     * @return UpdateUdfArtifactResponse
     */
    public UpdateUdfArtifactResponse updateUdfArtifact(String namespace, String udfArtifactName, UpdateUdfArtifactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateUdfArtifactHeaders headers = new UpdateUdfArtifactHeaders();
        return this.updateUdfArtifactWithOptions(namespace, udfArtifactName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a project-level variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a project-level variable.</p>
     * 
     * @param request UpdateVariableRequest
     * @param headers UpdateVariableHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateVariableResponse
     */
    public UpdateVariableResponse updateVariableWithOptions(String namespace, String name, UpdateVariableRequest request, UpdateVariableHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateVariable"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/variables/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateVariableResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a project-level variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a project-level variable.</p>
     * 
     * @param request UpdateVariableRequest
     * @return UpdateVariableResponse
     */
    public UpdateVariableResponse updateVariable(String namespace, String name, UpdateVariableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateVariableHeaders headers = new UpdateVariableHeaders();
        return this.updateVariableWithOptions(namespace, name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation asynchronously performs a deep validation on a job draft. It is used to check the end-to-end compliance and compatibility of job draft configurations that have not been submitted for deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously performs a deep check on a Flink job draft, including syntax checks and resource configuration validation.</p>
     * 
     * @param request ValidateDeploymentDraftAsyncRequest
     * @param headers ValidateDeploymentDraftAsyncHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ValidateDeploymentDraftAsyncResponse
     */
    public ValidateDeploymentDraftAsyncResponse validateDeploymentDraftAsyncWithOptions(String namespace, ValidateDeploymentDraftAsyncRequest request, ValidateDeploymentDraftAsyncHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ValidateDeploymentDraftAsync"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/deployment-drafts/async-validate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ValidateDeploymentDraftAsyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation asynchronously performs a deep validation on a job draft. It is used to check the end-to-end compliance and compatibility of job draft configurations that have not been submitted for deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously performs a deep check on a Flink job draft, including syntax checks and resource configuration validation.</p>
     * 
     * @param request ValidateDeploymentDraftAsyncRequest
     * @return ValidateDeploymentDraftAsyncResponse
     */
    public ValidateDeploymentDraftAsyncResponse validateDeploymentDraftAsync(String namespace, ValidateDeploymentDraftAsyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ValidateDeploymentDraftAsyncHeaders headers = new ValidateDeploymentDraftAsyncHeaders();
        return this.validateDeploymentDraftAsyncWithOptions(namespace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Validates the SQL job code.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Validates the SQL job code.</p>
     * 
     * @param request ValidateSqlStatementRequest
     * @param headers ValidateSqlStatementHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ValidateSqlStatementResponse
     */
    public ValidateSqlStatementResponse validateSqlStatementWithOptions(String namespace, ValidateSqlStatementRequest request, ValidateSqlStatementHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.workspace)) {
            realHeaders.put("workspace", com.aliyun.teautil.Common.toJSONString(headers.workspace));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ValidateSqlStatement"),
            new TeaPair("version", "2022-07-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v2/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/sql-statement/validate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ValidateSqlStatementResponse());
    }

    /**
     * <b>description</b> :
     * <p>Validates the SQL job code.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Validates the SQL job code.</p>
     * 
     * @param request ValidateSqlStatementRequest
     * @return ValidateSqlStatementResponse
     */
    public ValidateSqlStatementResponse validateSqlStatement(String namespace, ValidateSqlStatementRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ValidateSqlStatementHeaders headers = new ValidateSqlStatementHeaders();
        return this.validateSqlStatementWithOptions(namespace, request, headers, runtime);
    }
}
