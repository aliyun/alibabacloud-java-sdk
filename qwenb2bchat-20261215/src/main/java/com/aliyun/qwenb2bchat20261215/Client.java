// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261215;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bchat20261215.models.*;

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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "Chat"),
            new TeaPair("version", "2026-12-15"),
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
     * <h1>ManageAgentEntitlements 管理联网 Agent 权益\n\n用于查询当前联网 Agent 服务的开通状态与生效版本，或对已生效的服务进行版本升级 / 降级。\n\n请先调用联网 Agent 的 <code>OpenService</code> 开通服务。本接口仅使用阿里云 OpenAPI 鉴权。使用阿里云 AccessKey 或 STS 临时凭据按 ACS3 协议签名，无需另行计算业务签名。\n\n## 1. 接口基本信息\n\n| 项目 | 内容 |\n| --- | --- |\n| 产品 / Action / Version | <code>QwenB2BChat</code> / <code>ManageAgentEntitlements</code> / <code>2026-12-15</code> |\n| 方法与路径 | <code>POST /v1/api/agent/entitlements</code>（HTTPS，UTF-8 JSON 正文，不带 query 参数） |\n| POP 服务域名（Endpoint） | <code>qwenb2bchat.cn-zhangjiakou.aliyuncs.com</code> |\n| 完整请求地址 | <code>https://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/agent/entitlements</code> |\n| RAM Action | <code>qwenb2bchat:ManageAgentEntitlements</code> |\n\n### 版本权益说明\n\n版本由低到高依次为：<code>BASIC</code>（基础版）→ <code>FLAGSHIP</code>（旗舰版）→ <code>PROFESSIONAL</code>（专业版）。升降级时可直接指定任意符合方向的目标版本（例如从 <code>BASIC</code> 直接升至 <code>PROFESSIONAL</code>）。\n\n| 版本代码 | 名称 | 核心能力范围 |\n| --- | --- | --- |\n| <code>BASIC</code> | 基础版 | 支持纯文本联网问答，可进行多轮对话。回答可包含 Markdown 列表和表格。 |\n| <code>FLAGSHIP</code> | 旗舰版 | 包含基础版全部能力，并支持图片输入和输出、深度思考及实时语音交互（<code>StreamVoice</code>）。 |\n| <code>PROFESSIONAL</code> | 专业版 | 包含旗舰版全部能力，并支持在对话中使用医疗问答和学习辅导能力。 |\n\n专业版用户可直接在 <code>Chat</code> 中提问，无需指定 Agent。若要指定学习 Agent（<code>study_qa</code>），须另获相应授权。若要指定医疗问答或解读体检报告，请开通千问健康并调用 <code>MedicalAgentChat</code>。\n\n## 2. 请求说明\n\n### 2.1 请求头\n\n- <code>Content-Type</code> 必填，固定为 <code>application/json</code>。使用阿里云 SDK 时，由 SDK 生成阿里云鉴权头。\n\n### 2.2 请求正文\n\n&gt; <strong>请求字段</strong>　请按操作类型选择字段，多余字段或 <code>null</code> 会导致请求失败。\n&gt; - <code>action: &quot;QUERY&quot;</code> 时，请求正文<strong>只包含 <code>action</code></strong>（即 <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>），必须<strong>省略</strong> <code>edition</code> 和 <code>operationId</code>，不能传 <code>null</code> 或空串，否则返回 <code>400 INVALID_REQUEST</code>。\n&gt; - <code>action: &quot;UPGRADE&quot;</code> 或 <code>&quot;DOWNGRADE&quot;</code> 时，必须同时传入 <code>action</code>、<code>edition</code>、<code>operationId</code> 3 个字段，不可省略或附加其他字段。\n\n| 字段 | 类型 | 必填 | 默认值 | 说明 |\n| --- | --- | --- | --- | --- |\n| <code>action</code> | string | 是 | 无 | 操作类型：<code>QUERY</code>（查询）、<code>UPGRADE</code>（升级）、<code>DOWNGRADE</code>（降级）。 |\n| <code>edition</code> | string | 升降级时必填；<code>QUERY</code> 时须省略 | 无 | 目标版本：<code>BASIC</code>、<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code>。 |\n| <code>operationId</code> | string | 升降级时必填；<code>QUERY</code> 时须省略 | 无 | 幂等操作标识，匹配 <code>^[A-Za-z0-9._-]{1,64}$</code>。同一次版本变更重试时复用原值；相同 <code>operationId</code> 修改目标参数返回 <code>409 CONFLICT</code>。 |\n\n## 3. 响应说明\n\n成功响应返回 HTTP 200，包含 <code>status</code>、<code>edition</code>、<code>effective</code> 三个字段（不含 <code>error</code>）；失败时返回非 2xx HTTP 状态码及 <code>error</code> 对象。\n\n| 字段 | 类型 | 说明 |\n| --- | --- | --- |\n| <code>status</code> | string | 当前权益状态：<code>NOT_OPENED</code>（未开通）、<code>OPENING</code>（开通中）、<code>ORDER_UNKNOWN</code>（创单待确认）、<code>REJECTED</code>（开通被拒）、<code>ACTIVE</code>（已生效）、<code>INACTIVE</code>（暂不可用，如停服/未激活）、<code>CLOSED</code>（已关停）。 |\n| <code>edition</code> | string | 当前版本为 <code>BASIC</code>、<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code>。没有生效版本时为 <code>NONE</code>。 |\n| <code>effective</code> | boolean | 当前权益是否可用（仅当 <code>status == &quot;ACTIVE&quot;</code> 且 <code>edition != &quot;NONE&quot;</code> 时为 <code>true</code>）。 |\n| <code>error</code> | object | 仅失败时返回。读取 <code>code</code>、<code>message</code> 和 <code>requestId</code>，其中 <code>request_id</code> 与 <code>requestId</code> 值相同。 |\n\n## 4. 错误码说明\n\n| HTTP 状态 | 错误码 | 说明与处理建议 |\n| --- | --- | --- |\n| 400 | <code>INVALID_REQUEST</code> | JSON 格式非法、<code>QUERY</code> 误传 <code>edition</code>/<code>operationId</code>（含 <code>null</code>）、升降级缺少必填项或带 query 参数。 |\n| 401、503 | <code>NANTIANMEN_ORIGIN_UNVERIFIED</code> | 确认使用本接口的完整请求地址。若仍失败，请保留请求 ID 联系服务支持。 |\n| 403 | <code>TENANT_DISABLED</code> | 服务当前已停用，请联系服务支持。 |\n| 403 | <code>NANTIANMEN_ACCOUNT_UNVERIFIED</code> | 未找到当前账号对应的有效开通绑定记录，请先确认已完成 <code>OpenService</code> 开通。 |\n| 409 | <code>CONFLICT</code> | 变更方向与当前版本冲突（如当前已是 <code>PROFESSIONAL</code> 仍请求 <code>UPGRADE</code>）、同一 <code>operationId</code> 参数不一致，或当前套餐来源不支持自助变更版本。 |\n| 409 | <code>NANTIANMEN_ACTIVE_INSTANCE_REQUIRED</code> | 升降级要求服务已处于 <code>ACTIVE</code> 生效状态（待生效、停服或释放状态均不可变更版本）。 |\n| 409 | <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code> | 订单与当前账号的归属关系不一致，请联系服务支持处理。 |\n| 413 | <code>PAYLOAD_TOO_LARGE</code> | 请精简请求正文，查询时只需发送 <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>。 |\n| 415 | <code>UNSUPPORTED_MEDIA_TYPE</code> | <code>Content-Type</code> 必须为 <code>application/json</code>。 |\n| 503 | <code>NANTIANMEN_ORDER_UNAVAILABLE</code> | 暂时无法确认订单状态。请稍后查询，勿连续提交申请。 |\n| 503 | <code>NANTIANMEN_OPEN_UNAVAILABLE</code> | 服务暂不可用或并发繁忙，请稍后重试。 |\n\n请保留响应中的业务请求号和响应头 <code>x-acs-request-id</code>。以下是 HTTP 400 的失败示例。\n\n<code>json\n{&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST&quot;,&quot;message&quot;:&quot;service activation failed&quot;,&quot;request_id&quot;:&quot;entitlement-001&quot;,&quot;requestId&quot;:&quot;entitlement-001&quot;}}\n</code>\n\n## 5. 请求与响应示例\n\n### 5.1 查询当前权益\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;QUERY&quot;}\n</code>\n\n成功响应（HTTP 200，基础版已生效）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.2 升级至专业版\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-20261201-001&quot;}\n</code>\n\n成功响应（HTTP 200）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.3 降级至基础版\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-20261201-001&quot;}\n</code>\n\n成功响应（HTTP 200）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.4 完整 Python 3 ACS3 签名调用示例\n\n将阿里云凭据设为 <code>POP_ACCESS_KEY_ID</code> 和 <code>POP_ACCESS_KEY_SECRET</code>，使用 STS 时另设 <code>POP_SECURITY_TOKEN</code>。默认执行 <code>QUERY</code>。升级时设置 <code>ACTION=UPGRADE</code>，降级时设置 <code>ACTION=DOWNGRADE</code>。变更版本时还需设置目标版本 <code>EDITION</code> 和唯一的 <code>OPERATION_ID</code>。同一次操作重试必须沿用原操作号，新的变更使用新操作号。\n\n<code>python\nimport datetime, hashlib, hmac, http.client, json, os, secrets, time\n\ndef sha(data: bytes) -&gt; str:\n    return hashlib.sha256(data).hexdigest()\n\ndef mac(secret: str, value: str) -&gt; str:\n    return hmac.new(secret.encode(&quot;utf-8&quot;), value.encode(&quot;utf-8&quot;), hashlib.sha256).hexdigest()\n\nhost = &quot;qwenb2bchat.cn-zhangjiakou.aliyuncs.com&quot;\npath = &quot;/v1/api/agent/entitlements&quot;\naction = os.environ.get(&quot;ACTION&quot;, &quot;QUERY&quot;).upper()\n\nbody = {&quot;action&quot;: action}\nif action in (&quot;UPGRADE&quot;, &quot;DOWNGRADE&quot;):\n    body[&quot;edition&quot;] = os.environ[&quot;EDITION&quot;]\n    body[&quot;operationId&quot;] = os.environ[&quot;OPERATION_ID&quot;]  # 同一操作重试时复用\n\n# 使用同一份 UTF-8 字节计算阿里云请求摘要并发送请求。\npayload = json.dumps(body, ensure_ascii=False, separators=(&quot;,&quot;, &quot;:&quot;)).encode(&quot;utf-8&quot;)\npayload_hash = sha(payload)\n\nheaders = {\n    &quot;host&quot;: host,\n    &quot;content-type&quot;: &quot;application/json&quot;,\n    &quot;x-acs-action&quot;: &quot;ManageAgentEntitlements&quot;,\n    &quot;x-acs-version&quot;: &quot;2026-12-15&quot;,\n    &quot;x-acs-date&quot;: datetime.datetime.now(datetime.timezone.utc).strftime(&quot;%Y-%m-%dT%H:%M:%SZ&quot;),\n    &quot;x-acs-signature-nonce&quot;: secrets.token_hex(16),\n    &quot;x-acs-content-sha256&quot;: payload_hash,\n}\nif os.environ.get(&quot;POP_SECURITY_TOKEN&quot;):\n    headers[&quot;x-acs-security-token&quot;] = os.environ[&quot;POP_SECURITY_TOKEN&quot;]\n\nsigned_names = sorted(k for k in headers if k in (&quot;host&quot;, &quot;content-type&quot;) or k.startswith(&quot;x-acs-&quot;))\ncanonical_headers = &quot;&quot;.join(k + &quot;:&quot; + headers[k].strip() + &quot;\\n&quot; for k in signed_names)\nsigned_headers = &quot;;&quot;.join(signed_names)\ncanonical_request = &quot;\\n&quot;.join((&quot;POST&quot;, path, &quot;&quot;, canonical_headers, signed_headers, payload_hash))\npop_sig = mac(os.environ[&quot;POP_ACCESS_KEY_SECRET&quot;], &quot;ACS3-HMAC-SHA256\\n&quot; + sha(canonical_request.encode(&quot;utf-8&quot;)))\nheaders[&quot;Authorization&quot;] = (\n    &quot;ACS3-HMAC-SHA256 Credential=&quot; + os.environ[&quot;POP_ACCESS_KEY_ID&quot;]\n    + &quot;,SignedHeaders=&quot; + signed_headers + &quot;,Signature=&quot; + pop_sig\n)\n\nconn = http.client.HTTPSConnection(host, timeout=30)\ntry:\n    conn.request(&quot;POST&quot;, path, body=payload, headers=headers)\n    resp = conn.getresponse()\n    print(&quot;HTTP&quot;, resp.status, &quot;POP RequestId:&quot;, resp.getheader(&quot;x-acs-request-id&quot;))\n    print(resp.read().decode(&quot;utf-8&quot;))\nfinally:\n    conn.close()\n</code></h1>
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
            new TeaPair("version", "2026-12-15"),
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
     * <h1>ManageAgentEntitlements 管理联网 Agent 权益\n\n用于查询当前联网 Agent 服务的开通状态与生效版本，或对已生效的服务进行版本升级 / 降级。\n\n请先调用联网 Agent 的 <code>OpenService</code> 开通服务。本接口仅使用阿里云 OpenAPI 鉴权。使用阿里云 AccessKey 或 STS 临时凭据按 ACS3 协议签名，无需另行计算业务签名。\n\n## 1. 接口基本信息\n\n| 项目 | 内容 |\n| --- | --- |\n| 产品 / Action / Version | <code>QwenB2BChat</code> / <code>ManageAgentEntitlements</code> / <code>2026-12-15</code> |\n| 方法与路径 | <code>POST /v1/api/agent/entitlements</code>（HTTPS，UTF-8 JSON 正文，不带 query 参数） |\n| POP 服务域名（Endpoint） | <code>qwenb2bchat.cn-zhangjiakou.aliyuncs.com</code> |\n| 完整请求地址 | <code>https://qwenb2bchat.cn-zhangjiakou.aliyuncs.com/v1/api/agent/entitlements</code> |\n| RAM Action | <code>qwenb2bchat:ManageAgentEntitlements</code> |\n\n### 版本权益说明\n\n版本由低到高依次为：<code>BASIC</code>（基础版）→ <code>FLAGSHIP</code>（旗舰版）→ <code>PROFESSIONAL</code>（专业版）。升降级时可直接指定任意符合方向的目标版本（例如从 <code>BASIC</code> 直接升至 <code>PROFESSIONAL</code>）。\n\n| 版本代码 | 名称 | 核心能力范围 |\n| --- | --- | --- |\n| <code>BASIC</code> | 基础版 | 支持纯文本联网问答，可进行多轮对话。回答可包含 Markdown 列表和表格。 |\n| <code>FLAGSHIP</code> | 旗舰版 | 包含基础版全部能力，并支持图片输入和输出、深度思考及实时语音交互（<code>StreamVoice</code>）。 |\n| <code>PROFESSIONAL</code> | 专业版 | 包含旗舰版全部能力，并支持在对话中使用医疗问答和学习辅导能力。 |\n\n专业版用户可直接在 <code>Chat</code> 中提问，无需指定 Agent。若要指定学习 Agent（<code>study_qa</code>），须另获相应授权。若要指定医疗问答或解读体检报告，请开通千问健康并调用 <code>MedicalAgentChat</code>。\n\n## 2. 请求说明\n\n### 2.1 请求头\n\n- <code>Content-Type</code> 必填，固定为 <code>application/json</code>。使用阿里云 SDK 时，由 SDK 生成阿里云鉴权头。\n\n### 2.2 请求正文\n\n&gt; <strong>请求字段</strong>　请按操作类型选择字段，多余字段或 <code>null</code> 会导致请求失败。\n&gt; - <code>action: &quot;QUERY&quot;</code> 时，请求正文<strong>只包含 <code>action</code></strong>（即 <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>），必须<strong>省略</strong> <code>edition</code> 和 <code>operationId</code>，不能传 <code>null</code> 或空串，否则返回 <code>400 INVALID_REQUEST</code>。\n&gt; - <code>action: &quot;UPGRADE&quot;</code> 或 <code>&quot;DOWNGRADE&quot;</code> 时，必须同时传入 <code>action</code>、<code>edition</code>、<code>operationId</code> 3 个字段，不可省略或附加其他字段。\n\n| 字段 | 类型 | 必填 | 默认值 | 说明 |\n| --- | --- | --- | --- | --- |\n| <code>action</code> | string | 是 | 无 | 操作类型：<code>QUERY</code>（查询）、<code>UPGRADE</code>（升级）、<code>DOWNGRADE</code>（降级）。 |\n| <code>edition</code> | string | 升降级时必填；<code>QUERY</code> 时须省略 | 无 | 目标版本：<code>BASIC</code>、<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code>。 |\n| <code>operationId</code> | string | 升降级时必填；<code>QUERY</code> 时须省略 | 无 | 幂等操作标识，匹配 <code>^[A-Za-z0-9._-]{1,64}$</code>。同一次版本变更重试时复用原值；相同 <code>operationId</code> 修改目标参数返回 <code>409 CONFLICT</code>。 |\n\n## 3. 响应说明\n\n成功响应返回 HTTP 200，包含 <code>status</code>、<code>edition</code>、<code>effective</code> 三个字段（不含 <code>error</code>）；失败时返回非 2xx HTTP 状态码及 <code>error</code> 对象。\n\n| 字段 | 类型 | 说明 |\n| --- | --- | --- |\n| <code>status</code> | string | 当前权益状态：<code>NOT_OPENED</code>（未开通）、<code>OPENING</code>（开通中）、<code>ORDER_UNKNOWN</code>（创单待确认）、<code>REJECTED</code>（开通被拒）、<code>ACTIVE</code>（已生效）、<code>INACTIVE</code>（暂不可用，如停服/未激活）、<code>CLOSED</code>（已关停）。 |\n| <code>edition</code> | string | 当前版本为 <code>BASIC</code>、<code>FLAGSHIP</code> 或 <code>PROFESSIONAL</code>。没有生效版本时为 <code>NONE</code>。 |\n| <code>effective</code> | boolean | 当前权益是否可用（仅当 <code>status == &quot;ACTIVE&quot;</code> 且 <code>edition != &quot;NONE&quot;</code> 时为 <code>true</code>）。 |\n| <code>error</code> | object | 仅失败时返回。读取 <code>code</code>、<code>message</code> 和 <code>requestId</code>，其中 <code>request_id</code> 与 <code>requestId</code> 值相同。 |\n\n## 4. 错误码说明\n\n| HTTP 状态 | 错误码 | 说明与处理建议 |\n| --- | --- | --- |\n| 400 | <code>INVALID_REQUEST</code> | JSON 格式非法、<code>QUERY</code> 误传 <code>edition</code>/<code>operationId</code>（含 <code>null</code>）、升降级缺少必填项或带 query 参数。 |\n| 401、503 | <code>NANTIANMEN_ORIGIN_UNVERIFIED</code> | 确认使用本接口的完整请求地址。若仍失败，请保留请求 ID 联系服务支持。 |\n| 403 | <code>TENANT_DISABLED</code> | 服务当前已停用，请联系服务支持。 |\n| 403 | <code>NANTIANMEN_ACCOUNT_UNVERIFIED</code> | 未找到当前账号对应的有效开通绑定记录，请先确认已完成 <code>OpenService</code> 开通。 |\n| 409 | <code>CONFLICT</code> | 变更方向与当前版本冲突（如当前已是 <code>PROFESSIONAL</code> 仍请求 <code>UPGRADE</code>）、同一 <code>operationId</code> 参数不一致，或当前套餐来源不支持自助变更版本。 |\n| 409 | <code>NANTIANMEN_ACTIVE_INSTANCE_REQUIRED</code> | 升降级要求服务已处于 <code>ACTIVE</code> 生效状态（待生效、停服或释放状态均不可变更版本）。 |\n| 409 | <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code> | 订单与当前账号的归属关系不一致，请联系服务支持处理。 |\n| 413 | <code>PAYLOAD_TOO_LARGE</code> | 请精简请求正文，查询时只需发送 <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>。 |\n| 415 | <code>UNSUPPORTED_MEDIA_TYPE</code> | <code>Content-Type</code> 必须为 <code>application/json</code>。 |\n| 503 | <code>NANTIANMEN_ORDER_UNAVAILABLE</code> | 暂时无法确认订单状态。请稍后查询，勿连续提交申请。 |\n| 503 | <code>NANTIANMEN_OPEN_UNAVAILABLE</code> | 服务暂不可用或并发繁忙，请稍后重试。 |\n\n请保留响应中的业务请求号和响应头 <code>x-acs-request-id</code>。以下是 HTTP 400 的失败示例。\n\n<code>json\n{&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST&quot;,&quot;message&quot;:&quot;service activation failed&quot;,&quot;request_id&quot;:&quot;entitlement-001&quot;,&quot;requestId&quot;:&quot;entitlement-001&quot;}}\n</code>\n\n## 5. 请求与响应示例\n\n### 5.1 查询当前权益\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;QUERY&quot;}\n</code>\n\n成功响应（HTTP 200，基础版已生效）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.2 升级至专业版\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-20261201-001&quot;}\n</code>\n\n成功响应（HTTP 200）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.3 降级至基础版\n\n请求正文：\n\n<code>json\n{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-20261201-001&quot;}\n</code>\n\n成功响应（HTTP 200）：\n\n<code>json\n{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}\n</code>\n\n### 5.4 完整 Python 3 ACS3 签名调用示例\n\n将阿里云凭据设为 <code>POP_ACCESS_KEY_ID</code> 和 <code>POP_ACCESS_KEY_SECRET</code>，使用 STS 时另设 <code>POP_SECURITY_TOKEN</code>。默认执行 <code>QUERY</code>。升级时设置 <code>ACTION=UPGRADE</code>，降级时设置 <code>ACTION=DOWNGRADE</code>。变更版本时还需设置目标版本 <code>EDITION</code> 和唯一的 <code>OPERATION_ID</code>。同一次操作重试必须沿用原操作号，新的变更使用新操作号。\n\n<code>python\nimport datetime, hashlib, hmac, http.client, json, os, secrets, time\n\ndef sha(data: bytes) -&gt; str:\n    return hashlib.sha256(data).hexdigest()\n\ndef mac(secret: str, value: str) -&gt; str:\n    return hmac.new(secret.encode(&quot;utf-8&quot;), value.encode(&quot;utf-8&quot;), hashlib.sha256).hexdigest()\n\nhost = &quot;qwenb2bchat.cn-zhangjiakou.aliyuncs.com&quot;\npath = &quot;/v1/api/agent/entitlements&quot;\naction = os.environ.get(&quot;ACTION&quot;, &quot;QUERY&quot;).upper()\n\nbody = {&quot;action&quot;: action}\nif action in (&quot;UPGRADE&quot;, &quot;DOWNGRADE&quot;):\n    body[&quot;edition&quot;] = os.environ[&quot;EDITION&quot;]\n    body[&quot;operationId&quot;] = os.environ[&quot;OPERATION_ID&quot;]  # 同一操作重试时复用\n\n# 使用同一份 UTF-8 字节计算阿里云请求摘要并发送请求。\npayload = json.dumps(body, ensure_ascii=False, separators=(&quot;,&quot;, &quot;:&quot;)).encode(&quot;utf-8&quot;)\npayload_hash = sha(payload)\n\nheaders = {\n    &quot;host&quot;: host,\n    &quot;content-type&quot;: &quot;application/json&quot;,\n    &quot;x-acs-action&quot;: &quot;ManageAgentEntitlements&quot;,\n    &quot;x-acs-version&quot;: &quot;2026-12-15&quot;,\n    &quot;x-acs-date&quot;: datetime.datetime.now(datetime.timezone.utc).strftime(&quot;%Y-%m-%dT%H:%M:%SZ&quot;),\n    &quot;x-acs-signature-nonce&quot;: secrets.token_hex(16),\n    &quot;x-acs-content-sha256&quot;: payload_hash,\n}\nif os.environ.get(&quot;POP_SECURITY_TOKEN&quot;):\n    headers[&quot;x-acs-security-token&quot;] = os.environ[&quot;POP_SECURITY_TOKEN&quot;]\n\nsigned_names = sorted(k for k in headers if k in (&quot;host&quot;, &quot;content-type&quot;) or k.startswith(&quot;x-acs-&quot;))\ncanonical_headers = &quot;&quot;.join(k + &quot;:&quot; + headers[k].strip() + &quot;\\n&quot; for k in signed_names)\nsigned_headers = &quot;;&quot;.join(signed_names)\ncanonical_request = &quot;\\n&quot;.join((&quot;POST&quot;, path, &quot;&quot;, canonical_headers, signed_headers, payload_hash))\npop_sig = mac(os.environ[&quot;POP_ACCESS_KEY_SECRET&quot;], &quot;ACS3-HMAC-SHA256\\n&quot; + sha(canonical_request.encode(&quot;utf-8&quot;)))\nheaders[&quot;Authorization&quot;] = (\n    &quot;ACS3-HMAC-SHA256 Credential=&quot; + os.environ[&quot;POP_ACCESS_KEY_ID&quot;]\n    + &quot;,SignedHeaders=&quot; + signed_headers + &quot;,Signature=&quot; + pop_sig\n)\n\nconn = http.client.HTTPSConnection(host, timeout=30)\ntry:\n    conn.request(&quot;POST&quot;, path, body=payload, headers=headers)\n    resp = conn.getresponse()\n    print(&quot;HTTP&quot;, resp.status, &quot;POP RequestId:&quot;, resp.getheader(&quot;x-acs-request-id&quot;))\n    print(resp.read().decode(&quot;utf-8&quot;))\nfinally:\n    conn.close()\n</code></h1>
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
     * <b>summary</b> : 
     * <p>为当前阿里云主账号申请开通联网 Agent服务。</p>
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
            new TeaPair("version", "2026-12-15"),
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
     * <p>为当前阿里云主账号申请开通联网 Agent服务。</p>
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
            new TeaPair("version", "2026-12-15"),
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
