// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220;

import com.aliyun.tea.*;
import com.aliyun.promotion20161220.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Promotion";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("promotion", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * @param request CheckCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckCodeResponse
     */
    public CheckCodeResponse checkCodeWithOptions(CheckCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliuid)) {
            query.put("aliuid", request.aliuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckCode"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckCodeResponse());
    }

    /**
     * @param request CheckCodeRequest
     * @return CheckCodeResponse
     */
    public CheckCodeResponse checkCode(CheckCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkCodeWithOptions(request, runtime);
    }

    /**
     * @param request ClaimCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ClaimCodeResponse
     */
    public ClaimCodeResponse claimCodeWithOptions(ClaimCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliuid)) {
            query.put("aliuid", request.aliuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.definitionCode)) {
            query.put("definitionCode", request.definitionCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ClaimCode"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ClaimCodeResponse());
    }

    /**
     * @param request ClaimCodeRequest
     * @return ClaimCodeResponse
     */
    public ClaimCodeResponse claimCode(ClaimCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.claimCodeWithOptions(request, runtime);
    }

    /**
     * @param request FindCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FindCodeResponse
     */
    public FindCodeResponse findCodeWithOptions(FindCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FindCode"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FindCodeResponse());
    }

    /**
     * @param request FindCodeRequest
     * @return FindCodeResponse
     */
    public FindCodeResponse findCode(FindCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.findCodeWithOptions(request, runtime);
    }

    /**
     * @param request FindLatestUserCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FindLatestUserCodeResponse
     */
    public FindLatestUserCodeResponse findLatestUserCodeWithOptions(FindLatestUserCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliuid)) {
            query.put("aliuid", request.aliuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.definitionCode)) {
            query.put("definitionCode", request.definitionCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FindLatestUserCode"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FindLatestUserCodeResponse());
    }

    /**
     * @param request FindLatestUserCodeRequest
     * @return FindLatestUserCodeResponse
     */
    public FindLatestUserCodeResponse findLatestUserCode(FindLatestUserCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.findLatestUserCodeWithOptions(request, runtime);
    }

    /**
     * @param request GetClickDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetClickDetailResponse
     */
    public GetClickDetailResponse getClickDetailWithOptions(GetClickDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needToDecrypt)) {
            query.put("needToDecrypt", request.needToDecrypt);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetClickDetail"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetClickDetailResponse());
    }

    /**
     * @param request GetClickDetailRequest
     * @return GetClickDetailResponse
     */
    public GetClickDetailResponse getClickDetail(GetClickDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getClickDetailWithOptions(request, runtime);
    }

    /**
     * @param request GetPromotionClickDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPromotionClickDetailResponse
     */
    public GetPromotionClickDetailResponse getPromotionClickDetailWithOptions(GetPromotionClickDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needToDecrypt)) {
            query.put("needToDecrypt", request.needToDecrypt);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPromotionClickDetail"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPromotionClickDetailResponse());
    }

    /**
     * @param request GetPromotionClickDetailRequest
     * @return GetPromotionClickDetailResponse
     */
    public GetPromotionClickDetailResponse getPromotionClickDetail(GetPromotionClickDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getPromotionClickDetailWithOptions(request, runtime);
    }

    /**
     * @param request SaveCodeCommonUseLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SaveCodeCommonUseLogResponse
     */
    public SaveCodeCommonUseLogResponse saveCodeCommonUseLogWithOptions(SaveCodeCommonUseLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.codeId)) {
            query.put("codeId", request.codeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memo)) {
            query.put("memo", request.memo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usedAliyunId)) {
            query.put("usedAliyunId", request.usedAliyunId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usedScene)) {
            query.put("usedScene", request.usedScene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usedTime)) {
            query.put("usedTime", request.usedTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SaveCodeCommonUseLog"),
            new TeaPair("version", "2016-12-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SaveCodeCommonUseLogResponse());
    }

    /**
     * @param request SaveCodeCommonUseLogRequest
     * @return SaveCodeCommonUseLogResponse
     */
    public SaveCodeCommonUseLogResponse saveCodeCommonUseLog(SaveCodeCommonUseLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.saveCodeCommonUseLogWithOptions(request, runtime);
    }
}
