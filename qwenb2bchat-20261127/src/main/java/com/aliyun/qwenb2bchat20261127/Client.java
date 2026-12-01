// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bchat20261127.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "QwenB2BChat";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("qwenb2bchat", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Sends text or multimodal messages for web-enabled conversations, supporting deep thinking, session history management, and full JSON or Server-Sent Events (SSE) streaming responses. Available agents and media capabilities depend on your activated services.</p>
     * 
     * @param request ChatRequest
     * @param headers ChatHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChatResponse
     */
    public ChatResponse chatWithOptions(ChatRequest request, ChatHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.accept)) {
            realHeaders.put("Accept", com.aliyun.teautil.Common.toJSONString(headers.accept));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xDashScopeSSE)) {
            realHeaders.put("X-DashScope-SSE", com.aliyun.teautil.Common.toJSONString(headers.xDashScopeSSE));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWAccess)) {
            realHeaders.put("X-GW-Access", com.aliyun.teautil.Common.toJSONString(headers.xGWAccess));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWNonce)) {
            realHeaders.put("X-GW-Nonce", com.aliyun.teautil.Common.toJSONString(headers.xGWNonce));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWProtocol)) {
            realHeaders.put("X-GW-Protocol", com.aliyun.teautil.Common.toJSONString(headers.xGWProtocol));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWSignature)) {
            realHeaders.put("X-GW-Signature", com.aliyun.teautil.Common.toJSONString(headers.xGWSignature));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWTimestamp)) {
            realHeaders.put("X-GW-Timestamp", com.aliyun.teautil.Common.toJSONString(headers.xGWTimestamp));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xRequestId)) {
            realHeaders.put("X-Request-Id", com.aliyun.teautil.Common.toJSONString(headers.xRequestId));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "Chat"),
            new TeaPair("version", "2026-11-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/chat"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sends text or multimodal messages for web-enabled conversations, supporting deep thinking, session history management, and full JSON or Server-Sent Events (SSE) streaming responses. Available agents and media capabilities depend on your activated services.</p>
     * 
     * @param request ChatRequest
     * @return ChatResponse
     */
    public ChatResponse chat(ChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ChatHeaders headers = new ChatHeaders();
        return this.chatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h1>Query and manage network-connected agent entitlements</h1>
     * <p>Customers who have activated the service through self-service can query their current entitlements or adjust the edition. Zhenyuan uses Alibaba Cloud OpenAPI for authentication. Customers also sign requests with the tenant AccessKey ID and AccessKey secret issued by OpenService. The management console identifies the tenant based on the tenant AccessKey ID.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Item</th>
     * <th>Content</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>API</td>
     * <td><code>QwenB2BChat.ManageAgentEntitlements</code></td>
     * </tr>
     * <tr>
     * <td>Request</td>
     * <td><code>POST /v1/api/agent/entitlements</code>, HTTPS, JSON body, no query parameters</td>
     * </tr>
     * <tr>
     * <td>Zhenyuan permission</td>
     * <td><code>qwenb2bchat:ManageAgentEntitlements</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request parameters</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Default value</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>action</code></td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>None</td>
     * <td><code>QUERY</code> to query, <code>UPGRADE</code> to upgrade, or <code>DOWNGRADE</code> to downgrade.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade</td>
     * <td>None</td>
     * <td>The target edition. The order is Basic Edition (<code>BASIC</code>), Flagship Edition (<code>FLAGSHIP</code>), and Professional Edition (<code>PROFESSIONAL</code>). You can specify any edition that matches the upgrade or downgrade direction.</td>
     * </tr>
     * <tr>
     * <td><code>operationId</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade</td>
     * <td>None</td>
     * <td>A string of 1 to 64 characters, including letters, digits, and <code>._-</code>. Use the same value for retries of the same operation.</td>
     * </tr>
     * <tr>
     * <td>Set the <code>Content-Type: application/json</code> request header. Set <code>X-GW-Access</code> to the tenant AccessKey ID, <code>X-GW-Timestamp</code> to the current UNIX timestamp in milliseconds, <code>X-GW-Nonce</code> to a random string for the current request, and <code>X-GW-Signature</code> to the signature. Use the tenant AccessKey secret to calculate the HMAC-SHA256 signature for the UTF-8 bytes of the following content, and format the result in lowercase hexadecimal. Connect each segment with a line break. Do not add a line break after the last segment.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-text">POST
     * /v1/api/agent/entitlements
     * &lt;SHA-256 lowercase hexadecimal digest of the raw bytes of the request body&gt;
     * &lt;X-GW-Timestamp&gt;
     * &lt;X-GW-Nonce&gt;
     * </code></pre>
     * <h2>Examples</h2>
     * <p>Query: <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>. If the Basic Edition is active, the response is <code>{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}</code>.
     * Upgrade: <code>{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-001&quot;}</code>. Downgrade: <code>{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-001&quot;}</code>. Upgrades and downgrades require an active SP instance. If the direction conflicts with the current edition, an HTTP 409 <code>CONFLICT</code> error is returned.</p>
     * <h2>Response fields</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>status</code></td>
     * <td>string</td>
     * <td>The current entitlement status, such as <code>OPENING</code>, <code>ACTIVE</code>, <code>INACTIVE</code>, or <code>CLOSED</code>.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>The current entitlement edition. The value is <code>NONE</code> if no edition is granted or the entitlement is disabled.</td>
     * </tr>
     * <tr>
     * <td><code>effective</code></td>
     * <td>boolean</td>
     * <td>Indicates whether the current entitlement is available.</td>
     * </tr>
     * <tr>
     * <td><code>error</code></td>
     * <td>object</td>
     * <td>The error object, which includes <code>code</code>, <code>message</code>, and <code>requestId</code> when an error occurs.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries, upgrades, or downgrades the edition entitlements for the network-connected agent.</p>
     * 
     * @param request ManageAgentEntitlementsRequest
     * @param headers ManageAgentEntitlementsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ManageAgentEntitlementsResponse
     */
    public ManageAgentEntitlementsResponse manageAgentEntitlementsWithOptions(ManageAgentEntitlementsRequest request, ManageAgentEntitlementsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.edition)) {
            body.put("edition", request.edition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationId)) {
            body.put("operationId", request.operationId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWAccess)) {
            realHeaders.put("X-GW-Access", com.aliyun.teautil.Common.toJSONString(headers.xGWAccess));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWNonce)) {
            realHeaders.put("X-GW-Nonce", com.aliyun.teautil.Common.toJSONString(headers.xGWNonce));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWSignature)) {
            realHeaders.put("X-GW-Signature", com.aliyun.teautil.Common.toJSONString(headers.xGWSignature));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWTimestamp)) {
            realHeaders.put("X-GW-Timestamp", com.aliyun.teautil.Common.toJSONString(headers.xGWTimestamp));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xRequestId)) {
            realHeaders.put("X-Request-Id", com.aliyun.teautil.Common.toJSONString(headers.xRequestId));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ManageAgentEntitlements"),
            new TeaPair("version", "2026-11-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/agent/entitlements"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ManageAgentEntitlementsResponse());
    }

    /**
     * <b>description</b> :
     * <h1>Query and manage network-connected agent entitlements</h1>
     * <p>Customers who have activated the service through self-service can query their current entitlements or adjust the edition. Zhenyuan uses Alibaba Cloud OpenAPI for authentication. Customers also sign requests with the tenant AccessKey ID and AccessKey secret issued by OpenService. The management console identifies the tenant based on the tenant AccessKey ID.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Item</th>
     * <th>Content</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>API</td>
     * <td><code>QwenB2BChat.ManageAgentEntitlements</code></td>
     * </tr>
     * <tr>
     * <td>Request</td>
     * <td><code>POST /v1/api/agent/entitlements</code>, HTTPS, JSON body, no query parameters</td>
     * </tr>
     * <tr>
     * <td>Zhenyuan permission</td>
     * <td><code>qwenb2bchat:ManageAgentEntitlements</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request parameters</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Default value</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>action</code></td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>None</td>
     * <td><code>QUERY</code> to query, <code>UPGRADE</code> to upgrade, or <code>DOWNGRADE</code> to downgrade.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade</td>
     * <td>None</td>
     * <td>The target edition. The order is Basic Edition (<code>BASIC</code>), Flagship Edition (<code>FLAGSHIP</code>), and Professional Edition (<code>PROFESSIONAL</code>). You can specify any edition that matches the upgrade or downgrade direction.</td>
     * </tr>
     * <tr>
     * <td><code>operationId</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade</td>
     * <td>None</td>
     * <td>A string of 1 to 64 characters, including letters, digits, and <code>._-</code>. Use the same value for retries of the same operation.</td>
     * </tr>
     * <tr>
     * <td>Set the <code>Content-Type: application/json</code> request header. Set <code>X-GW-Access</code> to the tenant AccessKey ID, <code>X-GW-Timestamp</code> to the current UNIX timestamp in milliseconds, <code>X-GW-Nonce</code> to a random string for the current request, and <code>X-GW-Signature</code> to the signature. Use the tenant AccessKey secret to calculate the HMAC-SHA256 signature for the UTF-8 bytes of the following content, and format the result in lowercase hexadecimal. Connect each segment with a line break. Do not add a line break after the last segment.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-text">POST
     * /v1/api/agent/entitlements
     * &lt;SHA-256 lowercase hexadecimal digest of the raw bytes of the request body&gt;
     * &lt;X-GW-Timestamp&gt;
     * &lt;X-GW-Nonce&gt;
     * </code></pre>
     * <h2>Examples</h2>
     * <p>Query: <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>. If the Basic Edition is active, the response is <code>{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}</code>.
     * Upgrade: <code>{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-001&quot;}</code>. Downgrade: <code>{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-001&quot;}</code>. Upgrades and downgrades require an active SP instance. If the direction conflicts with the current edition, an HTTP 409 <code>CONFLICT</code> error is returned.</p>
     * <h2>Response fields</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>status</code></td>
     * <td>string</td>
     * <td>The current entitlement status, such as <code>OPENING</code>, <code>ACTIVE</code>, <code>INACTIVE</code>, or <code>CLOSED</code>.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>The current entitlement edition. The value is <code>NONE</code> if no edition is granted or the entitlement is disabled.</td>
     * </tr>
     * <tr>
     * <td><code>effective</code></td>
     * <td>boolean</td>
     * <td>Indicates whether the current entitlement is available.</td>
     * </tr>
     * <tr>
     * <td><code>error</code></td>
     * <td>object</td>
     * <td>The error object, which includes <code>code</code>, <code>message</code>, and <code>requestId</code> when an error occurs.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries, upgrades, or downgrades the edition entitlements for the network-connected agent.</p>
     * 
     * @param request ManageAgentEntitlementsRequest
     * @return ManageAgentEntitlementsResponse
     */
    public ManageAgentEntitlementsResponse manageAgentEntitlements(ManageAgentEntitlementsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ManageAgentEntitlementsHeaders headers = new ManageAgentEntitlementsHeaders();
        return this.manageAgentEntitlementsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Validates the Internet-enabled agent activation API, or applies for initial activation for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @param headers OpenServiceHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openServiceWithOptions(OpenServiceRequest request, OpenServiceHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.openBenefits)) {
            body.put("openBenefits", request.openBenefits);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWAccess)) {
            realHeaders.put("X-GW-Access", com.aliyun.teautil.Common.toJSONString(headers.xGWAccess));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWNonce)) {
            realHeaders.put("X-GW-Nonce", com.aliyun.teautil.Common.toJSONString(headers.xGWNonce));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWSignature)) {
            realHeaders.put("X-GW-Signature", com.aliyun.teautil.Common.toJSONString(headers.xGWSignature));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWTimestamp)) {
            realHeaders.put("X-GW-Timestamp", com.aliyun.teautil.Common.toJSONString(headers.xGWTimestamp));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xRequestId)) {
            realHeaders.put("X-Request-Id", com.aliyun.teautil.Common.toJSONString(headers.xRequestId));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenService"),
            new TeaPair("version", "2026-11-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/openService"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Validates the Internet-enabled agent activation API, or applies for initial activation for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openService(OpenServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        OpenServiceHeaders headers = new OpenServiceHeaders();
        return this.openServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Streams voice audio over a WebSocket connection to receive recognized text, agent responses, and synthesized audio. Supports auxiliary image and text input, recognition context, and session history. The operation description covers the complete handshake, control frames, audio frames, response events, and error handling protocols.</p>
     * 
     * @param request StreamVoiceRequest
     * @param headers StreamVoiceHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return StreamVoiceResponse
     */
    public StreamVoiceResponse streamVoiceWithOptions(StreamVoiceRequest request, StreamVoiceHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWAccess)) {
            realHeaders.put("X-GW-Access", com.aliyun.teautil.Common.toJSONString(headers.xGWAccess));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWNonce)) {
            realHeaders.put("X-GW-Nonce", com.aliyun.teautil.Common.toJSONString(headers.xGWNonce));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWProtocol)) {
            realHeaders.put("X-GW-Protocol", com.aliyun.teautil.Common.toJSONString(headers.xGWProtocol));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWSignature)) {
            realHeaders.put("X-GW-Signature", com.aliyun.teautil.Common.toJSONString(headers.xGWSignature));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xGWTimestamp)) {
            realHeaders.put("X-GW-Timestamp", com.aliyun.teautil.Common.toJSONString(headers.xGWTimestamp));
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xRequestId)) {
            realHeaders.put("X-Request-Id", com.aliyun.teautil.Common.toJSONString(headers.xRequestId));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StreamVoice"),
            new TeaPair("version", "2026-11-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/voice"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StreamVoiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Streams voice audio over a WebSocket connection to receive recognized text, agent responses, and synthesized audio. Supports auxiliary image and text input, recognition context, and session history. The operation description covers the complete handshake, control frames, audio frames, response events, and error handling protocols.</p>
     * 
     * @param request StreamVoiceRequest
     * @return StreamVoiceResponse
     */
    public StreamVoiceResponse streamVoice(StreamVoiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        StreamVoiceHeaders headers = new StreamVoiceHeaders();
        return this.streamVoiceWithOptions(request, headers, runtime);
    }
}
