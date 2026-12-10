// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adbai20250812;

import com.aliyun.tea.*;
import com.aliyun.adbai20250812.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "ADBAI";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("adbai", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Creates a metric analysis platform.</p>
     * 
     * @param tmpReq CreateAgentPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgentPlatformResponse
     */
    public CreateAgentPlatformResponse createAgentPlatformWithOptions(CreateAgentPlatformRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateAgentPlatformShrinkRequest request = new CreateAgentPlatformShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.aiPlatformConfig)) {
            request.aiPlatformConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.aiPlatformConfig, "AiPlatformConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aiPlatformConfigShrink)) {
            query.put("AiPlatformConfig", request.aiPlatformConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgentPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgentPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a metric analysis platform.</p>
     * 
     * @param request CreateAgentPlatformRequest
     * @return CreateAgentPlatformResponse
     */
    public CreateAgentPlatformResponse createAgentPlatform(CreateAgentPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAgentPlatformWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Used to view the actual resource volume corresponding to the backend of the instance device count.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an embodied intelligence multimodal data platform.</p>
     * 
     * @param tmpReq CreateEmbodiedAIPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEmbodiedAIPlatformResponse
     */
    public CreateEmbodiedAIPlatformResponse createEmbodiedAIPlatformWithOptions(CreateEmbodiedAIPlatformRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateEmbodiedAIPlatformShrinkRequest request = new CreateEmbodiedAIPlatformShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rayConfig)) {
            request.rayConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rayConfig, "RayConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rayTrainConfig)) {
            request.rayTrainConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rayTrainConfig, "RayTrainConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceCount)) {
            query.put("DeviceCount", request.deviceCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableLakeCache)) {
            query.put("EnableLakeCache", request.enableLakeCache);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lakeCacheCapacityTB)) {
            query.put("LakeCacheCapacityTB", request.lakeCacheCapacityTB);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rayConfigShrink)) {
            query.put("RayConfig", request.rayConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rayTrainConfigShrink)) {
            query.put("RayTrainConfig", request.rayTrainConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webserverSpecName)) {
            query.put("WebserverSpecName", request.webserverSpecName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEmbodiedAIPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEmbodiedAIPlatformResponse());
    }

    /**
     * <b>description</b> :
     * <p>Used to view the actual resource volume corresponding to the backend of the instance device count.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an embodied intelligence multimodal data platform.</p>
     * 
     * @param request CreateEmbodiedAIPlatformRequest
     * @return CreateEmbodiedAIPlatformResponse
     */
    public CreateEmbodiedAIPlatformResponse createEmbodiedAIPlatform(CreateEmbodiedAIPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEmbodiedAIPlatformWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * @param request CreateMultiModelKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMultiModelKnowledgeBaseResponse
     */
    public CreateMultiModelKnowledgeBaseResponse createMultiModelKnowledgeBaseWithOptions(CreateMultiModelKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adbInstanceName)) {
            query.put("AdbInstanceName", request.adbInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbClusterAcu)) {
            query.put("DbClusterAcu", request.dbClusterAcu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lakeStorageBucketName)) {
            query.put("LakeStorageBucketName", request.lakeStorageBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceAcuMax)) {
            query.put("ResourceAcuMax", request.resourceAcuMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceAcuMin)) {
            query.put("ResourceAcuMin", request.resourceAcuMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMultiModelKnowledgeBase"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMultiModelKnowledgeBaseResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * @param request CreateMultiModelKnowledgeBaseRequest
     * @return CreateMultiModelKnowledgeBaseResponse
     */
    public CreateMultiModelKnowledgeBaseResponse createMultiModelKnowledgeBase(CreateMultiModelKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createMultiModelKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a metrics platform.</p>
     * 
     * @param request DeleteAgentPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgentPlatformResponse
     */
    public DeleteAgentPlatformResponse deleteAgentPlatformWithOptions(DeleteAgentPlatformRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgentPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgentPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a metrics platform.</p>
     * 
     * @param request DeleteAgentPlatformRequest
     * @return DeleteAgentPlatformResponse
     */
    public DeleteAgentPlatformResponse deleteAgentPlatform(DeleteAgentPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAgentPlatformWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an embodied intelligence platform.</p>
     * 
     * @param request DeleteEmbodiedAIPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEmbodiedAIPlatformResponse
     */
    public DeleteEmbodiedAIPlatformResponse deleteEmbodiedAIPlatformWithOptions(DeleteEmbodiedAIPlatformRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEmbodiedAIPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEmbodiedAIPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an embodied intelligence platform.</p>
     * 
     * @param request DeleteEmbodiedAIPlatformRequest
     * @return DeleteEmbodiedAIPlatformResponse
     */
    public DeleteEmbodiedAIPlatformResponse deleteEmbodiedAIPlatform(DeleteEmbodiedAIPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEmbodiedAIPlatformWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * @param request DeleteMultiModalKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMultiModalKnowledgeBaseResponse
     */
    public DeleteMultiModalKnowledgeBaseResponse deleteMultiModalKnowledgeBaseWithOptions(DeleteMultiModalKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mmkbName)) {
            query.put("MmkbName", request.mmkbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMultiModalKnowledgeBase"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMultiModalKnowledgeBaseResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an AnalyticDB for MySQL multimodal knowledge base.</p>
     * 
     * @param request DeleteMultiModalKnowledgeBaseRequest
     * @return DeleteMultiModalKnowledgeBaseResponse
     */
    public DeleteMultiModalKnowledgeBaseResponse deleteMultiModalKnowledgeBase(DeleteMultiModalKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteMultiModalKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves multi-turn conversations for instance kernel diagnostics.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves multi-turn conversations for instance kernel diagnostics.</p>
     * 
     * @param request DescribeChatMessageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeChatMessageResponse
     */
    public DescribeChatMessageResponse describeChatMessageWithOptions(DescribeChatMessageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skill)) {
            query.put("Skill", request.skill);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timezone)) {
            query.put("Timezone", request.timezone);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeChatMessage"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeChatMessageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves multi-turn conversations for instance kernel diagnostics.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves multi-turn conversations for instance kernel diagnostics.</p>
     * 
     * @param request DescribeChatMessageRequest
     * @return DescribeChatMessageResponse
     */
    public DescribeChatMessageResponse describeChatMessage(DescribeChatMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeChatMessageWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the actual resource capacity corresponding to the backend of the instance device count.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the resource allocation plan for devices on the embodied intelligence platform.</p>
     * 
     * @param request DescribeEapDeviceResourceAllocationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeEapDeviceResourceAllocationResponse
     */
    public DescribeEapDeviceResourceAllocationResponse describeEapDeviceResourceAllocationWithOptions(DescribeEapDeviceResourceAllocationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceCount)) {
            query.put("DeviceCount", request.deviceCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeEapDeviceResourceAllocation"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeEapDeviceResourceAllocationResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the actual resource capacity corresponding to the backend of the instance device count.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the resource allocation plan for devices on the embodied intelligence platform.</p>
     * 
     * @param request DescribeEapDeviceResourceAllocationRequest
     * @return DescribeEapDeviceResourceAllocationResponse
     */
    public DescribeEapDeviceResourceAllocationResponse describeEapDeviceResourceAllocation(DescribeEapDeviceResourceAllocationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeEapDeviceResourceAllocationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the embodied AI multimodal data platform.</p>
     * 
     * @param request DescribeEmbodiedAIPlatformsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeEmbodiedAIPlatformsResponse
     */
    public DescribeEmbodiedAIPlatformsResponse describeEmbodiedAIPlatformsWithOptions(DescribeEmbodiedAIPlatformsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeEmbodiedAIPlatforms"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeEmbodiedAIPlatformsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the embodied AI multimodal data platform.</p>
     * 
     * @param request DescribeEmbodiedAIPlatformsRequest
     * @return DescribeEmbodiedAIPlatformsResponse
     */
    public DescribeEmbodiedAIPlatformsResponse describeEmbodiedAIPlatforms(DescribeEmbodiedAIPlatformsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeEmbodiedAIPlatformsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the resource usage information of the Embodied platform.</p>
     * 
     * @param request GetEmbodiedAIPlatformResourceUsageInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEmbodiedAIPlatformResourceUsageInfoResponse
     */
    public GetEmbodiedAIPlatformResourceUsageInfoResponse getEmbodiedAIPlatformResourceUsageInfoWithOptions(GetEmbodiedAIPlatformResourceUsageInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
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
            new TeaPair("action", "GetEmbodiedAIPlatformResourceUsageInfo"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEmbodiedAIPlatformResourceUsageInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the resource usage information of the Embodied platform.</p>
     * 
     * @param request GetEmbodiedAIPlatformResourceUsageInfoRequest
     * @return GetEmbodiedAIPlatformResourceUsageInfoResponse
     */
    public GetEmbodiedAIPlatformResourceUsageInfoResponse getEmbodiedAIPlatformResourceUsageInfo(GetEmbodiedAIPlatformResourceUsageInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEmbodiedAIPlatformResourceUsageInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Locks an embodied intelligence platform.</p>
     * 
     * @param request LockEmbodiedAIPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LockEmbodiedAIPlatformResponse
     */
    public LockEmbodiedAIPlatformResponse lockEmbodiedAIPlatformWithOptions(LockEmbodiedAIPlatformRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LockEmbodiedAIPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LockEmbodiedAIPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Locks an embodied intelligence platform.</p>
     * 
     * @param request LockEmbodiedAIPlatformRequest
     * @return LockEmbodiedAIPlatformResponse
     */
    public LockEmbodiedAIPlatformResponse lockEmbodiedAIPlatform(LockEmbodiedAIPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.lockEmbodiedAIPlatformWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades or downgrades the specifications of a metric platform.</p>
     * 
     * @param tmpReq ModifyAgentPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyAgentPlatformResponse
     */
    public ModifyAgentPlatformResponse modifyAgentPlatformWithOptions(ModifyAgentPlatformRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ModifyAgentPlatformShrinkRequest request = new ModifyAgentPlatformShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.aiPlatformConfig)) {
            request.aiPlatformConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.aiPlatformConfig, "AiPlatformConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aiPlatformConfigShrink)) {
            query.put("AiPlatformConfig", request.aiPlatformConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyAgentPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyAgentPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades or downgrades the specifications of a metric platform.</p>
     * 
     * @param request ModifyAgentPlatformRequest
     * @return ModifyAgentPlatformResponse
     */
    public ModifyAgentPlatformResponse modifyAgentPlatform(ModifyAgentPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyAgentPlatformWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the specifications of the embodied AI platform.</p>
     * 
     * @param tmpReq ModifyEmbodiedAIPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyEmbodiedAIPlatformResponse
     */
    public ModifyEmbodiedAIPlatformResponse modifyEmbodiedAIPlatformWithOptions(ModifyEmbodiedAIPlatformRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ModifyEmbodiedAIPlatformShrinkRequest request = new ModifyEmbodiedAIPlatformShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rayConfig)) {
            request.rayConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rayConfig, "RayConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rayTrainConfig)) {
            request.rayTrainConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rayTrainConfig, "RayTrainConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceCount)) {
            query.put("DeviceCount", request.deviceCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rayConfigShrink)) {
            query.put("RayConfig", request.rayConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rayTrainConfigShrink)) {
            query.put("RayTrainConfig", request.rayTrainConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webserverSpecName)) {
            query.put("WebserverSpecName", request.webserverSpecName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyEmbodiedAIPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyEmbodiedAIPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the specifications of the embodied AI platform.</p>
     * 
     * @param request ModifyEmbodiedAIPlatformRequest
     * @return ModifyEmbodiedAIPlatformResponse
     */
    public ModifyEmbodiedAIPlatformResponse modifyEmbodiedAIPlatform(ModifyEmbodiedAIPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyEmbodiedAIPlatformWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the admin password for the embodied intelligence platform.</p>
     * 
     * @param request ResetEmbodiedAIPlatformPasswordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResetEmbodiedAIPlatformPasswordResponse
     */
    public ResetEmbodiedAIPlatformPasswordResponse resetEmbodiedAIPlatformPasswordWithOptions(ResetEmbodiedAIPlatformPasswordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResetEmbodiedAIPlatformPassword"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResetEmbodiedAIPlatformPasswordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the admin password for the embodied intelligence platform.</p>
     * 
     * @param request ResetEmbodiedAIPlatformPasswordRequest
     * @return ResetEmbodiedAIPlatformPasswordResponse
     */
    public ResetEmbodiedAIPlatformPasswordResponse resetEmbodiedAIPlatformPassword(ResetEmbodiedAIPlatformPasswordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.resetEmbodiedAIPlatformPasswordWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unlocks an embodied intelligence platform.</p>
     * 
     * @param request UnlockEmbodiedAIPlatformRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnlockEmbodiedAIPlatformResponse
     */
    public UnlockEmbodiedAIPlatformResponse unlockEmbodiedAIPlatformWithOptions(UnlockEmbodiedAIPlatformRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DBClusterId)) {
            query.put("DBClusterId", request.DBClusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformName)) {
            query.put("PlatformName", request.platformName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnlockEmbodiedAIPlatform"),
            new TeaPair("version", "2025-08-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnlockEmbodiedAIPlatformResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unlocks an embodied intelligence platform.</p>
     * 
     * @param request UnlockEmbodiedAIPlatformRequest
     * @return UnlockEmbodiedAIPlatformResponse
     */
    public UnlockEmbodiedAIPlatformResponse unlockEmbodiedAIPlatform(UnlockEmbodiedAIPlatformRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unlockEmbodiedAIPlatformWithOptions(request, runtime);
    }
}
