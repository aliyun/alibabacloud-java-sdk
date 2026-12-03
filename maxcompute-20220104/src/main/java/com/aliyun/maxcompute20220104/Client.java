// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104;

import com.aliyun.tea.*;
import com.aliyun.maxcompute20220104.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "MaxCompute";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-northeast-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-south-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-chengdu", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-edge-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-fujian", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hongkong", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-qingdao", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-wuhan", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-central-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-west-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "maxcompute.aliyuncs.com"),
            new TeaPair("me-east-1", "maxcompute.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("us-east-1", "maxcompute.aliyuncs.com"),
            new TeaPair("us-west-1", "maxcompute.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("maxcompute", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Immediately activates a quota plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ApplyComputeQuotaPlanResponse
     */
    public ApplyComputeQuotaPlanResponse applyComputeQuotaPlanWithOptions(String nickname, String planName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ApplyComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + "/apply"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ApplyComputeQuotaPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Immediately activates a quota plan.</p>
     * @return ApplyComputeQuotaPlanResponse
     */
    public ApplyComputeQuotaPlanResponse applyComputeQuotaPlan(String nickname, String planName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.applyComputeQuotaPlanWithOptions(nickname, planName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops the ongoing agent generation in a specified conversation and clears pending confirmation operations.</p>
     * 
     * @param request CancelAgentChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelAgentChatResponse
     */
    public CancelAgentChatResponse cancelAgentChatWithOptions(CancelAgentChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            body.put("agentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationId)) {
            body.put("conversationId", request.conversationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedTurnId)) {
            body.put("expectedTurnId", request.expectedTurnId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelAgentChat"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/chat/cancel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelAgentChatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops the ongoing agent generation in a specified conversation and clears pending confirmation operations.</p>
     * 
     * @param request CancelAgentChatRequest
     * @return CancelAgentChatResponse
     */
    public CancelAgentChatResponse cancelAgentChat(CancelAgentChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.cancelAgentChatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls this API to use the MaxAgent intelligent service, which provides features such as product consultation, business data query, and job diagnostics for MaxCompute. The API streams the agent\&quot;s reasoning process, reply messages, and artifact events by using Server-Sent Events (SSE). Multiple calls with the same chatId share the same conversation context.</p>
     * 
     * <b>summary</b> : 
     * <p>Provides the public endpoint for the MaxAgent service.</p>
     * 
     * @param request ChatSseRequest
     * @param headers ChatSseHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChatSseResponse
     */
    public ChatSseResponse chatSseWithOptions(ChatSseRequest request, ChatSseHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("agentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.analysisMode)) {
            query.put("analysisMode", request.analysisMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.analysisRunId)) {
            query.put("analysisRunId", request.analysisRunId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chatId)) {
            query.put("chatId", request.chatId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commandId)) {
            query.put("commandId", request.commandId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardContext)) {
            query.put("dashboardContext", request.dashboardContext);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("projectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectSchemaModel)) {
            query.put("projectSchemaModel", request.projectSchemaModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportOnCompletion)) {
            query.put("reportOnCompletion", request.reportOnCompletion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemaName)) {
            query.put("schemaName", request.schemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.semanticPackId)) {
            query.put("semanticPackId", request.semanticPackId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("source", request.source);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.akProven)) {
            realHeaders.put("AkProven", com.aliyun.teautil.Common.toJSONString(headers.akProven));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xAcsAcceptLanguage)) {
            realHeaders.put("x-acs-accept-language", com.aliyun.teautil.Common.toJSONString(headers.xAcsAcceptLanguage));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChatSse"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/chat/sse"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "string")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChatSseResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls this API to use the MaxAgent intelligent service, which provides features such as product consultation, business data query, and job diagnostics for MaxCompute. The API streams the agent\&quot;s reasoning process, reply messages, and artifact events by using Server-Sent Events (SSE). Multiple calls with the same chatId share the same conversation context.</p>
     * 
     * <b>summary</b> : 
     * <p>Provides the public endpoint for the MaxAgent service.</p>
     * 
     * @param request ChatSseRequest
     * @return ChatSseResponse
     */
    public ChatSseResponse chatSse(ChatSseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ChatSseHeaders headers = new ChatSseHeaders();
        return this.chatSseWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of elastic reserved CUs in MaxCompute.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The level-2 quota CU configuration in the request failed validation.
     * <strong>Solution</strong> The sum of <code>minCU</code> for all level-2 quotas must equal the <code>minCU</code> of the level-1 quota, and the <code>maxCU</code> of each level-2 quota must be greater than or equal to its <code>minCU</code>. Modify the request based on the specific values in the <code>Message</code> and try again.</p>
     * <h3><code>QUOTA_PLAN_DUPLICATE</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The sub-quota configuration of the plan to be created duplicates an existing plan.
     * <strong>Solution</strong> The <code>Message</code> provides the names of the existing plan and the plan to be created. Call <code>ListComputeQuotaPlan</code> to query the plans under the same quota and compare the corresponding sub-quota configurations. If an existing plan meets your requirements, you can reuse it. Changing only the plan name does not resolve the configuration duplication. After using <code>UpdateComputeSubQuota</code>, re-query the Default plan and compare again.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a named plan for an existing compute level-1 quota to save the compute unit (CU) allocation for the level-1 quota and all existing level-2 quotas. After the plan is created, you can use the associated scheduling operation to configure the execution time.</p>
     * 
     * @param request CreateComputeQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateComputeQuotaPlanResponse
     */
    public CreateComputeQuotaPlanResponse createComputeQuotaPlanWithOptions(String nickname, CreateComputeQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quota)) {
            body.put("quota", request.quota);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateComputeQuotaPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of elastic reserved CUs in MaxCompute.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The level-2 quota CU configuration in the request failed validation.
     * <strong>Solution</strong> The sum of <code>minCU</code> for all level-2 quotas must equal the <code>minCU</code> of the level-1 quota, and the <code>maxCU</code> of each level-2 quota must be greater than or equal to its <code>minCU</code>. Modify the request based on the specific values in the <code>Message</code> and try again.</p>
     * <h3><code>QUOTA_PLAN_DUPLICATE</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The sub-quota configuration of the plan to be created duplicates an existing plan.
     * <strong>Solution</strong> The <code>Message</code> provides the names of the existing plan and the plan to be created. Call <code>ListComputeQuotaPlan</code> to query the plans under the same quota and compare the corresponding sub-quota configurations. If an existing plan meets your requirements, you can reuse it. Changing only the plan name does not resolve the configuration duplication. After using <code>UpdateComputeSubQuota</code>, re-query the Default plan and compare again.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a named plan for an existing compute level-1 quota to save the compute unit (CU) allocation for the level-1 quota and all existing level-2 quotas. After the plan is created, you can use the associated scheduling operation to configure the execution time.</p>
     * 
     * @param request CreateComputeQuotaPlanRequest
     * @return CreateComputeQuotaPlanResponse
     */
    public CreateComputeQuotaPlanResponse createComputeQuotaPlan(String nickname, CreateComputeQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createComputeQuotaPlanWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data source for data migration from the data source to MaxCompute by using MMA.</p>
     * 
     * @param request CreateMmsDataSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMmsDataSourceResponse
     */
    public CreateMmsDataSourceResponse createMmsDataSourceWithOptions(CreateMmsDataSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networklink)) {
            body.put("networklink", request.networklink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMmsDataSource"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMmsDataSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data source for data migration from the data source to MaxCompute by using MMA.</p>
     * 
     * @param request CreateMmsDataSourceRequest
     * @return CreateMmsDataSourceResponse
     */
    public CreateMmsDataSourceResponse createMmsDataSource(CreateMmsDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMmsDataSourceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The JSON request body is missing or fails validation.
     * <strong>Solution</strong> Send a JSON object. If you do not need to limit the scan scope, use an empty object <code>{}</code>. If you specify <code>dbName</code> or <code>tableNames</code>, make sure that the former is a string and the latter is an array of strings.</p>
     * 
     * <b>summary</b> : 
     * <p>Pulls the metadata of a data source.</p>
     * 
     * @param request CreateMmsFetchMetadataJobRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMmsFetchMetadataJobResponse
     */
    public CreateMmsFetchMetadataJobResponse createMmsFetchMetadataJobWithOptions(String sourceId, CreateMmsFetchMetadataJobRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            body.put("dbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableNames)) {
            body.put("tableNames", request.tableNames);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMmsFetchMetadataJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/scans"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMmsFetchMetadataJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The JSON request body is missing or fails validation.
     * <strong>Solution</strong> Send a JSON object. If you do not need to limit the scan scope, use an empty object <code>{}</code>. If you specify <code>dbName</code> or <code>tableNames</code>, make sure that the former is a string and the latter is an array of strings.</p>
     * 
     * <b>summary</b> : 
     * <p>Pulls the metadata of a data source.</p>
     * 
     * @param request CreateMmsFetchMetadataJobRequest
     * @return CreateMmsFetchMetadataJobResponse
     */
    public CreateMmsFetchMetadataJobResponse createMmsFetchMetadataJob(String sourceId, CreateMmsFetchMetadataJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMmsFetchMetadataJobWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The migration job parameters failed validation. For example, the source objects referenced in <code>srcDbName</code> or <code>tables</code> are not within the visible scope of the current data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to view the specific fields and causes. Verify the databases and tables based on <code>sourceId</code>. If necessary, use <code>ListMmsDbs</code> and <code>ListMmsTables</code> to query the currently visible objects, correct the parameters, and retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data migration task.</p>
     * 
     * @param request CreateMmsJobRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMmsJobResponse
     */
    public CreateMmsJobResponse createMmsJobWithOptions(String sourceId, CreateMmsJobRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.columnMapping)) {
            body.put("columnMapping", request.columnMapping);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstDbName)) {
            body.put("dstDbName", request.dstDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstSchemaName)) {
            body.put("dstSchemaName", request.dstSchemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableDataMigration)) {
            body.put("enableDataMigration", request.enableDataMigration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableSchemaMigration)) {
            body.put("enableSchemaMigration", request.enableSchemaMigration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableVerification)) {
            body.put("enableVerification", request.enableVerification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.eta)) {
            body.put("eta", request.eta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.increment)) {
            body.put("increment", request.increment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.others)) {
            body.put("others", request.others);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionFilters)) {
            body.put("partitionFilters", request.partitionFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitions)) {
            body.put("partitions", request.partitions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemaOnly)) {
            body.put("schemaOnly", request.schemaOnly);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceId)) {
            body.put("sourceId", request.sourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceName)) {
            body.put("sourceName", request.sourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcDbName)) {
            body.put("srcDbName", request.srcDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcSchemaName)) {
            body.put("srcSchemaName", request.srcSchemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableBlackList)) {
            body.put("tableBlackList", request.tableBlackList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableMapping)) {
            body.put("tableMapping", request.tableMapping);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableWhiteList)) {
            body.put("tableWhiteList", request.tableWhiteList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tables)) {
            body.put("tables", request.tables);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            body.put("taskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMmsJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The migration job parameters failed validation. For example, the source objects referenced in <code>srcDbName</code> or <code>tables</code> are not within the visible scope of the current data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to view the specific fields and causes. Verify the databases and tables based on <code>sourceId</code>. If necessary, use <code>ListMmsDbs</code> and <code>ListMmsTables</code> to query the currently visible objects, correct the parameters, and retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data migration task.</p>
     * 
     * @param request CreateMmsJobRequest
     * @return CreateMmsJobResponse
     */
    public CreateMmsJobResponse createMmsJob(String sourceId, CreateMmsJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMmsJobWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Prerequisites</h2>
     * <p><code>srcDbName</code> must be the name of a database that has been imported under the data source <code>sourceId</code>. First, call UpdateMmsDataSource (<code>action=START</code>) to start the data source. Then, call CreateMmsFetchMetadataJob to trigger a metadata scan, and use GetMmsFetchMetadataJob to confirm that the scan is complete. After the scan results are imported, call ListMmsDbs to obtain the available <code>srcDbName</code>.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The parameters of the scheduled migration task failed validation. For example, <code>srcDbName</code> is missing, or the referenced database or table cannot be found in the specified data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to locate the specific field. Check whether the database and table referenced by <code>srcDbName</code> have completed metadata import based on the preceding prerequisites, and then retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a scheduled task for data migration.</p>
     * 
     * @param request CreateMmsTimerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMmsTimerResponse
     */
    public CreateMmsTimerResponse createMmsTimerWithOptions(String sourceId, CreateMmsTimerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.columnMapping)) {
            body.put("columnMapping", request.columnMapping);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableDataMigration)) {
            body.put("enableDataMigration", request.enableDataMigration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableSchemaMigration)) {
            body.put("enableSchemaMigration", request.enableSchemaMigration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableVerification)) {
            body.put("enableVerification", request.enableVerification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.others)) {
            body.put("others", request.others);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionFilters)) {
            body.put("partitionFilters", request.partitionFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitions)) {
            body.put("partitions", request.partitions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleType)) {
            body.put("scheduleType", request.scheduleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceId)) {
            body.put("sourceId", request.sourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcDbName)) {
            body.put("srcDbName", request.srcDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableBlackList)) {
            body.put("tableBlackList", request.tableBlackList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableMapping)) {
            body.put("tableMapping", request.tableMapping);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableWhiteList)) {
            body.put("tableWhiteList", request.tableWhiteList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tables)) {
            body.put("tables", request.tables);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            body.put("value", request.value);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMmsTimer"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMmsTimerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Prerequisites</h2>
     * <p><code>srcDbName</code> must be the name of a database that has been imported under the data source <code>sourceId</code>. First, call UpdateMmsDataSource (<code>action=START</code>) to start the data source. Then, call CreateMmsFetchMetadataJob to trigger a metadata scan, and use GetMmsFetchMetadataJob to confirm that the scan is complete. After the scan results are imported, call ListMmsDbs to obtain the available <code>srcDbName</code>.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The parameters of the scheduled migration task failed validation. For example, <code>srcDbName</code> is missing, or the referenced database or table cannot be found in the specified data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to locate the specific field. Check whether the database and table referenced by <code>srcDbName</code> have completed metadata import based on the preceding prerequisites, and then retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a scheduled task for data migration.</p>
     * 
     * @param request CreateMmsTimerRequest
     * @return CreateMmsTimerResponse
     */
    public CreateMmsTimerResponse createMmsTimer(String sourceId, CreateMmsTimerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMmsTimerWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a package.</p>
     * 
     * @param request CreatePackageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePackageResponse
     */
    public CreatePackageResponse createPackageWithOptions(String projectName, CreatePackageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isInstall)) {
            query.put("isInstall", request.isInstall);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePackage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/packages"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePackageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a package.</p>
     * 
     * @param request CreatePackageRequest
     * @return CreatePackageResponse
     */
    public CreatePackageResponse createPackage(String projectName, CreatePackageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPackageWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a MaxCompute project.</p>
     * 
     * @param request CreateProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProjectResponse
     */
    public CreateProjectResponse createProjectWithOptions(CreateProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProject"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProjectResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a MaxCompute project.</p>
     * 
     * @param request CreateProjectRequest
     * @return CreateProjectResponse
     */
    public CreateProjectResponse createProject(CreateProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createProjectWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a quota. When you activate MaxCompute for the first time, you must first create a pay-as-you-go quota. If you create a subscription quota, fees are automatically deducted.</p>
     * 
     * @param request CreateQuotaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateQuotaResponse
     */
    public CreateQuotaResponse createQuotaWithOptions(CreateQuotaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chargeType)) {
            query.put("chargeType", request.chargeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("commodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commodityData)) {
            query.put("commodityData", request.commodityData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partNickName)) {
            query.put("partNickName", request.partNickName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateQuota"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateQuotaResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a quota. When you activate MaxCompute for the first time, you must first create a pay-as-you-go quota. If you create a subscription quota, fees are automatically deducted.</p>
     * 
     * @param request CreateQuotaRequest
     * @return CreateQuotaResponse
     */
    public CreateQuotaResponse createQuota(CreateQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createQuotaWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a quota plan.</p>
     * 
     * @param request CreateQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateQuotaPlanResponse
     */
    public CreateQuotaPlanResponse createQuotaPlanWithOptions(String nickname, CreateQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/plans"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a quota plan.</p>
     * 
     * @param request CreateQuotaPlanRequest
     * @return CreateQuotaPlanResponse
     */
    public CreateQuotaPlanResponse createQuotaPlan(String nickname, CreateQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createQuotaPlanWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a project-level role in MaxCompute.</p>
     * 
     * @param request CreateRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRoleResponse
     */
    public CreateRoleResponse createRoleWithOptions(String projectName, CreateRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRole"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a project-level role in MaxCompute.</p>
     * 
     * @param request CreateRoleRequest
     * @return CreateRoleResponse
     */
    public CreateRoleResponse createRole(String projectName, CreateRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createRoleWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a MaxCompute compute quota plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteComputeQuotaPlanResponse
     */
    public DeleteComputeQuotaPlanResponse deleteComputeQuotaPlanWithOptions(String nickname, String planName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteComputeQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a MaxCompute compute quota plan.</p>
     * @return DeleteComputeQuotaPlanResponse
     */
    public DeleteComputeQuotaPlanResponse deleteComputeQuotaPlan(String nickname, String planName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteComputeQuotaPlanWithOptions(nickname, planName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MMA data source, including its migration plans and metadata.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMmsDataSourceResponse
     */
    public DeleteMmsDataSourceResponse deleteMmsDataSourceWithOptions(String sourceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMmsDataSource"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMmsDataSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MMA data source, including its migration plans and metadata.</p>
     * @return DeleteMmsDataSourceResponse
     */
    public DeleteMmsDataSourceResponse deleteMmsDataSource(String sourceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMmsDataSourceWithOptions(sourceId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MMA data migration plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMmsJobResponse
     */
    public DeleteMmsJobResponse deleteMmsJobWithOptions(String sourceId, String jobId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMmsJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MMA data migration plan.</p>
     * @return DeleteMmsJobResponse
     */
    public DeleteMmsJobResponse deleteMmsJob(String sourceId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMmsJobWithOptions(sourceId, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a scheduled task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMmsTimerResponse
     */
    public DeleteMmsTimerResponse deleteMmsTimerWithOptions(String sourceId, String timerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMmsTimer"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers/" + com.aliyun.openapiutil.Client.getEncodeParam(timerId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMmsTimerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a scheduled task.</p>
     * @return DeleteMmsTimerResponse
     */
    public DeleteMmsTimerResponse deleteMmsTimer(String sourceId, String timerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMmsTimerWithOptions(sourceId, timerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a MaxCompute project. This operation is irreversible. Use caution when calling this API.</p>
     * 
     * @param request DeleteProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProjectResponse
     */
    public DeleteProjectResponse deleteProjectWithOptions(String projectName, DeleteProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isLogical)) {
            query.put("isLogical", request.isLogical);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProject"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProjectResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a MaxCompute project. This operation is irreversible. Use caution when calling this API.</p>
     * 
     * @param request DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    public DeleteProjectResponse deleteProject(String projectName, DeleteProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteProjectWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a quota plan.</p>
     * 
     * @param request DeleteQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteQuotaPlanResponse
     */
    public DeleteQuotaPlanResponse deleteQuotaPlanWithOptions(String nickname, String planName, DeleteQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a quota plan.</p>
     * 
     * @param request DeleteQuotaPlanRequest
     * @return DeleteQuotaPlanResponse
     */
    public DeleteQuotaPlanResponse deleteQuotaPlan(String nickname, String planName, DeleteQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteQuotaPlanWithOptions(nickname, planName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a project-level role in MaxCompute.</p>
     * 
     * @param request DeleteRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteRoleResponse
     */
    public DeleteRoleResponse deleteRoleWithOptions(String projectName, String roleName, DeleteRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteRole"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a project-level role in MaxCompute.</p>
     * 
     * @param request DeleteRoleRequest
     * @return DeleteRoleResponse
     */
    public DeleteRoleResponse deleteRole(String projectName, String roleName, DeleteRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteRoleWithOptions(projectName, roleName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the active compute quota plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetComputeEffectivePlanResponse
     */
    public GetComputeEffectivePlanResponse getComputeEffectivePlanWithOptions(String nickname, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetComputeEffectivePlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeEffectivePlan/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetComputeEffectivePlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the active compute quota plan.</p>
     * @return GetComputeEffectivePlanResponse
     */
    public GetComputeEffectivePlanResponse getComputeEffectivePlan(String nickname) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getComputeEffectivePlanWithOptions(nickname, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single compute quota plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetComputeQuotaPlanResponse
     */
    public GetComputeQuotaPlanResponse getComputeQuotaPlanWithOptions(String nickname, String planName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetComputeQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single compute quota plan.</p>
     * @return GetComputeQuotaPlanResponse
     */
    public GetComputeQuotaPlanResponse getComputeQuotaPlan(String nickname, String planName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getComputeQuotaPlanWithOptions(nickname, planName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Displays the time-specific configuration of compute quota.</p>
     * 
     * @param request GetComputeQuotaScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetComputeQuotaScheduleResponse
     */
    public GetComputeQuotaScheduleResponse getComputeQuotaScheduleWithOptions(String nickname, GetComputeQuotaScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.displayTimezone)) {
            query.put("displayTimezone", request.displayTimezone);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetComputeQuotaSchedule"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaSchedule"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetComputeQuotaScheduleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Displays the time-specific configuration of compute quota.</p>
     * 
     * @param request GetComputeQuotaScheduleRequest
     * @return GetComputeQuotaScheduleResponse
     */
    public GetComputeQuotaScheduleResponse getComputeQuotaSchedule(String nickname, GetComputeQuotaScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getComputeQuotaScheduleWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the message history of a specified session, including reply content, execution process blocks, and timelines, and optionally refreshes the status of analysis runs.</p>
     * 
     * @param request GetConversationMessagesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetConversationMessagesResponse
     */
    public GetConversationMessagesResponse getConversationMessagesWithOptions(String conversationId, GetConversationMessagesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refreshRuns)) {
            query.put("refreshRuns", request.refreshRuns);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetConversationMessages"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/conversations/" + com.aliyun.openapiutil.Client.getEncodeParam(conversationId) + "/messages"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetConversationMessagesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the message history of a specified session, including reply content, execution process blocks, and timelines, and optionally refreshes the status of analysis runs.</p>
     * 
     * @param request GetConversationMessagesRequest
     * @return GetConversationMessagesResponse
     */
    public GetConversationMessagesResponse getConversationMessages(String conversationId, GetConversationMessagesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getConversationMessagesWithOptions(conversationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a single job.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobInfoResponse
     */
    public GetJobInfoResponse getJobInfoWithOptions(String instanceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJobInfo"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/info"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a single job.</p>
     * @return GetJobInfoResponse
     */
    public GetJobInfoResponse getJobInfo(String instanceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getJobInfoWithOptions(instanceId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs statistics on all jobs that are complete on a specified day and obtains the total resource usage of each job executor on a daily basis.</p>
     * 
     * @param tmpReq GetJobResourceUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobResourceUsageResponse
     */
    public GetJobResourceUsageResponse getJobResourceUsageWithOptions(GetJobResourceUsageRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetJobResourceUsageShrinkRequest request = new GetJobResourceUsageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.jobOwnerList)) {
            request.jobOwnerListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.jobOwnerList, "jobOwnerList", "simple");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.quotaNicknameList)) {
            request.quotaNicknameListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.quotaNicknameList, "quotaNicknameList", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwnerListShrink)) {
            query.put("jobOwnerList", request.jobOwnerListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNicknameListShrink)) {
            query.put("quotaNicknameList", request.quotaNicknameListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJobResourceUsage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/resourceUsage"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobResourceUsageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs statistics on all jobs that are complete on a specified day and obtains the total resource usage of each job executor on a daily basis.</p>
     * 
     * @param request GetJobResourceUsageRequest
     * @return GetJobResourceUsageResponse
     */
    public GetJobResourceUsageResponse getJobResourceUsage(GetJobResourceUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getJobResourceUsageWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Generates an offline Logview file for a specified MaxCompute instance and returns a presigned Object Storage Service (OSS) download URL.</p>
     * <h2>Procedure</h2>
     * <ol>
     * <li>Specify the project name by using the project path parameter, and specify the instance ID in the project by using the instance parameter.</li>
     * <li>Set useVpcEndpoint based on the download environment. If this parameter is not specified or is set to false, the default OSS endpoint is used. If it is set to true, the OSS VPC endpoint configured on the server is used. The download client must have network access to the selected endpoint.</li>
     * <li>Obtain the URL from the data field in the success response, and download the file within the validity period of the URL. The URL expires 10 minutes after it is generated. If the URL expires, call this operation again to obtain a new URL.</li>
     * </ol>
     * <h2>File and usage instructions</h2>
     * <ul>
     * <li>The downloaded file is named logview_detail_{project}_{instance}.txt, and the file content is offline Logview data in UTF-8 encoded JSON format. The specific data varies based on the instance task type and available information, and is not guaranteed to include execution results.</li>
     * <li>Each call rebuilds and uploads the offline Logview data. The same file object path is used for the same project and instance, and a subsequent upload overwrites the previous content.</li>
     * <li>This operation returns a download URL upon success and does not directly return a file stream. A success response identifies the request by using requestId and returns the download URL in data. httpCode, errorCode, and errorMsg are common response fields. These fields are not assigned values when this operation is successfully processed, but they are not guaranteed to be omitted from the response.</li>
     * <li>If useVpcEndpoint is set to true and the server does not have an OSS VPC endpoint configured, URL generation fails and does not automatically fall back to the default endpoint.</li>
     * <li>The sample URL in data is masked and is used only to illustrate the format. It cannot be used for actual downloads.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for the offline Logview file of an instance in a specified MaxCompute project. The link is valid for 10 minutes from the time of generation.</p>
     * 
     * @param request GetLogviewDownloadUrlRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLogviewDownloadUrlResponse
     */
    public GetLogviewDownloadUrlResponse getLogviewDownloadUrlWithOptions(String project, String instance, GetLogviewDownloadUrlRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.useVpcEndpoint)) {
            query.put("useVpcEndpoint", request.useVpcEndpoint);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLogviewDownloadUrl"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/logview/project/" + com.aliyun.openapiutil.Client.getEncodeParam(project) + "/instance/" + com.aliyun.openapiutil.Client.getEncodeParam(instance) + "/downloadUrl"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLogviewDownloadUrlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Generates an offline Logview file for a specified MaxCompute instance and returns a presigned Object Storage Service (OSS) download URL.</p>
     * <h2>Procedure</h2>
     * <ol>
     * <li>Specify the project name by using the project path parameter, and specify the instance ID in the project by using the instance parameter.</li>
     * <li>Set useVpcEndpoint based on the download environment. If this parameter is not specified or is set to false, the default OSS endpoint is used. If it is set to true, the OSS VPC endpoint configured on the server is used. The download client must have network access to the selected endpoint.</li>
     * <li>Obtain the URL from the data field in the success response, and download the file within the validity period of the URL. The URL expires 10 minutes after it is generated. If the URL expires, call this operation again to obtain a new URL.</li>
     * </ol>
     * <h2>File and usage instructions</h2>
     * <ul>
     * <li>The downloaded file is named logview_detail_{project}_{instance}.txt, and the file content is offline Logview data in UTF-8 encoded JSON format. The specific data varies based on the instance task type and available information, and is not guaranteed to include execution results.</li>
     * <li>Each call rebuilds and uploads the offline Logview data. The same file object path is used for the same project and instance, and a subsequent upload overwrites the previous content.</li>
     * <li>This operation returns a download URL upon success and does not directly return a file stream. A success response identifies the request by using requestId and returns the download URL in data. httpCode, errorCode, and errorMsg are common response fields. These fields are not assigned values when this operation is successfully processed, but they are not guaranteed to be omitted from the response.</li>
     * <li>If useVpcEndpoint is set to true and the server does not have an OSS VPC endpoint configured, URL generation fails and does not automatically fall back to the default endpoint.</li>
     * <li>The sample URL in data is masked and is used only to illustrate the format. It cannot be used for actual downloads.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for the offline Logview file of an instance in a specified MaxCompute project. The link is valid for 10 minutes from the time of generation.</p>
     * 
     * @param request GetLogviewDownloadUrlRequest
     * @return GetLogviewDownloadUrlResponse
     */
    public GetLogviewDownloadUrlResponse getLogviewDownloadUrl(String project, String instance, GetLogviewDownloadUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLogviewDownloadUrlWithOptions(project, instance, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single MMA asynchronous task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsAsyncTaskResponse
     */
    public GetMmsAsyncTaskResponse getMmsAsyncTaskWithOptions(String sourceId, String asyncTaskId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsAsyncTask"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/asyncTasks/" + com.aliyun.openapiutil.Client.getEncodeParam(asyncTaskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsAsyncTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single MMA asynchronous task.</p>
     * @return GetMmsAsyncTaskResponse
     */
    public GetMmsAsyncTaskResponse getMmsAsyncTask(String sourceId, String asyncTaskId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsAsyncTaskWithOptions(sourceId, asyncTaskId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA data source.</p>
     * 
     * @param request GetMmsDataSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsDataSourceResponse
     */
    public GetMmsDataSourceResponse getMmsDataSourceWithOptions(String sourceId, GetMmsDataSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConfig)) {
            query.put("withConfig", request.withConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsDataSource"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsDataSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA data source.</p>
     * 
     * @param request GetMmsDataSourceRequest
     * @return GetMmsDataSourceResponse
     */
    public GetMmsDataSourceResponse getMmsDataSource(String sourceId, GetMmsDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsDataSourceWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a database in an MMA data source.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsDbResponse
     */
    public GetMmsDbResponse getMmsDbWithOptions(String sourceId, String dbId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsDb"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/dbs/" + com.aliyun.openapiutil.Client.getEncodeParam(dbId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsDbResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a database in an MMA data source.</p>
     * @return GetMmsDbResponse
     */
    public GetMmsDbResponse getMmsDb(String sourceId, String dbId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsDbWithOptions(sourceId, dbId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA metadata retrieval task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsFetchMetadataJobResponse
     */
    public GetMmsFetchMetadataJobResponse getMmsFetchMetadataJobWithOptions(String sourceId, String scanId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsFetchMetadataJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/scans/" + com.aliyun.openapiutil.Client.getEncodeParam(scanId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsFetchMetadataJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA metadata retrieval task.</p>
     * @return GetMmsFetchMetadataJobResponse
     */
    public GetMmsFetchMetadataJobResponse getMmsFetchMetadataJob(String sourceId, String scanId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsFetchMetadataJobWithOptions(sourceId, scanId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested migration job is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Verify the sourceId, and then call ListMmsJobs to query the visible jobs under the data source. Correct the jobId based on the job ID in the Message and retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA migration plan.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsJobResponse
     */
    public GetMmsJobResponse getMmsJobWithOptions(String sourceId, String jobId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested migration job is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Verify the sourceId, and then call ListMmsJobs to query the visible jobs under the data source. Correct the jobId based on the job ID in the Message and retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a single MMA migration plan.</p>
     * @return GetMmsJobResponse
     */
    public GetMmsJobResponse getMmsJob(String sourceId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsJobWithOptions(sourceId, jobId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the average bandwidth, per-minute bandwidth details, and effective maximum bandwidth of a specified NetworkLink for the current user within a given time range.</p>
     * 
     * @param request GetMmsNetworkBandwidthRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsNetworkBandwidthResponse
     */
    public GetMmsNetworkBandwidthResponse getMmsNetworkBandwidthWithOptions(GetMmsNetworkBandwidthRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networklink)) {
            query.put("networklink", request.networklink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsNetworkBandwidth"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/observation/networkBandwidth"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsNetworkBandwidthResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the average bandwidth, per-minute bandwidth details, and effective maximum bandwidth of a specified NetworkLink for the current user within a given time range.</p>
     * 
     * @param request GetMmsNetworkBandwidthRequest
     * @return GetMmsNetworkBandwidthResponse
     */
    public GetMmsNetworkBandwidthResponse getMmsNetworkBandwidth(GetMmsNetworkBandwidthRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsNetworkBandwidthWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested partition is not found under the specified data source, or the partition is invisible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code> and <code>partitionId</code> values. Call <code>ListMmsPartitions</code> under the corresponding table to query visible partitions, and confirm the partition ID before querying.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a partition in an MMA data source.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsPartitionResponse
     */
    public GetMmsPartitionResponse getMmsPartitionWithOptions(String sourceId, String partitionId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsPartition"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/partitions/" + com.aliyun.openapiutil.Client.getEncodeParam(partitionId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsPartitionResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested partition is not found under the specified data source, or the partition is invisible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code> and <code>partitionId</code> values. Call <code>ListMmsPartitions</code> under the corresponding table to query visible partitions, and confirm the partition ID before querying.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a partition in an MMA data source.</p>
     * @return GetMmsPartitionResponse
     */
    public GetMmsPartitionResponse getMmsPartition(String sourceId, String partitionId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsPartitionWithOptions(sourceId, partitionId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a specific table in an MMA data source.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsTableResponse
     */
    public GetMmsTableResponse getMmsTableWithOptions(String sourceId, String tableId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsTable"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(tableId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a specific table in an MMA data source.</p>
     * @return GetMmsTableResponse
     */
    public GetMmsTableResponse getMmsTable(String sourceId, String tableId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsTableWithOptions(sourceId, tableId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single migration task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsTaskResponse
     */
    public GetMmsTaskResponse getMmsTaskWithOptions(String sourceId, String taskId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsTask"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a single migration task.</p>
     * @return GetMmsTaskResponse
     */
    public GetMmsTaskResponse getMmsTask(String sourceId, String taskId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsTaskWithOptions(sourceId, taskId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or scheduled task cannot be found in the current call scope.
     * <strong>Solution</strong> First, check Message to determine whether the missing item is a data source or a scheduled task. Use ListMmsDataSources to verify sourceId, and then use ListMmsTimers to verify timerId under the data source.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the configuration and status of a specified data migration scheduled task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMmsTimerResponse
     */
    public GetMmsTimerResponse getMmsTimerWithOptions(String sourceId, String timerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMmsTimer"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers/" + com.aliyun.openapiutil.Client.getEncodeParam(timerId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMmsTimerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or scheduled task cannot be found in the current call scope.
     * <strong>Solution</strong> First, check Message to determine whether the missing item is a data source or a scheduled task. Use ListMmsDataSources to verify sourceId, and then use ListMmsTimers to verify timerId under the data source.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the configuration and status of a specified data migration scheduled task.</p>
     * @return GetMmsTimerResponse
     */
    public GetMmsTimerResponse getMmsTimer(String sourceId, String timerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMmsTimerWithOptions(sourceId, timerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the information about a package.</p>
     * 
     * @param request GetPackageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPackageResponse
     */
    public GetPackageResponse getPackageWithOptions(String projectName, String packageName, GetPackageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sourceProject)) {
            query.put("sourceProject", request.sourceProject);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPackage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/packages/" + com.aliyun.openapiutil.Client.getEncodeParam(packageName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPackageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the information about a package.</p>
     * 
     * @param request GetPackageRequest
     * @return GetPackageResponse
     */
    public GetPackageResponse getPackage(String projectName, String packageName, GetPackageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPackageWithOptions(projectName, packageName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the migration partitions, data volume, and node progress for each data source of the current user in the current region by using paging.</p>
     * 
     * @param request GetProgressRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProgressResponse
     */
    public GetProgressResponse getProgressWithOptions(GetProgressRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProgress"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/observation/progress"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProgressResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the migration partitions, data volume, and node progress for each data source of the current user in the current region by using paging.</p>
     * 
     * @param request GetProgressRequest
     * @return GetProgressResponse
     */
    public GetProgressResponse getProgress(GetProgressRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getProgressWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of a MaxCompute project.</p>
     * 
     * @param request GetProjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProjectResponse
     */
    public GetProjectResponse getProjectWithOptions(String projectName, GetProjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.verbose)) {
            query.put("verbose", request.verbose);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withQuotaProductType)) {
            query.put("withQuotaProductType", request.withQuotaProductType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withStorageTierInfo)) {
            query.put("withStorageTierInfo", request.withStorageTierInfo);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProject"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProjectResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of a MaxCompute project.</p>
     * 
     * @param request GetProjectRequest
     * @return GetProjectResponse
     */
    public GetProjectResponse getProject(String projectName, GetProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getProjectWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information of a specified first-level quota group. Note: This API operation will be retired on July 31, 2024. The QueryQuota API operation will be provided as a replacement, with identical request parameters, response elements, and features.</p>
     * 
     * @param request GetQuotaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQuotaResponse
     */
    public GetQuotaResponse getQuotaWithOptions(String nickname, GetQuotaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.akProven)) {
            query.put("AkProven", request.akProven);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mock)) {
            query.put("mock", request.mock);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQuota"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQuotaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information of a specified first-level quota group. Note: This API operation will be retired on July 31, 2024. The QueryQuota API operation will be provided as a replacement, with identical request parameters, response elements, and features.</p>
     * 
     * @param request GetQuotaRequest
     * @return GetQuotaResponse
     */
    public GetQuotaResponse getQuota(String nickname, GetQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQuotaWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves quota plan information.</p>
     * 
     * @param request GetQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQuotaPlanResponse
     */
    public GetQuotaPlanResponse getQuotaPlanWithOptions(String nickname, String planName, GetQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves quota plan information.</p>
     * 
     * @param request GetQuotaPlanRequest
     * @return GetQuotaPlanResponse
     */
    public GetQuotaPlanResponse getQuotaPlan(String nickname, String planName, GetQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQuotaPlanWithOptions(nickname, planName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the scheduling plan for a quota plan.</p>
     * 
     * @param request GetQuotaScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQuotaScheduleResponse
     */
    public GetQuotaScheduleResponse getQuotaScheduleWithOptions(String nickname, GetQuotaScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.displayTimezone)) {
            query.put("displayTimezone", request.displayTimezone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQuotaSchedule"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/schedule"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQuotaScheduleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the scheduling plan for a quota plan.</p>
     * 
     * @param request GetQuotaScheduleRequest
     * @return GetQuotaScheduleResponse
     */
    public GetQuotaScheduleResponse getQuotaSchedule(String nickname, GetQuotaScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQuotaScheduleWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries quota resource consumption information.</p>
     * 
     * @param tmpReq GetQuotaUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQuotaUsageResponse
     */
    public GetQuotaUsageResponse getQuotaUsageWithOptions(String nickname, GetQuotaUsageRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetQuotaUsageShrinkRequest request = new GetQuotaUsageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.plotTypes)) {
            request.plotTypesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.plotTypes, "plotTypes", "simple");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.yAxisTypes)) {
            request.yAxisTypesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.yAxisTypes, "yAxisTypes", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aggMethod)) {
            query.put("aggMethod", request.aggMethod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.plotTypesShrink)) {
            query.put("plotTypes", request.plotTypesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("productId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subQuotaNickname)) {
            query.put("subQuotaNickname", request.subQuotaNickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("to", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yAxisTypesShrink)) {
            query.put("yAxisTypes", request.yAxisTypesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQuotaUsage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/usage"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQuotaUsageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries quota resource consumption information.</p>
     * 
     * @param request GetQuotaUsageRequest
     * @return GetQuotaUsageResponse
     */
    public GetQuotaUsageResponse getQuotaUsage(String nickname, GetQuotaUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQuotaUsageWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the ACL-based permissions that is granted to a project-level role.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRoleAclResponse
     */
    public GetRoleAclResponse getRoleAclWithOptions(String projectName, String roleName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRoleAcl"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + "/roleAcl"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRoleAclResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the ACL-based permissions that is granted to a project-level role.</p>
     * @return GetRoleAclResponse
     */
    public GetRoleAclResponse getRoleAcl(String projectName, String roleName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRoleAclWithOptions(projectName, roleName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains ACL-based permissions on an object that are granted to a project-level role.</p>
     * 
     * @param request GetRoleAclOnObjectRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRoleAclOnObjectResponse
     */
    public GetRoleAclOnObjectResponse getRoleAclOnObjectWithOptions(String projectName, String roleName, GetRoleAclOnObjectRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.objectName)) {
            query.put("objectName", request.objectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectType)) {
            query.put("objectType", request.objectType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRoleAclOnObject"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + "/acl"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRoleAclOnObjectResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains ACL-based permissions on an object that are granted to a project-level role.</p>
     * 
     * @param request GetRoleAclOnObjectRequest
     * @return GetRoleAclOnObjectResponse
     */
    public GetRoleAclOnObjectResponse getRoleAclOnObject(String projectName, String roleName, GetRoleAclOnObjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRoleAclOnObjectWithOptions(projectName, roleName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the policy authorization content of a project-level role.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRolePolicyResponse
     */
    public GetRolePolicyResponse getRolePolicyWithOptions(String projectName, String roleName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRolePolicy"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + "/policy"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRolePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the policy authorization content of a project-level role.</p>
     * @return GetRolePolicyResponse
     */
    public GetRolePolicyResponse getRolePolicy(String projectName, String roleName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRolePolicyWithOptions(projectName, roleName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the running state data of jobs that are in the running state in a specified period of time.</p>
     * 
     * @param tmpReq GetRunningJobsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRunningJobsResponse
     */
    public GetRunningJobsResponse getRunningJobsWithOptions(GetRunningJobsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetRunningJobsShrinkRequest request = new GetRunningJobsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.jobOwnerList)) {
            request.jobOwnerListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.jobOwnerList, "jobOwnerList", "simple");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.quotaNicknameList)) {
            request.quotaNicknameListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.quotaNicknameList, "quotaNicknameList", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwnerListShrink)) {
            query.put("jobOwnerList", request.jobOwnerListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNicknameListShrink)) {
            query.put("quotaNicknameList", request.quotaNicknameListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("to", request.to);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRunningJobs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/runningJobs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRunningJobsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the running state data of jobs that are in the running state in a specified period of time.</p>
     * 
     * @param request GetRunningJobsRequest
     * @return GetRunningJobsResponse
     */
    public GetRunningJobsResponse getRunningJobs(GetRunningJobsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRunningJobsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the statistics on the data volume of completed migration tasks for each data source in the current region by day or hour.</p>
     * 
     * @param request GetSpeedRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSpeedResponse
     */
    public GetSpeedResponse getSpeedWithOptions(GetSpeedRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.end)) {
            query.put("end", request.end);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            query.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.start)) {
            query.put("start", request.start);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSpeed"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/observation/speed"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSpeedResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the statistics on the data volume of completed migration tasks for each data source in the current region by day or hour.</p>
     * 
     * @param request GetSpeedRequest
     * @return GetSpeedResponse
     */
    public GetSpeedResponse getSpeed(GetSpeedRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSpeedWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the total storage information.</p>
     * 
     * @param request GetStorageAmountSummaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStorageAmountSummaryResponse
     */
    public GetStorageAmountSummaryResponse getStorageAmountSummaryWithOptions(GetStorageAmountSummaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStorageAmountSummary"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/amount"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStorageAmountSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the total storage information.</p>
     * 
     * @param request GetStorageAmountSummaryRequest
     * @return GetStorageAmountSummaryResponse
     */
    public GetStorageAmountSummaryResponse getStorageAmountSummary(GetStorageAmountSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getStorageAmountSummaryWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves storage usage information.</p>
     * 
     * @param request GetStorageSizeSummaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStorageSizeSummaryResponse
     */
    public GetStorageSizeSummaryResponse getStorageSizeSummaryWithOptions(GetStorageSizeSummaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStorageSizeSummary"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/size"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStorageSizeSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves storage usage information.</p>
     * 
     * @param request GetStorageSizeSummaryRequest
     * @return GetStorageSizeSummaryResponse
     */
    public GetStorageSizeSummaryResponse getStorageSizeSummary(GetStorageSizeSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getStorageSizeSummaryWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the year-over-year changes in storage trends.</p>
     * 
     * @param tmpReq GetStorageSummaryComparedRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStorageSummaryComparedResponse
     */
    public GetStorageSummaryComparedResponse getStorageSummaryComparedWithOptions(String type, GetStorageSummaryComparedRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetStorageSummaryComparedShrinkRequest request = new GetStorageSummaryComparedShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.projects)) {
            request.projectsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.projects, "projects", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginDate)) {
            query.put("beginDate", request.beginDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectsShrink)) {
            query.put("projects", request.projectsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStorageSummaryCompared"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + "/compared"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStorageSummaryComparedResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the year-over-year changes in storage trends.</p>
     * 
     * @param request GetStorageSummaryComparedRequest
     * @return GetStorageSummaryComparedResponse
     */
    public GetStorageSummaryComparedResponse getStorageSummaryCompared(String type, GetStorageSummaryComparedRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getStorageSummaryComparedWithOptions(type, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about MaxCompute internal tables, views, external tables, clustered tables, or transactional tables.</p>
     * 
     * @param request GetTableInfoRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableInfoResponse
     */
    public GetTableInfoResponse getTableInfoWithOptions(String projectName, String tableName, GetTableInfoRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.schemaName)) {
            query.put("schemaName", request.schemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTableInfo"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(tableName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about MaxCompute internal tables, views, external tables, clustered tables, or transactional tables.</p>
     * 
     * @param request GetTableInfoRequest
     * @return GetTableInfoResponse
     */
    public GetTableInfoResponse getTableInfo(String projectName, String tableName, GetTableInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableInfoWithOptions(projectName, tableName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the trusted projects of the current project.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTrustedProjectsResponse
     */
    public GetTrustedProjectsResponse getTrustedProjectsWithOptions(String projectName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTrustedProjects"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/trustedProjects"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTrustedProjectsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the trusted projects of the current project.</p>
     * @return GetTrustedProjectsResponse
     */
    public GetTrustedProjectsResponse getTrustedProjects(String projectName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTrustedProjectsWithOptions(projectName, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong>: The <code>instanceId</code> in the request did not pass the MaxQA job validation.
     * <strong>Solution</strong>: If you receive <code>invalid MaxQA job</code>, use <code>ListJobInfos</code> to verify the <code>instanceId</code> and job status. Confirm that the job to be stopped is the target job and is still running before you retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops multiple specified MaxCompute job instances in batches. Each item requires both the instance ID and the project name. Multiple instances in a single request are processed independently. If one item fails, other instances may have already been stopped.</p>
     * 
     * @param request KillJobsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return KillJobsResponse
     */
    public KillJobsResponse killJobsWithOptions(KillJobsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "KillJobs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/kill"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new KillJobsResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong>: The <code>instanceId</code> in the request did not pass the MaxQA job validation.
     * <strong>Solution</strong>: If you receive <code>invalid MaxQA job</code>, use <code>ListJobInfos</code> to verify the <code>instanceId</code> and job status. Confirm that the job to be stopped is the target job and is still running before you retry.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops multiple specified MaxCompute job instances in batches. Each item requires both the instance ID and the project name. Multiple instances in a single request are processed independently. If one item fails, other instances may have already been stopped.</p>
     * 
     * @param request KillJobsRequest
     * @return KillJobsResponse
     */
    public KillJobsResponse killJobs(KillJobsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.killJobsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the list of analysis artifacts for the current account. You can filter the results by session and artifact type.</p>
     * 
     * @param request ListArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifactsWithOptions(ListArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.archived)) {
            query.put("archived", request.archived);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationId)) {
            query.put("conversationId", request.conversationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.managedOnly)) {
            query.put("managedOnly", request.managedOnly);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.search)) {
            query.put("search", request.search);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListArtifacts"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListArtifactsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the list of analysis artifacts for the current account. You can filter the results by session and artifact type.</p>
     * 
     * @param request ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifacts(ListArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listArtifactsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists job compute usage at the instance level.</p>
     * 
     * @param request ListComputeMetricsByInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListComputeMetricsByInstanceResponse
     */
    public ListComputeMetricsByInstanceResponse listComputeMetricsByInstanceWithOptions(ListComputeMetricsByInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            body.put("instanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwner)) {
            body.put("jobOwner", request.jobOwner);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signature)) {
            body.put("signature", request.signature);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specCodes)) {
            body.put("specCodes", request.specCodes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.types)) {
            body.put("types", request.types);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListComputeMetricsByInstance"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/computeMetrics/listByInstance"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListComputeMetricsByInstanceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists job compute usage at the instance level.</p>
     * 
     * @param request ListComputeMetricsByInstanceRequest
     * @return ListComputeMetricsByInstanceResponse
     */
    public ListComputeMetricsByInstanceResponse listComputeMetricsByInstance(ListComputeMetricsByInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listComputeMetricsByInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of jobs by signature.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of job compute usage by signature.</p>
     * 
     * @param request ListComputeMetricsBySignatureRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListComputeMetricsBySignatureResponse
     */
    public ListComputeMetricsBySignatureResponse listComputeMetricsBySignatureWithOptions(ListComputeMetricsBySignatureRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            body.put("instanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwner)) {
            body.put("jobOwner", request.jobOwner);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signature)) {
            body.put("signature", request.signature);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.types)) {
            body.put("types", request.types);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListComputeMetricsBySignature"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/computeMetrics/listBySignature"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListComputeMetricsBySignatureResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of jobs by signature.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of job compute usage by signature.</p>
     * 
     * @param request ListComputeMetricsBySignatureRequest
     * @return ListComputeMetricsBySignatureResponse
     */
    public ListComputeMetricsBySignatureResponse listComputeMetricsBySignature(ListComputeMetricsBySignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listComputeMetricsBySignatureWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists compute quota plans.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListComputeQuotaPlanResponse
     */
    public ListComputeQuotaPlanResponse listComputeQuotaPlanWithOptions(String nickname, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListComputeQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists compute quota plans.</p>
     * @return ListComputeQuotaPlanResponse
     */
    public ListComputeQuotaPlanResponse listComputeQuotaPlan(String nickname) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listComputeQuotaPlanWithOptions(nickname, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the agent session list for the current account. You can filter the results by status, agent type, keyword, and session ID.</p>
     * 
     * @param request ListConversationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConversationsResponse
     */
    public ListConversationsResponse listConversationsWithOptions(ListConversationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("agentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationId)) {
            query.put("conversationId", request.conversationId);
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConversations"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/conversations"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConversationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the agent session list for the current account. You can filter the results by status, agent type, keyword, and session ID.</p>
     * 
     * @param request ListConversationsRequest
     * @return ListConversationsResponse
     */
    public ListConversationsResponse listConversations(ListConversationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConversationsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains functions in a MaxCompute project.</p>
     * 
     * @param request ListFunctionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFunctionsResponse
     */
    public ListFunctionsResponse listFunctionsWithOptions(String projectName, ListFunctionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxItem)) {
            query.put("maxItem", request.maxItem);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemaName)) {
            query.put("schemaName", request.schemaName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFunctions"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/functions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFunctionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains functions in a MaxCompute project.</p>
     * 
     * @param request ListFunctionsRequest
     * @return ListFunctionsResponse
     */
    public ListFunctionsResponse listFunctions(String projectName, ListFunctionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listFunctionsWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the projects that require cost analysis.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of instances that require cost analysis for a specific time period.</p>
     * 
     * @param request ListInstancesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListInstancesResponse
     */
    public ListInstancesResponse listInstancesWithOptions(ListInstancesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("startDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListInstances"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/bills/instances"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListInstancesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the projects that require cost analysis.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of instances that require cost analysis for a specific time period.</p>
     * 
     * @param request ListInstancesRequest
     * @return ListInstancesResponse
     */
    public ListInstancesResponse listInstances(ListInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listInstancesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of jobs.</p>
     * 
     * @param request ListJobInfosRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListJobInfosResponse
     */
    public ListJobInfosResponse listJobInfosWithOptions(ListJobInfosRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            query.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            query.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extNodeIdList)) {
            body.put("extNodeIdList", request.extNodeIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extNodeNameList)) {
            body.put("extNodeNameList", request.extNodeNameList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            body.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdList)) {
            body.put("instanceIdList", request.instanceIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwnerList)) {
            body.put("jobOwnerList", request.jobOwnerList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.priorityList)) {
            body.put("priorityList", request.priorityList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectList)) {
            body.put("projectList", request.projectList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNickname)) {
            body.put("quotaNickname", request.quotaNickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneTagList)) {
            body.put("sceneTagList", request.sceneTagList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signatureList)) {
            body.put("signatureList", request.signatureList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortByList)) {
            body.put("sortByList", request.sortByList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrderList)) {
            body.put("sortOrderList", request.sortOrderList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusList)) {
            body.put("statusList", request.statusList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskNameList)) {
            body.put("taskNameList", request.taskNameList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            body.put("to", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typeList)) {
            body.put("typeList", request.typeList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListJobInfos"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListJobInfosResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of jobs.</p>
     * 
     * @param request ListJobInfosRequest
     * @return ListJobInfosResponse
     */
    public ListJobInfosResponse listJobInfos(ListJobInfosRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listJobInfosWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the performance metrics of completed jobs.</p>
     * 
     * @param request ListJobMetricRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListJobMetricResponse
     */
    public ListJobMetricResponse listJobMetricWithOptions(ListJobMetricRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            body.put("group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metric)) {
            body.put("metric", request.metric);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.period)) {
            body.put("period", request.period);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.project)) {
            body.put("project", request.project);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quota)) {
            body.put("quota", request.quota);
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
            new TeaPair("action", "ListJobMetric"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/metric"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListJobMetricResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the performance metrics of completed jobs.</p>
     * 
     * @param request ListJobMetricRequest
     * @return ListJobMetricResponse
     */
    public ListJobMetricResponse listJobMetric(ListJobMetricRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listJobMetricWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves job snapshot data at a specific point in time.</p>
     * 
     * @param request ListJobSnapshotInfosRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListJobSnapshotInfosResponse
     */
    public ListJobSnapshotInfosResponse listJobSnapshotInfosWithOptions(ListJobSnapshotInfosRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            query.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            query.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extNodeIdList)) {
            body.put("extNodeIdList", request.extNodeIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            body.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdList)) {
            body.put("instanceIdList", request.instanceIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobOwnerList)) {
            body.put("jobOwnerList", request.jobOwnerList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.priorityList)) {
            body.put("priorityList", request.priorityList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectList)) {
            body.put("projectList", request.projectList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNickname)) {
            body.put("quotaNickname", request.quotaNickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signatureList)) {
            body.put("signatureList", request.signatureList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortByList)) {
            body.put("sortByList", request.sortByList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrderList)) {
            body.put("sortOrderList", request.sortOrderList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusList)) {
            body.put("statusList", request.statusList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            body.put("to", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typeList)) {
            body.put("typeList", request.typeList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListJobSnapshotInfos"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/jobs/snapshot"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListJobSnapshotInfosResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves job snapshot data at a specific point in time.</p>
     * 
     * @param request ListJobSnapshotInfosRequest
     * @return ListJobSnapshotInfosResponse
     */
    public ListJobSnapshotInfosResponse listJobSnapshotInfos(ListJobSnapshotInfosRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listJobSnapshotInfosWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this API operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the configuration items for a specified data source type.</p>
     * 
     * @param request ListMmsDataSourceConfigItemsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsDataSourceConfigItemsResponse
     */
    public ListMmsDataSourceConfigItemsResponse listMmsDataSourceConfigItemsWithOptions(ListMmsDataSourceConfigItemsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("sourceType", request.sourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsDataSourceConfigItems"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/configItems"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsDataSourceConfigItemsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this API operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the configuration items for a specified data source type.</p>
     * 
     * @param request ListMmsDataSourceConfigItemsRequest
     * @return ListMmsDataSourceConfigItemsResponse
     */
    public ListMmsDataSourceConfigItemsResponse listMmsDataSourceConfigItems(ListMmsDataSourceConfigItemsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsDataSourceConfigItemsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists MMA data sources.</p>
     * 
     * @param request ListMmsDataSourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsDataSourcesResponse
     */
    public ListMmsDataSourcesResponse listMmsDataSourcesWithOptions(ListMmsDataSourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsDataSources"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsDataSourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists MMA data sources.</p>
     * 
     * @param request ListMmsDataSourcesRequest
     * @return ListMmsDataSourcesResponse
     */
    public ListMmsDataSourcesResponse listMmsDataSources(ListMmsDataSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsDataSourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the databases in an MMA data source.</p>
     * 
     * @param tmpReq ListMmsDbsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsDbsResponse
     */
    public ListMmsDbsResponse listMmsDbsWithOptions(String sourceId, ListMmsDbsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListMmsDbsShrinkRequest request = new ListMmsDbsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sorter)) {
            request.sorterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sorter, "sorter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sorterShrink)) {
            query.put("sorter", request.sorterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsDbs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/dbs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsDbsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the databases in an MMA data source.</p>
     * 
     * @param request ListMmsDbsRequest
     * @return ListMmsDbsResponse
     */
    public ListMmsDbsResponse listMmsDbs(String sourceId, ListMmsDbsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsDbsWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of migration jobs.</p>
     * 
     * @param request ListMmsJobsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsJobsResponse
     */
    public ListMmsJobsResponse listMmsJobsWithOptions(String sourceId, ListMmsJobsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dstDbName)) {
            query.put("dstDbName", request.dstDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstTableName)) {
            query.put("dstTableName", request.dstTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcDbName)) {
            query.put("srcDbName", request.srcDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcTableName)) {
            query.put("srcTableName", request.srcTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stopped)) {
            query.put("stopped", request.stopped);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timerId)) {
            query.put("timerId", request.timerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sorter)) {
            query.put("sorter", request.sorter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsJobs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsJobsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of migration jobs.</p>
     * 
     * @param request ListMmsJobsRequest
     * @return ListMmsJobsResponse
     */
    public ListMmsJobsResponse listMmsJobs(String sourceId, ListMmsJobsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsJobsWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the partitions in an MMA data source.</p>
     * 
     * @param tmpReq ListMmsPartitionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsPartitionsResponse
     */
    public ListMmsPartitionsResponse listMmsPartitionsWithOptions(String sourceId, ListMmsPartitionsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListMmsPartitionsShrinkRequest request = new ListMmsPartitionsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.status)) {
            request.statusShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.status, "status", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dbId)) {
            query.put("dbId", request.dbId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            query.put("dbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lastDdlTimeEnd)) {
            query.put("lastDdlTimeEnd", request.lastDdlTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lastDdlTimeStart)) {
            query.put("lastDdlTimeStart", request.lastDdlTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusShrink)) {
            query.put("status", request.statusShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableId)) {
            query.put("tableId", request.tableId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("tableName", request.tableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updated)) {
            query.put("updated", request.updated);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            query.put("value", request.value);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sorter)) {
            query.put("sorter", request.sorter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsPartitions"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/partitions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsPartitionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the partitions in an MMA data source.</p>
     * 
     * @param request ListMmsPartitionsRequest
     * @return ListMmsPartitionsResponse
     */
    public ListMmsPartitionsResponse listMmsPartitions(String sourceId, ListMmsPartitionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsPartitionsWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the tables in a MaxCompute Migration Assist (MMA) data source.</p>
     * 
     * @param tmpReq ListMmsTablesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsTablesResponse
     */
    public ListMmsTablesResponse listMmsTablesWithOptions(String sourceId, ListMmsTablesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListMmsTablesShrinkRequest request = new ListMmsTablesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.status)) {
            request.statusShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.status, "status", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dbId)) {
            query.put("dbId", request.dbId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            query.put("dbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstName)) {
            query.put("dstName", request.dstName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstProjectName)) {
            query.put("dstProjectName", request.dstProjectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstSchemaName)) {
            query.put("dstSchemaName", request.dstSchemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hasPartitions)) {
            query.put("hasPartitions", request.hasPartitions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lastDdlTimeEnd)) {
            query.put("lastDdlTimeEnd", request.lastDdlTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lastDdlTimeStart)) {
            query.put("lastDdlTimeStart", request.lastDdlTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.onlyName)) {
            query.put("onlyName", request.onlyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusShrink)) {
            query.put("status", request.statusShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sorter)) {
            query.put("sorter", request.sorter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsTables"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tables"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsTablesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the tables in a MaxCompute Migration Assist (MMA) data source.</p>
     * 
     * @param request ListMmsTablesRequest
     * @return ListMmsTablesResponse
     */
    public ListMmsTablesResponse listMmsTables(String sourceId, ListMmsTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsTablesWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the execution logs for a single migration task.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsTaskLogsResponse
     */
    public ListMmsTaskLogsResponse listMmsTaskLogsWithOptions(String sourceId, String taskId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsTaskLogs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/logs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsTaskLogsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the execution logs for a single migration task.</p>
     * @return ListMmsTaskLogsResponse
     */
    public ListMmsTaskLogsResponse listMmsTaskLogs(String sourceId, String taskId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsTaskLogsWithOptions(sourceId, taskId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of migration tasks.</p>
     * 
     * @param request ListMmsTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsTasksResponse
     */
    public ListMmsTasksResponse listMmsTasksWithOptions(String sourceId, ListMmsTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dstDbName)) {
            query.put("dstDbName", request.dstDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstTableName)) {
            query.put("dstTableName", request.dstTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("jobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobName)) {
            query.put("jobName", request.jobName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partition)) {
            query.put("partition", request.partition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcDbName)) {
            query.put("srcDbName", request.srcDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcTableName)) {
            query.put("srcTableName", request.srcTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sorter)) {
            query.put("sorter", request.sorter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsTasks"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of migration tasks.</p>
     * 
     * @param request ListMmsTasksRequest
     * @return ListMmsTasksResponse
     */
    public ListMmsTasksResponse listMmsTasks(String sourceId, ListMmsTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsTasksWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for data transfer.</p>
     * 
     * <b>summary</b> : 
     * <p>ListMmsTimerLogs</p>
     * 
     * @param request ListMmsTimerLogsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsTimerLogsResponse
     */
    public ListMmsTimerLogsResponse listMmsTimerLogsWithOptions(String sourceId, String timerId, ListMmsTimerLogsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsTimerLogs"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers/" + com.aliyun.openapiutil.Client.getEncodeParam(timerId) + "/logs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsTimerLogsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for data transfer.</p>
     * 
     * <b>summary</b> : 
     * <p>ListMmsTimerLogs</p>
     * 
     * @param request ListMmsTimerLogsRequest
     * @return ListMmsTimerLogsResponse
     */
    public ListMmsTimerLogsResponse listMmsTimerLogs(String sourceId, String timerId, ListMmsTimerLogsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsTimerLogsWithOptions(sourceId, timerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * <b>summary</b> : 
     * <p>ListMmsTimers</p>
     * 
     * @param request ListMmsTimersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMmsTimersResponse
     */
    public ListMmsTimersResponse listMmsTimersWithOptions(String sourceId, ListMmsTimersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("pageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcDbName)) {
            query.put("srcDbName", request.srcDbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.srcTableName)) {
            query.put("srcTableName", request.srcTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stopped)) {
            query.put("stopped", request.stopped);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMmsTimers"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMmsTimersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * <b>summary</b> : 
     * <p>ListMmsTimers</p>
     * 
     * @param request ListMmsTimersRequest
     * @return ListMmsTimersResponse
     */
    public ListMmsTimersResponse listMmsTimers(String sourceId, ListMmsTimersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMmsTimersWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of packages in a MaxCompute project.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPackagesResponse
     */
    public ListPackagesResponse listPackagesWithOptions(String projectName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPackages"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/packages"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPackagesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of packages in a MaxCompute project.</p>
     * @return ListPackagesResponse
     */
    public ListPackagesResponse listPackages(String projectName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPackagesWithOptions(projectName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users in a project.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProjectUsersResponse
     */
    public ListProjectUsersResponse listProjectUsersWithOptions(String projectName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProjectUsers"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/users"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProjectUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users in a project.</p>
     * @return ListProjectUsersResponse
     */
    public ListProjectUsersResponse listProjectUsers(String projectName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProjectUsersWithOptions(projectName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of MaxCompute projects.</p>
     * 
     * @param request ListProjectsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjectsWithOptions(ListProjectsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.listSystemCatalog)) {
            query.put("listSystemCatalog", request.listSystemCatalog);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxItem)) {
            query.put("maxItem", request.maxItem);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaName)) {
            query.put("quotaName", request.quotaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNickName)) {
            query.put("quotaNickName", request.quotaNickName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saleTags)) {
            query.put("saleTags", request.saleTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            query.put("sortBy", request.sortBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("sortOrder", request.sortOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProjects"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProjectsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of MaxCompute projects.</p>
     * 
     * @param request ListProjectsRequest
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjects(ListProjectsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProjectsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of quotas.</p>
     * 
     * @param request ListQuotasRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListQuotasResponse
     */
    public ListQuotasResponse listQuotasWithOptions(ListQuotasRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingType)) {
            query.put("billingType", request.billingType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxItem)) {
            query.put("maxItem", request.maxItem);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("productId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saleTags)) {
            query.put("saleTags", request.saleTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListQuotas"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListQuotasResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of quotas.</p>
     * 
     * @param request ListQuotasRequest
     * @return ListQuotasResponse
     */
    public ListQuotasResponse listQuotas(ListQuotasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listQuotasWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries existing plans under a specified quota and returns the plan names, creation time, and quota configurations. You can use the returned plan names to update plans or configure scheduling.</p>
     * 
     * @param request ListQuotasPlansRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListQuotasPlansResponse
     */
    public ListQuotasPlansResponse listQuotasPlansWithOptions(String nickname, ListQuotasPlansRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListQuotasPlans"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/plans"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListQuotasPlansResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries existing plans under a specified quota and returns the plan names, creation time, and quota configurations. You can use the returned plan names to update plans or configure scheduling.</p>
     * 
     * @param request ListQuotasPlansRequest
     * @return ListQuotasPlansResponse
     */
    public ListQuotasPlansResponse listQuotasPlans(String nickname, ListQuotasPlansRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listQuotasPlansWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of resources in a MaxCompute project.</p>
     * 
     * @param request ListResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListResourcesResponse
     */
    public ListResourcesResponse listResourcesWithOptions(String projectName, ListResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxItem)) {
            query.put("maxItem", request.maxItem);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemaName)) {
            query.put("schemaName", request.schemaName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListResources"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/resources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of resources in a MaxCompute project.</p>
     * 
     * @param request ListResourcesRequest
     * @return ListResourcesResponse
     */
    public ListResourcesResponse listResources(String projectName, ListResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listResourcesWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of project-level roles in a MaxCompute project.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRolesResponse
     */
    public ListRolesResponse listRolesWithOptions(String projectName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRoles"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRolesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of project-level roles in a MaxCompute project.</p>
     * @return ListRolesResponse
     */
    public ListRolesResponse listRoles(String projectName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listRolesWithOptions(projectName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage details of each partition in a partitioned table within a specified MaxCompute project.</p>
     * 
     * @param tmpReq ListStoragePartitionsInfoRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListStoragePartitionsInfoResponse
     */
    public ListStoragePartitionsInfoResponse listStoragePartitionsInfoWithOptions(String project, String table, ListStoragePartitionsInfoRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListStoragePartitionsInfoShrinkRequest request = new ListStoragePartitionsInfoShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.types)) {
            request.typesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.types, "types", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            query.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            query.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionPrefix)) {
            query.put("partitionPrefix", request.partitionPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typesShrink)) {
            query.put("types", request.typesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListStoragePartitionsInfo"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(project) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitionsInfo"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListStoragePartitionsInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage details of each partition in a partitioned table within a specified MaxCompute project.</p>
     * 
     * @param request ListStoragePartitionsInfoRequest
     * @return ListStoragePartitionsInfoResponse
     */
    public ListStoragePartitionsInfoResponse listStoragePartitionsInfo(String project, String table, ListStoragePartitionsInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listStoragePartitionsInfoWithOptions(project, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage details of a project.</p>
     * 
     * @param request ListStorageProjectsInfoRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListStorageProjectsInfoResponse
     */
    public ListStorageProjectsInfoResponse listStorageProjectsInfoWithOptions(ListStorageProjectsInfoRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            query.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            query.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectPrefix)) {
            query.put("projectPrefix", request.projectPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recentDays)) {
            query.put("recentDays", request.recentDays);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListStorageProjectsInfo"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/projectsInfo"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListStorageProjectsInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage details of a project.</p>
     * 
     * @param request ListStorageProjectsInfoRequest
     * @return ListStorageProjectsInfoResponse
     */
    public ListStorageProjectsInfoResponse listStorageProjectsInfo(ListStorageProjectsInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listStorageProjectsInfoWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the table storage details within a MaxCompute project and schema for a specified statistical date. Supports filtering by table name and storage type, and returns paginated results. The response includes storage usage, file count, access volume, and the storage change rate compared to historical snapshots.</p>
     * 
     * @param tmpReq ListStorageTablesInfoRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListStorageTablesInfoResponse
     */
    public ListStorageTablesInfoResponse listStorageTablesInfoWithOptions(String project, ListStorageTablesInfoRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListStorageTablesInfoShrinkRequest request = new ListStorageTablesInfoShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.types)) {
            request.typesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.types, "types", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            query.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            query.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recentDays)) {
            query.put("recentDays", request.recentDays);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tablePrefix)) {
            query.put("tablePrefix", request.tablePrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typesShrink)) {
            query.put("types", request.typesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListStorageTablesInfo"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/analysis/storage/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(project) + "/tablesInfo"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListStorageTablesInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the table storage details within a MaxCompute project and schema for a specified statistical date. Supports filtering by table name and storage type, and returns paginated results. The response includes storage usage, file count, access volume, and the storage change rate compared to historical snapshots.</p>
     * 
     * @param request ListStorageTablesInfoRequest
     * @return ListStorageTablesInfoResponse
     */
    public ListStorageTablesInfoResponse listStorageTablesInfo(String project, ListStorageTablesInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listStorageTablesInfoWithOptions(project, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of tables in a MaxCompute project.</p>
     * 
     * @param request ListTablesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTablesResponse
     */
    public ListTablesResponse listTablesWithOptions(String projectName, ListTablesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxItem)) {
            query.put("maxItem", request.maxItem);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemaName)) {
            query.put("schemaName", request.schemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTables"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/tables"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTablesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of tables in a MaxCompute project.</p>
     * 
     * @param request ListTablesRequest
     * @return ListTablesResponse
     */
    public ListTablesResponse listTables(String projectName, ListTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTablesWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves all users under a tenant.</p>
     * 
     * @param request ListUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsersWithOptions(ListUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUsers"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/users"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves all users under a tenant.</p>
     * 
     * @param request ListUsersRequest
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsers(ListUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users bound to a project-level role.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUsersByRoleResponse
     */
    public ListUsersByRoleResponse listUsersByRoleWithOptions(String projectName, String roleName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUsersByRole"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + "/users"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUsersByRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users bound to a project-level role.</p>
     * @return ListUsersByRoleResponse
     */
    public ListUsersByRoleResponse listUsersByRole(String projectName, String roleName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listUsersByRoleWithOptions(projectName, roleName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the data analytics graph. If the operation parameter is not specified, the full graph is returned based on the data source. If the operation parameter is specified, the corresponding incremental graph operation is executed, such as business domain query, node expansion, search, and data source directory.</p>
     * 
     * @param request QueryDataAnalysisGraphRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryDataAnalysisGraphResponse
     */
    public QueryDataAnalysisGraphResponse queryDataAnalysisGraphWithOptions(QueryDataAnalysisGraphRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasourceId)) {
            body.put("datasourceId", request.datasourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceName)) {
            body.put("datasourceName", request.datasourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceType)) {
            body.put("datasourceType", request.datasourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            body.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domain)) {
            body.put("domain", request.domain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainRootsOnly)) {
            body.put("domainRootsOnly", request.domainRootsOnly);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hops)) {
            body.put("hops", request.hops);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            body.put("key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.label)) {
            body.put("label", request.label);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            body.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.matchMode)) {
            body.put("matchMode", request.matchMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxEdges)) {
            body.put("maxEdges", request.maxEdges);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxNodes)) {
            body.put("maxNodes", request.maxNodes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxTaskRoots)) {
            body.put("maxTaskRoots", request.maxTaskRoots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operation)) {
            body.put("operation", request.operation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            body.put("page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relationType)) {
            body.put("relationType", request.relationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            body.put("size", request.size);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skeleton)) {
            body.put("skeleton", request.skeleton);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceKey)) {
            body.put("sourceKey", request.sourceKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetKey)) {
            body.put("targetKey", request.targetKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskRoots)) {
            body.put("taskRoots", request.taskRoots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usageFilter)) {
            body.put("usageFilter", request.usageFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.view)) {
            body.put("view", request.view);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zone)) {
            body.put("zone", request.zone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMode)) {
            body.put("zoneMode", request.zoneMode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryDataAnalysisGraph"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/data-graphs/global-graph"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryDataAnalysisGraphResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the data analytics graph. If the operation parameter is not specified, the full graph is returned based on the data source. If the operation parameter is specified, the corresponding incremental graph operation is executed, such as business domain query, node expansion, search, and data source directory.</p>
     * 
     * @param request QueryDataAnalysisGraphRequest
     * @return QueryDataAnalysisGraphResponse
     */
    public QueryDataAnalysisGraphResponse queryDataAnalysisGraph(QueryDataAnalysisGraphRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryDataAnalysisGraphWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a specified level-1 quota group.</p>
     * 
     * @param request QueryQuotaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryQuotaResponse
     */
    public QueryQuotaResponse queryQuotaWithOptions(String nickname, QueryQuotaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.akProven)) {
            query.put("AkProven", request.akProven);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mock)) {
            query.put("mock", request.mock);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryQuota"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/query"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryQuotaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a specified level-1 quota group.</p>
     * 
     * @param request QueryQuotaRequest
     * @return QueryQuotaResponse
     */
    public QueryQuotaResponse queryQuota(String nickname, QueryQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryQuotaWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the time series information of quota resource consumption.</p>
     * 
     * @param request QueryQuotaMetricRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryQuotaMetricResponse
     */
    public QueryQuotaMetricResponse queryQuotaMetricWithOptions(String metric, QueryQuotaMetricRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategy)) {
            query.put("strategy", request.strategy);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            body.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nickname)) {
            body.put("nickname", request.nickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subMetric)) {
            body.put("subMetric", request.subMetric);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subQuotaNickname)) {
            body.put("subQuotaNickname", request.subQuotaNickname);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryQuotaMetric"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/quota/" + com.aliyun.openapiutil.Client.getEncodeParam(metric) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryQuotaMetricResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the time series information of quota resource consumption.</p>
     * 
     * @param request QueryQuotaMetricRequest
     * @return QueryQuotaMetricResponse
     */
    public QueryQuotaMetricResponse queryQuotaMetric(String metric, QueryQuotaMetricRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryQuotaMetricWithOptions(metric, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the time series metrics for storage data.</p>
     * 
     * @param request QueryStorageMetricRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryStorageMetricResponse
     */
    public QueryStorageMetricResponse queryStorageMetricWithOptions(String metric, QueryStorageMetricRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectList)) {
            body.put("projectList", request.projectList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typeList)) {
            body.put("typeList", request.typeList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryStorageMetric"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/storage/" + com.aliyun.openapiutil.Client.getEncodeParam(metric) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryStorageMetricResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the time series metrics for storage data.</p>
     * 
     * @param request QueryStorageMetricRequest
     * @return QueryStorageMetricResponse
     */
    public QueryStorageMetricResponse queryStorageMetric(String metric, QueryStorageMetricRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryStorageMetricWithOptions(metric, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage (slot_usage), maximum slot limit (slot_max), throughput (throughput), throughput speed (throughput_speed), and request count (request).</li>
     * <li>startTime and endTime are required parameters, representing the start and end timestamps (in seconds) of the query time range, respectively.</li>
     * <li>The metric parameter is also required and is used to specify the exact metric type to query.</li>
     * <li>Depending on the metric value, additional filter parameters such as quotaNickname, project, tableList, operationList, codeList, groupList, and topN may be required to further refine the query conditions.</li>
     * <li>Note that for certain specific metric values (for example, when groupList includes table or ip), you must specify the related project (project) and other required parameters, and the system will forcibly return the Top N results.</li>
     * <li>The strategy parameter defines the data aggregation logic when the adaptive step size exceeds 60 seconds over a long time range. The default value is max.</li>
     * <li>Make sure all provided parameters meet the requirements listed in the documentation to avoid request failures.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the metric data of the Tunnel data transfer service within a specified time range.</p>
     * 
     * @param request QueryTunnelMetricRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryTunnelMetricResponse
     */
    public QueryTunnelMetricResponse queryTunnelMetricWithOptions(String metric, QueryTunnelMetricRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategy)) {
            query.put("strategy", request.strategy);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.codeList)) {
            body.put("codeList", request.codeList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupList)) {
            body.put("groupList", request.groupList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationList)) {
            body.put("operationList", request.operationList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.project)) {
            body.put("project", request.project);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNickname)) {
            body.put("quotaNickname", request.quotaNickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableList)) {
            body.put("tableList", request.tableList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            body.put("topN", request.topN);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryTunnelMetric"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/tunnel/" + com.aliyun.openapiutil.Client.getEncodeParam(metric) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryTunnelMetricResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage (slot_usage), maximum slot limit (slot_max), throughput (throughput), throughput speed (throughput_speed), and request count (request).</li>
     * <li>startTime and endTime are required parameters, representing the start and end timestamps (in seconds) of the query time range, respectively.</li>
     * <li>The metric parameter is also required and is used to specify the exact metric type to query.</li>
     * <li>Depending on the metric value, additional filter parameters such as quotaNickname, project, tableList, operationList, codeList, groupList, and topN may be required to further refine the query conditions.</li>
     * <li>Note that for certain specific metric values (for example, when groupList includes table or ip), you must specify the related project (project) and other required parameters, and the system will forcibly return the Top N results.</li>
     * <li>The strategy parameter defines the data aggregation logic when the adaptive step size exceeds 60 seconds over a long time range. The default value is max.</li>
     * <li>Make sure all provided parameters meet the requirements listed in the documentation to avoid request failures.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the metric data of the Tunnel data transfer service within a specified time range.</p>
     * 
     * @param request QueryTunnelMetricRequest
     * @return QueryTunnelMetricResponse
     */
    public QueryTunnelMetricResponse queryTunnelMetric(String metric, QueryTunnelMetricRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryTunnelMetricWithOptions(metric, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage details (<code>slot_usage_detail</code>), throughput details (<code>throughput_detail</code>), and throughput summary (<code>throughput_summary</code>).</li>
     * <li>The <code>quotaNickname</code> and <code>project</code> parameters cannot be empty at the same time.</li>
     * <li>When <code>groupList</code> contains <code>table</code> or <code>ip</code>, the <code>project</code> parameter must be specified. If it contains <code>ip</code>, the <code>tableList</code> parameter must also be specified.</li>
     * <li><code>orderColumn</code> supports <code>maxValue</code>, <code>minValue</code>, <code>avgValue</code>, and <code>sumValue</code> (only applicable to <code>throughput_summary</code>). The default value is empty, which means no sorting is applied.</li>
     * <li>The default value of <code>ascOrder</code> is <code>false</code>, which indicates descending order.</li>
     * <li>The <code>limit</code> parameter defines the maximum number of returned results. The default value is 10, and the maximum value is 100.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the detailed data of the Tunnel data transfer service within a specified time range.</p>
     * 
     * @param request QueryTunnelMetricDetailRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryTunnelMetricDetailResponse
     */
    public QueryTunnelMetricDetailResponse queryTunnelMetricDetailWithOptions(String metric, QueryTunnelMetricDetailRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ascOrder)) {
            body.put("ascOrder", request.ascOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.codeList)) {
            body.put("codeList", request.codeList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupList)) {
            body.put("groupList", request.groupList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            body.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationList)) {
            body.put("operationList", request.operationList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderColumn)) {
            body.put("orderColumn", request.orderColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.project)) {
            body.put("project", request.project);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaNickname)) {
            body.put("quotaNickname", request.quotaNickname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableList)) {
            body.put("tableList", request.tableList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryTunnelMetricDetail"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/observations/tunnel/" + com.aliyun.openapiutil.Client.getEncodeParam(metric) + "/detail"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryTunnelMetricDetailResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage details (<code>slot_usage_detail</code>), throughput details (<code>throughput_detail</code>), and throughput summary (<code>throughput_summary</code>).</li>
     * <li>The <code>quotaNickname</code> and <code>project</code> parameters cannot be empty at the same time.</li>
     * <li>When <code>groupList</code> contains <code>table</code> or <code>ip</code>, the <code>project</code> parameter must be specified. If it contains <code>ip</code>, the <code>tableList</code> parameter must also be specified.</li>
     * <li><code>orderColumn</code> supports <code>maxValue</code>, <code>minValue</code>, <code>avgValue</code>, and <code>sumValue</code> (only applicable to <code>throughput_summary</code>). The default value is empty, which means no sorting is applied.</li>
     * <li>The default value of <code>ascOrder</code> is <code>false</code>, which indicates descending order.</li>
     * <li>The <code>limit</code> parameter defines the maximum number of returned results. The default value is 10, and the maximum value is 100.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the detailed data of the Tunnel data transfer service within a specified time range.</p>
     * 
     * @param request QueryTunnelMetricDetailRequest
     * @return QueryTunnelMetricDetailResponse
     */
    public QueryTunnelMetricDetailResponse queryTunnelMetricDetail(String metric, QueryTunnelMetricDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryTunnelMetricDetailWithOptions(metric, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Responds to pending confirmation actions (approvals) or clarification questions generated during an agent run to allow the agent to continue execution.</p>
     * 
     * @param request RespondAgentActionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RespondAgentActionResponse
     */
    public RespondAgentActionResponse respondAgentActionWithOptions(RespondAgentActionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actionId)) {
            body.put("actionId", request.actionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actionKind)) {
            body.put("actionKind", request.actionKind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            body.put("agentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conversationId)) {
            body.put("conversationId", request.conversationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.decision)) {
            body.put("decision", request.decision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freeText)) {
            body.put("freeText", request.freeText);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.optionIds)) {
            body.put("optionIds", request.optionIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseText)) {
            body.put("responseText", request.responseText);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RespondAgentAction"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/ai/chat/respond"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RespondAgentActionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Responds to pending confirmation actions (approvals) or clarification questions generated during an agent run to allow the agent to continue execution.</p>
     * 
     * @param request RespondAgentActionRequest
     * @return RespondAgentActionResponse
     */
    public RespondAgentActionResponse respondAgentAction(RespondAgentActionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.respondAgentActionWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The migration job to be retried is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Use <code>ListMmsJobs</code> to verify that the <code>jobId</code> belongs to the current <code>sourceId</code>. Check the job status and destination before calling the retry operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Retries a data migration job.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RetryMmsJobResponse
     */
    public RetryMmsJobResponse retryMmsJobWithOptions(String sourceId, String jobId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RetryMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "/retry"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RetryMmsJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The migration job to be retried is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Use <code>ListMmsJobs</code> to verify that the <code>jobId</code> belongs to the current <code>sourceId</code>. Check the job status and destination before calling the retry operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Retries a data migration job.</p>
     * @return RetryMmsJobResponse
     */
    public RetryMmsJobResponse retryMmsJob(String sourceId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.retryMmsJobWithOptions(sourceId, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * <b>summary</b> : 
     * <p>Retries a data migration task.</p>
     * 
     * @param request RetryMmsTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RetryMmsTaskResponse
     */
    public RetryMmsTaskResponse retryMmsTaskWithOptions(String sourceId, String taskId, RetryMmsTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RetryMmsTask"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/retry"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RetryMmsTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * <b>summary</b> : 
     * <p>Retries a data migration task.</p>
     * 
     * @param request RetryMmsTaskRequest
     * @return RetryMmsTaskResponse
     */
    public RetryMmsTaskResponse retryMmsTask(String sourceId, String taskId, RetryMmsTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.retryMmsTaskWithOptions(sourceId, taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the migration job to be started cannot be found in the current call scope.
     * <strong>Solution</strong> Identify the object to check based on the <code>Message</code>. First, verify the <code>sourceId</code>, and then use <code>ListMmsJobs</code> to confirm that the <code>jobId</code> belongs to the data source.</p>
     * 
     * <b>summary</b> : 
     * <p>Starts a data migration job.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartMmsJobResponse
     */
    public StartMmsJobResponse startMmsJobWithOptions(String sourceId, String jobId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "/start"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartMmsJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the migration job to be started cannot be found in the current call scope.
     * <strong>Solution</strong> Identify the object to check based on the <code>Message</code>. First, verify the <code>sourceId</code>, and then use <code>ListMmsJobs</code> to confirm that the <code>jobId</code> belongs to the data source.</p>
     * 
     * <b>summary</b> : 
     * <p>Starts a data migration job.</p>
     * @return StartMmsJobResponse
     */
    public StartMmsJobResponse startMmsJob(String sourceId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.startMmsJobWithOptions(sourceId, jobId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops a data migration job.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopMmsJobResponse
     */
    public StopMmsJobResponse stopMmsJobWithOptions(String sourceId, String jobId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopMmsJob"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/jobs/" + com.aliyun.openapiutil.Client.getEncodeParam(jobId) + "/stop"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopMmsJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops a data migration job.</p>
     * @return StopMmsJobResponse
     */
    public StopMmsJobResponse stopMmsJob(String sourceId, String jobId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.stopMmsJobWithOptions(sourceId, jobId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * @param request SumBillsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumBillsResponse
     */
    public SumBillsResponse sumBillsWithOptions(SumBillsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statsType)) {
            body.put("statsType", request.statsType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            body.put("topN", request.topN);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumBills"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/bills/sum"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumBillsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * @param request SumBillsRequest
     * @return SumBillsResponse
     */
    public SumBillsResponse sumBills(SumBillsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumBillsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * <b>summary</b> : 
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * @param request SumBillsByDateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumBillsByDateResponse
     */
    public SumBillsByDateResponse sumBillsByDateWithOptions(SumBillsByDateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statsType)) {
            body.put("statsType", request.statsType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            body.put("topN", request.topN);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumBillsByDate"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/bills/sumByDate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumBillsByDateResponse());
    }

    /**
     * <b>description</b> :
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * <b>summary</b> : 
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * @param request SumBillsByDateRequest
     * @return SumBillsByDateResponse
     */
    public SumBillsByDateResponse sumBillsByDate(SumBillsByDateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumBillsByDateWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Counts the number of usage records.</p>
     * 
     * <b>summary</b> : 
     * <p>Counts the number of usage records.</p>
     * 
     * @param request SumComputeMetricsByRecordRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumComputeMetricsByRecordResponse
     */
    public SumComputeMetricsByRecordResponse sumComputeMetricsByRecordWithOptions(SumComputeMetricsByRecordRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumComputeMetricsByRecord"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/computeMetrics/sumByRecord"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumComputeMetricsByRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p>Counts the number of usage records.</p>
     * 
     * <b>summary</b> : 
     * <p>Counts the number of usage records.</p>
     * 
     * @param request SumComputeMetricsByRecordRequest
     * @return SumComputeMetricsByRecordResponse
     */
    public SumComputeMetricsByRecordResponse sumComputeMetricsByRecord(SumComputeMetricsByRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumComputeMetricsByRecordWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * @param request SumComputeMetricsByUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumComputeMetricsByUsageResponse
     */
    public SumComputeMetricsByUsageResponse sumComputeMetricsByUsageWithOptions(SumComputeMetricsByUsageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usageType)) {
            body.put("usageType", request.usageType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumComputeMetricsByUsage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/computeMetrics/sumByUsage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumComputeMetricsByUsageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * @param request SumComputeMetricsByUsageRequest
     * @return SumComputeMetricsByUsageResponse
     */
    public SumComputeMetricsByUsageResponse sumComputeMetricsByUsage(SumComputeMetricsByUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumComputeMetricsByUsageWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * @param request SumDailyBillsByItemRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumDailyBillsByItemResponse
     */
    public SumDailyBillsByItemResponse sumDailyBillsByItemWithOptions(SumDailyBillsByItemRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statsType)) {
            body.put("statsType", request.statsType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.types)) {
            body.put("types", request.types);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumDailyBillsByItem"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/dailyBills/sumByItem"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumDailyBillsByItemResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * @param request SumDailyBillsByItemRequest
     * @return SumDailyBillsByItemResponse
     */
    public SumDailyBillsByItemResponse sumDailyBillsByItem(SumDailyBillsByItemRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumDailyBillsByItemWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the storage information for each category or project on a specified date.</p>
     * 
     * @param request SumStorageMetricsByDateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumStorageMetricsByDateResponse
     */
    public SumStorageMetricsByDateResponse sumStorageMetricsByDateWithOptions(SumStorageMetricsByDateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statsType)) {
            body.put("statsType", request.statsType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumStorageMetricsByDate"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/storageMetrics/sumByDate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumStorageMetricsByDateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the storage information for each category or project on a specified date.</p>
     * 
     * @param request SumStorageMetricsByDateRequest
     * @return SumStorageMetricsByDateResponse
     */
    public SumStorageMetricsByDateResponse sumStorageMetricsByDate(SumStorageMetricsByDateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumStorageMetricsByDateWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the storage usage by storage type.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the storage usage by storage type.</p>
     * 
     * @param request SumStorageMetricsByTypeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SumStorageMetricsByTypeResponse
     */
    public SumStorageMetricsByTypeResponse sumStorageMetricsByTypeWithOptions(SumStorageMetricsByTypeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectNames)) {
            body.put("projectNames", request.projectNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("startDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statsType)) {
            body.put("statsType", request.statsType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SumStorageMetricsByType"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/storageMetrics/sumByType"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SumStorageMetricsByTypeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the storage usage by storage type.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the storage usage by storage type.</p>
     * 
     * @param request SumStorageMetricsByTypeRequest
     * @return SumStorageMetricsByTypeResponse
     */
    public SumStorageMetricsByTypeResponse sumStorageMetricsByType(SumStorageMetricsByTypeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sumStorageMetricsByTypeWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the scheduled task to be triggered cannot be found in the current call scope.
     * <strong>Solution</strong> Verify the <code>sourceId</code> based on the <code>Message</code>, and then call <code>ListMmsTimers</code> to query the visible <code>timerId</code> under the data source. Confirm the target task before triggering it.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers a scheduled data migration task immediately.</p>
     * 
     * @param request TriggerMmsTimerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return TriggerMmsTimerResponse
     */
    public TriggerMmsTimerResponse triggerMmsTimerWithOptions(String sourceId, String timerId, TriggerMmsTimerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TriggerMmsTimer"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers/" + com.aliyun.openapiutil.Client.getEncodeParam(timerId) + "/trigger"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TriggerMmsTimerResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the scheduled task to be triggered cannot be found in the current call scope.
     * <strong>Solution</strong> Verify the <code>sourceId</code> based on the <code>Message</code>, and then call <code>ListMmsTimers</code> to query the visible <code>timerId</code> under the data source. Confirm the target task before triggering it.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers a scheduled data migration task immediately.</p>
     * 
     * @param request TriggerMmsTimerRequest
     * @return TriggerMmsTimerResponse
     */
    public TriggerMmsTimerResponse triggerMmsTimer(String sourceId, String timerId, TriggerMmsTimerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.triggerMmsTimerWithOptions(sourceId, timerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a quota plan.</p>
     * 
     * @param request UpdateComputeQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateComputeQuotaPlanResponse
     */
    public UpdateComputeQuotaPlanResponse updateComputeQuotaPlanWithOptions(String nickname, UpdateComputeQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quota)) {
            body.put("quota", request.quota);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateComputeQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaPlan"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateComputeQuotaPlanResponse());
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a quota plan.</p>
     * 
     * @param request UpdateComputeQuotaPlanRequest
     * @return UpdateComputeQuotaPlanResponse
     */
    public UpdateComputeQuotaPlanResponse updateComputeQuotaPlan(String nickname, UpdateComputeQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateComputeQuotaPlanWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the time-based plan for a compute quota.</p>
     * 
     * @param request UpdateComputeQuotaScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateComputeQuotaScheduleResponse
     */
    public UpdateComputeQuotaScheduleResponse updateComputeQuotaScheduleWithOptions(String nickname, UpdateComputeQuotaScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.scheduleTimezone)) {
            query.put("scheduleTimezone", request.scheduleTimezone);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.teautil.Common.toArray(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateComputeQuotaSchedule"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeQuotaSchedule"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateComputeQuotaScheduleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the time-based plan for a compute quota.</p>
     * 
     * @param request UpdateComputeQuotaScheduleRequest
     * @return UpdateComputeQuotaScheduleResponse
     */
    public UpdateComputeQuotaScheduleResponse updateComputeQuotaSchedule(String nickname, UpdateComputeQuotaScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateComputeQuotaScheduleWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the complete secondary quota configuration under a compute primary quota. This operation supports adding, retaining, modifying, or deleting secondary quotas. Read the current configuration and retain all secondary quotas that are still in use before you submit the request.</p>
     * 
     * @param request UpdateComputeSubQuotaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateComputeSubQuotaResponse
     */
    public UpdateComputeSubQuotaResponse updateComputeSubQuotaWithOptions(String nickname, UpdateComputeSubQuotaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.subQuotaInfoList)) {
            body.put("subQuotaInfoList", request.subQuotaInfoList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateComputeSubQuota"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/computeSubQuota"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateComputeSubQuotaResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the complete secondary quota configuration under a compute primary quota. This operation supports adding, retaining, modifying, or deleting secondary quotas. Read the current configuration and retain all secondary quotas that are still in use before you submit the request.</p>
     * 
     * @param request UpdateComputeSubQuotaRequest
     * @return UpdateComputeSubQuotaResponse
     */
    public UpdateComputeSubQuotaResponse updateComputeSubQuota(String nickname, UpdateComputeSubQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateComputeSubQuotaWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Refetches the metadata of an MMA data source.</p>
     * 
     * @param request UpdateMmsDataSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmsDataSourceResponse
     */
    public UpdateMmsDataSourceResponse updateMmsDataSourceWithOptions(String sourceId, UpdateMmsDataSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.test)) {
            body.put("test", request.test);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmsDataSource"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmsDataSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Refetches the metadata of an MMA data source.</p>
     * 
     * @param request UpdateMmsDataSourceRequest
     * @return UpdateMmsDataSourceResponse
     */
    public UpdateMmsDataSourceResponse updateMmsDataSource(String sourceId, UpdateMmsDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMmsDataSourceWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transfer.</p>
     * <h2>Before you begin</h2>
     * <ol>
     * <li>Call CreateMmsDataSource to create a data source and obtain the <code>sourceId</code>.</li>
     * <li>Make sure that the data source is in the <code>STARTED</code> state. You can call UpdateMmsDataSource and set <code>action=START</code> to start the data source. CreateMmsFetchMetadataJob also automatically starts data sources that are not running when automatic start and stop is enabled.</li>
     * <li>Call CreateMmsFetchMetadataJob to initiate a metadata scan, and wait for the scan to complete by calling GetMmsFetchMetadataJob.</li>
     * <li>Call ListMmsDbs to query the database records generated by the scan and obtain the <code>dbId</code>, and then call this operation.
     * MMS does not provide the CreateMmsDb operation. Database records are automatically generated by metadata scans based on the databases in the actual data source.</li>
     * </ol>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The database to be updated cannot be found under the specified data source, or the database is not visible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code>. Use <code>ListMmsDbs</code> to obtain the IDs of databases visible under this data source, and confirm the <code>dbId</code> before updating.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the destination and status of an MMS database.</p>
     * 
     * @param request UpdateMmsDbRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmsDbResponse
     */
    public UpdateMmsDbResponse updateMmsDbWithOptions(String sourceId, String dbId, UpdateMmsDbRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dstName)) {
            body.put("dstName", request.dstName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstProjectName)) {
            body.put("dstProjectName", request.dstProjectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmsDb"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/dbs/" + com.aliyun.openapiutil.Client.getEncodeParam(dbId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmsDbResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transfer.</p>
     * <h2>Before you begin</h2>
     * <ol>
     * <li>Call CreateMmsDataSource to create a data source and obtain the <code>sourceId</code>.</li>
     * <li>Make sure that the data source is in the <code>STARTED</code> state. You can call UpdateMmsDataSource and set <code>action=START</code> to start the data source. CreateMmsFetchMetadataJob also automatically starts data sources that are not running when automatic start and stop is enabled.</li>
     * <li>Call CreateMmsFetchMetadataJob to initiate a metadata scan, and wait for the scan to complete by calling GetMmsFetchMetadataJob.</li>
     * <li>Call ListMmsDbs to query the database records generated by the scan and obtain the <code>dbId</code>, and then call this operation.
     * MMS does not provide the CreateMmsDb operation. Database records are automatically generated by metadata scans based on the databases in the actual data source.</li>
     * </ol>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The database to be updated cannot be found under the specified data source, or the database is not visible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code>. Use <code>ListMmsDbs</code> to obtain the IDs of databases visible under this data source, and confirm the <code>dbId</code> before updating.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the destination and status of an MMS database.</p>
     * 
     * @param request UpdateMmsDbRequest
     * @return UpdateMmsDbResponse
     */
    public UpdateMmsDbResponse updateMmsDb(String sourceId, String dbId, UpdateMmsDbRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMmsDbWithOptions(sourceId, dbId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for data transmission and elastic reserved compute resources.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The table to be updated is not found in the specified data source, or the table is invisible to the current caller.
     * <strong>Solution</strong> Check the <code>sourceId</code> and use <code>ListMmsTables</code> to obtain the visible <code>tableId</code>. If the table does not appear in the result, check whether the metadata scan of the corresponding database is complete, and then refresh the list.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates table metadata.</p>
     * 
     * @param request UpdateMmsTableRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmsTableResponse
     */
    public UpdateMmsTableResponse updateMmsTableWithOptions(String sourceId, String tableId, UpdateMmsTableRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dstName)) {
            body.put("dstName", request.dstName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstProjectName)) {
            body.put("dstProjectName", request.dstProjectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstSchemaName)) {
            body.put("dstSchemaName", request.dstSchemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmsTable"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(tableId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmsTableResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for data transmission and elastic reserved compute resources.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The table to be updated is not found in the specified data source, or the table is invisible to the current caller.
     * <strong>Solution</strong> Check the <code>sourceId</code> and use <code>ListMmsTables</code> to obtain the visible <code>tableId</code>. If the table does not appear in the result, check whether the metadata scan of the corresponding database is complete, and then refresh the list.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates table metadata.</p>
     * 
     * @param request UpdateMmsTableRequest
     * @return UpdateMmsTableResponse
     */
    public UpdateMmsTableResponse updateMmsTable(String sourceId, String tableId, UpdateMmsTableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMmsTableWithOptions(sourceId, tableId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this operation.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The structure or fields in the request body for updating tables failed validation.
     * <strong>Solution</strong> Include <code>dbName</code>, <code>tableNames</code>, and the <code>status</code> to be updated in the JSON request body. Check whether <code>dbName</code> and <code>tableNames</code> are complete, correct the request, and try again.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates table metadata.</p>
     * 
     * @param request UpdateMmsTablesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmsTablesResponse
     */
    public UpdateMmsTablesResponse updateMmsTablesWithOptions(String sourceId, UpdateMmsTablesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            body.put("dbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstProjectName)) {
            body.put("dstProjectName", request.dstProjectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dstSchemaName)) {
            body.put("dstSchemaName", request.dstSchemaName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableNames)) {
            body.put("tableNames", request.tableNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tables)) {
            body.put("tables", request.tables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmsTables"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/tables"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmsTablesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this operation.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The structure or fields in the request body for updating tables failed validation.
     * <strong>Solution</strong> Include <code>dbName</code>, <code>tableNames</code>, and the <code>status</code> to be updated in the JSON request body. Check whether <code>dbName</code> and <code>tableNames</code> are complete, correct the request, and try again.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates table metadata.</p>
     * 
     * @param request UpdateMmsTablesRequest
     * @return UpdateMmsTablesResponse
     */
    public UpdateMmsTablesResponse updateMmsTables(String sourceId, UpdateMmsTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMmsTablesWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of dedicated resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * <b>summary</b> : 
     * <p>UpdateMmsTimer</p>
     * 
     * @param request UpdateMmsTimerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMmsTimerResponse
     */
    public UpdateMmsTimerResponse updateMmsTimerWithOptions(String sourceId, String timerId, UpdateMmsTimerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.scheduleType)) {
            body.put("scheduleType", request.scheduleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stopped)) {
            body.put("stopped", request.stopped);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableBlackList)) {
            body.put("tableBlackList", request.tableBlackList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableWhiteList)) {
            body.put("tableWhiteList", request.tableWhiteList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            body.put("value", request.value);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMmsTimer"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/mms/datasources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/timers/" + com.aliyun.openapiutil.Client.getEncodeParam(timerId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMmsTimerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of dedicated resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * <b>summary</b> : 
     * <p>UpdateMmsTimer</p>
     * 
     * @param request UpdateMmsTimerRequest
     * @return UpdateMmsTimerResponse
     */
    public UpdateMmsTimerResponse updateMmsTimer(String sourceId, String timerId, UpdateMmsTimerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMmsTimerWithOptions(sourceId, timerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the objects in a package and projects in which the package can be installed.</p>
     * 
     * @param request UpdatePackageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePackageResponse
     */
    public UpdatePackageResponse updatePackageWithOptions(String projectName, String packageName, UpdatePackageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePackage"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/packages/" + com.aliyun.openapiutil.Client.getEncodeParam(packageName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePackageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the objects in a package and projects in which the package can be installed.</p>
     * 
     * @param request UpdatePackageRequest
     * @return UpdatePackageResponse
     */
    public UpdatePackageResponse updatePackage(String projectName, String packageName, UpdatePackageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePackageWithOptions(projectName, packageName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the basic information of a project.</p>
     * 
     * @param request UpdateProjectBasicMetaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectBasicMetaResponse
     */
    public UpdateProjectBasicMetaResponse updateProjectBasicMetaWithOptions(String projectName, UpdateProjectBasicMetaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            body.put("properties", request.properties);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProjectBasicMeta"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/meta"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProjectBasicMetaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the basic information of a project.</p>
     * 
     * @param request UpdateProjectBasicMetaRequest
     * @return UpdateProjectBasicMetaResponse
     */
    public UpdateProjectBasicMetaResponse updateProjectBasicMeta(String projectName, UpdateProjectBasicMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProjectBasicMetaWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the default computing quota of a project.</p>
     * 
     * @param request UpdateProjectDefaultQuotaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectDefaultQuotaResponse
     */
    public UpdateProjectDefaultQuotaResponse updateProjectDefaultQuotaWithOptions(String projectName, UpdateProjectDefaultQuotaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.quota)) {
            body.put("quota", request.quota);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProjectDefaultQuota"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/quota"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProjectDefaultQuotaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the default computing quota of a project.</p>
     * 
     * @param request UpdateProjectDefaultQuotaRequest
     * @return UpdateProjectDefaultQuotaResponse
     */
    public UpdateProjectDefaultQuotaResponse updateProjectDefaultQuota(String projectName, UpdateProjectDefaultQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProjectDefaultQuotaWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the IP address whitelist for a MaxCompute project.</p>
     * 
     * @param request UpdateProjectIpWhiteListRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectIpWhiteListResponse
     */
    public UpdateProjectIpWhiteListResponse updateProjectIpWhiteListWithOptions(String projectName, UpdateProjectIpWhiteListRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProjectIpWhiteList"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/ipWhiteList"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProjectIpWhiteListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the IP address whitelist for a MaxCompute project.</p>
     * 
     * @param request UpdateProjectIpWhiteListRequest
     * @return UpdateProjectIpWhiteListResponse
     */
    public UpdateProjectIpWhiteListResponse updateProjectIpWhiteList(String projectName, UpdateProjectIpWhiteListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProjectIpWhiteListWithOptions(projectName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the two-level model of a project to a three-level model.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectModelTierResponse
     */
    public UpdateProjectModelTierResponse updateProjectModelTierWithOptions(String projectName, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProjectModelTier"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/modelTier"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProjectModelTierResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the two-level model of a project to a three-level model.</p>
     * @return UpdateProjectModelTierResponse
     */
    public UpdateProjectModelTierResponse updateProjectModelTier(String projectName) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProjectModelTierWithOptions(projectName, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the existing plan for a specified quota, including the compute unit (CU) configurations for the primary quota and secondary quotas. The plan name in the request must match the planName in the path.</p>
     * 
     * @param request UpdateQuotaPlanRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateQuotaPlanResponse
     */
    public UpdateQuotaPlanResponse updateQuotaPlanWithOptions(String nickname, String planName, UpdateQuotaPlanRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateQuotaPlan"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/plans/" + com.aliyun.openapiutil.Client.getEncodeParam(planName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateQuotaPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the existing plan for a specified quota, including the compute unit (CU) configurations for the primary quota and secondary quotas. The plan name in the request must match the planName in the path.</p>
     * 
     * @param request UpdateQuotaPlanRequest
     * @return UpdateQuotaPlanResponse
     */
    public UpdateQuotaPlanResponse updateQuotaPlan(String nickname, String planName, UpdateQuotaPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateQuotaPlanWithOptions(nickname, planName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the daily schedule of a quota or triggers a scheduled execution. Use daily for daily schedules and once for manual triggers. Submit the two operations in separate requests.</p>
     * 
     * @param request UpdateQuotaScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateQuotaScheduleResponse
     */
    public UpdateQuotaScheduleResponse updateQuotaScheduleWithOptions(String nickname, UpdateQuotaScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateQuotaSchedule"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/quotas/" + com.aliyun.openapiutil.Client.getEncodeParam(nickname) + "/schedule"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateQuotaScheduleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the daily schedule of a quota or triggers a scheduled execution. Use daily for daily schedules and once for manual triggers. Submit the two operations in separate requests.</p>
     * 
     * @param request UpdateQuotaScheduleRequest
     * @return UpdateQuotaScheduleResponse
     */
    public UpdateQuotaScheduleResponse updateQuotaSchedule(String nickname, UpdateQuotaScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateQuotaScheduleWithOptions(nickname, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or removes users from a project role.</p>
     * 
     * @param request UpdateUsersToRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateUsersToRoleResponse
     */
    public UpdateUsersToRoleResponse updateUsersToRoleWithOptions(String projectName, String roleName, UpdateUsersToRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.add)) {
            body.put("add", request.add);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remove)) {
            body.put("remove", request.remove);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateUsersToRole"),
            new TeaPair("version", "2022-01-04"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/v1/projects/" + com.aliyun.openapiutil.Client.getEncodeParam(projectName) + "/roles/" + com.aliyun.openapiutil.Client.getEncodeParam(roleName) + "/users"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateUsersToRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or removes users from a project role.</p>
     * 
     * @param request UpdateUsersToRoleRequest
     * @return UpdateUsersToRoleResponse
     */
    public UpdateUsersToRoleResponse updateUsersToRole(String projectName, String roleName, UpdateUsersToRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateUsersToRoleWithOptions(projectName, roleName, request, headers, runtime);
    }
}
