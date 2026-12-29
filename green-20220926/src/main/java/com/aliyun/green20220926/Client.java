// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926;

import com.aliyun.tea.*;
import com.aliyun.green20220926.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Green";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-northeast-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-south-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("cn-chengdu", "green.aliyuncs.com"),
            new TeaPair("cn-hongkong", "green.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "green.aliyuncs.com"),
            new TeaPair("cn-qingdao", "green.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "green.aliyuncs.com"),
            new TeaPair("eu-central-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("eu-west-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("me-east-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("us-east-1", "green.ap-southeast-1.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "green.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "green.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "green.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "green.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "green-cip.cn-shenzhen.aliyuncs.com"),
            new TeaPair("cn-beijing", "green-cip.cn-beijing.aliyuncs.com"),
            new TeaPair("cn-shanghai", "green-cip.cn-shanghai.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "green-cip.ap-southeast-1.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "green-cip.cn-hangzhou.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("green", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Adds fallback answers.</p>
     * 
     * @param request AddAnswerSampleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddAnswerSampleResponse
     */
    public AddAnswerSampleResponse addAnswerSampleWithOptions(AddAnswerSampleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            query.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sampleObject)) {
            query.put("SampleObject", request.sampleObject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.samples)) {
            query.put("Samples", request.samples);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddAnswerSample"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddAnswerSampleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds fallback answers.</p>
     * 
     * @param request AddAnswerSampleRequest
     * @return AddAnswerSampleResponse
     */
    public AddAnswerSampleResponse addAnswerSample(AddAnswerSampleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addAnswerSampleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds agent configurations to an application.</p>
     * 
     * @param request AddAppAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddAppAgentResponse
     */
    public AddAppAgentResponse addAppAgentWithOptions(AddAppAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentName)) {
            query.put("AgentName", request.agentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("Enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddAppAgent"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddAppAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds agent configurations to an application.</p>
     * 
     * @param request AddAppAgentRequest
     * @return AddAppAgentResponse
     */
    public AddAppAgentResponse addAppAgent(AddAppAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addAppAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an application configuration.</p>
     * 
     * @param request AddAppConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddAppConfigResponse
     */
    public AddAppConfigResponse addAppConfigWithOptions(AddAppConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.classify)) {
            query.put("Classify", request.classify);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sysAppId)) {
            query.put("SysAppId", request.sysAppId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddAppConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddAppConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an application configuration.</p>
     * 
     * @param request AddAppConfigRequest
     * @return AddAppConfigResponse
     */
    public AddAppConfigResponse addAppConfig(AddAppConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addAppConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an image library.</p>
     * 
     * @param request AddImageLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddImageLibResponse
     */
    public AddImageLibResponse addImageLibWithOptions(AddImageLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("Comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddImageLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddImageLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an image library.</p>
     * 
     * @param request AddImageLibRequest
     * @return AddImageLibResponse
     */
    public AddImageLibResponse addImageLib(AddImageLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addImageLibWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Adds multiple images to an image library. Before calling this operation, call GetUploadInfo to obtain the Object Storage Service (OSS) upload credentials (Host, Policy, Signature, SecurityToken, and Key). Use the credentials to upload images to the returned Host. Finally, pass the Key value returned by GetUploadInfo as the ImgUrl parameter to this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Adds multiple images to an image library.</p>
     * 
     * @param request AddImages2LibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddImages2LibResponse
     */
    public AddImages2LibResponse addImages2LibWithOptions(AddImages2LibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.imgUrl)) {
            body.put("ImgUrl", request.imgUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddImages2Lib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddImages2LibResponse());
    }

    /**
     * <b>description</b> :
     * <p>Adds multiple images to an image library. Before calling this operation, call GetUploadInfo to obtain the Object Storage Service (OSS) upload credentials (Host, Policy, Signature, SecurityToken, and Key). Use the credentials to upload images to the returned Host. Finally, pass the Key value returned by GetUploadInfo as the ImgUrl parameter to this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Adds multiple images to an image library.</p>
     * 
     * @param request AddImages2LibRequest
     * @return AddImages2LibResponse
     */
    public AddImages2LibResponse addImages2Lib(AddImages2LibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addImages2LibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a keyword library.</p>
     * 
     * @param request AddKeywordLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddKeywordLibResponse
     */
    public AddKeywordLibResponse addKeywordLibWithOptions(AddKeywordLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keywords)) {
            body.put("Keywords", request.keywords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordsObject)) {
            body.put("KeywordsObject", request.keywordsObject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddKeywordLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddKeywordLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a keyword library.</p>
     * 
     * @param request AddKeywordLibRequest
     * @return AddKeywordLibResponse
     */
    public AddKeywordLibResponse addKeywordLib(AddKeywordLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addKeywordLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds keywords.</p>
     * 
     * @param request AddKeywordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddKeywordsResponse
     */
    public AddKeywordsResponse addKeywordsWithOptions(AddKeywordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keywords)) {
            body.put("Keywords", request.keywords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordsObject)) {
            body.put("KeywordsObject", request.keywordsObject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddKeywords"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddKeywordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds keywords.</p>
     * 
     * @param request AddKeywordsRequest
     * @return AddKeywordsResponse
     */
    public AddKeywordsResponse addKeywords(AddKeywordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addKeywordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds keywords.</p>
     * 
     * @param request AddKeywordsToLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddKeywordsToLibResponse
     */
    public AddKeywordsToLibResponse addKeywordsToLibWithOptions(AddKeywordsToLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keywords)) {
            body.put("Keywords", request.keywords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordsObject)) {
            body.put("KeywordsObject", request.keywordsObject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddKeywordsToLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddKeywordsToLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds keywords.</p>
     * 
     * @param request AddKeywordsToLibRequest
     * @return AddKeywordsToLibResponse
     */
    public AddKeywordsToLibResponse addKeywordsToLib(AddKeywordsToLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addKeywordsToLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels an OSS scan task.</p>
     * 
     * @param request CancelStockOssCheckTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelStockOssCheckTaskResponse
     */
    public CancelStockOssCheckTaskResponse cancelStockOssCheckTaskWithOptions(CancelStockOssCheckTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelStockOssCheckTask"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelStockOssCheckTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels an OSS scan task.</p>
     * 
     * @param request CancelStockOssCheckTaskRequest
     * @return CancelStockOssCheckTaskResponse
     */
    public CancelStockOssCheckTaskResponse cancelStockOssCheckTask(CancelStockOssCheckTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelStockOssCheckTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Confirms the activation of AI application protection.</p>
     * 
     * @param request ConfirmAiAppScanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConfirmAiAppScanResponse
     */
    public ConfirmAiAppScanResponse confirmAiAppScanWithOptions(ConfirmAiAppScanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ConfirmAiAppScan"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConfirmAiAppScanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Confirms the activation of AI application protection.</p>
     * 
     * @param request ConfirmAiAppScanRequest
     * @return ConfirmAiAppScanResponse
     */
    public ConfirmAiAppScanResponse confirmAiAppScan(ConfirmAiAppScanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.confirmAiAppScanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Copies the app configuration.</p>
     * 
     * @param request CopyAppConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CopyAppConfigResponse
     */
    public CopyAppConfigResponse copyAppConfigWithOptions(CopyAppConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CopyAppConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CopyAppConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Copies the app configuration.</p>
     * 
     * @param request CopyAppConfigRequest
     * @return CopyAppConfigResponse
     */
    public CopyAppConfigResponse copyAppConfig(CopyAppConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.copyAppConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Copies a service.</p>
     * 
     * @param request CopyServiceConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CopyServiceConfigResponse
     */
    public CopyServiceConfigResponse copyServiceConfigWithOptions(CopyServiceConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceDesc)) {
            body.put("ServiceDesc", request.serviceDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceName)) {
            body.put("ServiceName", request.serviceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CopyServiceConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CopyServiceConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Copies a service.</p>
     * 
     * @param request CopyServiceConfigRequest
     * @return CopyServiceConfigResponse
     */
    public CopyServiceConfigResponse copyServiceConfig(CopyServiceConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.copyServiceConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an OSS scan task.</p>
     * 
     * @param request CreatStockOssCheckTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatStockOssCheckTaskResponse
     */
    public CreatStockOssCheckTaskResponse creatStockOssCheckTaskWithOptions(CreatStockOssCheckTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketPrefixFilterConfig)) {
            query.put("BucketPrefixFilterConfig", request.bucketPrefixFilterConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.buckets)) {
            query.put("Buckets", request.buckets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callbackId)) {
            query.put("CallbackId", request.callbackId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.distinctHistoryTasks)) {
            query.put("DistinctHistoryTasks", request.distinctHistoryTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executeDate)) {
            query.put("ExecuteDate", request.executeDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executeTime)) {
            query.put("ExecuteTime", request.executeTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freeze)) {
            query.put("Freeze", request.freeze);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeHighRisk1)) {
            query.put("FreezeHighRisk1", request.freezeHighRisk1);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeHighRisk2)) {
            query.put("FreezeHighRisk2", request.freezeHighRisk2);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeMediumRisk1)) {
            query.put("FreezeMediumRisk1", request.freezeMediumRisk1);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeMediumRisk2)) {
            query.put("FreezeMediumRisk2", request.freezeMediumRisk2);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeRestorePath)) {
            query.put("FreezeRestorePath", request.freezeRestorePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeType)) {
            query.put("FreezeType", request.freezeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isInc)) {
            query.put("IsInc", request.isInc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            query.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefixFilterType)) {
            query.put("PrefixFilterType", request.prefixFilterType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefixFilters)) {
            query.put("PrefixFilters", request.prefixFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.priority)) {
            query.put("Priority", request.priority);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.referer)) {
            query.put("Referer", request.referer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanLimit)) {
            query.put("ScanLimit", request.scanLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanNoFileType)) {
            query.put("ScanNoFileType", request.scanNoFileType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanResourceType)) {
            query.put("ScanResourceType", request.scanResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanService)) {
            query.put("ScanService", request.scanService);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskCycle)) {
            query.put("TaskCycle", request.taskCycle);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            query.put("TaskName", request.taskName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatStockOssCheckTask"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatStockOssCheckTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an OSS scan task.</p>
     * 
     * @param request CreatStockOssCheckTaskRequest
     * @return CreatStockOssCheckTaskResponse
     */
    public CreatStockOssCheckTaskResponse creatStockOssCheckTask(CreatStockOssCheckTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.creatStockOssCheckTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a fallback answer library.</p>
     * 
     * @param request CreateAnswerLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAnswerLibResponse
     */
    public CreateAnswerLibResponse createAnswerLibWithOptions(CreateAnswerLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sampleBucket)) {
            body.put("SampleBucket", request.sampleBucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sampleObject)) {
            body.put("SampleObject", request.sampleObject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.samples)) {
            body.put("Samples", request.samples);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAnswerLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAnswerLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a fallback answer library.</p>
     * 
     * @param request CreateAnswerLibRequest
     * @return CreateAnswerLibResponse
     */
    public CreateAnswerLibResponse createAnswerLib(CreateAnswerLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAnswerLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an app configuration.</p>
     * 
     * @param request CreateAppConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAppConfigResponse
     */
    public CreateAppConfigResponse createAppConfigWithOptions(CreateAppConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sysAppId)) {
            query.put("SysAppId", request.sysAppId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAppConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAppConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an app configuration.</p>
     * 
     * @param request CreateAppConfigRequest
     * @return CreateAppConfigResponse
     */
    public CreateAppConfigResponse createAppConfig(CreateAppConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAppConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a message notification.</p>
     * 
     * @param request CreateCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCallbackResponse
     */
    public CreateCallbackResponse createCallbackWithOptions(CreateCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cryptType)) {
            body.put("CryptType", request.cryptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("Scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("Url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCallback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a message notification.</p>
     * 
     * @param request CreateCallbackRequest
     * @return CreateCallbackResponse
     */
    public CreateCallbackResponse createCallback(CreateCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCallbackWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that the following conditions are met:</p>
     * <ol>
     * <li>You have activated <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">Content Moderation Enhanced Edition</a>.</li>
     * <li>You fully understand the <a href="https://help.aliyun.com/document_detail/467826.html?#section-h06-qz6-1pt">billing methods and pricing</a> of Image Moderation Enhanced Edition.</li>
     * <li>For more information about how to use the API operation and its parameters, refer to the <a href="https://help.aliyun.com/document_detail/467829.html">API reference</a>.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Creates an image library.</p>
     * 
     * @param request CreateImageLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateImageLibResponse
     */
    public CreateImageLibResponse createImageLibWithOptions(CreateImageLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("Comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateImageLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateImageLibResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that the following conditions are met:</p>
     * <ol>
     * <li>You have activated <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">Content Moderation Enhanced Edition</a>.</li>
     * <li>You fully understand the <a href="https://help.aliyun.com/document_detail/467826.html?#section-h06-qz6-1pt">billing methods and pricing</a> of Image Moderation Enhanced Edition.</li>
     * <li>For more information about how to use the API operation and its parameters, refer to the <a href="https://help.aliyun.com/document_detail/467829.html">API reference</a>.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Creates an image library.</p>
     * 
     * @param request CreateImageLibRequest
     * @return CreateImageLibResponse
     */
    public CreateImageLibResponse createImageLib(CreateImageLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createImageLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an online detection task.</p>
     * 
     * @param request CreateOnlineTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOnlineTestResponse
     */
    public CreateOnlineTestResponse createOnlineTestWithOptions(CreateOnlineTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataId)) {
            query.put("DataId", request.dataId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            query.put("Url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOnlineTest"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOnlineTestResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an online detection task.</p>
     * 
     * @param request CreateOnlineTestRequest
     * @return CreateOnlineTestResponse
     */
    public CreateOnlineTestResponse createOnlineTest(CreateOnlineTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createOnlineTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs pre-checks before creating an OSS scan task.</p>
     * 
     * @param request CreatePreCheckRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePreCheckResponse
     */
    public CreatePreCheckResponse createPreCheckWithOptions(CreatePreCheckRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketPrefixFilterConfig)) {
            body.put("BucketPrefixFilterConfig", request.bucketPrefixFilterConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.buckets)) {
            body.put("Buckets", request.buckets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.distinctHistoryTasks)) {
            body.put("DistinctHistoryTasks", request.distinctHistoryTasks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            body.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isInc)) {
            body.put("IsInc", request.isInc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            body.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefixFilterType)) {
            body.put("PrefixFilterType", request.prefixFilterType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefixFilters)) {
            body.put("PrefixFilters", request.prefixFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.priority)) {
            body.put("Priority", request.priority);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanLimit)) {
            body.put("ScanLimit", request.scanLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanNoFileType)) {
            body.put("ScanNoFileType", request.scanNoFileType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanService)) {
            body.put("ScanService", request.scanService);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            body.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            body.put("TaskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePreCheck"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePreCheckResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs pre-checks before creating an OSS scan task.</p>
     * 
     * @param request CreatePreCheckRequest
     * @return CreatePreCheckResponse
     */
    public CreatePreCheckResponse createPreCheck(CreatePreCheckRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createPreCheckWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a proxy answer library.</p>
     * 
     * @param request DeleteAnswerLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAnswerLibResponse
     */
    public DeleteAnswerLibResponse deleteAnswerLibWithOptions(DeleteAnswerLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            query.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAnswerLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAnswerLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a proxy answer library.</p>
     * 
     * @param request DeleteAnswerLibRequest
     * @return DeleteAnswerLibResponse
     */
    public DeleteAnswerLibResponse deleteAnswerLib(DeleteAnswerLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAnswerLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes proxy answers.</p>
     * 
     * @param request DeleteAnswerSampleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAnswerSampleResponse
     */
    public DeleteAnswerSampleResponse deleteAnswerSampleWithOptions(DeleteAnswerSampleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ids)) {
            body.put("Ids", request.ids);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAnswerSample"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAnswerSampleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes proxy answers.</p>
     * 
     * @param request DeleteAnswerSampleRequest
     * @return DeleteAnswerSampleResponse
     */
    public DeleteAnswerSampleResponse deleteAnswerSample(DeleteAnswerSampleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAnswerSampleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the agent configuration.</p>
     * 
     * @param request DeleteAppAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAppAgentResponse
     */
    public DeleteAppAgentResponse deleteAppAgentWithOptions(DeleteAppAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAppAgent"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAppAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the agent configuration.</p>
     * 
     * @param request DeleteAppAgentRequest
     * @return DeleteAppAgentResponse
     */
    public DeleteAppAgentResponse deleteAppAgent(DeleteAppAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAppAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a message notification.</p>
     * 
     * @param request DeleteCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCallbackResponse
     */
    public DeleteCallbackResponse deleteCallbackWithOptions(DeleteCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCallback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a message notification.</p>
     * 
     * @param request DeleteCallbackRequest
     * @return DeleteCallbackResponse
     */
    public DeleteCallbackResponse deleteCallback(DeleteCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCallbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Delete feature configuration</p>
     * 
     * @param request DeleteFeatureConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteFeatureConfigResponse
     */
    public DeleteFeatureConfigResponse deleteFeatureConfigWithOptions(DeleteFeatureConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.field)) {
            body.put("Field", request.field);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteFeatureConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteFeatureConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Delete feature configuration</p>
     * 
     * @param request DeleteFeatureConfigRequest
     * @return DeleteFeatureConfigResponse
     */
    public DeleteFeatureConfigResponse deleteFeatureConfig(DeleteFeatureConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteFeatureConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes images in batches.</p>
     * 
     * @param request DeleteImagesFromLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteImagesFromLibResponse
     */
    public DeleteImagesFromLibResponse deleteImagesFromLibWithOptions(DeleteImagesFromLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.imageIds)) {
            body.put("ImageIds", request.imageIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteImagesFromLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteImagesFromLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes images in batches.</p>
     * 
     * @param request DeleteImagesFromLibRequest
     * @return DeleteImagesFromLibResponse
     */
    public DeleteImagesFromLibResponse deleteImagesFromLib(DeleteImagesFromLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteImagesFromLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes keywords.</p>
     * 
     * @param request DeleteKeywordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteKeywordResponse
     */
    public DeleteKeywordResponse deleteKeywordWithOptions(DeleteKeywordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keywordIdList)) {
            body.put("KeywordIdList", request.keywordIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordIds)) {
            body.put("KeywordIds", request.keywordIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteKeyword"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteKeywordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes keywords.</p>
     * 
     * @param request DeleteKeywordRequest
     * @return DeleteKeywordResponse
     */
    public DeleteKeywordResponse deleteKeyword(DeleteKeywordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteKeywordWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a keyword library.</p>
     * 
     * @param request DeleteKeywordLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteKeywordLibResponse
     */
    public DeleteKeywordLibResponse deleteKeywordLibWithOptions(DeleteKeywordLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteKeywordLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteKeywordLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a keyword library.</p>
     * 
     * @param request DeleteKeywordLibRequest
     * @return DeleteKeywordLibResponse
     */
    public DeleteKeywordLibResponse deleteKeywordLib(DeleteKeywordLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteKeywordLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an online detection task.</p>
     * 
     * @param request DeleteOnlineTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOnlineTestResponse
     */
    public DeleteOnlineTestResponse deleteOnlineTestWithOptions(DeleteOnlineTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOnlineTest"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOnlineTestResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an online detection task.</p>
     * 
     * @param request DeleteOnlineTestRequest
     * @return DeleteOnlineTestResponse
     */
    public DeleteOnlineTestResponse deleteOnlineTest(DeleteOnlineTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteOnlineTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the online detection results.</p>
     * 
     * @param request DescribeOnlineTestResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeOnlineTestResultResponse
     */
    public DescribeOnlineTestResultResponse describeOnlineTestResultWithOptions(DescribeOnlineTestResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeOnlineTestResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeOnlineTestResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the online detection results.</p>
     * 
     * @param request DescribeOnlineTestResultRequest
     * @return DescribeOnlineTestResultResponse
     */
    public DescribeOnlineTestResultResponse describeOnlineTestResult(DescribeOnlineTestResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeOnlineTestResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the Image Moderation Enhancement Edition API. After you call the Image Moderation Enhancement Edition API, you can call API operation to obtain more scan information. API operation is free of charge.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves OSS scan results V2.</p>
     * 
     * @param request DescribeOssV2ResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeOssV2ResultResponse
     */
    public DescribeOssV2ResultResponse describeOssV2ResultWithOptions(DescribeOssV2ResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucket)) {
            query.put("Bucket", request.bucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevel)) {
            query.put("RiskLevel", request.riskLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            query.put("TaskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeOssV2Result"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeOssV2ResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the Image Moderation Enhancement Edition API. After you call the Image Moderation Enhancement Edition API, you can call API operation to obtain more scan information. API operation is free of charge.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves OSS scan results V2.</p>
     * 
     * @param request DescribeOssV2ResultRequest
     * @return DescribeOssV2ResultResponse
     */
    public DescribeOssV2ResultResponse describeOssV2Result(DescribeOssV2ResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeOssV2ResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports proxy answer responses.</p>
     * 
     * @param request ExportAnswerSampleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportAnswerSampleResponse
     */
    public ExportAnswerSampleResponse exportAnswerSampleWithOptions(ExportAnswerSampleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportAnswerSample"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportAnswerSampleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports proxy answer responses.</p>
     * 
     * @param request ExportAnswerSampleRequest
     * @return ExportAnswerSampleResponse
     */
    public ExportAnswerSampleResponse exportAnswerSample(ExportAnswerSampleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportAnswerSampleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the usage data.</p>
     * 
     * @param request ExportCipStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportCipStatsResponse
     */
    public ExportCipStatsResponse exportCipStatsWithOptions(ExportCipStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byMonth)) {
            body.put("ByMonth", request.byMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exportType)) {
            body.put("ExportType", request.exportType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.label)) {
            body.put("Label", request.label);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subUid)) {
            body.put("SubUid", request.subUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportCipStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportCipStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the usage data.</p>
     * 
     * @param request ExportCipStatsRequest
     * @return ExportCipStatsResponse
     */
    public ExportCipStatsResponse exportCipStats(ExportCipStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportCipStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports keywords.</p>
     * 
     * @param request ExportKeywordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportKeywordResponse
     */
    public ExportKeywordResponse exportKeywordWithOptions(ExportKeywordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportKeyword"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportKeywordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports keywords.</p>
     * 
     * @param request ExportKeywordRequest
     * @return ExportKeywordResponse
     */
    public ExportKeywordResponse exportKeyword(ExportKeywordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportKeywordWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports OSS usage statistics.</p>
     * 
     * @param request ExportOssCheckStatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportOssCheckStatResponse
     */
    public ExportOssCheckStatResponse exportOssCheckStatWithOptions(ExportOssCheckStatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byMonth)) {
            body.put("ByMonth", request.byMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentTaskId)) {
            body.put("ParentTaskId", request.parentTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportOssCheckStat"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportOssCheckStatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports OSS usage statistics.</p>
     * 
     * @param request ExportOssCheckStatRequest
     * @return ExportOssCheckStatResponse
     */
    public ExportOssCheckStatResponse exportOssCheckStat(ExportOssCheckStatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportOssCheckStatWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the OSS scan results.</p>
     * 
     * @param tmpReq ExportResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportResultResponse
     */
    public ExportResultResponse exportResultWithOptions(ExportResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExportResultShrinkRequest request = new ExportResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the OSS scan results.</p>
     * 
     * @param request ExportResultRequest
     * @return ExportResultResponse
     */
    public ExportResultResponse exportResult(ExportResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the call results to an Excel file.</p>
     * 
     * @param tmpReq ExportScanResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportScanResultResponse
     */
    public ExportScanResultResponse exportScanResultWithOptions(ExportScanResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExportScanResultShrinkRequest request = new ExportScanResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.query)) {
            request.queryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.query, "Query", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exportMode)) {
            body.put("ExportMode", request.exportMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exportName)) {
            body.put("ExportName", request.exportName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryShrink)) {
            body.put("Query", request.queryShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            body.put("Scene", request.scene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportScanResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportScanResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports the call results to an Excel file.</p>
     * 
     * @param request ExportScanResultRequest
     * @return ExportScanResultResponse
     */
    public ExportScanResultResponse exportScanResult(ExportScanResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportScanResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports call results to an Excel file.</p>
     * 
     * @param tmpReq ExportTextScanResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportTextScanResultResponse
     */
    public ExportTextScanResultResponse exportTextScanResultWithOptions(ExportTextScanResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExportTextScanResultShrinkRequest request = new ExportTextScanResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.query)) {
            request.queryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.query, "Query", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryShrink)) {
            body.put("Query", request.queryShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportTextScanResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportTextScanResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports call results to an Excel file.</p>
     * 
     * @param request ExportTextScanResultRequest
     * @return ExportTextScanResultResponse
     */
    public ExportTextScanResultResponse exportTextScanResult(ExportTextScanResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.exportTextScanResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an AI application.</p>
     * 
     * @param request GetAiAppDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppDetailResponse
     */
    public GetAiAppDetailResponse getAiAppDetailWithOptions(GetAiAppDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppDetail"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an AI application.</p>
     * 
     * @param request GetAiAppDetailRequest
     * @return GetAiAppDetailResponse
     */
    public GetAiAppDetailResponse getAiAppDetail(GetAiAppDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistical data of an AI application.</p>
     * 
     * @param request GetAiAppDetailStatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppDetailStatResponse
     */
    public GetAiAppDetailStatResponse getAiAppDetailStatWithOptions(GetAiAppDetailStatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppDetailStat"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppDetailStatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistical data of an AI application.</p>
     * 
     * @param request GetAiAppDetailStatRequest
     * @return GetAiAppDetailStatResponse
     */
    public GetAiAppDetailStatResponse getAiAppDetailStat(GetAiAppDetailStatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppDetailStatWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the topology of an AI application.</p>
     * 
     * @param tmpReq GetAiAppDetailTopoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppDetailTopoResponse
     */
    public GetAiAppDetailTopoResponse getAiAppDetailTopoWithOptions(GetAiAppDetailTopoRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetAiAppDetailTopoShrinkRequest request = new GetAiAppDetailTopoShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.timeQuery)) {
            request.timeQueryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.timeQuery, "TimeQuery", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timeQueryShrink)) {
            query.put("TimeQuery", request.timeQueryShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppDetailTopo"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppDetailTopoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the topology of an AI application.</p>
     * 
     * @param request GetAiAppDetailTopoRequest
     * @return GetAiAppDetailTopoResponse
     */
    public GetAiAppDetailTopoResponse getAiAppDetailTopo(GetAiAppDetailTopoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppDetailTopoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>AI applications must be created through the Model Studio or Dify platform. Call chain: ListAiAppByPage (obtain AppId) → GetAiAppDetailTopo (obtain NodeId, NodeName, and NodeType) → GetAiAppNodeDetail.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an app node.</p>
     * 
     * @param request GetAiAppNodeDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppNodeDetailResponse
     */
    public GetAiAppNodeDetailResponse getAiAppNodeDetailWithOptions(GetAiAppNodeDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nodeId)) {
            query.put("NodeId", request.nodeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nodeName)) {
            query.put("NodeName", request.nodeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nodeType)) {
            query.put("NodeType", request.nodeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppNodeDetail"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppNodeDetailResponse());
    }

    /**
     * <b>description</b> :
     * <p>AI applications must be created through the Model Studio or Dify platform. Call chain: ListAiAppByPage (obtain AppId) → GetAiAppDetailTopo (obtain NodeId, NodeName, and NodeType) → GetAiAppNodeDetail.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an app node.</p>
     * 
     * @param request GetAiAppNodeDetailRequest
     * @return GetAiAppNodeDetailResponse
     */
    public GetAiAppNodeDetailResponse getAiAppNodeDetail(GetAiAppNodeDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppNodeDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the overview of AI applications.</p>
     * 
     * @param request GetAiAppOverviewRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppOverviewResponse
     */
    public GetAiAppOverviewResponse getAiAppOverviewWithOptions(GetAiAppOverviewRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppOverview"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppOverviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the overview of AI applications.</p>
     * 
     * @param request GetAiAppOverviewRequest
     * @return GetAiAppOverviewResponse
     */
    public GetAiAppOverviewResponse getAiAppOverview(GetAiAppOverviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppOverviewWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves statistical data for AI applications.</p>
     * 
     * @param request GetAiAppStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppStatsResponse
     */
    public GetAiAppStatsResponse getAiAppStatsWithOptions(GetAiAppStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byMonth)) {
            query.put("ByMonth", request.byMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves statistical data for AI applications.</p>
     * 
     * @param request GetAiAppStatsRequest
     * @return GetAiAppStatsResponse
     */
    public GetAiAppStatsResponse getAiAppStats(GetAiAppStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an application alert.</p>
     * 
     * @param request GetAiAppTraceDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiAppTraceDetailResponse
     */
    public GetAiAppTraceDetailResponse getAiAppTraceDetailWithOptions(GetAiAppTraceDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.traceId)) {
            query.put("TraceId", request.traceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiAppTraceDetail"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiAppTraceDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of an application alert.</p>
     * 
     * @param request GetAiAppTraceDetailRequest
     * @return GetAiAppTraceDetailResponse
     */
    public GetAiAppTraceDetailResponse getAiAppTraceDetail(GetAiAppTraceDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiAppTraceDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the import progress of fallback answer samples.</p>
     * 
     * @param request GetAnswerImportProgressRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAnswerImportProgressResponse
     */
    public GetAnswerImportProgressResponse getAnswerImportProgressWithOptions(GetAnswerImportProgressRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAnswerImportProgress"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAnswerImportProgressResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the import progress of fallback answer samples.</p>
     * 
     * @param request GetAnswerImportProgressRequest
     * @return GetAnswerImportProgressResponse
     */
    public GetAnswerImportProgressResponse getAnswerImportProgress(GetAnswerImportProgressRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAnswerImportProgressWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an application configuration.</p>
     * 
     * @param request GetAppConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAppConfigResponse
     */
    public GetAppConfigResponse getAppConfigWithOptions(GetAppConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appVersion)) {
            query.put("AppVersion", request.appVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAppConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAppConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an application configuration.</p>
     * 
     * @param request GetAppConfigRequest
     * @return GetAppConfigResponse
     */
    public GetAppConfigResponse getAppConfig(GetAppConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAppConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of user buckets for evidence dumping.</p>
     * 
     * @param request GetBackupBucketsListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBackupBucketsListResponse
     */
    public GetBackupBucketsListResponse getBackupBucketsListWithOptions(GetBackupBucketsListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBackupBucketsList"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBackupBucketsListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of user buckets for evidence dumping.</p>
     * 
     * @param request GetBackupBucketsListRequest
     * @return GetBackupBucketsListResponse
     */
    public GetBackupBucketsListResponse getBackupBucketsList(GetBackupBucketsListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBackupBucketsListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Get Evidence Backup Configuration</p>
     * 
     * @param request GetBackupConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBackupConfigResponse
     */
    public GetBackupConfigResponse getBackupConfigWithOptions(GetBackupConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBackupConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBackupConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Get Evidence Backup Configuration</p>
     * 
     * @param request GetBackupConfigRequest
     * @return GetBackupConfigResponse
     */
    public GetBackupConfigResponse getBackupConfig(GetBackupConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBackupConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Verifies user authorization.</p>
     * 
     * @param request GetBackupStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBackupStatusResponse
     */
    public GetBackupStatusResponse getBackupStatusWithOptions(GetBackupStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBackupStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBackupStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Verifies user authorization.</p>
     * 
     * @param request GetBackupStatusRequest
     * @return GetBackupStatusResponse
     */
    public GetBackupStatusResponse getBackupStatus(GetBackupStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBackupStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists buckets.</p>
     * 
     * @param request GetBucketsListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBucketsListResponse
     */
    public GetBucketsListResponse getBucketsListWithOptions(GetBucketsListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBucketsList"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBucketsListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists buckets.</p>
     * 
     * @param request GetBucketsListRequest
     * @return GetBucketsListResponse
     */
    public GetBucketsListResponse getBucketsList(GetBucketsListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBucketsListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the call volume.</p>
     * 
     * @param request GetCipStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCipStatsResponse
     */
    public GetCipStatsResponse getCipStatsWithOptions(GetCipStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byMonth)) {
            body.put("ByMonth", request.byMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.label)) {
            body.put("Label", request.label);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subUid)) {
            body.put("SubUid", request.subUid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCipStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCipStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the call volume.</p>
     * 
     * @param request GetCipStatsRequest
     * @return GetCipStatsResponse
     */
    public GetCipStatsResponse getCipStats(GetCipStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCipStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the estimated execution time of a scheduled task.</p>
     * 
     * @param request GetExecuteTimeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetExecuteTimeResponse
     */
    public GetExecuteTimeResponse getExecuteTimeWithOptions(GetExecuteTimeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetExecuteTime"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetExecuteTimeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the estimated execution time of a scheduled task.</p>
     * 
     * @param request GetExecuteTimeRequest
     * @return GetExecuteTimeResponse
     */
    public GetExecuteTimeResponse getExecuteTime(GetExecuteTimeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getExecuteTimeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves feature configurations.</p>
     * 
     * @param request GetFeatureConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFeatureConfigResponse
     */
    public GetFeatureConfigResponse getFeatureConfigWithOptions(GetFeatureConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFeatureConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFeatureConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves feature configurations.</p>
     * 
     * @param request GetFeatureConfigRequest
     * @return GetFeatureConfigResponse
     */
    public GetFeatureConfigResponse getFeatureConfig(GetFeatureConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFeatureConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics of AI security guardrail logs.</p>
     * 
     * @param request GetGuardLogStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGuardLogStatsResponse
     */
    public GetGuardLogStatsResponse getGuardLogStatsWithOptions(GetGuardLogStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("CommodityCode", request.commodityCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGuardLogStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGuardLogStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics of AI security guardrail logs.</p>
     * 
     * @param request GetGuardLogStatsRequest
     * @return GetGuardLogStatsResponse
     */
    public GetGuardLogStatsResponse getGuardLogStats(GetGuardLogStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getGuardLogStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics information on AI application protection data.</p>
     * 
     * @param request GetGuardStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGuardStatusResponse
     */
    public GetGuardStatusResponse getGuardStatusWithOptions(GetGuardStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGuardStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGuardStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics information on AI application protection data.</p>
     * 
     * @param request GetGuardStatusRequest
     * @return GetGuardStatusResponse
     */
    public GetGuardStatusResponse getGuardStatus(GetGuardStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getGuardStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves image rule tag information.</p>
     * 
     * @param request GetImageSceneLabelConfRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetImageSceneLabelConfResponse
     */
    public GetImageSceneLabelConfResponse getImageSceneLabelConfWithOptions(GetImageSceneLabelConfRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetImageSceneLabelConf"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetImageSceneLabelConfResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves image rule tag information.</p>
     * 
     * @param request GetImageSceneLabelConfRequest
     * @return GetImageSceneLabelConfResponse
     */
    public GetImageSceneLabelConfResponse getImageSceneLabelConf(GetImageSceneLabelConfRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getImageSceneLabelConfWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves image rule tag information.</p>
     * 
     * @param request GetImageSceneLabelListConfRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetImageSceneLabelListConfResponse
     */
    public GetImageSceneLabelListConfResponse getImageSceneLabelListConfWithOptions(GetImageSceneLabelListConfRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.imageServiceCode)) {
            query.put("ImageServiceCode", request.imageServiceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetImageSceneLabelListConf"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetImageSceneLabelListConfResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves image rule tag information.</p>
     * 
     * @param request GetImageSceneLabelListConfRequest
     * @return GetImageSceneLabelListConfResponse
     */
    public GetImageSceneLabelListConfResponse getImageSceneLabelListConf(GetImageSceneLabelListConfRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getImageSceneLabelListConfWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the scheduled scan detection cycle for OSS.</p>
     * 
     * @param tmpReq GetJobNameListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobNameListResponse
     */
    public GetJobNameListResponse getJobNameListWithOptions(GetJobNameListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetJobNameListShrinkRequest request = new GetJobNameListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            query.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJobNameList"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobNameListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the scheduled scan detection cycle for OSS.</p>
     * 
     * @param request GetJobNameListRequest
     * @return GetJobNameListResponse
     */
    public GetJobNameListResponse getJobNameList(GetJobNameListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getJobNameListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the keyword import results.</p>
     * 
     * @param request GetKeywordImportResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetKeywordImportResultResponse
     */
    public GetKeywordImportResultResponse getKeywordImportResultWithOptions(GetKeywordImportResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            body.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetKeywordImportResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetKeywordImportResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the keyword import results.</p>
     * 
     * @param request GetKeywordImportResultRequest
     * @return GetKeywordImportResultResponse
     */
    public GetKeywordImportResultResponse getKeywordImportResult(GetKeywordImportResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getKeywordImportResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a keyword library.</p>
     * 
     * @param request GetKeywordLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetKeywordLibResponse
     */
    public GetKeywordLibResponse getKeywordLibWithOptions(GetKeywordLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetKeywordLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetKeywordLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a keyword library.</p>
     * 
     * @param request GetKeywordLibRequest
     * @return GetKeywordLibResponse
     */
    public GetKeywordLibResponse getKeywordLib(GetKeywordLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getKeywordLibWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the freezing disposal results of OSS detection tasks.
     * Prerequisites: Before calling this operation, you must call CreatStockOssCheckTask to create an OSS inventory detection task and generate freezing results. Then, call GetStockOssCheckTasksList to obtain an available TaskId and pass it as a query parameter to this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the freezing results of OSS detection.</p>
     * 
     * @param tmpReq GetOssCheckFreezeResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOssCheckFreezeResultResponse
     */
    public GetOssCheckFreezeResultResponse getOssCheckFreezeResultWithOptions(GetOssCheckFreezeResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetOssCheckFreezeResultShrinkRequest request = new GetOssCheckFreezeResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.finishNum)) {
            query.put("FinishNum", request.finishNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            query.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOssCheckFreezeResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOssCheckFreezeResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the freezing disposal results of OSS detection tasks.
     * Prerequisites: Before calling this operation, you must call CreatStockOssCheckTask to create an OSS inventory detection task and generate freezing results. Then, call GetStockOssCheckTasksList to obtain an available TaskId and pass it as a query parameter to this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the freezing results of OSS detection.</p>
     * 
     * @param request GetOssCheckFreezeResultRequest
     * @return GetOssCheckFreezeResultResponse
     */
    public GetOssCheckFreezeResultResponse getOssCheckFreezeResult(GetOssCheckFreezeResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOssCheckFreezeResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of OSS inspection results.</p>
     * 
     * @param request GetOssCheckResultDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOssCheckResultDetailResponse
     */
    public GetOssCheckResultDetailResponse getOssCheckResultDetailWithOptions(GetOssCheckResultDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucket)) {
            query.put("Bucket", request.bucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            query.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.object)) {
            query.put("Object", request.object);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentTaskId)) {
            query.put("ParentTaskId", request.parentTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryRequestId)) {
            query.put("QueryRequestId", request.queryRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOssCheckResultDetail"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOssCheckResultDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of OSS inspection results.</p>
     * 
     * @param request GetOssCheckResultDetailRequest
     * @return GetOssCheckResultDetailResponse
     */
    public GetOssCheckResultDetailResponse getOssCheckResultDetail(GetOssCheckResultDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOssCheckResultDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the usage statistics of OSS.</p>
     * 
     * @param request GetOssCheckStatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOssCheckStatResponse
     */
    public GetOssCheckStatResponse getOssCheckStatWithOptions(GetOssCheckStatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byMonth)) {
            body.put("ByMonth", request.byMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentTaskId)) {
            body.put("ParentTaskId", request.parentTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOssCheckStat"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOssCheckStatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the usage statistics of OSS.</p>
     * 
     * @param request GetOssCheckStatRequest
     * @return GetOssCheckStatResponse
     */
    public GetOssCheckStatResponse getOssCheckStat(GetOssCheckStatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOssCheckStatWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the user status for OSS detection.</p>
     * 
     * @param request GetOssCheckStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOssCheckStatusResponse
     */
    public GetOssCheckStatusResponse getOssCheckStatusWithOptions(GetOssCheckStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOssCheckStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOssCheckStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the user status for OSS detection.</p>
     * 
     * @param request GetOssCheckStatusRequest
     * @return GetOssCheckStatusResponse
     */
    public GetOssCheckStatusResponse getOssCheckStatus(GetOssCheckStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOssCheckStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an OSS scan task.</p>
     * 
     * @param request GetOssCheckTaskInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOssCheckTaskInfoResponse
     */
    public GetOssCheckTaskInfoResponse getOssCheckTaskInfoWithOptions(GetOssCheckTaskInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.parentTaskId)) {
            query.put("ParentTaskId", request.parentTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOssCheckTaskInfo"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOssCheckTaskInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an OSS scan task.</p>
     * 
     * @param request GetOssCheckTaskInfoRequest
     * @return GetOssCheckTaskInfoResponse
     */
    public GetOssCheckTaskInfoResponse getOssCheckTaskInfo(GetOssCheckTaskInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOssCheckTaskInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Tests the feature configuration.</p>
     * 
     * @param request GetPromptTestResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPromptTestResultResponse
     */
    public GetPromptTestResultResponse getPromptTestResultWithOptions(GetPromptTestResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            query.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.text)) {
            query.put("Text", request.text);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPromptTestResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPromptTestResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Tests the feature configuration.</p>
     * 
     * @param request GetPromptTestResultRequest
     * @return GetPromptTestResultResponse
     */
    public GetPromptTestResultResponse getPromptTestResult(GetPromptTestResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getPromptTestResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the queries per second (QPS) statistics information.</p>
     * 
     * @param request GetQpsStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQpsStatsResponse
     */
    public GetQpsStatsResponse getQpsStatsWithOptions(GetQpsStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQpsStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQpsStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the queries per second (QPS) statistics information.</p>
     * 
     * @param request GetQpsStatsRequest
     * @return GetQpsStatsResponse
     */
    public GetQpsStatsResponse getQpsStats(GetQpsStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getQpsStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves risk posture statistics.</p>
     * 
     * @param request GetRiskStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRiskStatsResponse
     */
    public GetRiskStatsResponse getRiskStatsWithOptions(GetRiskStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.classify)) {
            query.put("Classify", request.classify);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRiskStats"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRiskStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves risk posture statistics.</p>
     * 
     * @param request GetRiskStatsRequest
     * @return GetRiskStatsResponse
     */
    public GetRiskStatsResponse getRiskStats(GetRiskStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getRiskStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the pending detection information of the user.</p>
     * 
     * @param request GetScanNumRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetScanNumResponse
     */
    public GetScanNumResponse getScanNumWithOptions(GetScanNumRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.buckets)) {
            query.put("Buckets", request.buckets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            query.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetScanNum"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetScanNumResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the pending detection information of the user.</p>
     * 
     * @param request GetScanNumRequest
     * @return GetScanNumResponse
     */
    public GetScanNumResponse getScanNum(GetScanNumRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getScanNumWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the invocation results.</p>
     * 
     * @param tmpReq GetScanResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetScanResultResponse
     */
    public GetScanResultResponse getScanResultWithOptions(GetScanResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetScanResultShrinkRequest request = new GetScanResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.query)) {
            request.queryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.query, "Query", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryShrink)) {
            body.put("Query", request.queryShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetScanResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetScanResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the invocation results.</p>
     * 
     * @param request GetScanResultRequest
     * @return GetScanResultResponse
     */
    public GetScanResultResponse getScanResult(GetScanResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getScanResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Get a Single Service</p>
     * 
     * @param request GetServiceConfRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceConfResponse
     */
    public GetServiceConfResponse getServiceConfWithOptions(GetServiceConfRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.byDefault)) {
            body.put("ByDefault", request.byDefault);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            body.put("Scene", request.scene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceConf"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceConfResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Get a Single Service</p>
     * 
     * @param request GetServiceConfRequest
     * @return GetServiceConfResponse
     */
    public GetServiceConfResponse getServiceConf(GetServiceConfRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getServiceConfWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single service.</p>
     * 
     * @param request GetServiceConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceConfigResponse
     */
    public GetServiceConfigResponse getServiceConfigWithOptions(GetServiceConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single service.</p>
     * 
     * @param request GetServiceConfigRequest
     * @return GetServiceConfigResponse
     */
    public GetServiceConfigResponse getServiceConfig(GetServiceConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getServiceConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the tag configuration of a single service.</p>
     * 
     * @param request GetServiceLabelConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceLabelConfigResponse
     */
    public GetServiceLabelConfigResponse getServiceLabelConfigWithOptions(GetServiceLabelConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceLabelConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceLabelConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the tag configuration of a single service.</p>
     * 
     * @param request GetServiceLabelConfigRequest
     * @return GetServiceLabelConfigResponse
     */
    public GetServiceLabelConfigResponse getServiceLabelConfig(GetServiceLabelConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getServiceLabelConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of OSS scan tasks.</p>
     * 
     * @param tmpReq GetStockOssCheckTasksListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStockOssCheckTasksListResponse
     */
    public GetStockOssCheckTasksListResponse getStockOssCheckTasksListWithOptions(GetStockOssCheckTasksListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetStockOssCheckTasksListShrinkRequest request = new GetStockOssCheckTasksListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isInc)) {
            query.put("IsInc", request.isInc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            body.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            body.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            body.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStockOssCheckTasksList"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStockOssCheckTasksListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of OSS scan tasks.</p>
     * 
     * @param request GetStockOssCheckTasksListRequest
     * @return GetStockOssCheckTasksListResponse
     */
    public GetStockOssCheckTasksListResponse getStockOssCheckTasksList(GetStockOssCheckTasksListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getStockOssCheckTasksListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the invocation results.</p>
     * 
     * @param tmpReq GetTextScanResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTextScanResultResponse
     */
    public GetTextScanResultResponse getTextScanResultWithOptions(GetTextScanResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetTextScanResultShrinkRequest request = new GetTextScanResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.query)) {
            request.queryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.query, "Query", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryShrink)) {
            body.put("Query", request.queryShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTextScanResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTextScanResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the invocation results.</p>
     * 
     * @param request GetTextScanResultRequest
     * @return GetTextScanResultResponse
     */
    public GetTextScanResultResponse getTextScanResult(GetTextScanResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTextScanResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the enhanced image moderation API. After you call the enhanced image moderation API, you can call API operation to retrieve additional detection information. API operation is free of charge.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves tuning recommendations for switch configurations.</p>
     * 
     * @param request GetTuneProposalByIdRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTuneProposalByIdResponse
     */
    public GetTuneProposalByIdResponse getTuneProposalByIdWithOptions(GetTuneProposalByIdRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTuneProposalById"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTuneProposalByIdResponse());
    }

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the enhanced image moderation API. After you call the enhanced image moderation API, you can call API operation to retrieve additional detection information. API operation is free of charge.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves tuning recommendations for switch configurations.</p>
     * 
     * @param request GetTuneProposalByIdRequest
     * @return GetTuneProposalByIdResponse
     */
    public GetTuneProposalByIdResponse getTuneProposalById(GetTuneProposalByIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTuneProposalByIdWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the text content of an uploaded file.</p>
     * 
     * @param request GetUploadContentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUploadContentResponse
     */
    public GetUploadContentResponse getUploadContentWithOptions(GetUploadContentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uploadUrl)) {
            query.put("UploadUrl", request.uploadUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUploadContent"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUploadContentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the text content of an uploaded file.</p>
     * 
     * @param request GetUploadContentRequest
     * @return GetUploadContentResponse
     */
    public GetUploadContentResponse getUploadContent(GetUploadContentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getUploadContentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information required for file upload.</p>
     * 
     * @param request GetUploadInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUploadInfoResponse
     */
    public GetUploadInfoResponse getUploadInfoWithOptions(GetUploadInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUploadInfo"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUploadInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information required for file upload.</p>
     * 
     * @param request GetUploadInfoRequest
     * @return GetUploadInfoResponse
     */
    public GetUploadInfoResponse getUploadInfo(GetUploadInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getUploadInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an upload URL.</p>
     * 
     * @param request GetUploadLinkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUploadLinkResponse
     */
    public GetUploadLinkResponse getUploadLinkWithOptions(GetUploadLinkRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uploadUrl)) {
            query.put("UploadUrl", request.uploadUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUploadLink"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUploadLinkResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an upload URL.</p>
     * 
     * @param request GetUploadLinkRequest
     * @return GetUploadLinkResponse
     */
    public GetUploadLinkResponse getUploadLink(GetUploadLinkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getUploadLinkWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the purchase status of a user.</p>
     * 
     * @param request GetUserBuyStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserBuyStatusResponse
     */
    public GetUserBuyStatusResponse getUserBuyStatusWithOptions(GetUserBuyStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            body.put("CommodityCode", request.commodityCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserBuyStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUserBuyStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the purchase status of a user.</p>
     * 
     * @param request GetUserBuyStatusRequest
     * @return GetUserBuyStatusResponse
     */
    public GetUserBuyStatusResponse getUserBuyStatus(GetUserBuyStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getUserBuyStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes AI application log scanning and activates the service.</p>
     * 
     * @param request InitAiAppScanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitAiAppScanResponse
     */
    public InitAiAppScanResponse initAiAppScanWithOptions(InitAiAppScanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitAiAppScan"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitAiAppScanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes AI application log scanning and activates the service.</p>
     * 
     * @param request InitAiAppScanRequest
     * @return InitAiAppScanResponse
     */
    public InitAiAppScanResponse initAiAppScan(InitAiAppScanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.initAiAppScanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of AI applications.</p>
     * 
     * @param request ListAiAppByPageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiAppByPageResponse
     */
    public ListAiAppByPageResponse listAiAppByPageWithOptions(ListAiAppByPageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiAppByPage"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiAppByPageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of AI applications.</p>
     * 
     * @param request ListAiAppByPageRequest
     * @return ListAiAppByPageResponse
     */
    public ListAiAppByPageResponse listAiAppByPage(ListAiAppByPageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAiAppByPageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of risk events for AI applications.</p>
     * 
     * @param request ListAiAppRiskEventRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiAppRiskEventResponse
     */
    public ListAiAppRiskEventResponse listAiAppRiskEventWithOptions(ListAiAppRiskEventRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiAppRiskEvent"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiAppRiskEventResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of risk events for AI applications.</p>
     * 
     * @param request ListAiAppRiskEventRequest
     * @return ListAiAppRiskEventResponse
     */
    public ListAiAppRiskEventResponse listAiAppRiskEvent(ListAiAppRiskEventRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAiAppRiskEventWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of risk events for AI applications.</p>
     * 
     * @param request ListAiAppRiskEventByPageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiAppRiskEventByPageResponse
     */
    public ListAiAppRiskEventByPageResponse listAiAppRiskEventByPageWithOptions(ListAiAppRiskEventByPageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiAppRiskEventByPage"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiAppRiskEventByPageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of risk events for AI applications.</p>
     * 
     * @param request ListAiAppRiskEventByPageRequest
     * @return ListAiAppRiskEventByPageResponse
     */
    public ListAiAppRiskEventByPageResponse listAiAppRiskEventByPage(ListAiAppRiskEventByPageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAiAppRiskEventByPageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a paginated list of application alerts.</p>
     * 
     * @param request ListAiAppWarningByPageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiAppWarningByPageResponse
     */
    public ListAiAppWarningByPageResponse listAiAppWarningByPageWithOptions(ListAiAppWarningByPageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiAppWarningByPage"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiAppWarningByPageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a paginated list of application alerts.</p>
     * 
     * @param request ListAiAppWarningByPageRequest
     * @return ListAiAppWarningByPageResponse
     */
    public ListAiAppWarningByPageResponse listAiAppWarningByPage(ListAiAppWarningByPageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAiAppWarningByPageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of proxy answer libraries.</p>
     * 
     * @param request ListAnswerLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAnswerLibResponse
     */
    public ListAnswerLibResponse listAnswerLibWithOptions(ListAnswerLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAnswerLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAnswerLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of proxy answer libraries.</p>
     * 
     * @param request ListAnswerLibRequest
     * @return ListAnswerLibResponse
     */
    public ListAnswerLibResponse listAnswerLib(ListAnswerLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAnswerLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the historical versions of an app.</p>
     * 
     * @param request ListAppConfigHistoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAppConfigHistoryResponse
     */
    public ListAppConfigHistoryResponse listAppConfigHistoryWithOptions(ListAppConfigHistoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAppConfigHistory"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAppConfigHistoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the historical versions of an app.</p>
     * 
     * @param request ListAppConfigHistoryRequest
     * @return ListAppConfigHistoryResponse
     */
    public ListAppConfigHistoryResponse listAppConfigHistory(ListAppConfigHistoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAppConfigHistoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of application configurations.</p>
     * 
     * @param request ListAppConfigsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAppConfigsResponse
     */
    public ListAppConfigsResponse listAppConfigsWithOptions(ListAppConfigsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.classify)) {
            query.put("Classify", request.classify);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAppConfigs"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAppConfigsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of application configurations.</p>
     * 
     * @param request ListAppConfigsRequest
     * @return ListAppConfigsResponse
     */
    public ListAppConfigsResponse listAppConfigs(ListAppConfigsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAppConfigsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of message notifications.</p>
     * 
     * @param request ListCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCallbackResponse
     */
    public ListCallbackResponse listCallbackWithOptions(ListCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCallback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of message notifications.</p>
     * 
     * @param request ListCallbackRequest
     * @return ListCallbackResponse
     */
    public ListCallbackResponse listCallback(ListCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listCallbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of provisioning configurations without returning the config details.</p>
     * 
     * @param request ListGuardAccessRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGuardAccessResponse
     */
    public ListGuardAccessResponse listGuardAccessWithOptions(ListGuardAccessRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            query.put("Protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGuardAccess"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGuardAccessResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of provisioning configurations without returning the config details.</p>
     * 
     * @param request ListGuardAccessRequest
     * @return ListGuardAccessResponse
     */
    public ListGuardAccessResponse listGuardAccess(ListGuardAccessRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listGuardAccessWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of image libraries.</p>
     * 
     * @param request ListImageLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListImageLibResponse
     */
    public ListImageLibResponse listImageLibWithOptions(ListImageLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListImageLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListImageLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of image libraries.</p>
     * 
     * @param request ListImageLibRequest
     * @return ListImageLibResponse
     */
    public ListImageLibResponse listImageLib(ListImageLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listImageLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of images.</p>
     * 
     * @param tmpReq ListImagesFromLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListImagesFromLibResponse
     */
    public ListImagesFromLibResponse listImagesFromLibWithOptions(ListImagesFromLibRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListImagesFromLibShrinkRequest request = new ListImagesFromLibShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            body.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imgId)) {
            body.put("ImgId", request.imgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            body.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListImagesFromLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListImagesFromLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of images.</p>
     * 
     * @param request ListImagesFromLibRequest
     * @return ListImagesFromLibResponse
     */
    public ListImagesFromLibResponse listImagesFromLib(ListImagesFromLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listImagesFromLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists keyword libraries.</p>
     * 
     * @param request ListKeywordLibsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListKeywordLibsResponse
     */
    public ListKeywordLibsResponse listKeywordLibsWithOptions(ListKeywordLibsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListKeywordLibs"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListKeywordLibsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists keyword libraries.</p>
     * 
     * @param request ListKeywordLibsRequest
     * @return ListKeywordLibsResponse
     */
    public ListKeywordLibsResponse listKeywordLibs(ListKeywordLibsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listKeywordLibsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of keywords.</p>
     * 
     * @param tmpReq ListKeywordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListKeywordsResponse
     */
    public ListKeywordsResponse listKeywordsWithOptions(ListKeywordsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListKeywordsShrinkRequest request = new ListKeywordsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            body.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.word)) {
            body.put("Word", request.word);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListKeywords"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListKeywordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of keywords.</p>
     * 
     * @param request ListKeywordsRequest
     * @return ListKeywordsResponse
     */
    public ListKeywordsResponse listKeywords(ListKeywordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listKeywordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the OSS scan results.</p>
     * 
     * @param tmpReq ListOssCheckResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOssCheckResultResponse
     */
    public ListOssCheckResultResponse listOssCheckResultWithOptions(ListOssCheckResultRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListOssCheckResultShrinkRequest request = new ListOssCheckResultShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.finishNum)) {
            query.put("FinishNum", request.finishNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            query.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOssCheckResult"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOssCheckResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the OSS scan results.</p>
     * 
     * @param request ListOssCheckResultRequest
     * @return ListOssCheckResultResponse
     */
    public ListOssCheckResultResponse listOssCheckResult(ListOssCheckResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listOssCheckResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of services.</p>
     * 
     * @param request ListServiceConfigsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServiceConfigsResponse
     */
    public ListServiceConfigsResponse listServiceConfigsWithOptions(ListServiceConfigsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.classify)) {
            query.put("Classify", request.classify);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectionType)) {
            query.put("ProtectionType", request.protectionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useStatus)) {
            query.put("UseStatus", request.useStatus);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServiceConfigs"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServiceConfigsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of services.</p>
     * 
     * @param request ListServiceConfigsRequest
     * @return ListServiceConfigsResponse
     */
    public ListServiceConfigsResponse listServiceConfigs(ListServiceConfigsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listServiceConfigsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes a large language model in streaming mode by using the Server-Sent Events (SSE) API.</p>
     * 
     * @param request LlmStreamChatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LlmStreamChatResponse
     */
    public LlmStreamChatResponse llmStreamChatWithOptions(LlmStreamChatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            body.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messages)) {
            body.put("Messages", request.messages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.temperature)) {
            body.put("Temperature", request.temperature);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topP)) {
            body.put("TopP", request.topP);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LlmStreamChat"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LlmStreamChatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes a large language model in streaming mode by using the Server-Sent Events (SSE) API.</p>
     * 
     * @param request LlmStreamChatRequest
     * @return LlmStreamChatResponse
     */
    public LlmStreamChatResponse llmStreamChat(LlmStreamChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.llmStreamChatWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API operation is free of charge. Set the query interval to 30 seconds (that is, query the results 30 seconds after submitting the asynchronous detection task). The maximum interval must not exceed 24 hours. Otherwise, the results are automatically deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Provides feedback on OSS detection results.</p>
     * 
     * @param request MarkOssV2ResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MarkOssV2ResultResponse
     */
    public MarkOssV2ResultResponse markOssV2ResultWithOptions(MarkOssV2ResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeType)) {
            query.put("FreezeType", request.freezeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operation)) {
            query.put("Operation", request.operation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestIds)) {
            query.put("RequestIds", request.requestIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            query.put("TaskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MarkOssV2Result"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MarkOssV2ResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API operation is free of charge. Set the query interval to 30 seconds (that is, query the results 30 seconds after submitting the asynchronous detection task). The maximum interval must not exceed 24 hours. Otherwise, the results are automatically deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Provides feedback on OSS detection results.</p>
     * 
     * @param request MarkOssV2ResultRequest
     * @return MarkOssV2ResultResponse
     */
    public MarkOssV2ResultResponse markOssV2Result(MarkOssV2ResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.markOssV2ResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a fallback library.</p>
     * 
     * @param request ModifyAnswerLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyAnswerLibResponse
     */
    public ModifyAnswerLibResponse modifyAnswerLibWithOptions(ModifyAnswerLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            query.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            query.put("LibName", request.libName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyAnswerLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyAnswerLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a fallback library.</p>
     * 
     * @param request ModifyAnswerLibRequest
     * @return ModifyAnswerLibResponse
     */
    public ModifyAnswerLibResponse modifyAnswerLib(ModifyAnswerLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyAnswerLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the configuration of an agent.</p>
     * 
     * @param request ModifyAppAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyAppAgentResponse
     */
    public ModifyAppAgentResponse modifyAppAgentWithOptions(ModifyAppAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            body.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentName)) {
            body.put("AgentName", request.agentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("Enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            body.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyAppAgent"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyAppAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the configuration of an agent.</p>
     * 
     * @param request ModifyAppAgentRequest
     * @return ModifyAppAgentResponse
     */
    public ModifyAppAgentResponse modifyAppAgent(ModifyAppAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyAppAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the information of an app.</p>
     * 
     * @param request ModifyAppInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyAppInfoResponse
     */
    public ModifyAppInfoResponse modifyAppInfoWithOptions(ModifyAppInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customOrderNum)) {
            query.put("CustomOrderNum", request.customOrderNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyAppInfo"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyAppInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the information of an app.</p>
     * 
     * @param request ModifyAppInfoRequest
     * @return ModifyAppInfoResponse
     */
    public ModifyAppInfoResponse modifyAppInfo(ModifyAppInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyAppInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates message notifications.</p>
     * 
     * @param request ModifyCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyCallbackResponse
     */
    public ModifyCallbackResponse modifyCallbackWithOptions(ModifyCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cryptType)) {
            body.put("CryptType", request.cryptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("Scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("Url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyCallback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates message notifications.</p>
     * 
     * @param request ModifyCallbackRequest
     * @return ModifyCallbackResponse
     */
    public ModifyCallbackResponse modifyCallback(ModifyCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyCallbackWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before you call ModifyFeatureConfig, call GetFeatureConfig to query valid Type and Field combinations and their corresponding Config structures. Submit modifications based on the query results to prevent configuration update failures caused by invalid combinations.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves the feature configuration.</p>
     * 
     * @param request ModifyFeatureConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyFeatureConfigResponse
     */
    public ModifyFeatureConfigResponse modifyFeatureConfigWithOptions(ModifyFeatureConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.field)) {
            body.put("Field", request.field);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyFeatureConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyFeatureConfigResponse());
    }

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before you call ModifyFeatureConfig, call GetFeatureConfig to query valid Type and Field combinations and their corresponding Config structures. Submit modifications based on the query results to prevent configuration update failures caused by invalid combinations.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves the feature configuration.</p>
     * 
     * @param request ModifyFeatureConfigRequest
     * @return ModifyFeatureConfigResponse
     */
    public ModifyFeatureConfigResponse modifyFeatureConfig(ModifyFeatureConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyFeatureConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a service.</p>
     * 
     * @param request ModifyServiceInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyServiceInfoResponse
     */
    public ModifyServiceInfoResponse modifyServiceInfoWithOptions(ModifyServiceInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceDesc)) {
            body.put("ServiceDesc", request.serviceDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceName)) {
            body.put("ServiceName", request.serviceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyServiceInfo"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyServiceInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a service.</p>
     * 
     * @param request ModifyServiceInfoRequest
     * @return ModifyServiceInfoResponse
     */
    public ModifyServiceInfoResponse modifyServiceInfo(ModifyServiceInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyServiceInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of OSS scan results.</p>
     * 
     * @param tmpReq OssCheckResultListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return OssCheckResultListResponse
     */
    public OssCheckResultListResponse ossCheckResultListWithOptions(OssCheckResultListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        OssCheckResultListShrinkRequest request = new OssCheckResultListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.finishNum)) {
            query.put("FinishNum", request.finishNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            query.put("Sort", request.sortShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OssCheckResultList"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OssCheckResultListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of OSS scan results.</p>
     * 
     * @param request OssCheckResultListRequest
     * @return OssCheckResultListResponse
     */
    public OssCheckResultListResponse ossCheckResultList(OssCheckResultListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.ossCheckResultListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Saves and publishes the app configuration.</p>
     * 
     * @param request PublishAppConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PublishAppConfigResponse
     */
    public PublishAppConfigResponse publishAppConfigWithOptions(PublishAppConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentName)) {
            query.put("AgentName", request.agentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            query.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("Enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PublishAppConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PublishAppConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Saves and publishes the app configuration.</p>
     * 
     * @param request PublishAppConfigRequest
     * @return PublishAppConfigResponse
     */
    public PublishAppConfigResponse publishAppConfig(PublishAppConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.publishAppConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query for fallback answer samples with paging.</p>
     * 
     * @param tmpReq QueryAnswerSampleByPageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryAnswerSampleByPageResponse
     */
    public QueryAnswerSampleByPageResponse queryAnswerSampleByPageWithOptions(QueryAnswerSampleByPageRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryAnswerSampleByPageShrinkRequest request = new QueryAnswerSampleByPageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sort)) {
            request.sortShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sort, "Sort", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.answer)) {
            query.put("Answer", request.answer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            query.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortShrink)) {
            query.put("Sort", request.sortShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryAnswerSampleByPage"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryAnswerSampleByPageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query for fallback answer samples with paging.</p>
     * 
     * @param request QueryAnswerSampleByPageRequest
     * @return QueryAnswerSampleByPageResponse
     */
    public QueryAnswerSampleByPageResponse queryAnswerSampleByPage(QueryAnswerSampleByPageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryAnswerSampleByPageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a callback configuration.</p>
     * 
     * @param request QueryCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCallbackResponse
     */
    public QueryCallbackResponse queryCallbackWithOptions(QueryCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.checkForOss)) {
            body.put("CheckForOss", request.checkForOss);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCallback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a callback configuration.</p>
     * 
     * @param request QueryCallbackRequest
     * @return QueryCallbackResponse
     */
    public QueryCallbackResponse queryCallback(QueryCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCallbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the message notification list with paging.</p>
     * 
     * @param request QueryCallbackByPageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCallbackByPageResponse
     */
    public QueryCallbackByPageResponse queryCallbackByPageWithOptions(QueryCallbackByPageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            body.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCallbackByPage"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCallbackByPageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the message notification list with paging.</p>
     * 
     * @param request QueryCallbackByPageRequest
     * @return QueryCallbackByPageResponse
     */
    public QueryCallbackByPageResponse queryCallbackByPage(QueryCallbackByPageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCallbackByPageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the tag configuration.</p>
     * 
     * @param request QueryLabelConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryLabelConfigResponse
     */
    public QueryLabelConfigResponse queryLabelConfigWithOptions(QueryLabelConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.classify)) {
            query.put("Classify", request.classify);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryLabelConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryLabelConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the tag configuration.</p>
     * 
     * @param request QueryLabelConfigRequest
     * @return QueryLabelConfigResponse
     */
    public QueryLabelConfigResponse queryLabelConfig(QueryLabelConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryLabelConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Restores an app to a historical version.</p>
     * 
     * @param request RecoverAppConfigHistoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RecoverAppConfigHistoryResponse
     */
    public RecoverAppConfigHistoryResponse recoverAppConfigHistoryWithOptions(RecoverAppConfigHistoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appVersion)) {
            query.put("AppVersion", request.appVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RecoverAppConfigHistory"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RecoverAppConfigHistoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Restores an app to a historical version.</p>
     * 
     * @param request RecoverAppConfigHistoryRequest
     * @return RecoverAppConfigHistoryResponse
     */
    public RecoverAppConfigHistoryResponse recoverAppConfigHistory(RecoverAppConfigHistoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.recoverAppConfigHistoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Aborts an online detection task.</p>
     * 
     * @param request StopOnlineTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopOnlineTestResponse
     */
    public StopOnlineTestResponse stopOnlineTestWithOptions(StopOnlineTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopOnlineTest"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopOnlineTestResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Aborts an online detection task.</p>
     * 
     * @param request StopOnlineTestRequest
     * @return StopOnlineTestResponse
     */
    public StopOnlineTestResponse stopOnlineTest(StopOnlineTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.stopOnlineTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the scan status of AI applications.</p>
     * 
     * @param request UpdateAiAppScanStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAiAppScanStatusResponse
     */
    public UpdateAiAppScanStatusResponse updateAiAppScanStatusWithOptions(UpdateAiAppScanStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appIds)) {
            query.put("AppIds", request.appIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAiAppScanStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAiAppScanStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the scan status of AI applications.</p>
     * 
     * @param request UpdateAiAppScanStatusRequest
     * @return UpdateAiAppScanStatusResponse
     */
    public UpdateAiAppScanStatusResponse updateAiAppScanStatus(UpdateAiAppScanStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAiAppScanStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the evidence transfer configuration.</p>
     * 
     * @param request UpdateBackupConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateBackupConfigResponse
     */
    public UpdateBackupConfigResponse updateBackupConfigWithOptions(UpdateBackupConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backupConfig)) {
            query.put("BackupConfig", request.backupConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateBackupConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateBackupConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the evidence transfer configuration.</p>
     * 
     * @param request UpdateBackupConfigRequest
     * @return UpdateBackupConfigResponse
     */
    public UpdateBackupConfigResponse updateBackupConfig(UpdateBackupConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateBackupConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the handling status of risk events for a specified application.</p>
     * 
     * @param tmpReq UpdateEventStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEventStatusResponse
     */
    public UpdateEventStatusResponse updateEventStatusWithOptions(UpdateEventStatusRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateEventStatusShrinkRequest request = new UpdateEventStatusShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.eventIds)) {
            request.eventIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.eventIds, "EventIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.eventIdsShrink)) {
            query.put("EventIds", request.eventIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationCode)) {
            query.put("OperationCode", request.operationCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationParams)) {
            query.put("OperationParams", request.operationParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("Source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEventStatus"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEventStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the handling status of risk events for a specified application.</p>
     * 
     * @param request UpdateEventStatusRequest
     * @return UpdateEventStatusResponse
     */
    public UpdateEventStatusResponse updateEventStatus(UpdateEventStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEventStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies an image library.</p>
     * 
     * @param request UpdateImageLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateImageLibResponse
     */
    public UpdateImageLibResponse updateImageLibWithOptions(UpdateImageLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("Comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freeInspection)) {
            body.put("FreeInspection", request.freeInspection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateImageLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateImageLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies an image library.</p>
     * 
     * @param request UpdateImageLibRequest
     * @return UpdateImageLibResponse
     */
    public UpdateImageLibResponse updateImageLib(UpdateImageLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateImageLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the inspection exemption configuration for an image library.</p>
     * 
     * @param tmpReq UpdateImageLibFreeInspectionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateImageLibFreeInspectionResponse
     */
    public UpdateImageLibFreeInspectionResponse updateImageLibFreeInspectionWithOptions(UpdateImageLibFreeInspectionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateImageLibFreeInspectionShrinkRequest request = new UpdateImageLibFreeInspectionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.config)) {
            request.configShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.config, "Config", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.configShrink)) {
            body.put("Config", request.configShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateImageLibFreeInspection"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateImageLibFreeInspectionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the inspection exemption configuration for an image library.</p>
     * 
     * @param request UpdateImageLibFreeInspectionRequest
     * @return UpdateImageLibFreeInspectionResponse
     */
    public UpdateImageLibFreeInspectionResponse updateImageLibFreeInspection(UpdateImageLibFreeInspectionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateImageLibFreeInspectionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a keyword library.</p>
     * 
     * @param request UpdateKeywordLibRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateKeywordLibResponse
     */
    public UpdateKeywordLibResponse updateKeywordLibWithOptions(UpdateKeywordLibRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.distanceEnabled)) {
            query.put("DistanceEnabled", request.distanceEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.distanceValue)) {
            query.put("DistanceValue", request.distanceValue);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.matchMode)) {
            query.put("MatchMode", request.matchMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantCode)) {
            query.put("TenantCode", request.tenantCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.libId)) {
            body.put("LibId", request.libId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.libName)) {
            body.put("LibName", request.libName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateKeywordLib"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateKeywordLibResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a keyword library.</p>
     * 
     * @param request UpdateKeywordLibRequest
     * @return UpdateKeywordLibResponse
     */
    public UpdateKeywordLibResponse updateKeywordLib(UpdateKeywordLibRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateKeywordLibWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the metadata log information.</p>
     * 
     * @param request UpdateMetaLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMetaLogResponse
     */
    public UpdateMetaLogResponse updateMetaLogWithOptions(UpdateMetaLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            query.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deliveryRegion)) {
            query.put("DeliveryRegion", request.deliveryRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storage)) {
            query.put("Storage", request.storage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ttl)) {
            query.put("Ttl", request.ttl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMetaLog"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMetaLogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the metadata log information.</p>
     * 
     * @param request UpdateMetaLogRequest
     * @return UpdateMetaLogResponse
     */
    public UpdateMetaLogResponse updateMetaLog(UpdateMetaLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMetaLogWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates feedback for OSS detection results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsBatchFeedbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOssCheckResultsBatchFeedbackResponse
     */
    public UpdateOssCheckResultsBatchFeedbackResponse updateOssCheckResultsBatchFeedbackWithOptions(UpdateOssCheckResultsBatchFeedbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feedback)) {
            query.put("Feedback", request.feedback);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.items)) {
            query.put("Items", request.items);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentTaskId)) {
            query.put("ParentTaskId", request.parentTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOssCheckResultsBatchFeedback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOssCheckResultsBatchFeedbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates feedback for OSS detection results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsBatchFeedbackRequest
     * @return UpdateOssCheckResultsBatchFeedbackResponse
     */
    public UpdateOssCheckResultsBatchFeedbackResponse updateOssCheckResultsBatchFeedback(UpdateOssCheckResultsBatchFeedbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOssCheckResultsBatchFeedbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the feedback for OSS detection results.</p>
     * 
     * @param request UpdateOssCheckResultsFeedBackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOssCheckResultsFeedBackResponse
     */
    public UpdateOssCheckResultsFeedBackResponse updateOssCheckResultsFeedBackWithOptions(UpdateOssCheckResultsFeedBackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feedback)) {
            query.put("Feedback", request.feedback);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryRequestId)) {
            query.put("QueryRequestId", request.queryRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            query.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOssCheckResultsFeedBack"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOssCheckResultsFeedBackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the feedback for OSS detection results.</p>
     * 
     * @param request UpdateOssCheckResultsFeedBackRequest
     * @return UpdateOssCheckResultsFeedBackResponse
     */
    public UpdateOssCheckResultsFeedBackResponse updateOssCheckResultsFeedBack(UpdateOssCheckResultsFeedBackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOssCheckResultsFeedBackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Freezes OSS scan results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsFreezeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOssCheckResultsFreezeResponse
     */
    public UpdateOssCheckResultsFreezeResponse updateOssCheckResultsFreezeWithOptions(UpdateOssCheckResultsFreezeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeItems)) {
            query.put("FreezeItems", request.freezeItems);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeRestorePath)) {
            query.put("FreezeRestorePath", request.freezeRestorePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeType)) {
            query.put("FreezeType", request.freezeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOssCheckResultsFreeze"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOssCheckResultsFreezeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Freezes OSS scan results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsFreezeRequest
     * @return UpdateOssCheckResultsFreezeResponse
     */
    public UpdateOssCheckResultsFreezeResponse updateOssCheckResultsFreeze(UpdateOssCheckResultsFreezeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOssCheckResultsFreezeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unfreezes OSS detection results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsUnfreezeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOssCheckResultsUnfreezeResponse
     */
    public UpdateOssCheckResultsUnfreezeResponse updateOssCheckResultsUnfreezeWithOptions(UpdateOssCheckResultsUnfreezeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.freezeItems)) {
            query.put("FreezeItems", request.freezeItems);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOssCheckResultsUnfreeze"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOssCheckResultsUnfreezeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unfreezes OSS detection results in batches.</p>
     * 
     * @param request UpdateOssCheckResultsUnfreezeRequest
     * @return UpdateOssCheckResultsUnfreezeResponse
     */
    public UpdateOssCheckResultsUnfreezeResponse updateOssCheckResultsUnfreeze(UpdateOssCheckResultsUnfreezeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOssCheckResultsUnfreezeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits feedback on detection results.</p>
     * 
     * @param request UpdateScanResultFeedbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateScanResultFeedbackResponse
     */
    public UpdateScanResultFeedbackResponse updateScanResultFeedbackWithOptions(UpdateScanResultFeedbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feedback)) {
            body.put("Feedback", request.feedback);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("Labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryRequestId)) {
            body.put("QueryRequestId", request.queryRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevel)) {
            body.put("RiskLevel", request.riskLevel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateScanResultFeedback"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateScanResultFeedbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits feedback on detection results.</p>
     * 
     * @param request UpdateScanResultFeedbackRequest
     * @return UpdateScanResultFeedbackResponse
     */
    public UpdateScanResultFeedbackResponse updateScanResultFeedback(UpdateScanResultFeedbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateScanResultFeedbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a service.</p>
     * 
     * @param request UpdateServiceConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateServiceConfigResponse
     */
    public UpdateServiceConfigResponse updateServiceConfigWithOptions(UpdateServiceConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileConfig)) {
            body.put("FileConfig", request.fileConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordFilterLibs)) {
            body.put("KeywordFilterLibs", request.keywordFilterLibs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordHitLibs)) {
            body.put("KeywordHitLibs", request.keywordHitLibs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywordLibProcessConf)) {
            body.put("KeywordLibProcessConf", request.keywordLibProcessConf);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.manualMachineConfig)) {
            body.put("ManualMachineConfig", request.manualMachineConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            body.put("Scene", request.scene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneConfig)) {
            body.put("SceneConfig", request.sceneConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceCode)) {
            body.put("ServiceCode", request.serviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceConfig)) {
            body.put("ServiceConfig", request.serviceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.videoConfig)) {
            body.put("VideoConfig", request.videoConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateServiceConfig"),
            new TeaPair("version", "2022-09-26"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateServiceConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a service.</p>
     * 
     * @param request UpdateServiceConfigRequest
     * @return UpdateServiceConfigResponse
     */
    public UpdateServiceConfigResponse updateServiceConfig(UpdateServiceConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateServiceConfigWithOptions(request, runtime);
    }
}
