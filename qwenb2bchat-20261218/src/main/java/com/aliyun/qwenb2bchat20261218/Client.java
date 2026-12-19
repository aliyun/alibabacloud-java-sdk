// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261218;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bchat20261218.models.*;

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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口用于发起联网 Agent 文本或多模态（图片/文件，视开通套餐而定）多轮对话，使用阿里云 OpenAPI 鉴权，请求与响应默认采用 JSON 格式。</li>
     * <li>需先调用 <code>OpenService</code> 开通服务；具体可用能力（深度思考、图文输入、语音播报、直达 Agent 等）以当前生效套餐为准。</li>
     * </ul>
     * <h2>流式与关键能力</h2>
     * <ul>
     * <li><strong>流式输出（SSE）</strong>：请求头传入 <code>Accept: text/event-stream</code> 并将 <code>params.responseStreaming</code> 设为 <code>true</code>，服务端按事件流推送增量内容，以 <code>complete</code> 或 <code>error</code> 事件结束。</li>
     * <li><strong>会话历史</strong>：<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>。仅当设置为 <code>GATEWAY</code> 时，千问服务才会按 <code>sessionId</code> 存储历史会话信息；设为 <code>CLIENT</code> 时服务端不存储历史会话，需由客户端自行传入多轮 <code>messages</code>。</li>
     * <li><strong>扩展参数</strong>：<code>params.deepthink</code> 控制深度思考，<code>params.outputAudio</code> 控制语音播报输出，<code>params.directAgent</code> 可指定已授权的直达 Agent（如 <code>study_qa</code>）。</li>
     * <li>建议保证每次请求的 <code>communication.requestId</code> 唯一，便于问题排查与对账。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>发送文本或多模态消息进行联网对话，支持深度思考、会话历史管理以及完整 JSON 响应和 SSE 流式响应。具体 Agent 及媒体能力以已开通范围为准。</p>
     * 
     * @param request ChatRequest
     * @param headers ChatHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChatResponse
     */
    public ChatResponse chatWithOptions(ChatRequest request, ChatHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("appId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appScene)) {
            body.put("appScene", request.appScene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.historyOwner)) {
            body.put("historyOwner", request.historyOwner);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestId)) {
            body.put("requestId", request.requestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            body.put("sessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userInfo)) {
            body.put("userInfo", request.userInfo);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.accept)) {
            realHeaders.put("Accept", com.aliyun.teautil.Common.toJSONString(headers.accept));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "Chat"),
            new TeaPair("version", "2026-12-18"),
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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口用于发起联网 Agent 文本或多模态（图片/文件，视开通套餐而定）多轮对话，使用阿里云 OpenAPI 鉴权，请求与响应默认采用 JSON 格式。</li>
     * <li>需先调用 <code>OpenService</code> 开通服务；具体可用能力（深度思考、图文输入、语音播报、直达 Agent 等）以当前生效套餐为准。</li>
     * </ul>
     * <h2>流式与关键能力</h2>
     * <ul>
     * <li><strong>流式输出（SSE）</strong>：请求头传入 <code>Accept: text/event-stream</code> 并将 <code>params.responseStreaming</code> 设为 <code>true</code>，服务端按事件流推送增量内容，以 <code>complete</code> 或 <code>error</code> 事件结束。</li>
     * <li><strong>会话历史</strong>：<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>。仅当设置为 <code>GATEWAY</code> 时，千问服务才会按 <code>sessionId</code> 存储历史会话信息；设为 <code>CLIENT</code> 时服务端不存储历史会话，需由客户端自行传入多轮 <code>messages</code>。</li>
     * <li><strong>扩展参数</strong>：<code>params.deepthink</code> 控制深度思考，<code>params.outputAudio</code> 控制语音播报输出，<code>params.directAgent</code> 可指定已授权的直达 Agent（如 <code>study_qa</code>）。</li>
     * <li>建议保证每次请求的 <code>communication.requestId</code> 唯一，便于问题排查与对账。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>发送文本或多模态消息进行联网对话，支持深度思考、会话历史管理以及完整 JSON 响应和 SSE 流式响应。具体 Agent 及媒体能力以已开通范围为准。</p>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于查询联网 Agent 当前开通状态与生效版本，或在 <code>BASIC</code>（基础版）、<code>FLAGSHIP</code>（旗舰版）、<code>PROFESSIONAL</code>（专业版）之间升降配。</li>
     * <li>使用阿里云 OpenAPI 鉴权，需具备 <code>qwenb2bchat:ManageAgentEntitlements</code> 权限，请求与响应均采用 JSON 格式。</li>
     * </ul>
     * <h2>请求与状态要点</h2>
     * <ul>
     * <li>查询权益：<code>action</code> 传 <code>QUERY</code>（无需传 <code>edition</code> 和 <code>operationId</code>）。</li>
     * <li>升级 / 降级：<code>action</code> 传 <code>UPGRADE</code> 或 <code>DOWNGRADE</code>，并同时传入目标 <code>edition</code> 及幂等号 <code>operationId</code>（1–64 位字母、数字、<code>.</code>、<code>_</code>、<code>-</code>）。</li>
     * <li>当返回 <code>status</code> 为 <code>ACTIVE</code> 且 <code>effective</code> 为 <code>true</code> 时，表示对应套餐权益已生效。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询、升级或降级联网 Agent 的版本权益。</p>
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
            new TeaPair("version", "2026-12-18"),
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于查询联网 Agent 当前开通状态与生效版本，或在 <code>BASIC</code>（基础版）、<code>FLAGSHIP</code>（旗舰版）、<code>PROFESSIONAL</code>（专业版）之间升降配。</li>
     * <li>使用阿里云 OpenAPI 鉴权，需具备 <code>qwenb2bchat:ManageAgentEntitlements</code> 权限，请求与响应均采用 JSON 格式。</li>
     * </ul>
     * <h2>请求与状态要点</h2>
     * <ul>
     * <li>查询权益：<code>action</code> 传 <code>QUERY</code>（无需传 <code>edition</code> 和 <code>operationId</code>）。</li>
     * <li>升级 / 降级：<code>action</code> 传 <code>UPGRADE</code> 或 <code>DOWNGRADE</code>，并同时传入目标 <code>edition</code> 及幂等号 <code>operationId</code>（1–64 位字母、数字、<code>.</code>、<code>_</code>、<code>-</code>）。</li>
     * <li>当返回 <code>status</code> 为 <code>ACTIVE</code> 且 <code>effective</code> 为 <code>true</code> 时，表示对应套餐权益已生效。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询、升级或降级联网 Agent 的版本权益。</p>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于为当前阿里云主账号申请首次开通联网 Agent 服务，开通后可使用基础版（<code>BASIC</code>）。</li>
     * <li>仅需使用阿里云 OpenAPI 鉴权（<code>qwenb2bchat:OpenService</code>），支持阿里云主账号或 RAM 用户调用，无需额外业务凭据。</li>
     * <li>发送空正文的 HTTPS POST 请求（或仅传空 JSON 对象 <code>{}</code>），无需传入业务参数；<strong>调用即提交开通申请</strong>。</li>
     * <li>返回 <code>OPENING</code> 表示已受理，请调用 <code>ManageAgentEntitlements</code> 查询生效进度；返回 <code>ALREADY_OPENED</code> 表示已完成开通。</li>
     * </ul>
     * <h2>常见业务错误</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>：请保持请求正文留空或 <code>{}</code>，勿传多余字段。</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>：请核对调用账号身份与 <code>qwenb2bchat:OpenService</code> RAM 权限。</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>：当前账号或订单存在归属冲突，请提供请求号联系支持。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>为当前阿里云主账号申请首次开通联网 Agent 服务。</p>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于为当前阿里云主账号申请首次开通联网 Agent 服务，开通后可使用基础版（<code>BASIC</code>）。</li>
     * <li>仅需使用阿里云 OpenAPI 鉴权（<code>qwenb2bchat:OpenService</code>），支持阿里云主账号或 RAM 用户调用，无需额外业务凭据。</li>
     * <li>发送空正文的 HTTPS POST 请求（或仅传空 JSON 对象 <code>{}</code>），无需传入业务参数；<strong>调用即提交开通申请</strong>。</li>
     * <li>返回 <code>OPENING</code> 表示已受理，请调用 <code>ManageAgentEntitlements</code> 查询生效进度；返回 <code>ALREADY_OPENED</code> 表示已完成开通。</li>
     * </ul>
     * <h2>常见业务错误</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>：请保持请求正文留空或 <code>{}</code>，勿传多余字段。</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>：请核对调用账号身份与 <code>qwenb2bchat:OpenService</code> RAM 权限。</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>：当前账号或订单存在归属冲突，请提供请求号联系支持。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>为当前阿里云主账号申请首次开通联网 Agent 服务。</p>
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
     * <p><strong>接入前必读</strong></p>
     * <ol>
     * <li>本接口基于 <strong>WebSocket</strong> 协议（<code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code>），请在服务端使用支持自定义握手请求头的 WebSocket 客户端接入。OpenAPI 在线调试、普通 HTTP SDK 和浏览器原生 WebSocket 无法完成握手。</li>
     * <li>首次使用前，请先调用 <code>OpenService</code> 开通服务，并通过 <code>ManageAgentEntitlements</code> 确认已开通支持实时语音的套餐（<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code> 且 <code>effective=true</code>）。</li>
     * <li>每条 WebSocket 连接仅处理<strong>一轮</strong>语音交互；下一轮需重新建立连接并重新签名，复用 <code>communication.sessionId</code> 即可多轮续聊。</li>
     * </ol>
     * </blockquote>
     * <h2>1. 接口基本信息</h2>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">项目</th>
     * <th align="left">说明</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">连接地址</td>
     * <td align="left"><code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code></td>
     * </tr>
     * <tr>
     * <td align="left">协议与方法</td>
     * <td align="left"><code>GET /v1/api/voice</code>（HTTP Upgrade 至 WebSocket，握手成功返回 <code>101 Switching Protocols</code>）</td>
     * </tr>
     * <tr>
     * <td align="left">API 名称 / 版本</td>
     * <td align="left"><code>StreamVoice</code> / <code>2026-12-18</code></td>
     * </tr>
     * <tr>
     * <td align="left">RAM Action</td>
     * <td align="left"><code>qwenb2bchat:StreamVoice</code></td>
     * </tr>
     * <tr>
     * <td align="left">上行帧类型</td>
     * <td align="left">UTF-8 JSON 文本控制帧（<code>run-task</code> / <code>finish-audio</code> / <code>cancel-task</code>）+ 二进制音频帧</td>
     * </tr>
     * <tr>
     * <td align="left">下行帧类型</td>
     * <td align="left">UTF-8 JSON 事件帧（<code>VoiceEvent</code>）+ 二进制 TTS 合成音频帧</td>
     * </tr>
     * <tr>
     * <td align="left">能力边界</td>
     * <td align="left">依次完成最终 ASR 识别、Agent 回答/卡片/过程消息、按句 TTS 合成；不支持 ASR 中间结果（partial）、全双工打断、单连接多轮或断线续传</td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>2. 握手请求头与鉴权</h2>
     * <h2>握手阶段使用阿里云 OpenAPI <strong>ACS3-HMAC-SHA256</strong> 签名（无需业务网关签名），HTTP Body 为空字节串。
     * | 请求头 | 类型 | 必填 | 说明 |
     * | :--- | :--- | :---: | :--- |
     * | <code>Authorization</code> | string | 是 | 阿里云 POP ACS3 签名（<code>ACS3-HMAC-SHA256 Credential=...,SignedHeaders=...,Signature=...</code>） |
     * | <code>x-acs-action</code> | string | 是 | 固定填 <code>StreamVoice</code> |
     * | <code>x-acs-version</code> | string | 是 | 固定填 <code>2026-12-18</code> |
     * | <code>x-acs-date</code> | string | 是 | UTC ISO 8601 时间，精确到秒，如 <code>2026-12-18T08:00:00Z</code> |
     * | <code>x-acs-signature-nonce</code> | string | 是 | 每次握手唯一随机串（UUID 或随机十六进制串） |
     * | <code>x-acs-content-sha256</code> | string | 是 | 空正文 SHA-256 摘要：<code>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</code> |
     * | <code>x-acs-security-token</code> | string | 否 | 使用 STS 临时凭据时必填，需参与签名 |</h2>
     * <h2>3. 上行帧协议（客户端 → 服务端）</h2>
     * <p>一轮交互的标准上行顺序为：<strong>① 发送 <code>run-task</code> 文本帧 → ② 收到 <code>task-started</code> 后持续发送二进制音频帧 → ③ 发送 <code>finish-audio</code> 文本帧</strong>（如需中途取消可发送 <code>cancel-task</code>）。</p>
     * <h3>3.1 <code>run-task</code>：开启一轮任务</h3>
     * <p>握手成功后 <strong>10 秒内</strong>发送，每条连接仅允许发送一次。</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">字段</th>
     * <th align="left">类型</th>
     * <th align="center">必填</th>
     * <th align="center">默认值</th>
     * <th align="left">说明</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>header.action</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;run-task&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.appId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">已授权的业务应用 ID（1–128 字符）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.sessionId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">会话 ID（<code>[A-Za-z0-9._-]{1,128}</code>），多轮续聊时复用</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.requestId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">本轮业务请求 ID（<code>[A-Za-z0-9._-]{1,128}</code>，不可用 <code>gw-ingress-</code> 前缀）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.historyOwner</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">会话历史托管方：<code>CLIENT</code> 或 <code>GATEWAY</code>。<strong>仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储</strong>；同一会话内不可切换</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.userId</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center">匿名</td>
     * <td align="left">应用内用户 ID（最多 256 字符）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>params</code></td>
     * <td align="left">object</td>
     * <td align="center">否</td>
     * <td align="center"><code>{}</code></td>
     * <td align="left">透传给 Agent 的业务参数（如已开通深度思考可传 <code>&quot;deepthink&quot;: &quot;true&quot;</code>）；语音交互请勿传 <code>directAgent</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>data.messages</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">本轮附加的图文 <code>user</code> 消息（仅限 1 条，支持 <code>text</code>、<code>image_url</code> 等内容块，支持 URL 或 Base64 Data URL）；历史消息不要放这里</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.taskGroup</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;audio&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.task</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;voice&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.format</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">输入二进制音频格式：<code>pcm</code>、<code>wav</code> 或 <code>opus</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.sampleRate</code></td>
     * <td align="left">integer</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">输入音频采样率（Hz），如 <code>16000</code> 或 <code>8000</code>，须与实际音频一致</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.languageHints</code></td>
     * <td align="left">string[]</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">语言提示（最多 4 项），如 <code>[&quot;zh&quot;]</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.voice</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center">服务默认音色</td>
     * <td align="left">已开通的音色标识</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.format</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center"><code>&quot;mp3&quot;</code></td>
     * <td align="left">输出合成音频格式：<code>mp3</code> 或 <code>pcm</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.sampleRate</code></td>
     * <td align="left">integer</td>
     * <td align="center">否</td>
     * <td align="center"><code>22050</code></td>
     * <td align="left">输出采样率（Hz）：<code>8000</code>/<code>16000</code>/<code>22050</code>/<code>24000</code>/<code>44100</code>/<code>48000</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.volume</code></td>
     * <td align="left">integer</td>
     * <td align="center">否</td>
     * <td align="center"><code>50</code></td>
     * <td align="left">音量（<code>0</code>–<code>100</code>）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.rate</code></td>
     * <td align="left">number</td>
     * <td align="center">否</td>
     * <td align="center"><code>1.0</code></td>
     * <td align="left">语速倍率（<code>0.5</code>–<code>2.0</code>）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.input.context</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">ASR 识别上下文提示（人名、专业术语等），不作为 Agent 历史</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.input.history</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">仅 <code>historyOwner=CLIENT</code> 时可传，填入此前完整的 <code>user</code>/<code>assistant</code> 问答对（不含本轮）；<code>GATEWAY</code> 模式下请省略</td>
     * </tr>
     * <tr>
     * <td align="left"><strong>最小请求示例（<code>run-task</code>）</strong>：</td>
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
     * <h3>3.2 上传音频帧与结束/取消控制帧</h3>
     * <ul>
     * <li><strong>音频上传（WebSocket Binary 帧）</strong>：收到服务端 <code>task-started</code> 后，按约 100ms（16kHz 16-bit 单声道 PCM 约 3,200 字节）分片连续发送原始音频字节流（单帧不超过 64 KiB，速率不超过 50 帧/秒）。</li>
     * <li><strong>结束音频输入（文本帧）</strong>：音频发送完毕后发送（注意：发送后不要关闭连接，继续读取下行识别、回答与合成音频）：</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;finish-audio&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <ul>
     * <li><strong>主动取消本轮（文本帧）</strong>：</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;cancel-task&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <hr>
     * <h2>4. 下行响应协议（服务端 → 客户端）</h2>
     * <h2>服务端推送 <strong>UTF-8 JSON 事件帧</strong> 与 <strong>二进制 TTS 音频帧</strong>。每次出现 <code>tts / sentence-synthesis</code> 事件后，紧跟的一帧 WebSocket <strong>Binary 帧</strong> 即为该句的音频字节（按 <code>tts.format</code> 与 <code>tts.sampleRate</code> 解码播放）。
     * ### 4.1 事件字段说明
     * | 字段 | 类型 | 出现时机 | 说明 |
     * | :--- | :--- | :--- | :--- |
     * | <code>header.event</code> | string | 总是 | 事件类型：<code>task-started</code>、<code>result-generated</code>、<code>heartbeat</code>、<code>task-finished</code>、<code>task-failed</code>、<code>task-canceled</code> |
     * | <code>communication.requestId</code> | string | 已知合法请求号时 | 与本轮 <code>run-task</code> 中的 <code>requestId</code> 一致 |
     * | <code>payload.stage</code> | string | <code>task-started</code> / <code>task-failed</code> / <code>task-canceled</code> | 当前/终止阶段：<code>request</code>、<code>asr</code>、<code>agent</code> 或 <code>tts</code> |
     * | <code>payload.status</code> | string | <code>task-canceled</code> | 固定为 <code>&quot;CANCELED&quot;</code> |
     * | <code>payload.retryable</code> | boolean | <code>task-failed</code> | 是否可新建连接重试（为 <code>true</code> 时也需重连并重新签名，不支持原任务续传） |
     * | <code>payload.output.stage</code> | string | <code>result-generated</code> | 输出所属阶段：<code>asr</code>、<code>agent</code> 或 <code>tts</code> |
     * | <code>payload.output.type</code> | string | <code>agent</code> / <code>tts</code> | <code>agent</code>：<code>response</code>（完整响应，推荐）或 <code>progress</code>（过程状态栏）；<code>tts</code>：<code>sentence-begin</code>、<code>sentence-synthesis</code>、<code>sentence-end</code> |
     * | <code>payload.output.text</code> | string | <code>asr</code> 终稿 / <code>agent</code> 兼容终稿 | 最终语音识别文本或完整回答文本 |
     * | <code>payload.output.delta</code> | string | <code>agent</code> 兼容增量 | 回答文字增量片段（如已消费 <code>type=response</code>，勿重复拼接） |
     * | <code>payload.output.response</code> | object | <code>agent</code> (<code>type=response</code>) | 与 <code>Chat</code> 接口结构一致的业务响应对象（含 <code>data.messages</code> 等） |
     * | <code>payload.output.sentence</code> | object | <code>tts</code> | 句子信息：<code>index</code>（句子序号），<code>sentence-begin</code> 时含该句 <code>text</code> |
     * | <code>error</code> | object | <code>task-failed</code> | 错误详情，含 <code>code</code>、<code>message</code>、<code>requestId</code> |
     * ### 4.2 典型下行事件示例
     * <code>json // 1. 任务已受理（收到后开始上传二进制音频） {&quot;header&quot;:{&quot;event&quot;:&quot;task-started&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;}} // 2. ASR 最终识别结果 {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;text&quot;:&quot;杭州今天天气怎么样？&quot;,&quot;final&quot;:true}}} // 3. Agent 回答响应（推荐消费 type=response） {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;agent&quot;,&quot;type&quot;:&quot;response&quot;,&quot;event&quot;:&quot;message&quot;,&quot;response&quot;:{&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;,&quot;sessionId&quot;:&quot;session-001&quot;,&quot;appId&quot;:&quot;your-app&quot;,&quot;responseId&quot;:1},&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;杭州今天多云，气温 18°C。&quot;}]}}}}} // 4. TTS 句首 → 合成头（紧跟一帧 Binary 音频）→ 句末 {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-begin&quot;,&quot;sentence&quot;:{&quot;index&quot;:0,&quot;text&quot;:&quot;杭州今天多云，气温 18°C。&quot;}}}} {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-synthesis&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // [紧跟一帧 WebSocket Binary 音频数据] {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-end&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // 5. 整轮完成（随后服务端关闭连接） {&quot;header&quot;:{&quot;event&quot;:&quot;task-finished&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{}} // 6. 整轮失败 {&quot;header&quot;:{&quot;event&quot;:&quot;task-failed&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;retryable&quot;:false},&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST_ERROR&quot;,&quot;message&quot;:&quot;未识别到有效语音&quot;,&quot;requestId&quot;:&quot;voice-001&quot;}} </code></h2>
     * <h2>5. 错误码与连接约束</h2>
     * <h3>5.1 常见错误码（<code>task-failed</code>）</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left"><code>error.code</code></th>
     * <th align="left">常见原因</th>
     * <th align="left">处理建议</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>AUTHENTICATION_ERROR</code></td>
     * <td align="left">身份校验失败</td>
     * <td align="left">核对阿里云 AK/SK 或 STS 凭据及签名后重连</td>
     * </tr>
     * <tr>
     * <td align="left"><code>INVALID_REQUEST_ERROR</code></td>
     * <td align="left">参数/帧顺序错误、音频超限或超时、未识别到有效语音、内容审核拒绝</td>
     * <td align="left">按 <code>payload.stage</code> 与 <code>error.message</code> 检查入参和音频数据</td>
     * </tr>
     * <tr>
     * <td align="left"><code>PERMISSION_ERROR</code></td>
     * <td align="left">未开通服务、未升级支持语音的套餐或无应用权限</td>
     * <td align="left">检查 <code>OpenService</code> 及 <code>ManageAgentEntitlements</code> 权益状态</td>
     * </tr>
     * <tr>
     * <td align="left"><code>QUOTA_EXCEED_ERROR</code></td>
     * <td align="left">并发、速率或配额超限</td>
     * <td align="left">降低并发速率并检查配额</td>
     * </tr>
     * <tr>
     * <td align="left"><code>SERVER_ERROR</code></td>
     * <td align="left">ASR/Agent/TTS 处理异常</td>
     * <td align="left">记录 <code>requestId</code> 与 <code>payload.stage</code>，按 <code>retryable</code> 决定是否重连重试</td>
     * </tr>
     * </tbody></table>
     * <blockquote>
     * <p>握手阶段若未返回 <code>101</code>（如 <code>401</code>/<code>403</code>/<code>429</code>/<code>5xx</code>），请检查 HTTP 响应中的错误码与 <code>x-acs-request-id</code>。</p>
     * </blockquote>
     * <h3>5.2 超时与限额默认值</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">约束项</th>
     * <th align="left">默认规则</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">握手后等待 <code>run-task</code> / <code>task-started</code> 后等待首帧音频 / 音频帧间隔 / 末帧至 <code>finish-audio</code></td>
     * <td align="left">各 10 秒</td>
     * </tr>
     * <tr>
     * <td align="left">单帧上行音频大小 / 速率</td>
     * <td align="left">最大 64 KiB / 最高 50 帧/秒</td>
     * </tr>
     * <tr>
     * <td align="left">单轮累计上行音频大小</td>
     * <td align="left">默认最大 2.4 MB（且受约 75 秒估算字节上限限制）</td>
     * </tr>
     * <tr>
     * <td align="left">单连接最长存活时间</td>
     * <td align="left">默认 300 秒</td>
     * </tr>
     * <tr>
     * <td align="left">空闲心跳</td>
     * <td align="left">约每 10 秒下发 <code>heartbeat</code> 文本帧（无需回复）；原生 WebSocket Ping 约每 20 秒（由客户端库自动回复 Pong）</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>通过 WebSocket 上传语音并接收识别文字、Agent 回复及合成音频，支持图文辅助输入、识别上下文和会话历史。接口说明包含完整握手、控制帧、音频帧、返回事件与错误处理协议。</p>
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
            new TeaPair("version", "2026-12-18"),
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
     * <p><strong>接入前必读</strong></p>
     * <ol>
     * <li>本接口基于 <strong>WebSocket</strong> 协议（<code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code>），请在服务端使用支持自定义握手请求头的 WebSocket 客户端接入。OpenAPI 在线调试、普通 HTTP SDK 和浏览器原生 WebSocket 无法完成握手。</li>
     * <li>首次使用前，请先调用 <code>OpenService</code> 开通服务，并通过 <code>ManageAgentEntitlements</code> 确认已开通支持实时语音的套餐（<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code> 且 <code>effective=true</code>）。</li>
     * <li>每条 WebSocket 连接仅处理<strong>一轮</strong>语音交互；下一轮需重新建立连接并重新签名，复用 <code>communication.sessionId</code> 即可多轮续聊。</li>
     * </ol>
     * </blockquote>
     * <h2>1. 接口基本信息</h2>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">项目</th>
     * <th align="left">说明</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">连接地址</td>
     * <td align="left"><code>wss://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/voice</code></td>
     * </tr>
     * <tr>
     * <td align="left">协议与方法</td>
     * <td align="left"><code>GET /v1/api/voice</code>（HTTP Upgrade 至 WebSocket，握手成功返回 <code>101 Switching Protocols</code>）</td>
     * </tr>
     * <tr>
     * <td align="left">API 名称 / 版本</td>
     * <td align="left"><code>StreamVoice</code> / <code>2026-12-18</code></td>
     * </tr>
     * <tr>
     * <td align="left">RAM Action</td>
     * <td align="left"><code>qwenb2bchat:StreamVoice</code></td>
     * </tr>
     * <tr>
     * <td align="left">上行帧类型</td>
     * <td align="left">UTF-8 JSON 文本控制帧（<code>run-task</code> / <code>finish-audio</code> / <code>cancel-task</code>）+ 二进制音频帧</td>
     * </tr>
     * <tr>
     * <td align="left">下行帧类型</td>
     * <td align="left">UTF-8 JSON 事件帧（<code>VoiceEvent</code>）+ 二进制 TTS 合成音频帧</td>
     * </tr>
     * <tr>
     * <td align="left">能力边界</td>
     * <td align="left">依次完成最终 ASR 识别、Agent 回答/卡片/过程消息、按句 TTS 合成；不支持 ASR 中间结果（partial）、全双工打断、单连接多轮或断线续传</td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>2. 握手请求头与鉴权</h2>
     * <h2>握手阶段使用阿里云 OpenAPI <strong>ACS3-HMAC-SHA256</strong> 签名（无需业务网关签名），HTTP Body 为空字节串。
     * | 请求头 | 类型 | 必填 | 说明 |
     * | :--- | :--- | :---: | :--- |
     * | <code>Authorization</code> | string | 是 | 阿里云 POP ACS3 签名（<code>ACS3-HMAC-SHA256 Credential=...,SignedHeaders=...,Signature=...</code>） |
     * | <code>x-acs-action</code> | string | 是 | 固定填 <code>StreamVoice</code> |
     * | <code>x-acs-version</code> | string | 是 | 固定填 <code>2026-12-18</code> |
     * | <code>x-acs-date</code> | string | 是 | UTC ISO 8601 时间，精确到秒，如 <code>2026-12-18T08:00:00Z</code> |
     * | <code>x-acs-signature-nonce</code> | string | 是 | 每次握手唯一随机串（UUID 或随机十六进制串） |
     * | <code>x-acs-content-sha256</code> | string | 是 | 空正文 SHA-256 摘要：<code>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</code> |
     * | <code>x-acs-security-token</code> | string | 否 | 使用 STS 临时凭据时必填，需参与签名 |</h2>
     * <h2>3. 上行帧协议（客户端 → 服务端）</h2>
     * <p>一轮交互的标准上行顺序为：<strong>① 发送 <code>run-task</code> 文本帧 → ② 收到 <code>task-started</code> 后持续发送二进制音频帧 → ③ 发送 <code>finish-audio</code> 文本帧</strong>（如需中途取消可发送 <code>cancel-task</code>）。</p>
     * <h3>3.1 <code>run-task</code>：开启一轮任务</h3>
     * <p>握手成功后 <strong>10 秒内</strong>发送，每条连接仅允许发送一次。</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">字段</th>
     * <th align="left">类型</th>
     * <th align="center">必填</th>
     * <th align="center">默认值</th>
     * <th align="left">说明</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>header.action</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;run-task&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.appId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">已授权的业务应用 ID（1–128 字符）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.sessionId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">会话 ID（<code>[A-Za-z0-9._-]{1,128}</code>），多轮续聊时复用</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.requestId</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">本轮业务请求 ID（<code>[A-Za-z0-9._-]{1,128}</code>，不可用 <code>gw-ingress-</code> 前缀）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.historyOwner</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">会话历史托管方：<code>CLIENT</code> 或 <code>GATEWAY</code>。<strong>仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储</strong>；同一会话内不可切换</td>
     * </tr>
     * <tr>
     * <td align="left"><code>communication.userId</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center">匿名</td>
     * <td align="left">应用内用户 ID（最多 256 字符）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>params</code></td>
     * <td align="left">object</td>
     * <td align="center">否</td>
     * <td align="center"><code>{}</code></td>
     * <td align="left">透传给 Agent 的业务参数（如已开通深度思考可传 <code>&quot;deepthink&quot;: &quot;true&quot;</code>）；语音交互请勿传 <code>directAgent</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>data.messages</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">本轮附加的图文 <code>user</code> 消息（仅限 1 条，支持 <code>text</code>、<code>image_url</code> 等内容块，支持 URL 或 Base64 Data URL）；历史消息不要放这里</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.taskGroup</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;audio&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.task</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">固定填 <code>&quot;voice&quot;</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.format</code></td>
     * <td align="left">string</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">输入二进制音频格式：<code>pcm</code>、<code>wav</code> 或 <code>opus</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.sampleRate</code></td>
     * <td align="left">integer</td>
     * <td align="center">是</td>
     * <td align="center">—</td>
     * <td align="left">输入音频采样率（Hz），如 <code>16000</code> 或 <code>8000</code>，须与实际音频一致</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.asr.languageHints</code></td>
     * <td align="left">string[]</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">语言提示（最多 4 项），如 <code>[&quot;zh&quot;]</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.voice</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center">服务默认音色</td>
     * <td align="left">已开通的音色标识</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.format</code></td>
     * <td align="left">string</td>
     * <td align="center">否</td>
     * <td align="center"><code>&quot;mp3&quot;</code></td>
     * <td align="left">输出合成音频格式：<code>mp3</code> 或 <code>pcm</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.sampleRate</code></td>
     * <td align="left">integer</td>
     * <td align="center">否</td>
     * <td align="center"><code>22050</code></td>
     * <td align="left">输出采样率（Hz）：<code>8000</code>/<code>16000</code>/<code>22050</code>/<code>24000</code>/<code>44100</code>/<code>48000</code></td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.volume</code></td>
     * <td align="left">integer</td>
     * <td align="center">否</td>
     * <td align="center"><code>50</code></td>
     * <td align="left">音量（<code>0</code>–<code>100</code>）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.parameters.tts.rate</code></td>
     * <td align="left">number</td>
     * <td align="center">否</td>
     * <td align="center"><code>1.0</code></td>
     * <td align="left">语速倍率（<code>0.5</code>–<code>2.0</code>）</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.input.context</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">ASR 识别上下文提示（人名、专业术语等），不作为 Agent 历史</td>
     * </tr>
     * <tr>
     * <td align="left"><code>payload.input.history</code></td>
     * <td align="left">array</td>
     * <td align="center">否</td>
     * <td align="center"><code>[]</code></td>
     * <td align="left">仅 <code>historyOwner=CLIENT</code> 时可传，填入此前完整的 <code>user</code>/<code>assistant</code> 问答对（不含本轮）；<code>GATEWAY</code> 模式下请省略</td>
     * </tr>
     * <tr>
     * <td align="left"><strong>最小请求示例（<code>run-task</code>）</strong>：</td>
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
     * <h3>3.2 上传音频帧与结束/取消控制帧</h3>
     * <ul>
     * <li><strong>音频上传（WebSocket Binary 帧）</strong>：收到服务端 <code>task-started</code> 后，按约 100ms（16kHz 16-bit 单声道 PCM 约 3,200 字节）分片连续发送原始音频字节流（单帧不超过 64 KiB，速率不超过 50 帧/秒）。</li>
     * <li><strong>结束音频输入（文本帧）</strong>：音频发送完毕后发送（注意：发送后不要关闭连接，继续读取下行识别、回答与合成音频）：</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;finish-audio&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <ul>
     * <li><strong>主动取消本轮（文本帧）</strong>：</li>
     * </ul>
     * <pre><code class="language-json">{ &quot;header&quot;: { &quot;action&quot;: &quot;cancel-task&quot; }, &quot;payload&quot;: {} }
     * </code></pre>
     * <hr>
     * <h2>4. 下行响应协议（服务端 → 客户端）</h2>
     * <h2>服务端推送 <strong>UTF-8 JSON 事件帧</strong> 与 <strong>二进制 TTS 音频帧</strong>。每次出现 <code>tts / sentence-synthesis</code> 事件后，紧跟的一帧 WebSocket <strong>Binary 帧</strong> 即为该句的音频字节（按 <code>tts.format</code> 与 <code>tts.sampleRate</code> 解码播放）。
     * ### 4.1 事件字段说明
     * | 字段 | 类型 | 出现时机 | 说明 |
     * | :--- | :--- | :--- | :--- |
     * | <code>header.event</code> | string | 总是 | 事件类型：<code>task-started</code>、<code>result-generated</code>、<code>heartbeat</code>、<code>task-finished</code>、<code>task-failed</code>、<code>task-canceled</code> |
     * | <code>communication.requestId</code> | string | 已知合法请求号时 | 与本轮 <code>run-task</code> 中的 <code>requestId</code> 一致 |
     * | <code>payload.stage</code> | string | <code>task-started</code> / <code>task-failed</code> / <code>task-canceled</code> | 当前/终止阶段：<code>request</code>、<code>asr</code>、<code>agent</code> 或 <code>tts</code> |
     * | <code>payload.status</code> | string | <code>task-canceled</code> | 固定为 <code>&quot;CANCELED&quot;</code> |
     * | <code>payload.retryable</code> | boolean | <code>task-failed</code> | 是否可新建连接重试（为 <code>true</code> 时也需重连并重新签名，不支持原任务续传） |
     * | <code>payload.output.stage</code> | string | <code>result-generated</code> | 输出所属阶段：<code>asr</code>、<code>agent</code> 或 <code>tts</code> |
     * | <code>payload.output.type</code> | string | <code>agent</code> / <code>tts</code> | <code>agent</code>：<code>response</code>（完整响应，推荐）或 <code>progress</code>（过程状态栏）；<code>tts</code>：<code>sentence-begin</code>、<code>sentence-synthesis</code>、<code>sentence-end</code> |
     * | <code>payload.output.text</code> | string | <code>asr</code> 终稿 / <code>agent</code> 兼容终稿 | 最终语音识别文本或完整回答文本 |
     * | <code>payload.output.delta</code> | string | <code>agent</code> 兼容增量 | 回答文字增量片段（如已消费 <code>type=response</code>，勿重复拼接） |
     * | <code>payload.output.response</code> | object | <code>agent</code> (<code>type=response</code>) | 与 <code>Chat</code> 接口结构一致的业务响应对象（含 <code>data.messages</code> 等） |
     * | <code>payload.output.sentence</code> | object | <code>tts</code> | 句子信息：<code>index</code>（句子序号），<code>sentence-begin</code> 时含该句 <code>text</code> |
     * | <code>error</code> | object | <code>task-failed</code> | 错误详情，含 <code>code</code>、<code>message</code>、<code>requestId</code> |
     * ### 4.2 典型下行事件示例
     * <code>json // 1. 任务已受理（收到后开始上传二进制音频） {&quot;header&quot;:{&quot;event&quot;:&quot;task-started&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;}} // 2. ASR 最终识别结果 {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;text&quot;:&quot;杭州今天天气怎么样？&quot;,&quot;final&quot;:true}}} // 3. Agent 回答响应（推荐消费 type=response） {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;agent&quot;,&quot;type&quot;:&quot;response&quot;,&quot;event&quot;:&quot;message&quot;,&quot;response&quot;:{&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;,&quot;sessionId&quot;:&quot;session-001&quot;,&quot;appId&quot;:&quot;your-app&quot;,&quot;responseId&quot;:1},&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;杭州今天多云，气温 18°C。&quot;}]}}}}} // 4. TTS 句首 → 合成头（紧跟一帧 Binary 音频）→ 句末 {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-begin&quot;,&quot;sentence&quot;:{&quot;index&quot;:0,&quot;text&quot;:&quot;杭州今天多云，气温 18°C。&quot;}}}} {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-synthesis&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // [紧跟一帧 WebSocket Binary 音频数据] {&quot;header&quot;:{&quot;event&quot;:&quot;result-generated&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;output&quot;:{&quot;stage&quot;:&quot;tts&quot;,&quot;type&quot;:&quot;sentence-end&quot;,&quot;sentence&quot;:{&quot;index&quot;:0}}}} // 5. 整轮完成（随后服务端关闭连接） {&quot;header&quot;:{&quot;event&quot;:&quot;task-finished&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{}} // 6. 整轮失败 {&quot;header&quot;:{&quot;event&quot;:&quot;task-failed&quot;},&quot;communication&quot;:{&quot;requestId&quot;:&quot;voice-001&quot;},&quot;payload&quot;:{&quot;stage&quot;:&quot;asr&quot;,&quot;retryable&quot;:false},&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST_ERROR&quot;,&quot;message&quot;:&quot;未识别到有效语音&quot;,&quot;requestId&quot;:&quot;voice-001&quot;}} </code></h2>
     * <h2>5. 错误码与连接约束</h2>
     * <h3>5.1 常见错误码（<code>task-failed</code>）</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left"><code>error.code</code></th>
     * <th align="left">常见原因</th>
     * <th align="left">处理建议</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>AUTHENTICATION_ERROR</code></td>
     * <td align="left">身份校验失败</td>
     * <td align="left">核对阿里云 AK/SK 或 STS 凭据及签名后重连</td>
     * </tr>
     * <tr>
     * <td align="left"><code>INVALID_REQUEST_ERROR</code></td>
     * <td align="left">参数/帧顺序错误、音频超限或超时、未识别到有效语音、内容审核拒绝</td>
     * <td align="left">按 <code>payload.stage</code> 与 <code>error.message</code> 检查入参和音频数据</td>
     * </tr>
     * <tr>
     * <td align="left"><code>PERMISSION_ERROR</code></td>
     * <td align="left">未开通服务、未升级支持语音的套餐或无应用权限</td>
     * <td align="left">检查 <code>OpenService</code> 及 <code>ManageAgentEntitlements</code> 权益状态</td>
     * </tr>
     * <tr>
     * <td align="left"><code>QUOTA_EXCEED_ERROR</code></td>
     * <td align="left">并发、速率或配额超限</td>
     * <td align="left">降低并发速率并检查配额</td>
     * </tr>
     * <tr>
     * <td align="left"><code>SERVER_ERROR</code></td>
     * <td align="left">ASR/Agent/TTS 处理异常</td>
     * <td align="left">记录 <code>requestId</code> 与 <code>payload.stage</code>，按 <code>retryable</code> 决定是否重连重试</td>
     * </tr>
     * </tbody></table>
     * <blockquote>
     * <p>握手阶段若未返回 <code>101</code>（如 <code>401</code>/<code>403</code>/<code>429</code>/<code>5xx</code>），请检查 HTTP 响应中的错误码与 <code>x-acs-request-id</code>。</p>
     * </blockquote>
     * <h3>5.2 超时与限额默认值</h3>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">约束项</th>
     * <th align="left">默认规则</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left">握手后等待 <code>run-task</code> / <code>task-started</code> 后等待首帧音频 / 音频帧间隔 / 末帧至 <code>finish-audio</code></td>
     * <td align="left">各 10 秒</td>
     * </tr>
     * <tr>
     * <td align="left">单帧上行音频大小 / 速率</td>
     * <td align="left">最大 64 KiB / 最高 50 帧/秒</td>
     * </tr>
     * <tr>
     * <td align="left">单轮累计上行音频大小</td>
     * <td align="left">默认最大 2.4 MB（且受约 75 秒估算字节上限限制）</td>
     * </tr>
     * <tr>
     * <td align="left">单连接最长存活时间</td>
     * <td align="left">默认 300 秒</td>
     * </tr>
     * <tr>
     * <td align="left">空闲心跳</td>
     * <td align="left">约每 10 秒下发 <code>heartbeat</code> 文本帧（无需回复）；原生 WebSocket Ping 约每 20 秒（由客户端库自动回复 Pong）</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>通过 WebSocket 上传语音并接收识别文字、Agent 回复及合成音频，支持图文辅助输入、识别上下文和会话历史。接口说明包含完整握手、控制帧、音频帧、返回事件与错误处理协议。</p>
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
