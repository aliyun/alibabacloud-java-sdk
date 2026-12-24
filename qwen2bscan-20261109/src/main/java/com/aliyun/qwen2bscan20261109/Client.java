// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109;

import com.aliyun.tea.*;
import com.aliyun.qwen2bscan20261109.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Qwen2BScan";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("qwen2bscan", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Qwen2BScan 服务开通：按签名主账号免开通实例，返回实例与订单信息，不执行识别</p>
     * 
     * @param request OpenQwenScanServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenQwenScanServiceResponse
     */
    public OpenQwenScanServiceResponse openQwenScanServiceWithOptions(OpenQwenScanServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenQwenScanService"),
            new TeaPair("version", "2026-11-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/qwenscan/open"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenQwenScanServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Qwen2BScan 服务开通：按签名主账号免开通实例，返回实例与订单信息，不执行识别</p>
     * 
     * @param request OpenQwenScanServiceRequest
     * @return OpenQwenScanServiceResponse
     */
    public OpenQwenScanServiceResponse openQwenScanService(OpenQwenScanServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.openQwenScanServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>千问文档大模型</p>
     * 
     * @param request QwenScanDocRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QwenScanDocResponse
     */
    public QwenScanDocResponse qwenScanDocWithOptions(QwenScanDocRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataBase64)) {
            body.put("dataBase64", request.dataBase64);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataType)) {
            body.put("dataType", request.dataType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataUrl)) {
            body.put("dataUrl", request.dataUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputConfigs)) {
            body.put("inputConfigs", request.inputConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceOption)) {
            body.put("serviceOption", request.serviceOption);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QwenScanDoc"),
            new TeaPair("version", "2026-11-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/qwenscan/doc"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QwenScanDocResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>千问文档大模型</p>
     * 
     * @param request QwenScanDocRequest
     * @return QwenScanDocResponse
     */
    public QwenScanDocResponse qwenScanDoc(QwenScanDocRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.qwenScanDocWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>千问AI套件智能扫描</p>
     * 
     * @param request QwenScanOcrRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QwenScanOcrResponse
     */
    public QwenScanOcrResponse qwenScanOcrWithOptions(QwenScanOcrRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataBase64)) {
            body.put("dataBase64", request.dataBase64);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataType)) {
            body.put("dataType", request.dataType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataUrl)) {
            body.put("dataUrl", request.dataUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputConfigs)) {
            body.put("inputConfigs", request.inputConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceOption)) {
            body.put("serviceOption", request.serviceOption);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QwenScanOcr"),
            new TeaPair("version", "2026-11-09"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/qwenscan/ocr"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QwenScanOcrResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>千问AI套件智能扫描</p>
     * 
     * @param request QwenScanOcrRequest
     * @return QwenScanOcrResponse
     */
    public QwenScanOcrResponse qwenScanOcr(QwenScanOcrRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.qwenScanOcrWithOptions(request, headers, runtime);
    }
}
