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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口面向千问健康 Agent，支持医疗健康问答及体检报告解读，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>直达医疗 Agent</strong>：<code>params.directAgent</code> 必填，支持 <code>med_qa</code>（医疗问答）以及已授权账号下的 <code>medical_report</code>（体检报告解读，支持图片/PDF 输入）。</li>
     * <li><strong>流式与深度思考</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>params.deepthink</code> 控制深度思考。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>向千问医疗 Agent 提问并获取回答</p>
     * 
     * @param request MedicalAgentChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalAgentChatResponse
     */
    public MedicalAgentChatResponse medicalAgentChatWithOptions(MedicalAgentChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口面向千问健康 Agent，支持医疗健康问答及体检报告解读，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>直达医疗 Agent</strong>：<code>params.directAgent</code> 必填，支持 <code>med_qa</code>（医疗问答）以及已授权账号下的 <code>medical_report</code>（体检报告解读，支持图片/PDF 输入）。</li>
     * <li><strong>流式与深度思考</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>params.deepthink</code> 控制深度思考。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>向千问医疗 Agent 提问并获取回答</p>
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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口用于直接调用千问健康医疗大模型进行文本或图文推理，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>模型选择</strong>：<code>params.modelName</code> 必填，请传入已授权的精确模型名（例如 <code>med_qwen4-vl-125</code>、<code>qwen3-vl-32-fec7xzpvec</code>），字段需严格使用小驼峰命名。</li>
     * <li><strong>流式与多模态</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>data.messages[].content</code> 支持纯文本或图文内容块（HTTPS URL / Base64 图片）。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>指定医疗模型进行推理</p>
     * 
     * @param request MedicalModelInferenceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalModelInferenceResponse
     */
    public MedicalModelInferenceResponse medicalModelInferenceWithOptions(MedicalModelInferenceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口用于直接调用千问健康医疗大模型进行文本或图文推理，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>模型选择</strong>：<code>params.modelName</code> 必填，请传入已授权的精确模型名（例如 <code>med_qwen4-vl-125</code>、<code>qwen3-vl-32-fec7xzpvec</code>），字段需严格使用小驼峰命名。</li>
     * <li><strong>流式与多模态</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>data.messages[].content</code> 支持纯文本或图文内容块（HTTPS URL / Base64 图片）。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>指定医疗模型进行推理</p>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于为当前阿里云主账号申请开通千问健康服务。</li>
     * <li>仅需使用阿里云 OpenAPI 鉴权（<code>qwenb2bmed:OpenService</code>），支持阿里云主账号或 RAM 用户调用（<strong>不支持 STS 临时角色</strong>），无需额外业务凭据。</li>
     * <li>发送空正文的 HTTPS POST 请求（或仅传空 JSON 对象 <code>{}</code>），无需传入业务参数；<strong>调用即提交开通申请</strong>。</li>
     * <li>返回 <code>OPENING</code> 表示已受理，<code>ACTIVE</code> / <code>ALREADY_OPENED</code> 表示已开通。</li>
     * </ul>
     * <h2>常见业务错误</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>：请保持请求正文留空或 <code>{}</code>，勿传多余字段。</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>：请使用主账号或获授权 RAM 用户，勿使用 STS 临时角色。</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>：当前账号或订单存在归属冲突，请提供请求号联系支持。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>为当前阿里云主账号申请开通千问健康服务。</p>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于为当前阿里云主账号申请开通千问健康服务。</li>
     * <li>仅需使用阿里云 OpenAPI 鉴权（<code>qwenb2bmed:OpenService</code>），支持阿里云主账号或 RAM 用户调用（<strong>不支持 STS 临时角色</strong>），无需额外业务凭据。</li>
     * <li>发送空正文的 HTTPS POST 请求（或仅传空 JSON 对象 <code>{}</code>），无需传入业务参数；<strong>调用即提交开通申请</strong>。</li>
     * <li>返回 <code>OPENING</code> 表示已受理，<code>ACTIVE</code> / <code>ALREADY_OPENED</code> 表示已开通。</li>
     * </ul>
     * <h2>常见业务错误</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>：请保持请求正文留空或 <code>{}</code>，勿传多余字段。</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>：请使用主账号或获授权 RAM 用户，勿使用 STS 临时角色。</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>：当前账号或订单存在归属冲突，请提供请求号联系支持。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>为当前阿里云主账号申请开通千问健康服务。</p>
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
