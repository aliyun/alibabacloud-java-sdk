// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.captcha20230305;

import com.aliyun.tea.*;
import com.aliyun.captcha20230305.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "captcha";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("captcha", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Verifies a CAPTCHA. This operation is deprecated. Use VerifyIntelligentCaptcha instead.</p>
     * 
     * @param request VerifyCaptchaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyCaptchaResponse
     */
    public VerifyCaptchaResponse verifyCaptchaWithOptions(VerifyCaptchaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.captchaVerifyParam)) {
            query.put("CaptchaVerifyParam", request.captchaVerifyParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyCaptcha"),
            new TeaPair("version", "2023-03-05"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyCaptchaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Verifies a CAPTCHA. This operation is deprecated. Use VerifyIntelligentCaptcha instead.</p>
     * 
     * @param request VerifyCaptchaRequest
     * @return VerifyCaptchaResponse
     */
    public VerifyCaptchaResponse verifyCaptcha(VerifyCaptchaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyCaptchaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Intelligently verifies a CAPTCHA.</p>
     * 
     * @param request VerifyIntelligentCaptchaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyIntelligentCaptchaResponse
     */
    public VerifyIntelligentCaptchaResponse verifyIntelligentCaptchaWithOptions(VerifyIntelligentCaptchaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.captchaVerifyParam)) {
            body.put("CaptchaVerifyParam", request.captchaVerifyParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneId)) {
            body.put("SceneId", request.sceneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyIntelligentCaptcha"),
            new TeaPair("version", "2023-03-05"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyIntelligentCaptchaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Intelligently verifies a CAPTCHA.</p>
     * 
     * @param request VerifyIntelligentCaptchaRequest
     * @return VerifyIntelligentCaptchaResponse
     */
    public VerifyIntelligentCaptchaResponse verifyIntelligentCaptcha(VerifyIntelligentCaptchaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyIntelligentCaptchaWithOptions(request, runtime);
    }
}
