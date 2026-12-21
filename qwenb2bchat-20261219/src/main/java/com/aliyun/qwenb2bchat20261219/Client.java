// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261219;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bchat20261219.models.*;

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
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation initiates multi-turn text or multimodal (image or file, depending on the activated plan) conversations with an internet-connected agent. It uses Alibaba Cloud OpenAPI authentication. Requests and responses use the JSON format by default.</li>
     * <li>You must call OpenService to activate the service first. Specific available capabilities (such as deep thinking, image and text input, voice broadcast, and direct agent access) are subject to the currently active plan.</li>
     * </ul>
     * <h2>Streaming and key capabilities</h2>
     * <ul>
     * <li><strong>Streaming output (SSE)</strong>: Set params.responseStreaming to true. The server pushes incremental content as an event stream, ending with a complete or error event.</li>
     * <li><strong>Session history</strong>: communication.historyOwner supports CLIENT or GATEWAY. The Qwen service stores historical session information by sessionId only when it is set to GATEWAY. When set to CLIENT, the server does not store session history, and the client must pass multi-turn messages.</li>
     * <li><strong>Extension parameters</strong>: params.deepthink controls deep thinking, params.outputAudio controls voice broadcast output, and params.directAgent specifies an authorized direct agent (such as study_qa).</li>
     * <li>Make sure that communication.requestId is unique for each request to facilitate troubleshooting and reconciliation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends text or multimodal messages to initiate internet-connected conversations. Supports deep thinking, session history management, and full JSON and Server-Sent Events (SSE) streaming responses. Specific agent and media capabilities depend on the activated service plan.</p>
     * 
     * @param request ChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChatResponse
     */
    public ChatResponse chatWithOptions(ChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "Chat"),
            new TeaPair("version", "2026-12-19"),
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
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation initiates multi-turn text or multimodal (image or file, depending on the activated plan) conversations with an internet-connected agent. It uses Alibaba Cloud OpenAPI authentication. Requests and responses use the JSON format by default.</li>
     * <li>You must call OpenService to activate the service first. Specific available capabilities (such as deep thinking, image and text input, voice broadcast, and direct agent access) are subject to the currently active plan.</li>
     * </ul>
     * <h2>Streaming and key capabilities</h2>
     * <ul>
     * <li><strong>Streaming output (SSE)</strong>: Set params.responseStreaming to true. The server pushes incremental content as an event stream, ending with a complete or error event.</li>
     * <li><strong>Session history</strong>: communication.historyOwner supports CLIENT or GATEWAY. The Qwen service stores historical session information by sessionId only when it is set to GATEWAY. When set to CLIENT, the server does not store session history, and the client must pass multi-turn messages.</li>
     * <li><strong>Extension parameters</strong>: params.deepthink controls deep thinking, params.outputAudio controls voice broadcast output, and params.directAgent specifies an authorized direct agent (such as study_qa).</li>
     * <li>Make sure that communication.requestId is unique for each request to facilitate troubleshooting and reconciliation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends text or multimodal messages to initiate internet-connected conversations. Supports deep thinking, session history management, and full JSON and Server-Sent Events (SSE) streaming responses. Specific agent and media capabilities depend on the activated service plan.</p>
     * 
     * @param request ChatRequest
     * @return ChatResponse
     */
    public ChatResponse chat(ChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.chatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation queries the current activation status and effective edition of a web-enabled Agent, or upgrades and downgrades the edition among <code>BASIC</code> (Basic Edition), <code>FLAGSHIP</code> (Ultimate Edition), and <code>PROFESSIONAL</code> (Professional Edition).</li>
     * <li>This operation uses Alibaba Cloud OpenAPI authentication. You must have the <code>qwenb2bchat:ManageAgentEntitlements</code> permission. Both requests and responses use the JSON format.</li>
     * </ul>
     * <h2>Request and status highlights</h2>
     * <ul>
     * <li>Query entitlements: Set <code>action</code> to <code>QUERY</code>. You do not need to specify <code>edition</code> or <code>operationId</code>.</li>
     * <li>Upgrade or downgrade: Set <code>action</code> to <code>UPGRADE</code> or <code>DOWNGRADE</code>, and specify the target <code>edition</code> and the idempotency token <code>operationId</code> (1 to 64 characters in length, including letters, digits, periods (.), underscores (_), and hyphens (-)).</li>
     * <li>If the returned <code>status</code> is <code>ACTIVE</code> and <code>effective</code> is <code>true</code>, the corresponding plan entitlements have taken effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries, upgrades, or downgrades the edition entitlements of a web-enabled Agent.</p>
     * 
     * @param request ManageAgentEntitlementsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ManageAgentEntitlementsResponse
     */
    public ManageAgentEntitlementsResponse manageAgentEntitlementsWithOptions(ManageAgentEntitlementsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ManageAgentEntitlements"),
            new TeaPair("version", "2026-12-19"),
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
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation queries the current activation status and effective edition of a web-enabled Agent, or upgrades and downgrades the edition among <code>BASIC</code> (Basic Edition), <code>FLAGSHIP</code> (Ultimate Edition), and <code>PROFESSIONAL</code> (Professional Edition).</li>
     * <li>This operation uses Alibaba Cloud OpenAPI authentication. You must have the <code>qwenb2bchat:ManageAgentEntitlements</code> permission. Both requests and responses use the JSON format.</li>
     * </ul>
     * <h2>Request and status highlights</h2>
     * <ul>
     * <li>Query entitlements: Set <code>action</code> to <code>QUERY</code>. You do not need to specify <code>edition</code> or <code>operationId</code>.</li>
     * <li>Upgrade or downgrade: Set <code>action</code> to <code>UPGRADE</code> or <code>DOWNGRADE</code>, and specify the target <code>edition</code> and the idempotency token <code>operationId</code> (1 to 64 characters in length, including letters, digits, periods (.), underscores (_), and hyphens (-)).</li>
     * <li>If the returned <code>status</code> is <code>ACTIVE</code> and <code>effective</code> is <code>true</code>, the corresponding plan entitlements have taken effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries, upgrades, or downgrades the edition entitlements of a web-enabled Agent.</p>
     * 
     * @param request ManageAgentEntitlementsRequest
     * @return ManageAgentEntitlementsResponse
     */
    public ManageAgentEntitlementsResponse manageAgentEntitlements(ManageAgentEntitlementsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.manageAgentEntitlementsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation applies for the initial activation of the Internet-connected Agent service for the current Alibaba Cloud account. After activation, the Basic Edition (<code>BASIC</code>) is available.</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bchat:OpenService</code>) is required. Both Alibaba Cloud accounts and RAM users can call this operation. No additional business credentials are required.</li>
     * <li>Send an HTTPS POST request with an empty body (or only an empty JSON object <code>{}</code>). No business parameters are required. <strong>Calling this operation submits the activation application</strong>.</li>
     * <li>A return value of <code>OPENING</code> indicates that the application is accepted. Call <code>ManageAgentEntitlements</code> to query the activation progress. A return value of <code>ALREADY_OPENED</code> indicates that the service is already activated.</li>
     * </ul>
     * <h2>Common business errors</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>: Keep the request body empty or <code>{}</code>. Do not pass extra fields.</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>: Check the identity of the calling account and the <code>qwenb2bchat:OpenService</code> RAM permissions.</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>: An ownership conflict exists for the current account or order. Provide the request ID and contact support.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an application to activate the Internet-connected Agent service for the current Alibaba Cloud account for the first time.</p>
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
            new TeaPair("version", "2026-12-19"),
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
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation applies for the initial activation of the Internet-connected Agent service for the current Alibaba Cloud account. After activation, the Basic Edition (<code>BASIC</code>) is available.</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bchat:OpenService</code>) is required. Both Alibaba Cloud accounts and RAM users can call this operation. No additional business credentials are required.</li>
     * <li>Send an HTTPS POST request with an empty body (or only an empty JSON object <code>{}</code>). No business parameters are required. <strong>Calling this operation submits the activation application</strong>.</li>
     * <li>A return value of <code>OPENING</code> indicates that the application is accepted. Call <code>ManageAgentEntitlements</code> to query the activation progress. A return value of <code>ALREADY_OPENED</code> indicates that the service is already activated.</li>
     * </ul>
     * <h2>Common business errors</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>: Keep the request body empty or <code>{}</code>. Do not pass extra fields.</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>: Check the identity of the calling account and the <code>qwenb2bchat:OpenService</code> RAM permissions.</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>: An ownership conflict exists for the current account or order. Provide the request ID and contact support.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an application to activate the Internet-connected Agent service for the current Alibaba Cloud account for the first time.</p>
     * 
     * @param request OpenServiceRequest
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openService(OpenServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.openServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p><strong>Read before you begin</strong></p>
     * <ol>
     * <li>This API is based on the <strong>WebSocket</strong> protocol (<code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code>). Use a WebSocket client that supports custom handshake request headers on the server side for integration. OpenAPI online debugging, standard HTTP SDKs, and native browser WebSocket cannot complete the handshake.</li>
     * <li>Before using this API for the first time, invoke OpenService to activate the service, and use ManageAgentEntitlements to confirm that a plan supporting real-time voice (<code>FLAGSHIP</code> or <code>PROFESSIONAL</code> with <code>effective=true</code>) is activated.</li>
     * <li>Each WebSocket connection processes only <strong>one turn</strong> of interactive voice response. For the next turn, you must re-establish the connection and re-sign the request. Reuse communication.sessionId to continue multi-turn conversations.</li>
     * </ol>
     * </blockquote>
     * <h2>1. Basic API information</h2>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Item</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">Connection endpoint</td>
     * <td align="left"><code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code></td>
     * </tr>
     * <tr>
     * <td align="left">Protocol and method</td>
     * <td align="left"><code>GET /v1/api/voice</code> (HTTP Upgrade to WebSocket, returns <code>101 Switching Protocols</code> upon successful handshake)</td>
     * </tr>
     * <tr>
     * <td align="left">API name and version</td>
     * <td align="left">StreamVoice / <code>2026-12-19</code></td>
     * </tr>
     * <tr>
     * <td align="left">RAM action</td>
     * <td align="left"><code>qwenb2bchat:StreamVoice</code></td>
     * </tr>
     * <tr>
     * <td align="left">Upstream frame types</td>
     * <td align="left">UTF-8 JSON text control frames (<code>run-task</code> / <code>finish-audio</code> / <code>cancel-task</code>) and binary audio frames</td>
     * </tr>
     * <tr>
     * <td align="left">Downstream frame types</td>
     * <td align="left">UTF-8 JSON event frames (VoiceEvent) and binary TTS synthesized audio frames</td>
     * </tr>
     * <tr>
     * <td align="left">Capability boundaries</td>
     * <td align="left">Sequentially completes final ASR recognition, agent responses, cards, and progress messages, and sentence-by-sentence TTS synthesis. Does not support partial ASR results, full-duplex interruption, multi-turn conversations over a single connection, or resumable transmission after disconnection.</td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>2. Handshake request headers and authentication</h2>
     * <h2>The handshake phase uses the Alibaba Cloud OpenAPI <strong>ACS3-HMAC-SHA256</strong> signature (business gateway signature is not required). The HTTP body is an empty byte string.
     * | Header | Type | Required | Description |
     * | :--- | :--- | :---: | :--- |
     * | Authorization | string | Yes | Alibaba Cloud POP ACS3 signature (<code>ACS3-HMAC-SHA256 Credential=...,SignedHeaders=...,Signature=...</code>). |
     * | x-acs-action | string | Yes | Set to StreamVoice. |
     * | x-acs-version | string | Yes | Set to <code>2026-12-19</code>. |
     * | x-acs-date | string | Yes | UTC ISO 8601 time, accurate to seconds, such as <code>2026-12-19T08:00:00Z</code>. |
     * | x-acs-signature-nonce | string | Yes | A unique random string for each handshake (UUID or random hexadecimal string). |
     * | x-acs-content-sha256 | string | Yes | SHA-256 digest of an empty body: <code>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</code>. |
     * | x-acs-security-token | string | No | Required when using STS temporary credentials. Must be included in the signature. |</h2>
     * <h2>3. Upstream frame protocol (client to server)</h2>
     * <p>The standard upstream sequence for one turn of interaction is: <strong>1. Send a <code>run-task</code> text frame -&gt; 2. Continuously send binary audio frames after receiving <code>task-started</code> -&gt; 3. Send a <code>finish-audio</code> text frame</strong> (send <code>cancel-task</code> if you need to cancel midway).</p>
     * <h3>3.1 <code>run-task</code>: Start a task</h3>
     * <p>Send within <strong>10 seconds</strong> after a successful handshake. Each connection allows only one such frame.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Field</th>
     * <th align="left">Type</th>
     * <th align="center">Required</th>
     * <th align="center">Default value</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">header.action</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;run-task&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.appId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The ID of the authorization business application (1 to 128 characters).</td>
     * </tr>
     * <tr>
     * <td align="left">communication.sessionId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The session ID (<code>[A-Za-z0-9._-]{1,128}</code>). Reuse this ID for multi-turn conversations.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.requestId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The business request ID for the current turn (<code>[A-Za-z0-9._-]{1,128}</code>). The <code>gw-ingress-</code> prefix is not allowed.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.historyOwner</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The session information host: <code>CLIENT</code> or <code>GATEWAY</code>. <strong>The Qwen service stores session information only when the Settings is <code>GATEWAY</code>. Otherwise, it does not store session information</strong>. This value cannot be switched within the same session.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.userId</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center">anonymity</td>
     * <td align="left">The user ID within the application (up to 256 characters).</td>
     * </tr>
     * <tr>
     * <td align="left">params</td>
     * <td align="left">object</td>
     * <td align="center">No</td>
     * <td align="center"><code>{}</code></td>
     * <td align="left">The business parameters passed through to the agent (for example, pass <code>&quot;deepthink&quot;: &quot;true&quot;</code> if deep thinking is enabled). Do not pass <code>directAgent</code> for interactive voice response.</td>
     * </tr>
     * <tr>
     * <td align="left">data.messages</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The additional image and text <code>user</code> messages for the current turn (limited to 1 message, supports content blocks such as <code>text</code> and <code>image_url</code>, and supports URLs or Base64 data URLs). Do not include historical messages here.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.taskGroup</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;audio&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.task</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;voice&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.format</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The format of the input binary audio: <code>pcm</code>, <code>wav</code>, or <code>opus</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.sampleRate</td>
     * <td align="left">integer</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The sampling rate of the input audio in Hz, such as <code>16000</code> or <code>8000</code>. This must match the actual audio.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.languageHints</td>
     * <td align="left">string[]</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The language hints (up to 4 items), such as <code>[&quot;zh&quot;]</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.voice</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center">Default voice of the service</td>
     * <td align="left">The identity of the active voice.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.format</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center"><code>&quot;mp3&quot;</code></td>
     * <td align="left">The format of the output synthesized audio: <code>mp3</code> or <code>pcm</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.sampleRate</td>
     * <td align="left">integer</td>
     * <td align="center">No</td>
     * <td align="center"><code>22050</code></td>
     * <td align="left">The output sampling rate in Hz: <code>8000</code>, <code>16000</code>, <code>22050</code>, <code>24000</code>, <code>44100</code>, or <code>48000</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.volume</td>
     * <td align="left">integer</td>
     * <td align="center">No</td>
     * <td align="center"><code>50</code></td>
     * <td align="left">The volume (<code>0</code> to <code>100</code>).</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.rate</td>
     * <td align="left">number</td>
     * <td align="center">No</td>
     * <td align="center"><code>1.0</code></td>
     * <td align="left">The speech rate multiplier (<code>0.5</code> to <code>2.0</code>).</td>
     * </tr>
     * <tr>
     * <td align="left">payload.input.context</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The ASR recognition context hints (such as names and Glossary). These are not used as agent history.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.input.history</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">Can be passed only when <code>historyOwner=CLIENT</code>. Include the complete previous <code>user</code>/<code>assistant</code> question-and-answer pairs (excluding the current turn). Omit this field in <code>GATEWAY</code> pattern.</td>
     * </tr>
     * <tr>
     * <td align="left"><strong>Minimum request example (<code>run-task</code>)</strong>:</td>
     * <td align="left"></td>
     * <td align="center"></td>
     * <td align="center"></td>
     * <td align="left"></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;header&quot;: { &quot;action&quot;: &quot;run-task&quot; },
     *   &quot;communication&quot;: {
     *     &quot;appId&quot;: &quot;your-app&quot;,
     *     &quot;sessionId&quot;: &quot;session-001&quot;,
     *     &quot;requestId&quot;: &quot;voice-001&quot;,
     *     &quot;historyOwner&quot;: &quot;GATEWAY&quot;
     *   },
     *   &quot;payload&quot;: {
     *     &quot;taskGroup&quot;: &quot;audio&quot;,
     *     &quot;task&quot;: &quot;voice&quot;,
     *     &quot;parameters&quot;: {
     *       &quot;asr&quot;: { &quot;format&quot;: &quot;pcm&quot;, &quot;sampleRate&quot;: 16000 },
     *       &quot;tts&quot;: { &quot;format&quot;: &quot;mp3&quot;, &quot;sampleRate&quot;: 22050 }
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>3.2 Upload audio frames and end/cancel control frames</h3>
     * <ul>
     * <li><strong>Audio upload (WebSocket binary frame)</strong>: After receiving <code>task-started</code> from the server, continuously send raw audio byte streams in chunks of approximately 100 ms (about 3,200 bytes for 16 kHz 16-bit mono PCM). Each frame must not exceed 64 KiB, and the rate must not exceed 50 frames per second.</li>
     * <li><strong>End audio input (text frame)</strong>: Send this after all audio is sent. Note: Do not close the connection after sending this frame. Continue to read downstream recognition, responses, and synthesized audio.</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;finish-audio&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <ul>
     * <li><strong>Actively cancel the current turn (text frame)</strong>:</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;cancel-task&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <hr>
     * <h2>4. Downstream response protocol (server to client)</h2>
     * <h2>The server pushes <strong>UTF-8 JSON event frames</strong> and <strong>binary TTS audio frames</strong>. After each <code>tts / sentence-synthesis</code> event, the immediately following WebSocket <strong>binary frame</strong> contains the audio bytes for that sentence (decode and play according to <code>tts.format</code> and <code>tts.sampleRate</code>).
     * ### 4.1 Event field descriptions
     * | Field | Type | Occurrence | Description |
     * | :--- | :--- | :--- | :--- |
     * | header.event | string | Always | The event type: <code>task-started</code>, <code>result-generated</code>, <code>heartbeat</code>, <code>task-finished</code>, <code>task-failed</code>, or <code>task-canceled</code>. |
     * | communication.requestId | string | When a valid request ID is known | The same as the requestId in the <code>run-task</code> frame for the current turn. |
     * | payload.stage | string | <code>task-started</code>, <code>task-failed</code>, or <code>task-canceled</code> | The current or terminated stage: <code>request</code>, <code>asr</code>, <code>agent</code>, or <code>tts</code>. |
     * | payload.status | string | <code>task-canceled</code> | Fixed to <code>&quot;CANCELED&quot;</code>. |
     * | payload.retryable | boolean | <code>task-failed</code> | Specifies whether you can retry by creating a new connection. Even if this is <code>true</code>, you must reconnect and re-sign the request. Resuming the original task is not supported. |
     * | payload.output.stage | string | <code>result-generated</code> | The stage to which the output belongs: <code>asr</code>, <code>agent</code>, or <code>tts</code>. |
     * | payload.output.type | string | <code>agent</code> or <code>tts</code> | For <code>agent</code>: <code>response</code> (complete response, recommended) or <code>progress</code> (progress status bar). For <code>tts</code>: <code>sentence-begin</code>, <code>sentence-synthesis</code>, or <code>sentence-end</code>. |
     * | payload.output.text | string | Final <code>asr</code> transcript or <code>agent</code> compatible final text | The final speech recognition text or the complete response text. |
     * | payload.output.delta | string | <code>agent</code> compatible incremental text | The incremental text fragment of the response. Do not concatenate this repeatedly if you have already consumed <code>type=response</code>. |
     * | payload.output.response | object | <code>agent</code> (<code>type=response</code>) | The business response object with the same structure as the Chat API (including data.messages). |
     * | payload.output.sentence | object | <code>tts</code> | The sentence information: <code>index</code> (sentence sequence number). Includes the <code>text</code> of the sentence during <code>sentence-begin</code>. |
     * | error | object | <code>task-failed</code> | The error details, including <code>code</code>, <code>message</code>, and <code>requestId</code>. |
     * ### 4.2 Typical downstream event examples
     * <code>json // 1. Task accepted (start uploading binary audio after receiving this) {&quot;header&quot;:{&quot;event&quot;:&quot;task-started&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;}} // 2. Final ASR recognition result {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;text&quot;:&quot;How is the weather in Hangzhou today?&quot;,&quot;final&quot;:true}}} // 3. Agent response (recommended to consume type=response) {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;agent&quot;,&quot;type&quot;:&quot;response&quot;,&quot;event&quot;:&quot;message&quot;,&quot;response&quot;:{&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;,&quot;sessionId&quot;:&quot;session-001&quot;,&quot;appId&quot;:&quot;your-app&quot;,&quot;responseId&quot;:1},&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;It is cloudy in Hangzhou today, with a temperature of 18°C.&quot;}]}}}}} // 4. TTS sentence start -&gt; synthesis header (followed immediately by a binary audio frame) -&gt; sentence end {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-begin&quot;,&quot;sentence&quot;:{&quot;index&quot;:0,&quot;text&quot;:&quot;It is cloudy in Hangzhou today, with a temperature of 18°C.&quot;}}}} {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-synthesis&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // [Followed immediately by a WebSocket binary audio data frame] {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-end&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // 5. Entire turn completed (the server then closes the connection) {&quot;header&quot;:{&quot;event&quot;:&quot;task-finished&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{}} // 6. Entire turn failed {&quot;header&quot;:{&quot;event&quot;:&quot;task-failed&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;retryable&quot;:false},&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST_ERROR&quot;,&quot;message&quot;:&quot;No valid speech recognized&quot;,&quot;requestId&quot;:&quot;voice-001&quot;}} </code></h2>
     * <h2>5. Error codes and connection constraints.</h2>
     * <h3>5.1 Common error codes (<code>task-failed</code>)</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">error.code</th>
     * <th align="left">Common cause</th>
     * <th align="left">Solution</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>AUTHENTICATION_ERROR</code></td>
     * <td align="left">Authentication failed</td>
     * <td align="left">Verify your Alibaba Cloud AccessKey ID/AccessKey secret or STS credentials and signature, then reconnect.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>INVALID_REQUEST_ERROR</code></td>
     * <td align="left">Incorrect parameters or frame sequence, audio exceeds limits or times out, no valid speech recognized, or content moderation rejected</td>
     * <td align="left">Check the input parameters and audio data based on payload.stage and error.message.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>PERMISSION_ERROR</code></td>
     * <td align="left">Service not activated, plan not upgraded to support voice, or no application permissions</td>
     * <td align="left">Check the entitlement status in OpenService and ManageAgentEntitlements.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>QUOTA_EXCEED_ERROR</code></td>
     * <td align="left">Concurrency, rate, or quota exceeded</td>
     * <td align="left">Reduce the concurrency rate and check your quota.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>SERVER_ERROR</code></td>
     * <td align="left">ASR, agent, or TTS processing exception</td>
     * <td align="left">Record the requestId and payload.stage, and decide whether to reconnect and retry based on retryable.</td>
     * </tr>
     * </tbody></table>
     * <blockquote>
     * <p>If the handshake phase does not return <code>101</code> (such as <code>401</code>, <code>403</code>, <code>429</code>, or <code>5xx</code>), check the error code and <code>x-acs-request-id</code> in the HTTP response.</p>
     * </blockquote>
     * <h3>5.2 Default timeout and quota values</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Constraint</th>
     * <th align="left">Default rule</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">Waiting for <code>run-task</code> after handshake, waiting for the first audio frame after <code>task-started</code>, interval between audio frames, and time from the last frame to <code>finish-audio</code></td>
     * <td align="left">10 seconds for each</td>
     * </tr>
     * <tr>
     * <td align="left">Upstream audio frame size and rate</td>
     * <td align="left">Maximum 64 KiB per frame and up to 50 frames per second</td>
     * </tr>
     * <tr>
     * <td align="left">Cumulative upstream audio size per turn</td>
     * <td align="left">Default maximum of 2.4 MB (also subject to an estimated byte limit of approximately 75 seconds)</td>
     * </tr>
     * <tr>
     * <td align="left">Maximum connection keep-alive time</td>
     * <td align="left">Default 300 seconds</td>
     * </tr>
     * <tr>
     * <td align="left">Idle heartbeat</td>
     * <td align="left">Sends a <code>heartbeat</code> text frame approximately every 10 seconds (no reply required). Native WebSocket Ping is sent approximately every 20 seconds (the client library automatically replies with Pong).</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Uploads voice audio over WebSocket and receives recognized text, agent responses, and synthesized audio, supporting image and text auxiliary input, recognition context, and multi-turn conversations.</p>
     * 
     * @param request StreamVoiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return StreamVoiceResponse
     */
    public StreamVoiceResponse streamVoiceWithOptions(StreamVoiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StreamVoice"),
            new TeaPair("version", "2026-12-19"),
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
     * <b>description</b> :
     * <blockquote>
     * <p><strong>Read before you begin</strong></p>
     * <ol>
     * <li>This API is based on the <strong>WebSocket</strong> protocol (<code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code>). Use a WebSocket client that supports custom handshake request headers on the server side for integration. OpenAPI online debugging, standard HTTP SDKs, and native browser WebSocket cannot complete the handshake.</li>
     * <li>Before using this API for the first time, invoke OpenService to activate the service, and use ManageAgentEntitlements to confirm that a plan supporting real-time voice (<code>FLAGSHIP</code> or <code>PROFESSIONAL</code> with <code>effective=true</code>) is activated.</li>
     * <li>Each WebSocket connection processes only <strong>one turn</strong> of interactive voice response. For the next turn, you must re-establish the connection and re-sign the request. Reuse communication.sessionId to continue multi-turn conversations.</li>
     * </ol>
     * </blockquote>
     * <h2>1. Basic API information</h2>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Item</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">Connection endpoint</td>
     * <td align="left"><code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code></td>
     * </tr>
     * <tr>
     * <td align="left">Protocol and method</td>
     * <td align="left"><code>GET /v1/api/voice</code> (HTTP Upgrade to WebSocket, returns <code>101 Switching Protocols</code> upon successful handshake)</td>
     * </tr>
     * <tr>
     * <td align="left">API name and version</td>
     * <td align="left">StreamVoice / <code>2026-12-19</code></td>
     * </tr>
     * <tr>
     * <td align="left">RAM action</td>
     * <td align="left"><code>qwenb2bchat:StreamVoice</code></td>
     * </tr>
     * <tr>
     * <td align="left">Upstream frame types</td>
     * <td align="left">UTF-8 JSON text control frames (<code>run-task</code> / <code>finish-audio</code> / <code>cancel-task</code>) and binary audio frames</td>
     * </tr>
     * <tr>
     * <td align="left">Downstream frame types</td>
     * <td align="left">UTF-8 JSON event frames (VoiceEvent) and binary TTS synthesized audio frames</td>
     * </tr>
     * <tr>
     * <td align="left">Capability boundaries</td>
     * <td align="left">Sequentially completes final ASR recognition, agent responses, cards, and progress messages, and sentence-by-sentence TTS synthesis. Does not support partial ASR results, full-duplex interruption, multi-turn conversations over a single connection, or resumable transmission after disconnection.</td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>2. Handshake request headers and authentication</h2>
     * <h2>The handshake phase uses the Alibaba Cloud OpenAPI <strong>ACS3-HMAC-SHA256</strong> signature (business gateway signature is not required). The HTTP body is an empty byte string.
     * | Header | Type | Required | Description |
     * | :--- | :--- | :---: | :--- |
     * | Authorization | string | Yes | Alibaba Cloud POP ACS3 signature (<code>ACS3-HMAC-SHA256 Credential=...,SignedHeaders=...,Signature=...</code>). |
     * | x-acs-action | string | Yes | Set to StreamVoice. |
     * | x-acs-version | string | Yes | Set to <code>2026-12-19</code>. |
     * | x-acs-date | string | Yes | UTC ISO 8601 time, accurate to seconds, such as <code>2026-12-19T08:00:00Z</code>. |
     * | x-acs-signature-nonce | string | Yes | A unique random string for each handshake (UUID or random hexadecimal string). |
     * | x-acs-content-sha256 | string | Yes | SHA-256 digest of an empty body: <code>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</code>. |
     * | x-acs-security-token | string | No | Required when using STS temporary credentials. Must be included in the signature. |</h2>
     * <h2>3. Upstream frame protocol (client to server)</h2>
     * <p>The standard upstream sequence for one turn of interaction is: <strong>1. Send a <code>run-task</code> text frame -&gt; 2. Continuously send binary audio frames after receiving <code>task-started</code> -&gt; 3. Send a <code>finish-audio</code> text frame</strong> (send <code>cancel-task</code> if you need to cancel midway).</p>
     * <h3>3.1 <code>run-task</code>: Start a task</h3>
     * <p>Send within <strong>10 seconds</strong> after a successful handshake. Each connection allows only one such frame.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Field</th>
     * <th align="left">Type</th>
     * <th align="center">Required</th>
     * <th align="center">Default value</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">header.action</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;run-task&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.appId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The ID of the authorization business application (1 to 128 characters).</td>
     * </tr>
     * <tr>
     * <td align="left">communication.sessionId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The session ID (<code>[A-Za-z0-9._-]{1,128}</code>). Reuse this ID for multi-turn conversations.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.requestId</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The business request ID for the current turn (<code>[A-Za-z0-9._-]{1,128}</code>). The <code>gw-ingress-</code> prefix is not allowed.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.historyOwner</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The session information host: <code>CLIENT</code> or <code>GATEWAY</code>. <strong>The Qwen service stores session information only when the Settings is <code>GATEWAY</code>. Otherwise, it does not store session information</strong>. This value cannot be switched within the same session.</td>
     * </tr>
     * <tr>
     * <td align="left">communication.userId</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center">anonymity</td>
     * <td align="left">The user ID within the application (up to 256 characters).</td>
     * </tr>
     * <tr>
     * <td align="left">params</td>
     * <td align="left">object</td>
     * <td align="center">No</td>
     * <td align="center"><code>{}</code></td>
     * <td align="left">The business parameters passed through to the agent (for example, pass <code>&quot;deepthink&quot;: &quot;true&quot;</code> if deep thinking is enabled). Do not pass <code>directAgent</code> for interactive voice response.</td>
     * </tr>
     * <tr>
     * <td align="left">data.messages</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The additional image and text <code>user</code> messages for the current turn (limited to 1 message, supports content blocks such as <code>text</code> and <code>image_url</code>, and supports URLs or Base64 data URLs). Do not include historical messages here.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.taskGroup</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;audio&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.task</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">Set to <code>&quot;voice&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.format</td>
     * <td align="left">string</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The format of the input binary audio: <code>pcm</code>, <code>wav</code>, or <code>opus</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.sampleRate</td>
     * <td align="left">integer</td>
     * <td align="center">Yes</td>
     * <td align="center">-</td>
     * <td align="left">The sampling rate of the input audio in Hz, such as <code>16000</code> or <code>8000</code>. This must match the actual audio.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.asr.languageHints</td>
     * <td align="left">string[]</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The language hints (up to 4 items), such as <code>[&quot;zh&quot;]</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.voice</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center">Default voice of the service</td>
     * <td align="left">The identity of the active voice.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.format</td>
     * <td align="left">string</td>
     * <td align="center">No</td>
     * <td align="center"><code>&quot;mp3&quot;</code></td>
     * <td align="left">The format of the output synthesized audio: <code>mp3</code> or <code>pcm</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.sampleRate</td>
     * <td align="left">integer</td>
     * <td align="center">No</td>
     * <td align="center"><code>22050</code></td>
     * <td align="left">The output sampling rate in Hz: <code>8000</code>, <code>16000</code>, <code>22050</code>, <code>24000</code>, <code>44100</code>, or <code>48000</code>.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.volume</td>
     * <td align="left">integer</td>
     * <td align="center">No</td>
     * <td align="center"><code>50</code></td>
     * <td align="left">The volume (<code>0</code> to <code>100</code>).</td>
     * </tr>
     * <tr>
     * <td align="left">payload.parameters.tts.rate</td>
     * <td align="left">number</td>
     * <td align="center">No</td>
     * <td align="center"><code>1.0</code></td>
     * <td align="left">The speech rate multiplier (<code>0.5</code> to <code>2.0</code>).</td>
     * </tr>
     * <tr>
     * <td align="left">payload.input.context</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">The ASR recognition context hints (such as names and Glossary). These are not used as agent history.</td>
     * </tr>
     * <tr>
     * <td align="left">payload.input.history</td>
     * <td align="left">array</td>
     * <td align="center">No</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">Can be passed only when <code>historyOwner=CLIENT</code>. Include the complete previous <code>user</code>/<code>assistant</code> question-and-answer pairs (excluding the current turn). Omit this field in <code>GATEWAY</code> pattern.</td>
     * </tr>
     * <tr>
     * <td align="left"><strong>Minimum request example (<code>run-task</code>)</strong>:</td>
     * <td align="left"></td>
     * <td align="center"></td>
     * <td align="center"></td>
     * <td align="left"></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;header&quot;: { &quot;action&quot;: &quot;run-task&quot; },
     *   &quot;communication&quot;: {
     *     &quot;appId&quot;: &quot;your-app&quot;,
     *     &quot;sessionId&quot;: &quot;session-001&quot;,
     *     &quot;requestId&quot;: &quot;voice-001&quot;,
     *     &quot;historyOwner&quot;: &quot;GATEWAY&quot;
     *   },
     *   &quot;payload&quot;: {
     *     &quot;taskGroup&quot;: &quot;audio&quot;,
     *     &quot;task&quot;: &quot;voice&quot;,
     *     &quot;parameters&quot;: {
     *       &quot;asr&quot;: { &quot;format&quot;: &quot;pcm&quot;, &quot;sampleRate&quot;: 16000 },
     *       &quot;tts&quot;: { &quot;format&quot;: &quot;mp3&quot;, &quot;sampleRate&quot;: 22050 }
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>3.2 Upload audio frames and end/cancel control frames</h3>
     * <ul>
     * <li><strong>Audio upload (WebSocket binary frame)</strong>: After receiving <code>task-started</code> from the server, continuously send raw audio byte streams in chunks of approximately 100 ms (about 3,200 bytes for 16 kHz 16-bit mono PCM). Each frame must not exceed 64 KiB, and the rate must not exceed 50 frames per second.</li>
     * <li><strong>End audio input (text frame)</strong>: Send this after all audio is sent. Note: Do not close the connection after sending this frame. Continue to read downstream recognition, responses, and synthesized audio.</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;finish-audio&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <ul>
     * <li><strong>Actively cancel the current turn (text frame)</strong>:</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;cancel-task&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <hr>
     * <h2>4. Downstream response protocol (server to client)</h2>
     * <h2>The server pushes <strong>UTF-8 JSON event frames</strong> and <strong>binary TTS audio frames</strong>. After each <code>tts / sentence-synthesis</code> event, the immediately following WebSocket <strong>binary frame</strong> contains the audio bytes for that sentence (decode and play according to <code>tts.format</code> and <code>tts.sampleRate</code>).
     * ### 4.1 Event field descriptions
     * | Field | Type | Occurrence | Description |
     * | :--- | :--- | :--- | :--- |
     * | header.event | string | Always | The event type: <code>task-started</code>, <code>result-generated</code>, <code>heartbeat</code>, <code>task-finished</code>, <code>task-failed</code>, or <code>task-canceled</code>. |
     * | communication.requestId | string | When a valid request ID is known | The same as the requestId in the <code>run-task</code> frame for the current turn. |
     * | payload.stage | string | <code>task-started</code>, <code>task-failed</code>, or <code>task-canceled</code> | The current or terminated stage: <code>request</code>, <code>asr</code>, <code>agent</code>, or <code>tts</code>. |
     * | payload.status | string | <code>task-canceled</code> | Fixed to <code>&quot;CANCELED&quot;</code>. |
     * | payload.retryable | boolean | <code>task-failed</code> | Specifies whether you can retry by creating a new connection. Even if this is <code>true</code>, you must reconnect and re-sign the request. Resuming the original task is not supported. |
     * | payload.output.stage | string | <code>result-generated</code> | The stage to which the output belongs: <code>asr</code>, <code>agent</code>, or <code>tts</code>. |
     * | payload.output.type | string | <code>agent</code> or <code>tts</code> | For <code>agent</code>: <code>response</code> (complete response, recommended) or <code>progress</code> (progress status bar). For <code>tts</code>: <code>sentence-begin</code>, <code>sentence-synthesis</code>, or <code>sentence-end</code>. |
     * | payload.output.text | string | Final <code>asr</code> transcript or <code>agent</code> compatible final text | The final speech recognition text or the complete response text. |
     * | payload.output.delta | string | <code>agent</code> compatible incremental text | The incremental text fragment of the response. Do not concatenate this repeatedly if you have already consumed <code>type=response</code>. |
     * | payload.output.response | object | <code>agent</code> (<code>type=response</code>) | The business response object with the same structure as the Chat API (including data.messages). |
     * | payload.output.sentence | object | <code>tts</code> | The sentence information: <code>index</code> (sentence sequence number). Includes the <code>text</code> of the sentence during <code>sentence-begin</code>. |
     * | error | object | <code>task-failed</code> | The error details, including <code>code</code>, <code>message</code>, and <code>requestId</code>. |
     * ### 4.2 Typical downstream event examples
     * <code>json // 1. Task accepted (start uploading binary audio after receiving this) {&quot;header&quot;:{&quot;event&quot;:&quot;task-started&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;}} // 2. Final ASR recognition result {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;text&quot;:&quot;How is the weather in Hangzhou today?&quot;,&quot;final&quot;:true}}} // 3. Agent response (recommended to consume type=response) {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;agent&quot;,&quot;type&quot;:&quot;response&quot;,&quot;event&quot;:&quot;message&quot;,&quot;response&quot;:{&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;,&quot;sessionId&quot;:&quot;session-001&quot;,&quot;appId&quot;:&quot;your-app&quot;,&quot;responseId&quot;:1},&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;It is cloudy in Hangzhou today, with a temperature of 18°C.&quot;}]}}}}} // 4. TTS sentence start -&gt; synthesis header (followed immediately by a binary audio frame) -&gt; sentence end {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-begin&quot;,&quot;sentence&quot;:{&quot;index&quot;:0,&quot;text&quot;:&quot;It is cloudy in Hangzhou today, with a temperature of 18°C.&quot;}}}} {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-synthesis&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // [Followed immediately by a WebSocket binary audio data frame] {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-end&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // 5. Entire turn completed (the server then closes the connection) {&quot;header&quot;:{&quot;event&quot;:&quot;task-finished&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{}} // 6. Entire turn failed {&quot;header&quot;:{&quot;event&quot;:&quot;task-failed&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;retryable&quot;:false},&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST_ERROR&quot;,&quot;message&quot;:&quot;No valid speech recognized&quot;,&quot;requestId&quot;:&quot;voice-001&quot;}} </code></h2>
     * <h2>5. Error codes and connection constraints.</h2>
     * <h3>5.1 Common error codes (<code>task-failed</code>)</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">error.code</th>
     * <th align="left">Common cause</th>
     * <th align="left">Solution</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>AUTHENTICATION_ERROR</code></td>
     * <td align="left">Authentication failed</td>
     * <td align="left">Verify your Alibaba Cloud AccessKey ID/AccessKey secret or STS credentials and signature, then reconnect.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>INVALID_REQUEST_ERROR</code></td>
     * <td align="left">Incorrect parameters or frame sequence, audio exceeds limits or times out, no valid speech recognized, or content moderation rejected</td>
     * <td align="left">Check the input parameters and audio data based on payload.stage and error.message.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>PERMISSION_ERROR</code></td>
     * <td align="left">Service not activated, plan not upgraded to support voice, or no application permissions</td>
     * <td align="left">Check the entitlement status in OpenService and ManageAgentEntitlements.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>QUOTA_EXCEED_ERROR</code></td>
     * <td align="left">Concurrency, rate, or quota exceeded</td>
     * <td align="left">Reduce the concurrency rate and check your quota.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>SERVER_ERROR</code></td>
     * <td align="left">ASR, agent, or TTS processing exception</td>
     * <td align="left">Record the requestId and payload.stage, and decide whether to reconnect and retry based on retryable.</td>
     * </tr>
     * </tbody></table>
     * <blockquote>
     * <p>If the handshake phase does not return <code>101</code> (such as <code>401</code>, <code>403</code>, <code>429</code>, or <code>5xx</code>), check the error code and <code>x-acs-request-id</code> in the HTTP response.</p>
     * </blockquote>
     * <h3>5.2 Default timeout and quota values</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Constraint</th>
     * <th align="left">Default rule</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">Waiting for <code>run-task</code> after handshake, waiting for the first audio frame after <code>task-started</code>, interval between audio frames, and time from the last frame to <code>finish-audio</code></td>
     * <td align="left">10 seconds for each</td>
     * </tr>
     * <tr>
     * <td align="left">Upstream audio frame size and rate</td>
     * <td align="left">Maximum 64 KiB per frame and up to 50 frames per second</td>
     * </tr>
     * <tr>
     * <td align="left">Cumulative upstream audio size per turn</td>
     * <td align="left">Default maximum of 2.4 MB (also subject to an estimated byte limit of approximately 75 seconds)</td>
     * </tr>
     * <tr>
     * <td align="left">Maximum connection keep-alive time</td>
     * <td align="left">Default 300 seconds</td>
     * </tr>
     * <tr>
     * <td align="left">Idle heartbeat</td>
     * <td align="left">Sends a <code>heartbeat</code> text frame approximately every 10 seconds (no reply required). Native WebSocket Ping is sent approximately every 20 seconds (the client library automatically replies with Pong).</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Uploads voice audio over WebSocket and receives recognized text, agent responses, and synthesized audio, supporting image and text auxiliary input, recognition context, and multi-turn conversations.</p>
     * 
     * @param request StreamVoiceRequest
     * @return StreamVoiceResponse
     */
    public StreamVoiceResponse streamVoice(StreamVoiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.streamVoiceWithOptions(request, headers, runtime);
    }
}
