// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bmed20261218.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "QwenB2BMed";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("qwenb2bmed", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <li>This operation is designed for the Qwen health agent and supports medical and health Q&amp;A and physical examination report interpretation. It uses Alibaba Cloud OpenAPI for authentication, and both requests and responses are in JSON format.</li>
     * <li>Before calling this operation, activate the Qwen health service through <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Direct access to the medical agent</strong>: <code>params.directAgent</code> is required. Valid values: <code>med_qa</code> for medical Q&amp;A, and <code>medical_report</code> for physical examination report interpretation (supports image and PDF input) for accounts with authorization.</li>
     * <li><strong>Streaming and deep thinking</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses (which end with a <code>complete</code> or <code>error</code> event). Use <code>params.deepthink</code> to control deep thinking.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when it is set to <code>GATEWAY</code>. Ensure the <code>communication.requestId</code> is unique for each request to facilitate troubleshooting.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends a query to the Qwen medical agent and retrieves the response.</p>
     * 
     * @param request MedicalAgentChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalAgentChatResponse
     */
    public MedicalAgentChatResponse medicalAgentChatWithOptions(MedicalAgentChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.communication)) {
            body.put("communication", request.communication);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.data)) {
            body.put("data", request.data);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("params", request.params);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MedicalAgentChat"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/medicalQa"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MedicalAgentChatResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is designed for the Qwen health agent and supports medical and health Q&amp;A and physical examination report interpretation. It uses Alibaba Cloud OpenAPI for authentication, and both requests and responses are in JSON format.</li>
     * <li>Before calling this operation, activate the Qwen health service through <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Direct access to the medical agent</strong>: <code>params.directAgent</code> is required. Valid values: <code>med_qa</code> for medical Q&amp;A, and <code>medical_report</code> for physical examination report interpretation (supports image and PDF input) for accounts with authorization.</li>
     * <li><strong>Streaming and deep thinking</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses (which end with a <code>complete</code> or <code>error</code> event). Use <code>params.deepthink</code> to control deep thinking.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when it is set to <code>GATEWAY</code>. Ensure the <code>communication.requestId</code> is unique for each request to facilitate troubleshooting.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends a query to the Qwen medical agent and retrieves the response.</p>
     * 
     * @param request MedicalAgentChatRequest
     * @return MedicalAgentChatResponse
     */
    public MedicalAgentChatResponse medicalAgentChat(MedicalAgentChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.medicalAgentChatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation directly invokes the Qwen Health medical large language model for text or image-text inference. It uses Alibaba Cloud OpenAPI authentication. Both requests and responses use the JSON format.</li>
     * <li>Before you call this operation, you must activate the Qwen Health service by using <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Model selection</strong>: <code>params.modelName</code> is required. Specify an authorized exact model name, such as <code>med_qwen4-vl-125</code> or <code>qwen3-vl-32-fec7xzpvec</code>. The field must strictly use lower camel case.</li>
     * <li><strong>Streaming and multimodality</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses, which end with a <code>complete</code> or <code>error</code> event. <code>data.messages[].content</code> supports plain text or image-text content blocks, such as HTTPS URLs or Base64-encoded images.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when this parameter is set to <code>GATEWAY</code>. We recommend that you ensure the <code>communication.requestId</code> of each request is unique to facilitate troubleshooting.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs inference by using a specified medical model.</p>
     * 
     * @param request MedicalModelInferenceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalModelInferenceResponse
     */
    public MedicalModelInferenceResponse medicalModelInferenceWithOptions(MedicalModelInferenceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.communication)) {
            body.put("communication", request.communication);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.data)) {
            body.put("data", request.data);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("params", request.params);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MedicalModelInference"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/directModel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MedicalModelInferenceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation directly invokes the Qwen Health medical large language model for text or image-text inference. It uses Alibaba Cloud OpenAPI authentication. Both requests and responses use the JSON format.</li>
     * <li>Before you call this operation, you must activate the Qwen Health service by using <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Model selection</strong>: <code>params.modelName</code> is required. Specify an authorized exact model name, such as <code>med_qwen4-vl-125</code> or <code>qwen3-vl-32-fec7xzpvec</code>. The field must strictly use lower camel case.</li>
     * <li><strong>Streaming and multimodality</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses, which end with a <code>complete</code> or <code>error</code> event. <code>data.messages[].content</code> supports plain text or image-text content blocks, such as HTTPS URLs or Base64-encoded images.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when this parameter is set to <code>GATEWAY</code>. We recommend that you ensure the <code>communication.requestId</code> of each request is unique to facilitate troubleshooting.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs inference by using a specified medical model.</p>
     * 
     * @param request MedicalModelInferenceRequest
     * @return MedicalModelInferenceResponse
     */
    public MedicalModelInferenceResponse medicalModelInference(MedicalModelInferenceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.medicalModelInferenceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bmed:OpenService</code>) is required. This operation can be called by an Alibaba Cloud account or a RAM user (<strong>STS temporary roles are not supported</strong>). No additional business credentials are required.</li>
     * <li>Send an HTTPS POST request with an empty body (or only an empty JSON object <code>{}</code>). No business parameters are required. <strong>Calling this operation submits the activation request</strong>.</li>
     * <li>A return value of <code>OPENING</code> indicates that the request is accepted. <code>ACTIVE</code> or <code>ALREADY_OPENED</code> indicates that the service is activated.</li>
     * </ul>
     * <h2>Common business errors</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>: Keep the request body empty or set it to <code>{}</code>. Do not pass extra fields.</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>: Use an Alibaba Cloud account or an authorized RAM user. Do not use an STS temporary role.</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>: An ownership conflict exists for the current account or order. Provide the request ID and contact support.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openServiceWithOptions(OpenServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenService"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/medical/openService"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenServiceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bmed:OpenService</code>) is required. This operation can be called by an Alibaba Cloud account or a RAM user (<strong>STS temporary roles are not supported</strong>). No additional business credentials are required.</li>
     * <li>Send an HTTPS POST request with an empty body (or only an empty JSON object <code>{}</code>). No business parameters are required. <strong>Calling this operation submits the activation request</strong>.</li>
     * <li>A return value of <code>OPENING</code> indicates that the request is accepted. <code>ACTIVE</code> or <code>ALREADY_OPENED</code> indicates that the service is activated.</li>
     * </ul>
     * <h2>Common business errors</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>: Keep the request body empty or set it to <code>{}</code>. Do not pass extra fields.</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>: Use an Alibaba Cloud account or an authorized RAM user. Do not use an STS temporary role.</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>: An ownership conflict exists for the current account or order. Provide the request ID and contact support.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openService(OpenServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.openServiceWithOptions(request, headers, runtime);
    }
}
