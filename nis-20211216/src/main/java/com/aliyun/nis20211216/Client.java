// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216;

import com.aliyun.tea.*;
import com.aliyun.nis20211216.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "nis";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-shanghai", "nis.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "nis-intl.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("nis", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>调用本接口，将已有数据源关联到指定流量分析器。
     * 调用前请确保：</p>
     * <ul>
     * <li>流量分析器存在、属于当前调用账号，且处于允许添加数据源的状态。</li>
     * <li>数据源存在，类型、地域、版本和状态满足接入要求。</li>
     * <li>数据源的聚合间隔不大于流量分析器配置中的最小统计间隔。</li>
     * <li>数据源尚未建立映射。同一数据源不能重复关联，也不能同时关联到多个流量分析器。
     * 类型相关限制：</li>
     * <li><code>TrFlowlog</code>：流日志版本需要不低于 3，分析器不能仅配置一元组分析。</li>
     * <li><code>CbwpMetric</code>：分析器需要包含一元组分析配置。
     * 接口返回成功表示映射已创建，不能据此判断分析结果已产生。请调用 <code>ListNisTrafficAnalyzerDataMappings</code> 核对映射。
     * 如需预检查，将 <code>DryRun</code> 设置为 <code>true</code>。收到 <code>DryRunOperation</code> 表示预检查通过，本次未创建映射；实际创建时再提交 <code>DryRun=false</code> 的请求。若返回 <code>DuplicatedParam.DataSourceId</code>，请先查询已有映射，避免重复添加。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>将已有数据源关联到指定流量分析器，返回新建映射的 ID、名称和分析器 ID。</p>
     * 
     * @param request AddNisTrafficAnalyzerDataMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddNisTrafficAnalyzerDataMappingResponse
     */
    public AddNisTrafficAnalyzerDataMappingResponse addNisTrafficAnalyzerDataMappingWithOptions(AddNisTrafficAnalyzerDataMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceId)) {
            query.put("DataSourceId", request.dataSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceOwnerId)) {
            query.put("DataSourceOwnerId", request.dataSourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceRegionId)) {
            query.put("DataSourceRegionId", request.dataSourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceType)) {
            query.put("DataSourceType", request.dataSourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingName)) {
            query.put("MappingName", request.mappingName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficAnalyzerId)) {
            query.put("TrafficAnalyzerId", request.trafficAnalyzerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddNisTrafficAnalyzerDataMapping"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddNisTrafficAnalyzerDataMappingResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用本接口，将已有数据源关联到指定流量分析器。
     * 调用前请确保：</p>
     * <ul>
     * <li>流量分析器存在、属于当前调用账号，且处于允许添加数据源的状态。</li>
     * <li>数据源存在，类型、地域、版本和状态满足接入要求。</li>
     * <li>数据源的聚合间隔不大于流量分析器配置中的最小统计间隔。</li>
     * <li>数据源尚未建立映射。同一数据源不能重复关联，也不能同时关联到多个流量分析器。
     * 类型相关限制：</li>
     * <li><code>TrFlowlog</code>：流日志版本需要不低于 3，分析器不能仅配置一元组分析。</li>
     * <li><code>CbwpMetric</code>：分析器需要包含一元组分析配置。
     * 接口返回成功表示映射已创建，不能据此判断分析结果已产生。请调用 <code>ListNisTrafficAnalyzerDataMappings</code> 核对映射。
     * 如需预检查，将 <code>DryRun</code> 设置为 <code>true</code>。收到 <code>DryRunOperation</code> 表示预检查通过，本次未创建映射；实际创建时再提交 <code>DryRun=false</code> 的请求。若返回 <code>DuplicatedParam.DataSourceId</code>，请先查询已有映射，避免重复添加。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>将已有数据源关联到指定流量分析器，返回新建映射的 ID、名称和分析器 ID。</p>
     * 
     * @param request AddNisTrafficAnalyzerDataMappingRequest
     * @return AddNisTrafficAnalyzerDataMappingResponse
     */
    public AddNisTrafficAnalyzerDataMappingResponse addNisTrafficAnalyzerDataMapping(AddNisTrafficAnalyzerDataMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addNisTrafficAnalyzerDataMappingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation initiates a reachability analysis task directly based on the specified source and destination information without creating a network analysis path. The analysis results are not recorded in the system. To retain the network path or reachability analysis task results in Network Intelligence Service (NIS), use the <strong>CreateNetworkReachableAnalysis</strong> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates a network reachability analysis task.</p>
     * 
     * @param request CreateAndAnalyzeNetworkPathRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAndAnalyzeNetworkPathResponse
     */
    public CreateAndAnalyzeNetworkPathResponse createAndAnalyzeNetworkPathWithOptions(CreateAndAnalyzeNetworkPathRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAndAnalyzeNetworkPath"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAndAnalyzeNetworkPathResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation initiates a reachability analysis task directly based on the specified source and destination information without creating a network analysis path. The analysis results are not recorded in the system. To retain the network path or reachability analysis task results in Network Intelligence Service (NIS), use the <strong>CreateNetworkReachableAnalysis</strong> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates a network reachability analysis task.</p>
     * 
     * @param request CreateAndAnalyzeNetworkPathRequest
     * @return CreateAndAnalyzeNetworkPathResponse
     */
    public CreateAndAnalyzeNetworkPathResponse createAndAnalyzeNetworkPath(CreateAndAnalyzeNetworkPathRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAndAnalyzeNetworkPathWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The <strong>CreateNetworkPath</strong> operation supports path creation across various networking scenarios and between multiple resources. After a path is created, its parameters are saved for repeated analysis.</li>
     * <li>A single Alibaba Cloud account supports a maximum of 100 paths.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a network analysis path for reachability analysis of cloud network paths.</p>
     * 
     * @param request CreateNetworkPathRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateNetworkPathResponse
     */
    public CreateNetworkPathResponse createNetworkPathWithOptions(CreateNetworkPathRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkPathDescription)) {
            query.put("NetworkPathDescription", request.networkPathDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networkPathName)) {
            query.put("NetworkPathName", request.networkPathName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            query.put("Protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceAliUid)) {
            query.put("SourceAliUid", request.sourceAliUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceId)) {
            query.put("SourceId", request.sourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceIpAddress)) {
            query.put("SourceIpAddress", request.sourceIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcePort)) {
            query.put("SourcePort", request.sourcePort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("SourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetAliUid)) {
            query.put("TargetAliUid", request.targetAliUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetId)) {
            query.put("TargetId", request.targetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetIpAddress)) {
            query.put("TargetIpAddress", request.targetIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetPort)) {
            query.put("TargetPort", request.targetPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetType)) {
            query.put("TargetType", request.targetType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useMultiAccount)) {
            query.put("UseMultiAccount", request.useMultiAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateNetworkPath"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateNetworkPathResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The <strong>CreateNetworkPath</strong> operation supports path creation across various networking scenarios and between multiple resources. After a path is created, its parameters are saved for repeated analysis.</li>
     * <li>A single Alibaba Cloud account supports a maximum of 100 paths.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a network analysis path for reachability analysis of cloud network paths.</p>
     * 
     * @param request CreateNetworkPathRequest
     * @return CreateNetworkPathResponse
     */
    public CreateNetworkPathResponse createNetworkPath(CreateNetworkPathRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createNetworkPathWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The <strong>CreateNetworkReachableAnalysis</strong> operation creates a reachability analysis task for the network path returned by the <strong>CreateNetworkPath</strong> operation and records the analysis results.</li>
     * <li>The <strong>CreateNetworkReachableAnalysis</strong> operation supports multiple analyses on the same network path.</li>
     * <li>An Alibaba Cloud account can create up to 1,000 reachability analysis records.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a network reachability analysis task.</p>
     * 
     * @param request CreateNetworkReachableAnalysisRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateNetworkReachableAnalysisResponse
     */
    public CreateNetworkReachableAnalysisResponse createNetworkReachableAnalysisWithOptions(CreateNetworkReachableAnalysisRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkPathId)) {
            query.put("NetworkPathId", request.networkPathId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateNetworkReachableAnalysis"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateNetworkReachableAnalysisResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The <strong>CreateNetworkReachableAnalysis</strong> operation creates a reachability analysis task for the network path returned by the <strong>CreateNetworkPath</strong> operation and records the analysis results.</li>
     * <li>The <strong>CreateNetworkReachableAnalysis</strong> operation supports multiple analyses on the same network path.</li>
     * <li>An Alibaba Cloud account can create up to 1,000 reachability analysis records.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a network reachability analysis task.</p>
     * 
     * @param request CreateNetworkReachableAnalysisRequest
     * @return CreateNetworkReachableAnalysisResponse
     */
    public CreateNetworkReachableAnalysisResponse createNetworkReachableAnalysis(CreateNetworkReachableAnalysisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createNetworkReachableAnalysisWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network analysis path.</p>
     * 
     * @param tmpReq DeleteNetworkPathRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNetworkPathResponse
     */
    public DeleteNetworkPathResponse deleteNetworkPathWithOptions(DeleteNetworkPathRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteNetworkPathShrinkRequest request = new DeleteNetworkPathShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.networkPathIds)) {
            request.networkPathIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.networkPathIds, "NetworkPathIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkPathIdsShrink)) {
            query.put("NetworkPathIds", request.networkPathIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNetworkPath"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNetworkPathResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network analysis path.</p>
     * 
     * @param request DeleteNetworkPathRequest
     * @return DeleteNetworkPathResponse
     */
    public DeleteNetworkPathResponse deleteNetworkPath(DeleteNetworkPathRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteNetworkPathWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network reachability analysis task.</p>
     * 
     * @param tmpReq DeleteNetworkReachableAnalysisRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNetworkReachableAnalysisResponse
     */
    public DeleteNetworkReachableAnalysisResponse deleteNetworkReachableAnalysisWithOptions(DeleteNetworkReachableAnalysisRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteNetworkReachableAnalysisShrinkRequest request = new DeleteNetworkReachableAnalysisShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.networkReachableAnalysisIds)) {
            request.networkReachableAnalysisIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.networkReachableAnalysisIds, "NetworkReachableAnalysisIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkReachableAnalysisIdsShrink)) {
            query.put("NetworkReachableAnalysisIds", request.networkReachableAnalysisIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNetworkReachableAnalysis"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNetworkReachableAnalysisResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network reachability analysis task.</p>
     * 
     * @param request DeleteNetworkReachableAnalysisRequest
     * @return DeleteNetworkReachableAnalysisResponse
     */
    public DeleteNetworkReachableAnalysisResponse deleteNetworkReachableAnalysis(DeleteNetworkReachableAnalysisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteNetworkReachableAnalysisWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an inspection report.</p>
     * 
     * @param request DeleteNisInspectionReportRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNisInspectionReportResponse
     */
    public DeleteNisInspectionReportResponse deleteNisInspectionReportWithOptions(DeleteNisInspectionReportRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionReportId)) {
            query.put("InspectionReportId", request.inspectionReportId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNisInspectionReport"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNisInspectionReportResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an inspection report.</p>
     * 
     * @param request DeleteNisInspectionReportRequest
     * @return DeleteNisInspectionReportResponse
     */
    public DeleteNisInspectionReportResponse deleteNisInspectionReport(DeleteNisInspectionReportRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteNisInspectionReportWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an inspection task.</p>
     * 
     * @param request DeleteNisInspectionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNisInspectionTaskResponse
     */
    public DeleteNisInspectionTaskResponse deleteNisInspectionTaskWithOptions(DeleteNisInspectionTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNisInspectionTask"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNisInspectionTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an inspection task.</p>
     * 
     * @param request DeleteNisInspectionTaskRequest
     * @return DeleteNisInspectionTaskResponse
     */
    public DeleteNisInspectionTaskResponse deleteNisInspectionTask(DeleteNisInspectionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteNisInspectionTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of instances with exceptions in an inspection report.</p>
     * 
     * @param request DescribeNisInspectionRecommendationResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisInspectionRecommendationResourcesResponse
     */
    public DescribeNisInspectionRecommendationResourcesResponse describeNisInspectionRecommendationResourcesWithOptions(DescribeNisInspectionRecommendationResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionReportId)) {
            query.put("InspectionReportId", request.inspectionReportId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recommendationCode)) {
            query.put("RecommendationCode", request.recommendationCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisInspectionRecommendationResources"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisInspectionRecommendationResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of instances with exceptions in an inspection report.</p>
     * 
     * @param request DescribeNisInspectionRecommendationResourcesRequest
     * @return DescribeNisInspectionRecommendationResourcesResponse
     */
    public DescribeNisInspectionRecommendationResourcesResponse describeNisInspectionRecommendationResources(DescribeNisInspectionRecommendationResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisInspectionRecommendationResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of check items in an inspection report.</p>
     * 
     * @param tmpReq DescribeNisInspectionReportCheckItemsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisInspectionReportCheckItemsResponse
     */
    public DescribeNisInspectionReportCheckItemsResponse describeNisInspectionReportCheckItemsWithOptions(DescribeNisInspectionReportCheckItemsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeNisInspectionReportCheckItemsShrinkRequest request = new DescribeNisInspectionReportCheckItemsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceType)) {
            request.resourceTypeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceType, "ResourceType", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.riskLevel)) {
            request.riskLevelShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.riskLevel, "RiskLevel", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryCode)) {
            query.put("CategoryCode", request.categoryCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inspectionReportId)) {
            query.put("InspectionReportId", request.inspectionReportId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypeShrink)) {
            query.put("ResourceType", request.resourceTypeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelShrink)) {
            query.put("RiskLevel", request.riskLevelShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisInspectionReportCheckItems"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisInspectionReportCheckItemsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of check items in an inspection report.</p>
     * 
     * @param request DescribeNisInspectionReportCheckItemsRequest
     * @return DescribeNisInspectionReportCheckItemsResponse
     */
    public DescribeNisInspectionReportCheckItemsResponse describeNisInspectionReportCheckItems(DescribeNisInspectionReportCheckItemsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisInspectionReportCheckItemsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of an inspection report.</p>
     * 
     * @param request DescribeNisInspectionReportStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisInspectionReportStatusResponse
     */
    public DescribeNisInspectionReportStatusResponse describeNisInspectionReportStatusWithOptions(DescribeNisInspectionReportStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionReportId)) {
            query.put("InspectionReportId", request.inspectionReportId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisInspectionReportStatus"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisInspectionReportStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of an inspection report.</p>
     * 
     * @param request DescribeNisInspectionReportStatusRequest
     * @return DescribeNisInspectionReportStatusResponse
     */
    public DescribeNisInspectionReportStatusResponse describeNisInspectionReportStatus(DescribeNisInspectionReportStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisInspectionReportStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the summary of an inspection report.</p>
     * 
     * @param request DescribeNisInspectionReportSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisInspectionReportSummaryResponse
     */
    public DescribeNisInspectionReportSummaryResponse describeNisInspectionReportSummaryWithOptions(DescribeNisInspectionReportSummaryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionReportId)) {
            query.put("InspectionReportId", request.inspectionReportId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisInspectionReportSummary"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisInspectionReportSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the summary of an inspection report.</p>
     * 
     * @param request DescribeNisInspectionReportSummaryRequest
     * @return DescribeNisInspectionReportSummaryResponse
     */
    public DescribeNisInspectionReportSummaryResponse describeNisInspectionReportSummary(DescribeNisInspectionReportSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisInspectionReportSummaryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an inspection task.</p>
     * 
     * @param request DescribeNisInspectionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisInspectionTaskResponse
     */
    public DescribeNisInspectionTaskResponse describeNisInspectionTaskWithOptions(DescribeNisInspectionTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisInspectionTask"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisInspectionTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an inspection task.</p>
     * 
     * @param request DescribeNisInspectionTaskRequest
     * @return DescribeNisInspectionTaskResponse
     */
    public DescribeNisInspectionTaskResponse describeNisInspectionTask(DescribeNisInspectionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisInspectionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><a href="https://www.alibabacloud.com/help/en/nis/product-overview/billing-method-new-version">Make sure that you fully understand the billing methods and pricing of NIS Traffic Analysis before you call this operation.</a>
     * Supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC flow log network traffic analysis</li>
     * <li>Public network VPC flow log network traffic analysis</li>
     * <li>All TR flow log network traffic analysis</li>
     * <li>Internet Shared Bandwidth metric analysis</li>
     * </ul>
     * <h2>VPC flow logs - All VPC flow log query and analysis results</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionId</td>
     * <td>string</td>
     * <td>The region where the flow log resides.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VpcId</td>
     * <td>string</td>
     * <td>The virtual private cloud (VPC) ID.</td>
     * <td>vpc-m5ec6i0h5xss***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VSwitchId</td>
     * <td>string</td>
     * <td>The vSwitch ID.</td>
     * <td>vsw-2zeekevlh****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NetworkInterfaceId</td>
     * <td>string</td>
     * <td>The elastic network interface controller (NIC) ID.</td>
     * <td>eni-8vbf2jxul***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>EcsId</td>
     * <td>string</td>
     * <td>The ID of the management node ECS instance.</td>
     * <td>i-uf6i1zi6yhq7h***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TrafficPath</td>
     * <td>string</td>
     * <td>The traffic path.</td>
     * <td>all</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RoundTripTime</td>
     * <td>number</td>
     * <td>The TCP round-trip time (RTT).</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>VPC flow logs - Public network VPC flow log query and analysis results</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionId</td>
     * <td>string</td>
     * <td>The region where the flow log resides.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VpcId</td>
     * <td>string</td>
     * <td>The virtual private cloud (VPC) ID.</td>
     * <td>vpc-m5ec6i0h5xss***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VSwitchId</td>
     * <td>string</td>
     * <td>The vSwitch ID.</td>
     * <td>vsw-2zeekevlh****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NetworkInterfaceId</td>
     * <td>string</td>
     * <td>The elastic network interface controller (NIC) ID.</td>
     * <td>eni-8vbf2jxul***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>EcsId</td>
     * <td>string</td>
     * <td>The ID of the management node ECS instance.</td>
     * <td>i-uf6i1zi6yhq7h***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TrafficPath</td>
     * <td>string</td>
     * <td>The traffic path.</td>
     * <td>all</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientCountry</td>
     * <td>string</td>
     * <td>The country or region of the client.</td>
     * <td>China</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientProvince</td>
     * <td>string</td>
     * <td>The province of the client.</td>
     * <td>Hong Kong SAR</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientCity</td>
     * <td>string</td>
     * <td>The city of the client.</td>
     * <td>Kowloon</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientIsp</td>
     * <td>string</td>
     * <td>The Internet service provider (ISP).</td>
     * <td>Alibaba Cloud</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientAsn</td>
     * <td>string</td>
     * <td>The autonomous system number (ASN).</td>
     * <td>45102</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RoundTripTime</td>
     * <td>number</td>
     * <td>The TCP round-trip time (RTT).</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow logs - TR cross-region scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point (DSCP).</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The network instance connection ID.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The forward router instance ID.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The forward router peer connection instance ID.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow logs - VPC connection traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceVSwitchId</td>
     * <td>string</td>
     * <td>The ID of the vSwitch to which the source transit router ENI belongs.</td>
     * <td>vsw-ikfdkevlhxpqxuz****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceNetworkInterface</td>
     * <td>string</td>
     * <td>The source transit router ENI.</td>
     * <td>eni-8vbf2jxulma***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAvailableZone</td>
     * <td>string</td>
     * <td>The source zone ID.</td>
     * <td>cn-hangzhou-j</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationVSwitchId</td>
     * <td>string</td>
     * <td>The ID of the vSwitch to which the destination transit router ENI belongs.</td>
     * <td>vsw-ikfdkevlhxpqxuz****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationNetworkInterface</td>
     * <td>string</td>
     * <td>The destination transit router ENI.</td>
     * <td>eni-7kcf2jxulma***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAvailableZone</td>
     * <td>string</td>
     * <td>The destination zone ID.</td>
     * <td>cn-hangzhou-j</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - VBR access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - ECR access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - VPN access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: Inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: Outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point (DSCP).</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The network instance connection ID.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance used for forward routing.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection used for forward routing.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The source network instance ID.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The destination network instance ID.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no route.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>Internet Shared Bandwidth metric analysis (CBWP metric analysis)</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: Inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: Outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PublicIpAddress</td>
     * <td>string</td>
     * <td>The public IP address of the attached EIP.</td>
     * <td>118.31.***.86</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>InstanceId</td>
     * <td>string</td>
     * <td>The EIP ID attached to the Internet Shared Bandwidth.</td>
     * <td>eip-fb6wzjl9hm****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BindingResourceType</td>
     * <td>string</td>
     * <td>The type of the instance resource attached to the EIP.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Valid values:</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_ECS: ECS instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_ENI: Server Load Balancer (SLB) instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_NAT: NAT gateway</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_SLB: elastic network interface controller (NIC) instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ HAVIP_ECS: high-availability (active) virtual IP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ TARGET_IP: IP address</td>
     * <td>EIP_NAT</td>
     * <td>EIP_ECS / EIP_ENI / EIP_NAT / EIP_SLB / HAVIP_ECS / TARGET_IP</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BindingResourceId</td>
     * <td>string</td>
     * <td>The instance resource attached to the EIP.</td>
     * <td>ngw-ufwerthgvc*****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries the NIS traffic ranking analysis results.</p>
     * 
     * @param request DescribeNisTrafficRankingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNisTrafficRankingResponse
     */
    public DescribeNisTrafficRankingResponse describeNisTrafficRankingWithOptions(DescribeNisTrafficRankingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nisTrafficRankingId)) {
            query.put("NisTrafficRankingId", request.nisTrafficRankingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNisTrafficRanking"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNisTrafficRankingResponse());
    }

    /**
     * <b>description</b> :
     * <p><a href="https://www.alibabacloud.com/help/en/nis/product-overview/billing-method-new-version">Make sure that you fully understand the billing methods and pricing of NIS Traffic Analysis before you call this operation.</a>
     * Supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC flow log network traffic analysis</li>
     * <li>Public network VPC flow log network traffic analysis</li>
     * <li>All TR flow log network traffic analysis</li>
     * <li>Internet Shared Bandwidth metric analysis</li>
     * </ul>
     * <h2>VPC flow logs - All VPC flow log query and analysis results</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionId</td>
     * <td>string</td>
     * <td>The region where the flow log resides.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VpcId</td>
     * <td>string</td>
     * <td>The virtual private cloud (VPC) ID.</td>
     * <td>vpc-m5ec6i0h5xss***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VSwitchId</td>
     * <td>string</td>
     * <td>The vSwitch ID.</td>
     * <td>vsw-2zeekevlh****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NetworkInterfaceId</td>
     * <td>string</td>
     * <td>The elastic network interface controller (NIC) ID.</td>
     * <td>eni-8vbf2jxul***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>EcsId</td>
     * <td>string</td>
     * <td>The ID of the management node ECS instance.</td>
     * <td>i-uf6i1zi6yhq7h***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TrafficPath</td>
     * <td>string</td>
     * <td>The traffic path.</td>
     * <td>all</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RoundTripTime</td>
     * <td>number</td>
     * <td>The TCP round-trip time (RTT).</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>VPC flow logs - Public network VPC flow log query and analysis results</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionId</td>
     * <td>string</td>
     * <td>The region where the flow log resides.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VpcId</td>
     * <td>string</td>
     * <td>The virtual private cloud (VPC) ID.</td>
     * <td>vpc-m5ec6i0h5xss***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>VSwitchId</td>
     * <td>string</td>
     * <td>The vSwitch ID.</td>
     * <td>vsw-2zeekevlh****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NetworkInterfaceId</td>
     * <td>string</td>
     * <td>The elastic network interface controller (NIC) ID.</td>
     * <td>eni-8vbf2jxul***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>EcsId</td>
     * <td>string</td>
     * <td>The ID of the management node ECS instance.</td>
     * <td>i-uf6i1zi6yhq7h***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TrafficPath</td>
     * <td>string</td>
     * <td>The traffic path.</td>
     * <td>all</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientCountry</td>
     * <td>string</td>
     * <td>The country or region of the client.</td>
     * <td>China</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientProvince</td>
     * <td>string</td>
     * <td>The province of the client.</td>
     * <td>Hong Kong SAR</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientCity</td>
     * <td>string</td>
     * <td>The city of the client.</td>
     * <td>Kowloon</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientIsp</td>
     * <td>string</td>
     * <td>The Internet service provider (ISP).</td>
     * <td>Alibaba Cloud</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>ClientAsn</td>
     * <td>string</td>
     * <td>The autonomous system number (ASN).</td>
     * <td>45102</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RoundTripTime</td>
     * <td>number</td>
     * <td>The TCP round-trip time (RTT).</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow logs - TR cross-region scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on Alibaba Cloud network resource instances. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point (DSCP).</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The network instance connection ID.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The forward router instance ID.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The forward router peer connection instance ID.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow logs - VPC connection traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The paging token. Set the value to the NextToken value returned from the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>The RPC response.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The paging token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceVSwitchId</td>
     * <td>string</td>
     * <td>The ID of the vSwitch to which the source transit router ENI belongs.</td>
     * <td>vsw-ikfdkevlhxpqxuz****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceNetworkInterface</td>
     * <td>string</td>
     * <td>The source transit router ENI.</td>
     * <td>eni-8vbf2jxulma***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAvailableZone</td>
     * <td>string</td>
     * <td>The source zone ID.</td>
     * <td>cn-hangzhou-j</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationVSwitchId</td>
     * <td>string</td>
     * <td>The ID of the vSwitch to which the destination transit router ENI belongs.</td>
     * <td>vsw-ikfdkevlhxpqxuz****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationNetworkInterface</td>
     * <td>string</td>
     * <td>The destination transit router ENI.</td>
     * <td>eni-7kcf2jxulma***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAvailableZone</td>
     * <td>string</td>
     * <td>The destination zone ID.</td>
     * <td>cn-hangzhou-j</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - VBR access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - ECR access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The running status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point.</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the network instance connection.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The ID of the source network instance.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The ID of the destination network instance.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no routing.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>TR flow log - VPN access traffic scenario analysis results.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example value</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter value returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: Inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: Outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceIp</td>
     * <td>string</td>
     * <td>The source IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>47.92.245.***</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourcePort</td>
     * <td>string</td>
     * <td>The source port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>5432</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationIp</td>
     * <td>string</td>
     * <td>The destination IP address.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 2-tuple statistics are collected.</td>
     * <td>192.168.***.0</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationPort</td>
     * <td>string</td>
     * <td>The destination port.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>23</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Protocol</td>
     * <td>string</td>
     * <td>The network protocol.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● This field is returned only when 5-tuple statistics are collected.</td>
     * <td>TCP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Dscp</td>
     * <td>string</td>
     * <td>The differentiated services code point (DSCP).</td>
     * <td>0</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>SourceRegionNo</td>
     * <td>string</td>
     * <td>The source region ID.</td>
     * <td>cn-hangzhou</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterAttachmentId</td>
     * <td>string</td>
     * <td>The network instance connection ID.</td>
     * <td>tr-attach-bfde1cd4cj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterId</td>
     * <td>string</td>
     * <td>The ID of the transit router instance used for forward routing.</td>
     * <td>tr-2zefvwy2fz3444***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterPairAttachmentId</td>
     * <td>string</td>
     * <td>The ID of the transit router peering connection used for forward routing.</td>
     * <td>tr-attach-okvj1cd4cjp***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceResourceId</td>
     * <td>string</td>
     * <td>The source network instance ID.</td>
     * <td>tr-attach-hvve1cd4cjpj***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterSourceAccountId</td>
     * <td>string</td>
     * <td>The account ID of the source network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationResourceId</td>
     * <td>string</td>
     * <td>The destination network instance ID.</td>
     * <td>tr-attach-bfve1cd4cjp****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TransitRouterDestinationAccountId</td>
     * <td>string</td>
     * <td>The account ID of the destination network instance.</td>
     * <td>1906814138***</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BytesRate</td>
     * <td>number</td>
     * <td>The traffic proportion.</td>
     * <td>0.2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostNoRoute</td>
     * <td>number</td>
     * <td>The packet loss count due to no route.</td>
     * <td>2</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostBlackhole</td>
     * <td>number</td>
     * <td>The packet loss count due to blackhole routing.</td>
     * <td>4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PacketsLostTTLExpired</td>
     * <td>number</td>
     * <td>The packet loss count due to TTL timeout.</td>
     * <td>7</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <hr>
     * <h2>Internet Shared Bandwidth metric analysis (CBWP metric analysis)</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The query token. The value is the NextToken parameter returned by the previous API call.</td>
     * <td>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>-</td>
     * <td>object</td>
     * <td>RpcResponse</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the network traffic analysis result.</td>
     * <td>task-7619ecb1db9148bab9f4</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Status</td>
     * <td>string</td>
     * <td>The status of the node.</td>
     * <td>Complete</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>NextToken</td>
     * <td>string</td>
     * <td>The token for the next query.</td>
     * <td>LoeJLhK0fsDqYoXkXieZUqB2vWnccJtVnsyKu9KxFFOMQxtV8XckOg5lk7F2bhC+</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>MaxResults</td>
     * <td>integer</td>
     * <td>The paging size. Valid values: 1 to 100. Default value: 20.</td>
     * <td>20</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TotalCount</td>
     * <td>integer</td>
     * <td>The total number of returned entries.</td>
     * <td>72</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>FlowRankingList</td>
     * <td>array</td>
     * <td>The list of network traffic analysis results.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>FlowRankingList element structure</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>The traffic direction based on the Alibaba Cloud network resource instance. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● in: Inbound traffic.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● out: Outbound traffic.</td>
     * <td>in</td>
     * <td>-in / -out</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>PublicIpAddress</td>
     * <td>string</td>
     * <td>The public IP address of the attached EIP.</td>
     * <td>118.31.***.86</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>InstanceId</td>
     * <td>string</td>
     * <td>The EIP ID attached to the Internet Shared Bandwidth.</td>
     * <td>eip-fb6wzjl9hm****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BindingResourceType</td>
     * <td>string</td>
     * <td>The type of the instance resource attached to the EIP.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Valid values:</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_ECS: ECS instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_ENI: Server Load Balancer (SLB) instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_NAT: NAT gateway</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ EIP_SLB: elastic network interface controller (NIC) instance</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ HAVIP_ECS: high-availability (active) virtual IP</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>○ TARGET_IP: IP address</td>
     * <td>EIP_NAT</td>
     * <td>EIP_ECS / EIP_ENI / EIP_NAT / EIP_SLB / HAVIP_ECS / TARGET_IP</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>BindingResourceId</td>
     * <td>string</td>
     * <td>The instance resource attached to the EIP.</td>
     * <td>ngw-ufwerthgvc*****</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Bytes</td>
     * <td>number</td>
     * <td>The bandwidth.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Packets</td>
     * <td>number</td>
     * <td>The number of packets.</td>
     * <td>100</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries the NIS traffic ranking analysis results.</p>
     * 
     * @param request DescribeNisTrafficRankingRequest
     * @return DescribeNisTrafficRankingResponse
     */
    public DescribeNisTrafficRankingResponse describeNisTrafficRanking(DescribeNisTrafficRankingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNisTrafficRankingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the ranking of public network traffic details at 1-tuple, 2-tuple, and 5-tuple granularities, and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetInternetTuple is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param tmpReq GetInternetTupleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetInternetTupleResponse
     */
    @Deprecated
    // Deprecated
    public GetInternetTupleResponse getInternetTupleWithOptions(GetInternetTupleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetInternetTupleShrinkRequest request = new GetInternetTupleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.cloudIpList)) {
            request.cloudIpListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.cloudIpList, "CloudIpList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.instanceList)) {
            request.instanceListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.instanceList, "InstanceList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudIp)) {
            query.put("CloudIp", request.cloudIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudIpListShrink)) {
            query.put("CloudIpList", request.cloudIpListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudIsp)) {
            query.put("CloudIsp", request.cloudIsp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudPort)) {
            query.put("CloudPort", request.cloudPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceListShrink)) {
            query.put("InstanceList", request.instanceListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherCity)) {
            query.put("OtherCity", request.otherCity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherCountry)) {
            query.put("OtherCountry", request.otherCountry);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherIp)) {
            query.put("OtherIp", request.otherIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherIsp)) {
            query.put("OtherIsp", request.otherIsp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherPort)) {
            query.put("OtherPort", request.otherPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            query.put("Protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tupleType)) {
            query.put("TupleType", request.tupleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useMultiAccount)) {
            query.put("UseMultiAccount", request.useMultiAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetInternetTuple"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetInternetTupleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the ranking of public network traffic details at 1-tuple, 2-tuple, and 5-tuple granularities, and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetInternetTuple is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param request GetInternetTupleRequest
     * @return GetInternetTupleResponse
     */
    @Deprecated
    // Deprecated
    public GetInternetTupleResponse getInternetTuple(GetInternetTupleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getInternetTupleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the real-time SNAT forwarding data rankings for a NAT gateway.</p>
     * 
     * @deprecated OpenAPI GetNatTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param request GetNatTopNRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNatTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetNatTopNResponse getNatTopNWithOptions(GetNatTopNRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ip)) {
            query.put("Ip", request.ip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.natGatewayId)) {
            query.put("NatGatewayId", request.natGatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNatTopN"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNatTopNResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the real-time SNAT forwarding data rankings for a NAT gateway.</p>
     * 
     * @deprecated OpenAPI GetNatTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param request GetNatTopNRequest
     * @return GetNatTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetNatTopNResponse getNatTopN(GetNatTopNRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNatTopNWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>GetNetworkReachableAnalysis</em>* is an asynchronous operation. The system returns a task ID, but the network reachability analysis result has not been obtained yet because the background task is still in progress. You can query the status of the network reachability analysis task: </p>
     * <ul>
     * <li>When the network reachability analysis task is in the <strong>init</strong> state, the task is in progress.</li>
     * <li>When the network reachability analysis task is in the <strong>finish</strong> state, the task is complete and you can obtain the results.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Calls the GetNetworkReachableAnalysis operation to obtain the results of a network reachability analysis task.</p>
     * 
     * @param request GetNetworkReachableAnalysisRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNetworkReachableAnalysisResponse
     */
    public GetNetworkReachableAnalysisResponse getNetworkReachableAnalysisWithOptions(GetNetworkReachableAnalysisRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkReachableAnalysisId)) {
            query.put("NetworkReachableAnalysisId", request.networkReachableAnalysisId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNetworkReachableAnalysis"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNetworkReachableAnalysisResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>GetNetworkReachableAnalysis</em>* is an asynchronous operation. The system returns a task ID, but the network reachability analysis result has not been obtained yet because the background task is still in progress. You can query the status of the network reachability analysis task: </p>
     * <ul>
     * <li>When the network reachability analysis task is in the <strong>init</strong> state, the task is in progress.</li>
     * <li>When the network reachability analysis task is in the <strong>finish</strong> state, the task is complete and you can obtain the results.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Calls the GetNetworkReachableAnalysis operation to obtain the results of a network reachability analysis task.</p>
     * 
     * @param request GetNetworkReachableAnalysisRequest
     * @return GetNetworkReachableAnalysisResponse
     */
    public GetNetworkReachableAnalysisResponse getNetworkReachableAnalysis(GetNetworkReachableAnalysisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNetworkReachableAnalysisWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Synchronization description for data query results:</p>
     * <ul>
     * <li>API data is synchronized every 6 hours. Current network analysis data can be queried only after 6 hours.
     * Supported analysis scenarios: </li>
     * <li>Cross-zone internal network performance observation dashboard scenario</li>
     * <li>Cross-region internal network performance observation dashboard scenario</li>
     * </ul>
     * <h2>Cross-zone internal network performance observation dashboard scenario</h2>
     * <p><strong>Description</strong></p>
     * <ul>
     * <li><p>If the query time span exceeds 5 days, the query result returns one data point per day.</p>
     * </li>
     * <li><p>If the query time span exceeds 1 day, the query result returns one data point per hour.</p>
     * </li>
     * <li><p>If the query time span is less than 1 day, the query result returns one data point every 5 minutes.</p>
     * </li>
     * </ul>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which specifies that cross-zone performance monitoring trends are queried.</td>
     * </tr>
     * <tr>
     * <td>MetricName</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric whose trends you want to query. Set the value to <strong>rtt</strong>, which specifies the round-trip time (RTT) of the probe.</td>
     * </tr>
     * <tr>
     * <td>Dimensions</td>
     * <td>object[\]</td>
     * <td>Yes</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>SourceZone</strong>: the source zone of the probe. This parameter is required.</li>
     * <li><strong>DestinationZone</strong>: the destination zone of the probe. This parameter is required. |
     * | \-Value | string | Yes | The value of the filter condition. Examples:</li>
     * <li>SourceZone: cn-hangzhou-j</li>
     * <li>DestinationZone: cn-hangzhou-k |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>object</td>
     * <td>The cloud network metric trends data object.</td>
     * </tr>
     * <tr>
     * <td>Metrics</td>
     * <td>array</td>
     * <td>The metric trends collection.</td>
     * </tr>
     * <tr>
     * <td>\-TimeStamp</td>
     * <td>long</td>
     * <td>The UNIX timestamp in milliseconds.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>double</td>
     * <td>The metric value corresponding to the <strong>MetricName</strong> request parameter.</td>
     * </tr>
     * <tr>
     * <td>Unit</td>
     * <td>String</td>
     * <td>The unit of the <strong>Value</strong> parameter.</td>
     * </tr>
     * </tbody></table>
     * <h2><strong>Cross-region internal network performance observation dashboard scenario</strong></h2>
     * <p><strong>Description</strong></p>
     * <ul>
     * <li><p>If the query time span exceeds 5 days, the query result returns one data point per day.</p>
     * </li>
     * <li><p>If the query time span exceeds 1 day, the query result returns one data point per hour.</p>
     * </li>
     * <li><p>If the query time span is less than 1 day, the query result returns one data point every 5 minutes.</p>
     * </li>
     * </ul>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which specifies that cross-region performance observation rankings are queried.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The probe direction. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>in</strong>: probes destined for the region specified by RegionNo.</li>
     * <li><strong>out</strong>: probes originating from the region specified by RegionNo. |
     * | MetricName | string | Yes | The metric whose trends you want to query. Set the value to <strong>rtt</strong>, which specifies the round-trip time (RTT) of the probe. |
     * | Dimensions | object[\] | No | The filter conditions. |
     * | \-Name | string | No | The filter condition. Set the value to <strong>DestinationRegionNo</strong>, which specifies the destination region of the probe. This parameter is required. |
     * | \-Value | string | No | The ID of the destination region. Example: DestinationRegionNo: cn-shenzhen. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>object</td>
     * <td>The cloud network metric trends data object.</td>
     * </tr>
     * <tr>
     * <td>Metrics</td>
     * <td>array</td>
     * <td>The metric trends collection.</td>
     * </tr>
     * <tr>
     * <td>\-TimeStamp</td>
     * <td>long</td>
     * <td>The UNIX timestamp in milliseconds.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>double</td>
     * <td>The metric value corresponding to the <strong>MetricName</strong> request parameter.</td>
     * </tr>
     * <tr>
     * <td>Unit</td>
     * <td>String</td>
     * <td>The unit of the <strong>Value</strong> parameter.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Retrieves detailed metric trends for monitoring metrics in specified Network Intelligence Service (NIS) network analysis scenarios, including metric trends for traffic metrics in network traffic analysis scenarios and metric trends for performance metrics in performance observation scenarios.</p>
     * 
     * @param tmpReq GetNisNetworkMetricsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNisNetworkMetricsResponse
     */
    public GetNisNetworkMetricsResponse getNisNetworkMetricsWithOptions(GetNisNetworkMetricsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetNisNetworkMetricsShrinkRequest request = new GetNisNetworkMetricsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dimensions)) {
            request.dimensionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dimensions, "Dimensions", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dimensionsShrink)) {
            query.put("Dimensions", request.dimensionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricName)) {
            query.put("MetricName", request.metricName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionNo)) {
            query.put("RegionNo", request.regionNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanBy)) {
            query.put("ScanBy", request.scanBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stepMinutes)) {
            query.put("StepMinutes", request.stepMinutes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useCrossAccount)) {
            query.put("UseCrossAccount", request.useCrossAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNisNetworkMetrics"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNisNetworkMetricsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Synchronization description for data query results:</p>
     * <ul>
     * <li>API data is synchronized every 6 hours. Current network analysis data can be queried only after 6 hours.
     * Supported analysis scenarios: </li>
     * <li>Cross-zone internal network performance observation dashboard scenario</li>
     * <li>Cross-region internal network performance observation dashboard scenario</li>
     * </ul>
     * <h2>Cross-zone internal network performance observation dashboard scenario</h2>
     * <p><strong>Description</strong></p>
     * <ul>
     * <li><p>If the query time span exceeds 5 days, the query result returns one data point per day.</p>
     * </li>
     * <li><p>If the query time span exceeds 1 day, the query result returns one data point per hour.</p>
     * </li>
     * <li><p>If the query time span is less than 1 day, the query result returns one data point every 5 minutes.</p>
     * </li>
     * </ul>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which specifies that cross-zone performance monitoring trends are queried.</td>
     * </tr>
     * <tr>
     * <td>MetricName</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric whose trends you want to query. Set the value to <strong>rtt</strong>, which specifies the round-trip time (RTT) of the probe.</td>
     * </tr>
     * <tr>
     * <td>Dimensions</td>
     * <td>object[\]</td>
     * <td>Yes</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>SourceZone</strong>: the source zone of the probe. This parameter is required.</li>
     * <li><strong>DestinationZone</strong>: the destination zone of the probe. This parameter is required. |
     * | \-Value | string | Yes | The value of the filter condition. Examples:</li>
     * <li>SourceZone: cn-hangzhou-j</li>
     * <li>DestinationZone: cn-hangzhou-k |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>object</td>
     * <td>The cloud network metric trends data object.</td>
     * </tr>
     * <tr>
     * <td>Metrics</td>
     * <td>array</td>
     * <td>The metric trends collection.</td>
     * </tr>
     * <tr>
     * <td>\-TimeStamp</td>
     * <td>long</td>
     * <td>The UNIX timestamp in milliseconds.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>double</td>
     * <td>The metric value corresponding to the <strong>MetricName</strong> request parameter.</td>
     * </tr>
     * <tr>
     * <td>Unit</td>
     * <td>String</td>
     * <td>The unit of the <strong>Value</strong> parameter.</td>
     * </tr>
     * </tbody></table>
     * <h2><strong>Cross-region internal network performance observation dashboard scenario</strong></h2>
     * <p><strong>Description</strong></p>
     * <ul>
     * <li><p>If the query time span exceeds 5 days, the query result returns one data point per day.</p>
     * </li>
     * <li><p>If the query time span exceeds 1 day, the query result returns one data point per hour.</p>
     * </li>
     * <li><p>If the query time span is less than 1 day, the query result returns one data point every 5 minutes.</p>
     * </li>
     * </ul>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which specifies that cross-region performance observation rankings are queried.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The probe direction. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>in</strong>: probes destined for the region specified by RegionNo.</li>
     * <li><strong>out</strong>: probes originating from the region specified by RegionNo. |
     * | MetricName | string | Yes | The metric whose trends you want to query. Set the value to <strong>rtt</strong>, which specifies the round-trip time (RTT) of the probe. |
     * | Dimensions | object[\] | No | The filter conditions. |
     * | \-Name | string | No | The filter condition. Set the value to <strong>DestinationRegionNo</strong>, which specifies the destination region of the probe. This parameter is required. |
     * | \-Value | string | No | The ID of the destination region. Example: DestinationRegionNo: cn-shenzhen. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>object</td>
     * <td>The cloud network metric trends data object.</td>
     * </tr>
     * <tr>
     * <td>Metrics</td>
     * <td>array</td>
     * <td>The metric trends collection.</td>
     * </tr>
     * <tr>
     * <td>\-TimeStamp</td>
     * <td>long</td>
     * <td>The UNIX timestamp in milliseconds.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>double</td>
     * <td>The metric value corresponding to the <strong>MetricName</strong> request parameter.</td>
     * </tr>
     * <tr>
     * <td>Unit</td>
     * <td>String</td>
     * <td>The unit of the <strong>Value</strong> parameter.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Retrieves detailed metric trends for monitoring metrics in specified Network Intelligence Service (NIS) network analysis scenarios, including metric trends for traffic metrics in network traffic analysis scenarios and metric trends for performance metrics in performance observation scenarios.</p>
     * 
     * @param request GetNisNetworkMetricsRequest
     * @return GetNisNetworkMetricsResponse
     */
    public GetNisNetworkMetricsResponse getNisNetworkMetrics(GetNisNetworkMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNisNetworkMetricsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Supported analysis scenarios: </p>
     * <ul>
     * <li>Internet performance observability dashboard scenario</li>
     * <li>Cross-zone internal network performance observability dashboard scenario</li>
     * <li>Cross-region internal network performance observability dashboard scenario</li>
     * </ul>
     * <h2>Internet performance observability dashboard scenario</h2>
     * <p><strong>Note</strong>
     * You do not need to specify a time. The latest probing results are queried.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region where the probing source is located.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>InternetProbing</strong>, which indicates querying the Internet performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>out</strong>, which indicates that the probing direction is outbound traffic.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Valid values: - <strong>Country</strong>: the probed country. - <strong>CountryIsp</strong>: the probed country and ISP. - <strong>Province</strong>: the probed province. - <strong>ProvinceIsp</strong>: the probed province and ISP.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed round-trip time (RTT).</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>No</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>Country</strong>: the probed country.</li>
     * <li><strong>Province</strong>: the probed province. </li>
     * <li><strong>Isp</strong>: the probed ISP. |
     * | \-Value | string | No | The value of the filter condition. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>Country</td>
     * <td>string</td>
     * <td>The probed country.</td>
     * </tr>
     * <tr>
     * <td>Province</td>
     * <td>string</td>
     * <td>The probed province.</td>
     * </tr>
     * <tr>
     * <td>Isp</td>
     * <td>string</td>
     * <td>The probed ISP.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * <h2>Cross-zone internal network performance observability dashboard scenario</h2>
     * <p><strong>Note</strong>
     * The maximum query time span is 1 hour.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which indicates querying the cross-zone performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Because the probing source or destination must be specified in the <strong>Filter</strong> parameter, the direction is already determined. Therefore, specifying <strong>in</strong> or <strong>out</strong> has no effect.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Set the value to <strong>ZonePair</strong>, which indicates aggregation and analysis by zone pair.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed RTT.</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>Yes</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>SourceZone</strong>: the source zone for probing.</li>
     * <li><strong>DestinationZone</strong>: the destination zone for probing.
     *  <strong>Note:</strong> You must specify at least one of <strong>SourceZone</strong> and <strong>DestinationZone</strong>. |
     * | \-Value | string | Yes | The value of the filter condition. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>SourceZone</td>
     * <td>string</td>
     * <td>The source zone for probing.</td>
     * </tr>
     * <tr>
     * <td>DestinationZone</td>
     * <td>string</td>
     * <td>The destination zone for probing.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * <h2><strong>Cross-region internal network performance observability dashboard scenario</strong></h2>
     * <p><strong>Note</strong>
     * The maximum query time span is 24 hours. If no time span is specified, the data of the last 1 hour is queried by default.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which indicates querying the cross-region performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The probing direction. Valid values: - <strong>in</strong>: probing with RegionNo as the destination. - <strong>out</strong>: probing with RegionNo as the source.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Set the value to <strong>RegionPair</strong>, which indicates aggregation and analysis by region pair.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed RTT.</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>No</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The filter condition. Set the value to <strong>DestinationRegionNo</strong>. When <strong>Direction</strong> is set to <strong>out</strong>, you can specify this parameter to indicate the destination region for probing.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The destination region.</td>
     * </tr>
     * </tbody></table>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>The source region for probing.</td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region for probing.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Ranks and analyzes traffic flowing through different cloud network resources and sorts probing metrics for Alibaba Cloud performance observability by using sorting algorithms and data processing capabilities to help you quickly identify network bottlenecks, optimize resource allocation, and improve overall network efficiency.</p>
     * 
     * @param tmpReq GetNisNetworkRankingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNisNetworkRankingResponse
     */
    public GetNisNetworkRankingResponse getNisNetworkRankingWithOptions(GetNisNetworkRankingRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetNisNetworkRankingShrinkRequest request = new GetNisNetworkRankingShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "Filter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("Filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupBy)) {
            query.put("GroupBy", request.groupBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionNo)) {
            query.put("RegionNo", request.regionNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useCrossAccount)) {
            query.put("UseCrossAccount", request.useCrossAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNisNetworkRanking"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNisNetworkRankingResponse());
    }

    /**
     * <b>description</b> :
     * <p>Supported analysis scenarios: </p>
     * <ul>
     * <li>Internet performance observability dashboard scenario</li>
     * <li>Cross-zone internal network performance observability dashboard scenario</li>
     * <li>Cross-region internal network performance observability dashboard scenario</li>
     * </ul>
     * <h2>Internet performance observability dashboard scenario</h2>
     * <p><strong>Note</strong>
     * You do not need to specify a time. The latest probing results are queried.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region where the probing source is located.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>InternetProbing</strong>, which indicates querying the Internet performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>out</strong>, which indicates that the probing direction is outbound traffic.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Valid values: - <strong>Country</strong>: the probed country. - <strong>CountryIsp</strong>: the probed country and ISP. - <strong>Province</strong>: the probed province. - <strong>ProvinceIsp</strong>: the probed province and ISP.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed round-trip time (RTT).</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>No</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>Country</strong>: the probed country.</li>
     * <li><strong>Province</strong>: the probed province. </li>
     * <li><strong>Isp</strong>: the probed ISP. |
     * | \-Value | string | No | The value of the filter condition. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>Country</td>
     * <td>string</td>
     * <td>The probed country.</td>
     * </tr>
     * <tr>
     * <td>Province</td>
     * <td>string</td>
     * <td>The probed province.</td>
     * </tr>
     * <tr>
     * <td>Isp</td>
     * <td>string</td>
     * <td>The probed ISP.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * <h2>Cross-zone internal network performance observability dashboard scenario</h2>
     * <p><strong>Note</strong>
     * The maximum query time span is 1 hour.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which indicates querying the cross-zone performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Because the probing source or destination must be specified in the <strong>Filter</strong> parameter, the direction is already determined. Therefore, specifying <strong>in</strong> or <strong>out</strong> has no effect.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Set the value to <strong>ZonePair</strong>, which indicates aggregation and analysis by zone pair.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed RTT.</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>Yes</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The filter condition. Valid values:</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><strong>SourceZone</strong>: the source zone for probing.</li>
     * <li><strong>DestinationZone</strong>: the destination zone for probing.
     *  <strong>Note:</strong> You must specify at least one of <strong>SourceZone</strong> and <strong>DestinationZone</strong>. |
     * | \-Value | string | Yes | The value of the filter condition. |</li>
     * </ul>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>SourceZone</td>
     * <td>string</td>
     * <td>The source zone for probing.</td>
     * </tr>
     * <tr>
     * <td>DestinationZone</td>
     * <td>string</td>
     * <td>The destination zone for probing.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * <h2><strong>Cross-region internal network performance observability dashboard scenario</strong></h2>
     * <p><strong>Note</strong>
     * The maximum query time span is 24 hours. If no time span is specified, the data of the last 1 hour is queried by default.</p>
     * <h3><strong>Request parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The Alibaba Cloud region.</td>
     * </tr>
     * <tr>
     * <td>ResourceType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>Set the value to <strong>IntranetProbing</strong>, which indicates querying the cross-region performance observability rankings.</td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The probing direction. Valid values: - <strong>in</strong>: probing with RegionNo as the destination. - <strong>out</strong>: probing with RegionNo as the source.</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The dimension for metric ranking. Set the value to <strong>RegionPair</strong>, which indicates aggregation and analysis by region pair.</td>
     * </tr>
     * <tr>
     * <td>OrderBy</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The metric to be ranked. Set the value to <strong>rtt</strong>, which indicates the probed RTT.</td>
     * </tr>
     * <tr>
     * <td>Filter</td>
     * <td>object[\]</td>
     * <td>No</td>
     * <td>The filter conditions.</td>
     * </tr>
     * <tr>
     * <td>\-Name</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The filter condition. Set the value to <strong>DestinationRegionNo</strong>. When <strong>Direction</strong> is set to <strong>out</strong>, you can specify this parameter to indicate the destination region for probing.</td>
     * </tr>
     * <tr>
     * <td>\-Value</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The destination region.</td>
     * </tr>
     * </tbody></table>
     * <h3><strong>Response parameters</strong></h3>
     * <table>
     * <thead>
     * <tr>
     * <th><strong>Name</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * </tr>
     * <tr>
     * <td>Data</td>
     * <td>array</td>
     * <td>The collection of cloud network metric ranking data.</td>
     * </tr>
     * <tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>The source region for probing.</td>
     * </tr>
     * <tr>
     * <td>DestinationRegionNo</td>
     * <td>string</td>
     * <td>The destination region for probing.</td>
     * </tr>
     * <tr>
     * <td>RTT</td>
     * <td>double</td>
     * <td>The probed RTT. Unit: ms.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Ranks and analyzes traffic flowing through different cloud network resources and sorts probing metrics for Alibaba Cloud performance observability by using sorting algorithms and data processing capabilities to help you quickly identify network bottlenecks, optimize resource allocation, and improve overall network efficiency.</p>
     * 
     * @param request GetNisNetworkRankingRequest
     * @return GetNisNetworkRankingResponse
     */
    public GetNisNetworkRankingResponse getNisNetworkRanking(GetNisNetworkRankingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNisNetworkRankingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the metric trends of network traffic analysis.</p>
     * 
     * @param tmpReq GetNisTrafficMetricsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNisTrafficMetricsResponse
     */
    public GetNisTrafficMetricsResponse getNisTrafficMetricsWithOptions(GetNisTrafficMetricsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetNisTrafficMetricsShrinkRequest request = new GetNisTrafficMetricsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "Filter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("Filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricName)) {
            query.put("MetricName", request.metricName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionNo)) {
            query.put("RegionNo", request.regionNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanBy)) {
            query.put("ScanBy", request.scanBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stepMinutes)) {
            query.put("StepMinutes", request.stepMinutes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageInterval)) {
            query.put("StorageInterval", request.storageInterval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficAnalyzerId)) {
            query.put("TrafficAnalyzerId", request.trafficAnalyzerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficScenario)) {
            query.put("TrafficScenario", request.trafficScenario);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tupleDimension)) {
            query.put("TupleDimension", request.tupleDimension);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNisTrafficMetrics"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNisTrafficMetricsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the metric trends of network traffic analysis.</p>
     * 
     * @param request GetNisTrafficMetricsRequest
     * @return GetNisTrafficMetricsResponse
     */
    public GetNisTrafficMetricsResponse getNisTrafficMetrics(GetNisTrafficMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNisTrafficMetricsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ranking of cross-region traffic details. The query covers 1-tuple, 2-tuple, and 5-tuple granularities and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetTransitRouterFlowTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param tmpReq GetTransitRouterFlowTopNRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTransitRouterFlowTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetTransitRouterFlowTopNResponse getTransitRouterFlowTopNWithOptions(GetTransitRouterFlowTopNRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetTransitRouterFlowTopNShrinkRequest request = new GetTransitRouterFlowTopNShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.accountIds)) {
            request.accountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.accountIds, "AccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIdsShrink)) {
            query.put("AccountIds", request.accountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bandwithPackageId)) {
            query.put("BandwithPackageId", request.bandwithPackageId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cenId)) {
            query.put("CenId", request.cenId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupBy)) {
            query.put("GroupBy", request.groupBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherIp)) {
            query.put("OtherIp", request.otherIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherPort)) {
            query.put("OtherPort", request.otherPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherRegion)) {
            query.put("OtherRegion", request.otherRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            query.put("Protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thisIp)) {
            query.put("ThisIp", request.thisIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thisPort)) {
            query.put("ThisPort", request.thisPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thisRegion)) {
            query.put("ThisRegion", request.thisRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useMultiAccount)) {
            query.put("UseMultiAccount", request.useMultiAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTransitRouterFlowTopN"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTransitRouterFlowTopNResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ranking of cross-region traffic details. The query covers 1-tuple, 2-tuple, and 5-tuple granularities and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetTransitRouterFlowTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param request GetTransitRouterFlowTopNRequest
     * @return GetTransitRouterFlowTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetTransitRouterFlowTopNResponse getTransitRouterFlowTopN(GetTransitRouterFlowTopNRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTransitRouterFlowTopNWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ranking of hybrid cloud traffic details. The ranking covers 1-tuple, 2-tuple, and 5-tuple granularities and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetVbrFlowTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param tmpReq GetVbrFlowTopNRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVbrFlowTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetVbrFlowTopNResponse getVbrFlowTopNWithOptions(GetVbrFlowTopNRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetVbrFlowTopNShrinkRequest request = new GetVbrFlowTopNShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.accountIds)) {
            request.accountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.accountIds, "AccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIdsShrink)) {
            query.put("AccountIds", request.accountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachmentId)) {
            query.put("AttachmentId", request.attachmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cenId)) {
            query.put("CenId", request.cenId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudIp)) {
            query.put("CloudIp", request.cloudIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cloudPort)) {
            query.put("CloudPort", request.cloudPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupBy)) {
            query.put("GroupBy", request.groupBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherIp)) {
            query.put("OtherIp", request.otherIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherPort)) {
            query.put("OtherPort", request.otherPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            query.put("Protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useMultiAccount)) {
            query.put("UseMultiAccount", request.useMultiAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.virtualBorderRouterId)) {
            query.put("VirtualBorderRouterId", request.virtualBorderRouterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVbrFlowTopN"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVbrFlowTopNResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ranking of hybrid cloud traffic details. The ranking covers 1-tuple, 2-tuple, and 5-tuple granularities and supports sorting by metrics such as traffic volume and packet count.</p>
     * 
     * @deprecated OpenAPI GetVbrFlowTopN is deprecated, please use nis::2021-12-16::GetNisNetworkRanking instead.
     * 
     * @param request GetVbrFlowTopNRequest
     * @return GetVbrFlowTopNResponse
     */
    @Deprecated
    // Deprecated
    public GetVbrFlowTopNResponse getVbrFlowTopN(GetVbrFlowTopNRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVbrFlowTopNWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of product types for inspection objects.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListNisInspectionResourceTypeResponse
     */
    public ListNisInspectionResourceTypeResponse listNisInspectionResourceTypeWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListNisInspectionResourceType"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListNisInspectionResourceTypeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of product types for inspection objects.</p>
     * @return ListNisInspectionResourceTypeResponse
     */
    public ListNisInspectionResourceTypeResponse listNisInspectionResourceType() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listNisInspectionResourceTypeWithOptions(runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries inspection task reports.</p>
     * 
     * @param request ListNisInspectionTaskReportsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListNisInspectionTaskReportsResponse
     */
    public ListNisInspectionTaskReportsResponse listNisInspectionTaskReportsWithOptions(ListNisInspectionTaskReportsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListNisInspectionTaskReports"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListNisInspectionTaskReportsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries inspection task reports.</p>
     * 
     * @param request ListNisInspectionTaskReportsRequest
     * @return ListNisInspectionTaskReportsResponse
     */
    public ListNisInspectionTaskReportsResponse listNisInspectionTaskReports(ListNisInspectionTaskReportsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listNisInspectionTaskReportsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists network inspection tasks.</p>
     * 
     * @param request ListNisInspectionTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListNisInspectionTasksResponse
     */
    public ListNisInspectionTasksResponse listNisInspectionTasksWithOptions(ListNisInspectionTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionName)) {
            query.put("InspectionName", request.inspectionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inspectionProject)) {
            query.put("InspectionProject", request.inspectionProject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListNisInspectionTasks"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListNisInspectionTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists network inspection tasks.</p>
     * 
     * @param request ListNisInspectionTasksRequest
     * @return ListNisInspectionTasksResponse
     */
    public ListNisInspectionTasksResponse listNisInspectionTasks(ListNisInspectionTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listNisInspectionTasksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>调用本接口，查询当前账号下指定分析器或数据源的映射信息。
     * <code>TrafficAnalyzerId</code> 和 <code>DataSourceId</code> 至少填写一个。即使指定了 <code>MappingId</code> 或 <code>MappingName</code>，也需要满足这一条件。
     * 多个有效筛选条件按“且”的关系组合，ID、地域、类型及映射名称使用完整值匹配。可选筛选条件不使用时请省略，不要传入空字符串。
     * 按数据源 ID 查询时，如果该数据源没有映射，可能返回 <code>ResourceNotFound.DataSourceId</code>。查询某个分析器下是否存在映射，建议传入分析器 ID，并使用 <code>MappingId</code> 进一步筛选。
     * 首次查询不传 <code>NextToken</code>。如响应包含非空令牌，将其原样传入下一次请求并保持查询条件一致，一直查询到不再返回有效令牌。不要仅根据本页记录数量判断是否还有下一页。</p>
     * 
     * <b>summary</b> : 
     * <p>查询数据源信息</p>
     * 
     * @param request ListNisTrafficAnalyzerDataMappingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListNisTrafficAnalyzerDataMappingsResponse
     */
    public ListNisTrafficAnalyzerDataMappingsResponse listNisTrafficAnalyzerDataMappingsWithOptions(ListNisTrafficAnalyzerDataMappingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceId)) {
            query.put("DataSourceId", request.dataSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceRegionId)) {
            query.put("DataSourceRegionId", request.dataSourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceType)) {
            query.put("DataSourceType", request.dataSourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingId)) {
            query.put("MappingId", request.mappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingName)) {
            query.put("MappingName", request.mappingName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficAnalyzerId)) {
            query.put("TrafficAnalyzerId", request.trafficAnalyzerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListNisTrafficAnalyzerDataMappings"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListNisTrafficAnalyzerDataMappingsResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用本接口，查询当前账号下指定分析器或数据源的映射信息。
     * <code>TrafficAnalyzerId</code> 和 <code>DataSourceId</code> 至少填写一个。即使指定了 <code>MappingId</code> 或 <code>MappingName</code>，也需要满足这一条件。
     * 多个有效筛选条件按“且”的关系组合，ID、地域、类型及映射名称使用完整值匹配。可选筛选条件不使用时请省略，不要传入空字符串。
     * 按数据源 ID 查询时，如果该数据源没有映射，可能返回 <code>ResourceNotFound.DataSourceId</code>。查询某个分析器下是否存在映射，建议传入分析器 ID，并使用 <code>MappingId</code> 进一步筛选。
     * 首次查询不传 <code>NextToken</code>。如响应包含非空令牌，将其原样传入下一次请求并保持查询条件一致，一直查询到不再返回有效令牌。不要仅根据本页记录数量判断是否还有下一页。</p>
     * 
     * <b>summary</b> : 
     * <p>查询数据源信息</p>
     * 
     * @param request ListNisTrafficAnalyzerDataMappingsRequest
     * @return ListNisTrafficAnalyzerDataMappingsResponse
     */
    public ListNisTrafficAnalyzerDataMappingsResponse listNisTrafficAnalyzerDataMappings(ListNisTrafficAnalyzerDataMappingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listNisTrafficAnalyzerDataMappingsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the name of an existing data source mapping.
     * This operation does not change the analyzer, data source, or region associated with the mapping. If <code>MappingName</code> is omitted, is an empty string, or contains only whitespace characters, the original name remains unchanged. You cannot use these values to clear the name.
     * After the modification, you can call <code>ListNisTrafficAnalyzerDataMappings</code> and specify the analyzer ID and mapping ID to verify the new name.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the name of an existing data source mapping.</p>
     * 
     * @param request ModifyNisTrafficAnalyzerDataMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyNisTrafficAnalyzerDataMappingResponse
     */
    public ModifyNisTrafficAnalyzerDataMappingResponse modifyNisTrafficAnalyzerDataMappingWithOptions(ModifyNisTrafficAnalyzerDataMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mappingId)) {
            query.put("MappingId", request.mappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingName)) {
            query.put("MappingName", request.mappingName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyNisTrafficAnalyzerDataMapping"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyNisTrafficAnalyzerDataMappingResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the name of an existing data source mapping.
     * This operation does not change the analyzer, data source, or region associated with the mapping. If <code>MappingName</code> is omitted, is an empty string, or contains only whitespace characters, the original name remains unchanged. You cannot use these values to clear the name.
     * After the modification, you can call <code>ListNisTrafficAnalyzerDataMappings</code> and specify the analyzer ID and mapping ID to verify the new name.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the name of an existing data source mapping.</p>
     * 
     * @param request ModifyNisTrafficAnalyzerDataMappingRequest
     * @return ModifyNisTrafficAnalyzerDataMappingResponse
     */
    public ModifyNisTrafficAnalyzerDataMappingResponse modifyNisTrafficAnalyzerDataMapping(ModifyNisTrafficAnalyzerDataMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyNisTrafficAnalyzerDataMappingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>调用本接口，移除数据源与流量分析器之间的映射。
     * 本接口操作对象为映射关系，不用于删除流量分析器或原始流日志资源。对于转发路由器流日志，解除关联还涉及数据源侧状态同步，接口成功不代表所有下游同步已即时完成。
     * 映射不存在或已被移除时，再次调用可能返回 <code>ResourceNotFound.MappingId</code>。如需确认映射是否已移除，可调用 <code>ListNisTrafficAnalyzerDataMappings</code>，传入原分析器 ID 和映射 ID，检查返回列表。
     * 执行前可设置 <code>DryRun=true</code> 预检查。收到 <code>DryRunOperation</code> 表示预检查通过，本次未移除映射；实际移除时设置 <code>DryRun=false</code>。</p>
     * 
     * <b>summary</b> : 
     * <p>解绑数据源信息</p>
     * 
     * @param request RemoveNisTrafficAnalyzerDataMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveNisTrafficAnalyzerDataMappingResponse
     */
    public RemoveNisTrafficAnalyzerDataMappingResponse removeNisTrafficAnalyzerDataMappingWithOptions(RemoveNisTrafficAnalyzerDataMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingId)) {
            query.put("MappingId", request.mappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveNisTrafficAnalyzerDataMapping"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveNisTrafficAnalyzerDataMappingResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用本接口，移除数据源与流量分析器之间的映射。
     * 本接口操作对象为映射关系，不用于删除流量分析器或原始流日志资源。对于转发路由器流日志，解除关联还涉及数据源侧状态同步，接口成功不代表所有下游同步已即时完成。
     * 映射不存在或已被移除时，再次调用可能返回 <code>ResourceNotFound.MappingId</code>。如需确认映射是否已移除，可调用 <code>ListNisTrafficAnalyzerDataMappings</code>，传入原分析器 ID 和映射 ID，检查返回列表。
     * 执行前可设置 <code>DryRun=true</code> 预检查。收到 <code>DryRunOperation</code> 表示预检查通过，本次未移除映射；实际移除时设置 <code>DryRun=false</code>。</p>
     * 
     * <b>summary</b> : 
     * <p>解绑数据源信息</p>
     * 
     * @param request RemoveNisTrafficAnalyzerDataMappingRequest
     * @return RemoveNisTrafficAnalyzerDataMappingResponse
     */
    public RemoveNisTrafficAnalyzerDataMappingResponse removeNisTrafficAnalyzerDataMapping(RemoveNisTrafficAnalyzerDataMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeNisTrafficAnalyzerDataMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sends an A2A streaming message.</p>
     * 
     * @param tmpReq SendNapalStreamMessageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendNapalStreamMessageResponse
     */
    public SendNapalStreamMessageResponse sendNapalStreamMessageWithOptions(SendNapalStreamMessageRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SendNapalStreamMessageShrinkRequest request = new SendNapalStreamMessageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.configuration)) {
            request.configurationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.configuration, "Configuration", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.message)) {
            request.messageShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.message, "Message", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.metadata)) {
            request.metadataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.metadata, "Metadata", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.configurationShrink)) {
            body.put("Configuration", request.configurationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messageShrink)) {
            body.put("Message", request.messageShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metadataShrink)) {
            body.put("Metadata", request.metadataShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendNapalStreamMessage"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendNapalStreamMessageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sends an A2A streaming message.</p>
     * 
     * @param request SendNapalStreamMessageRequest
     * @return SendNapalStreamMessageResponse
     */
    public SendNapalStreamMessageResponse sendNapalStreamMessage(SendNapalStreamMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendNapalStreamMessageWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Triggers an inspection task to generate an inspection report.</p>
     * 
     * @param request StartNisInspectionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartNisInspectionTaskResponse
     */
    public StartNisInspectionTaskResponse startNisInspectionTaskWithOptions(StartNisInspectionTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartNisInspectionTask"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartNisInspectionTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Triggers an inspection task to generate an inspection report.</p>
     * 
     * @param request StartNisInspectionTaskRequest
     * @return StartNisInspectionTaskResponse
     */
    public StartNisInspectionTaskResponse startNisInspectionTask(StartNisInspectionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.startNisInspectionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><a href="https://www.alibabacloud.com/help/en/nis/product-overview/billing-method-new-version">Make sure that you fully understand the billing methods and pricing of NIS Traffic Analyzer before you call this operation.</a>
     * Before you call this operation, you must create a traffic analyzer and add a data source.
     * <a href="https://www.alibabacloud.com/help/en/nis/user-guide/traffic-analyzer-management#39d1693bce6yp">Create a traffic analyzer</a>
     * <a href="https://www.alibabacloud.com/help/en/nis/user-guide/data-source-management#73845748bfstv">Add a data source</a>
     * Supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC network traffic analysis</li>
     * <li>Internet VPC network traffic analysis</li>
     * <li>All transit router network traffic analysis</li>
     * <li>Internet Shared Bandwidth metric analysis</li>
     * </ul>
     * <h2>All VPC flow log analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic analysis ID.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● All VPC flow log analysis</td>
     * <td>Fixed value: VpcFlowLogAll</td>
     * <td>VpcFlowLogAll</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic direction based on Alibaba Cloud resources. ● In: inbound traffic to the elastic network interface (ENI).</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the ENI.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out                                                                                                                                                                                                                                                                                                                                                                                                                                            |
     * | TupleDimension    | string   | Yes   | The aggregation dimension for traffic storage.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Tuple1                 | - Tuple1 </li>
     * <li>Tuple2 </li>
     * <li>Tuple5                                                                                                                                                                                                                                                                                                                                                                                                                              |
     * | GroupBy           | array    | No   | The dimensions for traffic aggregation and sorting.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |  | -                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
     * |                   | string   | No   | Specifies the traffic aggregation dimension based on the TupleDimension field. Valid values:</li>
     * </ul>
     * <p>When TupleDimension is set to Tuple1, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  CloudIp: the cloud IP address.
     * When TupleDimension is set to Tuple2, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path.
     * When TupleDimension is set to Tuple5, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path.
     *  SourcePort: the source port.
     *  DestinationPort: the destination port.
     *  Protocol: the network protocol. | [&quot;VpcId&quot;]                                | - VpcId</p>
     * <ul>
     * <li>VSwitchId</li>
     * <li>CloudIp</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>TrafficPath</li>
     * <li>Country</li>
     * <li>Province</li>
     * <li>City</li>
     * <li>Isp</li>
     * <li>Asn                                                                                                                                                                                                                                          |
     * | OrderBy           | string   | Yes   | Specifies the metric for sorting traffic based on the TrafficScenario field. Valid values:
     * When TrafficScenario is set to VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):
     * Bytes: the bandwidth.
     * Packets: the number of packets.
     * RoundTripTime: the TCP round-trip time (RTT).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Bytes                                    | - Bytes</li>
     * <li>Packets</li>
     * <li>RoundTripTime                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Filter            | array    | No   | Specifies the conditional filters for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * |                   | object   | No   | The key-value-operator object that specifies the conditional filters for traffic.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |</li>
     * </ul>
     * <p>| key               | string   | No   | The conditional label key for filtering. Valid values:
     * When TupleDimension is set to a 1-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  CloudIp: the cloud IP address. (Multiple values are supported.)
     * When TupleDimension is set to a 2-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  SourceIp: the source IP address. (Multiple values are supported.)
     *  DestinationIp: the destination IP address. (Multiple values are supported.)
     *  TrafficPath: the traffic path. (Multiple values are supported.)
     * When TupleDimension is set to a 5-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path. (Multiple values are supported.)
     *  SourcePort: the source port. (Multiple values are supported.)
     *  DestinationPort: the destination port. (Multiple values are supported.)
     *  Protocol: the network protocol. (Multiple values are supported.)
     * In VPC scenarios, you can also filter by traffic metrics:
     *  MinBytes: the minimum traffic volume for sorting, in bytes. (Only one value is supported.)
     *  MaxBytes: the maximum traffic volume for sorting, in bytes. (Only one value is supported.)
     *  MinRoundTripTime: the minimum RTT for sorting, in milliseconds. (Only one value is supported.)
     *  MaxRoundTripTime: the maximum RTT for sorting, in milliseconds. (Only one value is supported.)
     *  MinPackages: the minimum number of packets for sorting. (Only one value is supported.)
     *  MaxPackages: the maximum number of packets for sorting. (Only one value is supported.) | FlowAction                               | - FlowAction</p>
     * <ul>
     * <li>VpcId</li>
     * <li>VSwitchId</li>
     * <li>NetworkInterfaceId</li>
     * <li>CloudIp</li>
     * <li>DestinationIp</li>
     * <li>SourceIp</li>
     * <li>EcsId</li>
     * <li>TrafficPath</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>Protocol</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinRoundTripTime</li>
     * <li>MaxRoundTripTime</li>
     * <li>MinPackages</li>
     * <li>MaxPackages                                                                                                                |
     * | value             | array    | No   | The values of the conditional filter.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * |                   | string   | No   | The conditional filter value corresponding to the key type.</li>
     * </ul>
     * <p>When the key is FlowAction, valid values are:
     *  ACCEPT (default value: Accept): the traffic allowed by security groups and network ACLs.
     *  REJECT: traffic that security groups and network ACLs deny.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | Accept                                   | When the key is FlowAction: ACCEPT or REJECT.                                                                                                                                                                                                                                                                                                                                                                                                              |
     * | Operator          | string   | No   | The operator used for character string matching on the specified value based on the key type. Default value: in. Valid values:
     * in: equal to.
     * not in: not equal to.
     * like: contains.
     * The support for the like operator depends on the TupleDimension and TrafficScenario fields:
     * When TrafficScenario is set to VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):
     * The like operator is supported when the key is set to one of the following fields:
     *  CloudIp
     *  SourceIp
     *  DestinationIp
     * For other fields, only the in and not in operators are supported.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                                                                                                                                                                                                                                                                                                                   |
     * | BeginTime         | long     | Yes   | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | EndTime           | long     | Yes   | The millisecond timestamp of the end time of the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Sort              | string   | No   | The sorting method for traffic analysis. Valid values:
     * ● ASC: sorts in ascending order.
     * ● DESC: sorts in descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                                                                                                                                                           |
     * | TopN              | integer  | No   | The number of entries to return for the traffic sorting query.
     * You can specify a custom number. If you do not specify this parameter, all traffic data is sorted and analyzed based on the specified conditions within the performance limits of network traffic analysis data.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 10                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Language          | string   | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                                                                                                                                                                        |
     * | NextToken         | string   | No   | The token used to start the next query. Leave this parameter empty for the first query or when no subsequent query is required. For subsequent queries, set this parameter to the NextToken value returned by the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | MaxResults        | integer  | No   | The number of entries per page. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 20                                       |                                                                                                                                                                                                                                                                                                                                                                                                                                         |
     * | StorageInterval   | integer  | No   | The precision of the storage bucket.
     * The storage bucket precision is used to query data for a specified storage aggregation period. It supports high precision (such as 1 minute) or long periods (such as 1 day). The specific precision is determined by network traffic analysis sampling interval for high-precision traffic statistics or long-period traffic statistics when you create or edit a traffic analyzer.</li>
     * <li>The storage precision supported by the tuples of the traffic analyzer includes:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision can be used for two typical purposes:<ul>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-period traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * </ul>
     * </li>
     * <li>Specify a value for this parameter in a query to specify the storage aggregation period. Examples:<ul>
     * <li>Set to <code>10</code>: queries short-period data aggregated at a 10-minute granularity.</li>
     * <li>Set to <code>1440</code>: queries long-period data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                                                                                                                                                                   |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Parameter</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse <ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the result for the current traffic sorting analysis. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>Internet VPC flow log analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic analysis ID.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● VPC flow log analysis for the Internet</td>
     * <td>Fixed value: VpcFlowLogInternet</td>
     * <td>VpcFlowLogInternet</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the ENI.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the ENI.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out |
     * | TupleDimension | string | Yes | The aggregation dimension for traffic storage. | Tuple1 | - Tuple1</li>
     * <li>Tuple2</li>
     * <li>Tuple5 |
     * | GroupBy | array | No | The traffic dimensions used for aggregation and sorting. | | - |
     * | | string | No | The aggregation dimensions for traffic. The valid values vary based on the TupleDimension parameter:
     * ● If TupleDimension is set to Tuple1, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ CloudIp: the cloud IP address.
     * ● If TupleDimension is set to Tuple2, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ SourceIp: the source IP address.
     *  ■ DestinationIp: the destination IP address.
     *  ■ TrafficPath: the traffic path.
     *  ■ <code>Country</code>: the country of the client.
     *  ■ <code>Province</code>: the province of the client.
     *  ■ <code>City</code>: the city of the client.
     *  ■ <code>Isp</code>: the ISP.
     *  ■ <code>Asn</code>: the autonomous system number.
     * ● If TupleDimension is set to Tuple5, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ SourceIp: the source IP address.
     *  ■ DestinationIp: the destination IP address.
     *  ■ TrafficPath: the traffic path.
     *  ■ SourcePort: the source port.
     *  ■ DestinationPort: the destination port.
     *  ■ Protocol: the network protocol.
     *  ■ Country: the country of the client.
     *  ■ Province: the province of the client.
     *  ■ City: the city of the client.
     *  ■ Isp: the ISP.
     *  ■ Asn: the autonomous system number. | [&quot;VpcId&quot;] | - VpcId</li>
     * <li>VSwitchId</li>
     * <li>CloudIp</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>TrafficPath</li>
     * <li>Country</li>
     * <li>Province</li>
     * <li>City</li>
     * <li>Isp</li>
     * <li>Asn |
     * | OrderBy | string | Yes | The metric used to rank traffic. Valid values: Bytes, Packets, and RoundTripTime. | Bytes | - Bytes</li>
     * <li>Packets</li>
     * <li>RoundTripTime |
     * | Filter            | array   | No   | The filters for focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |                                          | -                                                                                                                                                                                                                                                                                                                |
     * |                   | object  | No   | The Key-Value-Operator object that specifies the filtering criteria for traffic.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |                                          | -                                                                                                                                                                                                                                                                                                                |</li>
     * </ul>
     * <p>| key               | string  | No   | The condition label key for filtering. Valid values:</p>
     * <ul>
     * <li>When <code>TupleDimension</code> is 1-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>CloudIp</code>: the cloud IP address. Multiple values are supported.</li>
     * <li>When <code>TupleDimension</code> is 2-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address. Multiple values are supported.</li>
     * <li><code>DestinationIp</code>: the destination IP address. Multiple values are supported.</li>
     * <li><code>TrafficPath</code>: the traffic path. Multiple values are supported.</li>
     * <li><code>ClientCountry</code>: filters network traffic analysis scope by country. Multiple values are supported.</li>
     * <li><code>ClientCity</code>: filters network traffic analysis scope by city. Multiple values are supported.</li>
     * <li><code>ClientAsn</code>: filters network traffic analysis scope by ASN. Multiple values are supported.</li>
     * <li><code>ClientIsp</code>: filters network traffic analysis scope by client ISP. Multiple values are supported.</li>
     * <li>When <code>TupleDimension</code> is 5-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address.</li>
     * <li><code>DestinationIp</code>: the destination IP address.</li>
     * <li><code>TrafficPath</code>: the traffic path. Multiple values are supported.</li>
     * <li><code>SourcePort</code>: the source port. Multiple values are supported.</li>
     * <li><code>DestinationPort</code>: the destination port. Multiple values are supported.</li>
     * <li><code>Protocol</code>: the network protocol. Multiple values are supported.</li>
     * <li><code>ClientCountry</code>: filters network traffic analysis scope by country. Multiple values are supported.</li>
     * <li><code>ClientCity</code>: filters network traffic analysis scope by city. Multiple values are supported.</li>
     * <li><code>ClientAsn</code>: filters network traffic analysis scope by ASN. Multiple values are supported.</li>
     * <li><code>ClientIsp</code>: filters network traffic analysis scope by client ISP. Multiple values are supported.</li>
     * <li>In VPC scenarios, you can also filter by traffic metrics:</li>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
     * <li><code>MinRoundTripTime</code>: the minimum RTT for sorting, in milliseconds. Does not support multiple values.</li>
     * <li><code>MaxRoundTripTime</code>: the maximum RTT for sorting, in milliseconds. Does not support multiple values.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. Does not support multiple values.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. Does not support multiple values. | FlowAction                               | - FlowAction</li>
     * <li>VpcId</li>
     * <li>VSwitchId</li>
     * <li>NetworkInterfaceId</li>
     * <li>CloudIp</li>
     * <li>DestinationIp</li>
     * <li>SourceIp</li>
     * <li>EcsId</li>
     * <li>TrafficPath</li>
     * <li>ClientCountry</li>
     * <li>ClientCity</li>
     * <li>ClientAsn</li>
     * <li>ClientIsp</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>Protocol</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinRoundTripTime</li>
     * <li>MaxRoundTripTime</li>
     * <li>MinPackages</li>
     * <li>MaxPackages |
     * | value             | array   | No   | The values of the filter.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                                          | -                                                                                                                                                                                                                                                                                                                |
     * |                   | string  | No   | The filter value corresponding to the filter key type.</li>
     * <li>When the key is <code>FlowAction</code>, valid values are:</li>
     * <li><code>ACCEPT</code> (default value is <code>Accept</code>): traffic allowed by security groups and network ACLs.</li>
     * <li><code>REJECT</code>: traffic that security groups and network ACLs deny.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Accept                                   | -                                                                                                                                                                                                                                                                                                                |
     * | Operator          | string  | No   | The operator used for character string matching on the specified value based on the key type. Valid values (default value: in):
     * ● in: equal to.
     * ● not in: not equal to.
     * ● like: contains.
     * ● The <code>like</code> operator is supported only when the key is one of the following fields:
     *  ○ CloudIp
     *  ○ SourceIp
     *  ○ DestinationIp
     * Other fields support only the <code>in</code> and <code>not in</code> operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | in                                       | -  not in  </li>
     * <li>in </li>
     * <li>like                                                                                                                                                                                                                                                                                                     |
     * | BeginTime         | long    | Yes  | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                |
     * | EndTime           | long    | Yes  | The end time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                |
     * | Sort              | string  | No   | The sorting method for network traffic analysis. Valid values:
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                   |
     * | TopN              | integer | No   | The number of entries to return for the traffic sorting query. You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of the network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | 10                                       | -                                                                                                                                                                                                                                                                                                                |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                               |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned from the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                |
     * | MaxResults        | integer | No   | The paging size. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | 20                                       | -                                                                                                                                                                                                                                                                                                                |
     * | StorageInterval   | integer | No   | The storage bucket precision property.
     * The storage bucket precision is used to query the specified storage aggregation epoch. It supports high precision (such as 1 minute) or long epochs (such as 1 day). The specific precision is determined by the traffic analysis sampling interval for high-precision traffic statistics or long-epoch traffic statistics when you create or edit a network traffic analysis analyzer.</li>
     * <li>The storage precisions supported by the tuples of the network traffic analysis analyzer are:</li>
     * <li><code>1</code>: 1 minute.</li>
     * <li><code>10</code>: 10 minutes.</li>
     * <li><code>60</code>: 60 minutes (1 hour).</li>
     * <li><code>1440</code>: 1440 minutes (1 day).</li>
     * <li>The storage bucket precision can be used for two typical purposes:</li>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-epoch traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * <li>You can specify a value for this parameter during a query to specify the storage aggregation epoch to query. Examples:</li>
     * <li>Set the value to <code>10</code> to query short-epoch data aggregated at a 10-minute granularity.</li>
     * <li>Set the value to <code>1440</code> to query long-epoch data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                       |</li>
     * </ul>
     * <h3>Response elements</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the result for the current traffic ranking analysis. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>All TR flow log analysis - cross-region TR.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource resides.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● All TR flow log analysis</td>
     * <td>Fixed value: TRFlowLog</td>
     * <td>TRFlowLog</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the transit router (TR).</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the TR.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
     * | TupleDimension    | string  | No       | The aggregation dimension for traffic storage.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Tuple2                                      | - Tuple2 </li>
     * <li>Tuple5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
     * | GroupBy           | array   | No   | Specifies the traffic dimensions for aggregation and sorting.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | string  | No   | (In the forwarding router (TR) flow log scenario with adaptive tuples, <code>TupleDimension</code> is not required.) Valid values:</li>
     * <li><code>TransitRouterAttachmentId</code>: the ID of the network instance connection. This parameter is required.<ul>
     * <li><code>TransitRouterId</code>: the ID of the forwarding router instance.</li>
     * <li><code>SourceIp</code>: the source IP address.</li>
     * <li><code>DestinationIp</code>: the destination IP address.</li>
     * <li><code>Dscp</code>: the Differentiated Services Code Point (DSCP).</li>
     * <li><code>Protocol</code>: the network protocol.</li>
     * <li><code>SourcePort</code>: the source port.</li>
     * <li><code>DestinationPort</code>: the destination port.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | [&quot;TransitRouterAttachmentId&quot;]            |  - TransitRouterAttachmentId</li>
     * <li>TransitRouterId</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Dscp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
     * | OrderBy           | string  | Yes   | Specifies the metric used to rank traffic. Valid values:</li>
     * </ul>
     * </li>
     * <li><code>Bytes</code>: bandwidth.</li>
     * <li><code>Packets</code>: number of packets.</li>
     * <li><code>PacketsLostNoRoute</code>: packet loss due to no route.</li>
     * <li><code>PacketsLostBlackhole</code>: packet loss due to blackhole route.</li>
     * <li><code>PacketsLostTTLExpired</code>: packet loss due to TTL timeout.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Bytes                                    | - Bytes</li>
     * <li>Packets</li>
     * <li>PacketsLostNoRoute</li>
     * <li>PacketsLostBlackhole</li>
     * <li>PacketsLostTTLExpired                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Filter            | array   | No   | Specifies the filter conditions for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | object  | No   | Specifies the filter conditions for traffic as a Key-Value-Operator object.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |</li>
     * </ul>
     * <p>| key               | string  | No   | The conditional label key used for filtering. Valid values:</p>
     * <ul>
     * <li>When querying 2-tuples or when adaptive tuples resolve to 2-tuples, the following keys are supported:<ul>
     * <li><code>TransitRouterAttachmentId</code>: the ID of the network instance connection. This parameter is required. Multiple values are not supported.</li>
     * <li><code>TransitRouterPairAttachmentId</code>: the ID of the peer forwarding router connection. Multiple values are supported.</li>
     * <li><code>TransitRouterId</code>: the ID of the forwarding router instance. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address. If Operator is set to like, multiple values are not supported. If Operator is not set to like, multiple values are supported.</li>
     * <li><code>DestinationIp</code>: the destination IP address. If Operator is set to like, multiple values are not supported. If Operator is not set to like, multiple values are supported.</li>
     * <li><code>Dscp</code>: the Differentiated Services Code Point (DSCP). Multiple values are supported.</li>
     * <li>When querying 5-tuples or when adaptive tuples resolve to 5-tuples, the following keys are supported in addition to the 2-tuple keys:<ul>
     * <li><code>Protocol</code>: the network protocol. Multiple values are supported.</li>
     * <li><code>SourcePort</code>: the source port. Multiple values are supported.</li>
     * <li><code>DestinationPort</code>: the destination port. Multiple values are supported.</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li>In the forwarding router scenario, you can also filter by traffic metrics:<ul>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. Multiple values are not supported.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. Multiple values are not supported.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. Multiple values are not supported.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostNoRoute</code>: minimum packet loss due to no route. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostBlackhole</code>: minimum packet loss due to blackhole route. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostTTLExpired</code>: minimum packet loss due to TTL timeout. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostNoRoute</code>: maximum packet loss due to no route. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostBlackhole</code>: maximum packet loss due to blackhole route. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostTTLExpired</code>: maximum packet loss due to TTL timeout. Multiple values are not supported. | TransitRouterAttachmentId                | - TransitRouterAttachmentId</li>
     * </ul>
     * </li>
     * <li>TransitRouterPairAttachmentId</li>
     * <li>TransitRouterId</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Dscp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinPackages</li>
     * <li>MaxPackages</li>
     * <li>MinPacketsLostBlackhole</li>
     * <li>MaxPacketsLostBlackhole</li>
     * <li>MinPacketsLostNoRoute</li>
     * <li>MaxPacketsLostNoRoute</li>
     * <li>MinPacketsLostTTLExpired</li>
     * <li>MaxPacketsLostTTLExpired |
     * | value             | array   | No   | The conditional value.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | string  | No   | The filter value corresponding to the filter key.</li>
     * </ul>
     * <p>If the key is set to TransitRouterAttachmentId, this parameter is required, and the corresponding value is also required.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | tr-attach-dsvbe32hr***                   | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Operator          | string  | No   | Specifies the operator used for character string matching on the specified value based on the key type. Some keys support operators. Valid values (default value: in):
     * ● in: equal to
     * ● not in: not equal to
     * ● like: contains
     * ● The like operator is supported only when the key is one of the following fields:
     *   ○ SourceIp
     *   ○ DestinationIp
     * Other fields support only the in and not in operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
     * | BeginTime         | long    | Yes   | The millisecond UNIX timestamp of the start time for the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | EndTime           | long    | Yes   | The millisecond UNIX timestamp of the end time for the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Sort              | string  | No   | Specifies the sorting order for network traffic analysis.
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
     * | TopN              | integer | No   | Specifies the number of entries to return for the traffic sorting query.
     * You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of the network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 10                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned in the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | MaxResults        | integer | No   | The paging size. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 20                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | StorageInterval   | integer | No   | The storage bucket precision property.
     * The storage bucket precision is used to query data aggregated over a specified storage epoch. Two precision levels are supported: high precision (for example, 1 minute) and long epoch (for example, 1 day). The specific precision is determined by the network traffic analysis sampling interval configured for high-precision or long-epoch traffic statistics when you create or edit a traffic analyzer.</li>
     * <li>The storage precisions supported by the tuples of a traffic analyzer are:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision is active for two typical purposes:<ul>
     * <li>High-precision traffic statistics: aggregation over 1 minute, 10 minutes, or 60 minutes.</li>
     * <li>Long-epoch traffic statistics: aggregation over 1440 minutes (1 day).</li>
     * </ul>
     * </li>
     * <li>You can specify a value for this parameter in a query to define the storage aggregation epoch. Examples:<ul>
     * <li>Set the value to <code>10</code> to query short-epoch data aggregated at a 10-minute granularity.</li>
     * <li>Set the value to <code>1440</code> to query long-epoch data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the traffic sorting analysis result. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>Internet Shared Bandwidth metric analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the traffic analyzer.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenarios:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Shared bandwidth metric analysis.</td>
     * <td>Fixed value: CbwpMetric</td>
     * <td>CbwpMetric</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the EIP.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the EIP.</td>
     * <td>In</td>
     * <td>-In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>-Out</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TupleDimension</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The traffic storage aggregation dimension.</td>
     * <td>Tuple1</td>
     * <td>-Tuple1</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>array</td>
     * <td>No</td>
     * <td>Supports aggregation and sorting based on multiple specified traffic dimensions.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td></td>
     * <td>string</td>
     * <td>No</td>
     * <td>In the CBWP metric analysis scenario (where <code>TupleDimension</code> is not required), the following dimensions are supported:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><code>PublicIpAddress</code>: the public IP address of the attached EIP.</li>
     * <li><code>BindingResourceType</code>: the type of the instance resource attached to the EIP.</li>
     * <li><code>BindingResourceId</code>: the ID of the instance resource attached to the EIP.</li>
     * <li><code>CbwpId</code>: the ID of the Internet Shared Bandwidth instance.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | [&quot;BindingResourceId&quot;]                    | - BindingResourceId</li>
     * <li>BindingResourceType</li>
     * <li>CbwpId</li>
     * <li>PublicIpAddress                                                                                           |
     * | OrderBy           | string  | Yes   | Supports ranking traffic by the following metrics: </li>
     * <li><code>Bytes</code>: bandwidth</li>
     * <li><code>Packets</code>: number of packets                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Bytes                                    | - Bytes</li>
     * <li>Packets                                                                                                                                                    |
     * | Filter            | array   | No   | Specifies further filtering conditions for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |                                          | -                                                                                                                                                                       |
     * |                   | object  | No   | The filtering conditions for traffic, which is a Key-Value-Operator object.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |                                          | -                                                                                                                                                                       |</li>
     * </ul>
     * <p>| key               | string  | No   | The supported condition label keys for filtering are as follows:</p>
     * <ul>
     * <li>Filter by condition. Supported keys:<ul>
     * <li><code>PublicIpAddress</code>: the public IP address of the attached EIP. If Operator is set to like, you can specify only one value. If Operator is not set to like, you can specify multiple values.</li>
     * <li><code>BindingResourceType</code>: the type of the instance resource attached to the EIP. You can specify multiple values.</li>
     * <li><code>BindingResourceId</code>: the ID of the instance resource attached to the EIP. You can specify multiple values.</li>
     * <li><code>CbwpId</code>: the ID of the Internet Shared Bandwidth instance. This key is required. You can specify only one value.</li>
     * <li><code>InstanceId</code>: the ID of the EIP attached to the Internet Shared Bandwidth instance. You can specify multiple values.</li>
     * </ul>
     * </li>
     * <li>In the CBWP scenario, you can also filter by traffic metrics:<ul>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. You can specify only one value.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. You can specify only one value.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. You can specify only one value.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. You can specify only one value. | CbwpId                                   | - PublicIpAddress</li>
     * </ul>
     * </li>
     * <li>InstanceId</li>
     * <li>BindingResourceType</li>
     * <li>BindingResourceId</li>
     * <li>CbwpId</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinPackages</li>
     * <li>MaxPackages             |
     * | value             | array   | No   | The values of the filter condition.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |                                          | -                                                                                                                                                                       |
     * |                   | string  | No   | The filter value that corresponds to the filter key.</li>
     * </ul>
     * <p> This parameter is required when the key is <code>CbwpId</code>. In this case, the value is also required and specifies the ID of a specific Internet Shared Bandwidth instance.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | cbwp-advb35j2jn3***                      | -                                                                                                                                                                       |
     * | Operator          | string  | No   | The operator used for string matching on the specified value based on the key type. Some keys support specific operators. Default value: in.
     * ● in: equal to
     * ● not in: not equal to
     * ● like: contains
     * ● The <code>like</code> operator is supported only when the key is one of the following fields:
     *     - <code>PublicIpAddress</code>
     * Other fields support only the <code>in</code> and <code>not in</code> operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                              |
     * | BeginTime         | long    | Yes  | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | 1638239092000                            | -                                                                                                                                                                       |
     * | EndTime           | long    | Yes  | The end time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | 1684373700099                            | -                                                                                                                                                                       |
     * | Sort              | string  | No   | The sorting order for traffic analysis.
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                         |
     * | TopN              | integer | No   | The number of entries to return for the traffic sorting query.
     * You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | 10                                       | -                                                                                                                                                                       |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                      |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned by the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                       |
     * | MaxResults        | integer | No   | The number of entries per page. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | 20                                       | -                                                                                                                                                                       |
     * | StorageInterval   | integer | No   | The storage bucket precision.
     * The storage bucket precision is used to query data within a specified storage aggregation period. Two precision levels are supported: high precision (for example, 1 minute) and long period (for example, 1 day). The specific precision is determined by network traffic analysis sampling interval configured for high-precision or long-period traffic statistics when you create or modify a traffic analyzer.</li>
     * <li>The supported storage precisions for the tuples of a traffic analyzer are:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision is typically used in the following two scenarios:<ul>
     * <li>High-precision traffic statistics: aggregation by 1 minute, 10 minutes, or 60 minutes.</li>
     * <li>Long-period traffic statistics: aggregation by 1440 minutes (1 day).</li>
     * </ul>
     * </li>
     * <li>You can specify a value for this parameter in a query to define the storage aggregation period. Examples:<ul>
     * <li>Set the value to <code>10</code> to query short-period data aggregated by 10 minutes.</li>
     * <li>Set the value to <code>1440</code> to query long-period data aggregated by 1 day. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                        |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the traffic ranking analysis result. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Triggers Network Intelligence Service (NIS) network traffic analysis to execute a traffic sorting node within a specified scope.</p>
     * 
     * @param tmpReq StartNisTrafficRankingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartNisTrafficRankingResponse
     */
    public StartNisTrafficRankingResponse startNisTrafficRankingWithOptions(StartNisTrafficRankingRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        StartNisTrafficRankingShrinkRequest request = new StartNisTrafficRankingShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "Filter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.groupBy)) {
            request.groupByShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.groupBy, "GroupBy", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("Filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByShrink)) {
            query.put("GroupBy", request.groupByShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionNo)) {
            query.put("RegionNo", request.regionNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageInterval)) {
            query.put("StorageInterval", request.storageInterval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topN)) {
            query.put("TopN", request.topN);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficAnalyzerId)) {
            query.put("TrafficAnalyzerId", request.trafficAnalyzerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficScenario)) {
            query.put("TrafficScenario", request.trafficScenario);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tupleDimension)) {
            query.put("TupleDimension", request.tupleDimension);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartNisTrafficRanking"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartNisTrafficRankingResponse());
    }

    /**
     * <b>description</b> :
     * <p><a href="https://www.alibabacloud.com/help/en/nis/product-overview/billing-method-new-version">Make sure that you fully understand the billing methods and pricing of NIS Traffic Analyzer before you call this operation.</a>
     * Before you call this operation, you must create a traffic analyzer and add a data source.
     * <a href="https://www.alibabacloud.com/help/en/nis/user-guide/traffic-analyzer-management#39d1693bce6yp">Create a traffic analyzer</a>
     * <a href="https://www.alibabacloud.com/help/en/nis/user-guide/data-source-management#73845748bfstv">Add a data source</a>
     * Supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC network traffic analysis</li>
     * <li>Internet VPC network traffic analysis</li>
     * <li>All transit router network traffic analysis</li>
     * <li>Internet Shared Bandwidth metric analysis</li>
     * </ul>
     * <h2>All VPC flow log analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic analysis ID.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● All VPC flow log analysis</td>
     * <td>Fixed value: VpcFlowLogAll</td>
     * <td>VpcFlowLogAll</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic direction based on Alibaba Cloud resources. ● In: inbound traffic to the elastic network interface (ENI).</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the ENI.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out                                                                                                                                                                                                                                                                                                                                                                                                                                            |
     * | TupleDimension    | string   | Yes   | The aggregation dimension for traffic storage.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Tuple1                 | - Tuple1 </li>
     * <li>Tuple2 </li>
     * <li>Tuple5                                                                                                                                                                                                                                                                                                                                                                                                                              |
     * | GroupBy           | array    | No   | The dimensions for traffic aggregation and sorting.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |  | -                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
     * |                   | string   | No   | Specifies the traffic aggregation dimension based on the TupleDimension field. Valid values:</li>
     * </ul>
     * <p>When TupleDimension is set to Tuple1, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  CloudIp: the cloud IP address.
     * When TupleDimension is set to Tuple2, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path.
     * When TupleDimension is set to Tuple5, the following values are supported:
     *  VpcId: the VPC ID.
     *  VSwitchId: the vSwitch (branch) ID.
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID.
     *  EcsId: the cloud server ECS ID.
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path.
     *  SourcePort: the source port.
     *  DestinationPort: the destination port.
     *  Protocol: the network protocol. | [&quot;VpcId&quot;]                                | - VpcId</p>
     * <ul>
     * <li>VSwitchId</li>
     * <li>CloudIp</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>TrafficPath</li>
     * <li>Country</li>
     * <li>Province</li>
     * <li>City</li>
     * <li>Isp</li>
     * <li>Asn                                                                                                                                                                                                                                          |
     * | OrderBy           | string   | Yes   | Specifies the metric for sorting traffic based on the TrafficScenario field. Valid values:
     * When TrafficScenario is set to VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):
     * Bytes: the bandwidth.
     * Packets: the number of packets.
     * RoundTripTime: the TCP round-trip time (RTT).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Bytes                                    | - Bytes</li>
     * <li>Packets</li>
     * <li>RoundTripTime                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Filter            | array    | No   | Specifies the conditional filters for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * |                   | object   | No   | The key-value-operator object that specifies the conditional filters for traffic.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |</li>
     * </ul>
     * <p>| key               | string   | No   | The conditional label key for filtering. Valid values:
     * When TupleDimension is set to a 1-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  CloudIp: the cloud IP address. (Multiple values are supported.)
     * When TupleDimension is set to a 2-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  SourceIp: the source IP address. (Multiple values are supported.)
     *  DestinationIp: the destination IP address. (Multiple values are supported.)
     *  TrafficPath: the traffic path. (Multiple values are supported.)
     * When TupleDimension is set to a 5-tuple:
     *  FlowAction: the action type to execute on the traffic after it matches a rule or policy. (<strong>Required</strong>. Only one value is supported.)
     *  VpcId: the VPC ID. (Multiple values are supported.)
     *  VSwitchId: the vSwitch (branch) ID. (Multiple values are supported.)
     *  NetworkInterfaceId: the elastic network interface controller (NIC) ID. (Multiple values are supported.)
     *  EcsId: the cloud server ECS ID. (Multiple values are supported.)
     *  SourceIp: the source IP address.
     *  DestinationIp: the destination IP address.
     *  TrafficPath: the traffic path. (Multiple values are supported.)
     *  SourcePort: the source port. (Multiple values are supported.)
     *  DestinationPort: the destination port. (Multiple values are supported.)
     *  Protocol: the network protocol. (Multiple values are supported.)
     * In VPC scenarios, you can also filter by traffic metrics:
     *  MinBytes: the minimum traffic volume for sorting, in bytes. (Only one value is supported.)
     *  MaxBytes: the maximum traffic volume for sorting, in bytes. (Only one value is supported.)
     *  MinRoundTripTime: the minimum RTT for sorting, in milliseconds. (Only one value is supported.)
     *  MaxRoundTripTime: the maximum RTT for sorting, in milliseconds. (Only one value is supported.)
     *  MinPackages: the minimum number of packets for sorting. (Only one value is supported.)
     *  MaxPackages: the maximum number of packets for sorting. (Only one value is supported.) | FlowAction                               | - FlowAction</p>
     * <ul>
     * <li>VpcId</li>
     * <li>VSwitchId</li>
     * <li>NetworkInterfaceId</li>
     * <li>CloudIp</li>
     * <li>DestinationIp</li>
     * <li>SourceIp</li>
     * <li>EcsId</li>
     * <li>TrafficPath</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>Protocol</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinRoundTripTime</li>
     * <li>MaxRoundTripTime</li>
     * <li>MinPackages</li>
     * <li>MaxPackages                                                                                                                |
     * | value             | array    | No   | The values of the conditional filter.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * |                   | string   | No   | The conditional filter value corresponding to the key type.</li>
     * </ul>
     * <p>When the key is FlowAction, valid values are:
     *  ACCEPT (default value: Accept): the traffic allowed by security groups and network ACLs.
     *  REJECT: traffic that security groups and network ACLs deny.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | Accept                                   | When the key is FlowAction: ACCEPT or REJECT.                                                                                                                                                                                                                                                                                                                                                                                                              |
     * | Operator          | string   | No   | The operator used for character string matching on the specified value based on the key type. Default value: in. Valid values:
     * in: equal to.
     * not in: not equal to.
     * like: contains.
     * The support for the like operator depends on the TupleDimension and TrafficScenario fields:
     * When TrafficScenario is set to VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):
     * The like operator is supported when the key is set to one of the following fields:
     *  CloudIp
     *  SourceIp
     *  DestinationIp
     * For other fields, only the in and not in operators are supported.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                                                                                                                                                                                                                                                                                                                   |
     * | BeginTime         | long     | Yes   | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | EndTime           | long     | Yes   | The millisecond timestamp of the end time of the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Sort              | string   | No   | The sorting method for traffic analysis. Valid values:
     * ● ASC: sorts in ascending order.
     * ● DESC: sorts in descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                                                                                                                                                           |
     * | TopN              | integer  | No   | The number of entries to return for the traffic sorting query.
     * You can specify a custom number. If you do not specify this parameter, all traffic data is sorted and analyzed based on the specified conditions within the performance limits of network traffic analysis data.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 10                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Language          | string   | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                                                                                                                                                                        |
     * | NextToken         | string   | No   | The token used to start the next query. Leave this parameter empty for the first query or when no subsequent query is required. For subsequent queries, set this parameter to the NextToken value returned by the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | MaxResults        | integer  | No   | The number of entries per page. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 20                                       |                                                                                                                                                                                                                                                                                                                                                                                                                                         |
     * | StorageInterval   | integer  | No   | The precision of the storage bucket.
     * The storage bucket precision is used to query data for a specified storage aggregation period. It supports high precision (such as 1 minute) or long periods (such as 1 day). The specific precision is determined by network traffic analysis sampling interval for high-precision traffic statistics or long-period traffic statistics when you create or edit a traffic analyzer.</li>
     * <li>The storage precision supported by the tuples of the traffic analyzer includes:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision can be used for two typical purposes:<ul>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-period traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * </ul>
     * </li>
     * <li>Specify a value for this parameter in a query to specify the storage aggregation period. Examples:<ul>
     * <li>Set to <code>10</code>: queries short-period data aggregated at a 10-minute granularity.</li>
     * <li>Set to <code>1440</code>: queries long-period data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                                                                                                                                                                   |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Parameter</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse <ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td>4DAC4BE1-BEEA-5D84-BE06-E1B796F3B941</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the result for the current traffic sorting analysis. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>Internet VPC flow log analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The network traffic analysis ID.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● VPC flow log analysis for the Internet</td>
     * <td>Fixed value: VpcFlowLogInternet</td>
     * <td>VpcFlowLogInternet</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the ENI.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the ENI.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out |
     * | TupleDimension | string | Yes | The aggregation dimension for traffic storage. | Tuple1 | - Tuple1</li>
     * <li>Tuple2</li>
     * <li>Tuple5 |
     * | GroupBy | array | No | The traffic dimensions used for aggregation and sorting. | | - |
     * | | string | No | The aggregation dimensions for traffic. The valid values vary based on the TupleDimension parameter:
     * ● If TupleDimension is set to Tuple1, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ CloudIp: the cloud IP address.
     * ● If TupleDimension is set to Tuple2, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ SourceIp: the source IP address.
     *  ■ DestinationIp: the destination IP address.
     *  ■ TrafficPath: the traffic path.
     *  ■ <code>Country</code>: the country of the client.
     *  ■ <code>Province</code>: the province of the client.
     *  ■ <code>City</code>: the city of the client.
     *  ■ <code>Isp</code>: the ISP.
     *  ■ <code>Asn</code>: the autonomous system number.
     * ● If TupleDimension is set to Tuple5, valid values are:
     *  ■ VpcId: the VPC ID.
     *  ■ VSwitchId: the vSwitch ID.
     *  ■ NetworkInterfaceId: the ID of the elastic network interface controller (NIC).
     *  ■ EcsId: the ECS server ID.
     *  ■ SourceIp: the source IP address.
     *  ■ DestinationIp: the destination IP address.
     *  ■ TrafficPath: the traffic path.
     *  ■ SourcePort: the source port.
     *  ■ DestinationPort: the destination port.
     *  ■ Protocol: the network protocol.
     *  ■ Country: the country of the client.
     *  ■ Province: the province of the client.
     *  ■ City: the city of the client.
     *  ■ Isp: the ISP.
     *  ■ Asn: the autonomous system number. | [&quot;VpcId&quot;] | - VpcId</li>
     * <li>VSwitchId</li>
     * <li>CloudIp</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>TrafficPath</li>
     * <li>Country</li>
     * <li>Province</li>
     * <li>City</li>
     * <li>Isp</li>
     * <li>Asn |
     * | OrderBy | string | Yes | The metric used to rank traffic. Valid values: Bytes, Packets, and RoundTripTime. | Bytes | - Bytes</li>
     * <li>Packets</li>
     * <li>RoundTripTime |
     * | Filter            | array   | No   | The filters for focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |                                          | -                                                                                                                                                                                                                                                                                                                |
     * |                   | object  | No   | The Key-Value-Operator object that specifies the filtering criteria for traffic.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |                                          | -                                                                                                                                                                                                                                                                                                                |</li>
     * </ul>
     * <p>| key               | string  | No   | The condition label key for filtering. Valid values:</p>
     * <ul>
     * <li>When <code>TupleDimension</code> is 1-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>CloudIp</code>: the cloud IP address. Multiple values are supported.</li>
     * <li>When <code>TupleDimension</code> is 2-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address. Multiple values are supported.</li>
     * <li><code>DestinationIp</code>: the destination IP address. Multiple values are supported.</li>
     * <li><code>TrafficPath</code>: the traffic path. Multiple values are supported.</li>
     * <li><code>ClientCountry</code>: filters network traffic analysis scope by country. Multiple values are supported.</li>
     * <li><code>ClientCity</code>: filters network traffic analysis scope by city. Multiple values are supported.</li>
     * <li><code>ClientAsn</code>: filters network traffic analysis scope by ASN. Multiple values are supported.</li>
     * <li><code>ClientIsp</code>: filters network traffic analysis scope by client ISP. Multiple values are supported.</li>
     * <li>When <code>TupleDimension</code> is 5-tuple:</li>
     * <li><code>FlowAction</code>: the action type to execute on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
     * <li><code>VpcId</code>: the VPC ID. Multiple values are supported.</li>
     * <li><code>VSwitchId</code>: the vSwitch ID. Multiple values are supported.</li>
     * <li><code>NetworkInterfaceId</code>: the ID of the ENI. Multiple values are supported.</li>
     * <li><code>EcsId</code>: the cloud server ECS ID. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address.</li>
     * <li><code>DestinationIp</code>: the destination IP address.</li>
     * <li><code>TrafficPath</code>: the traffic path. Multiple values are supported.</li>
     * <li><code>SourcePort</code>: the source port. Multiple values are supported.</li>
     * <li><code>DestinationPort</code>: the destination port. Multiple values are supported.</li>
     * <li><code>Protocol</code>: the network protocol. Multiple values are supported.</li>
     * <li><code>ClientCountry</code>: filters network traffic analysis scope by country. Multiple values are supported.</li>
     * <li><code>ClientCity</code>: filters network traffic analysis scope by city. Multiple values are supported.</li>
     * <li><code>ClientAsn</code>: filters network traffic analysis scope by ASN. Multiple values are supported.</li>
     * <li><code>ClientIsp</code>: filters network traffic analysis scope by client ISP. Multiple values are supported.</li>
     * <li>In VPC scenarios, you can also filter by traffic metrics:</li>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
     * <li><code>MinRoundTripTime</code>: the minimum RTT for sorting, in milliseconds. Does not support multiple values.</li>
     * <li><code>MaxRoundTripTime</code>: the maximum RTT for sorting, in milliseconds. Does not support multiple values.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. Does not support multiple values.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. Does not support multiple values. | FlowAction                               | - FlowAction</li>
     * <li>VpcId</li>
     * <li>VSwitchId</li>
     * <li>NetworkInterfaceId</li>
     * <li>CloudIp</li>
     * <li>DestinationIp</li>
     * <li>SourceIp</li>
     * <li>EcsId</li>
     * <li>TrafficPath</li>
     * <li>ClientCountry</li>
     * <li>ClientCity</li>
     * <li>ClientAsn</li>
     * <li>ClientIsp</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>Protocol</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinRoundTripTime</li>
     * <li>MaxRoundTripTime</li>
     * <li>MinPackages</li>
     * <li>MaxPackages |
     * | value             | array   | No   | The values of the filter.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                                          | -                                                                                                                                                                                                                                                                                                                |
     * |                   | string  | No   | The filter value corresponding to the filter key type.</li>
     * <li>When the key is <code>FlowAction</code>, valid values are:</li>
     * <li><code>ACCEPT</code> (default value is <code>Accept</code>): traffic allowed by security groups and network ACLs.</li>
     * <li><code>REJECT</code>: traffic that security groups and network ACLs deny.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Accept                                   | -                                                                                                                                                                                                                                                                                                                |
     * | Operator          | string  | No   | The operator used for character string matching on the specified value based on the key type. Valid values (default value: in):
     * ● in: equal to.
     * ● not in: not equal to.
     * ● like: contains.
     * ● The <code>like</code> operator is supported only when the key is one of the following fields:
     *  ○ CloudIp
     *  ○ SourceIp
     *  ○ DestinationIp
     * Other fields support only the <code>in</code> and <code>not in</code> operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | in                                       | -  not in  </li>
     * <li>in </li>
     * <li>like                                                                                                                                                                                                                                                                                                     |
     * | BeginTime         | long    | Yes  | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                |
     * | EndTime           | long    | Yes  | The end time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                |
     * | Sort              | string  | No   | The sorting method for network traffic analysis. Valid values:
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                   |
     * | TopN              | integer | No   | The number of entries to return for the traffic sorting query. You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of the network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | 10                                       | -                                                                                                                                                                                                                                                                                                                |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                               |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned from the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                |
     * | MaxResults        | integer | No   | The paging size. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | 20                                       | -                                                                                                                                                                                                                                                                                                                |
     * | StorageInterval   | integer | No   | The storage bucket precision property.
     * The storage bucket precision is used to query the specified storage aggregation epoch. It supports high precision (such as 1 minute) or long epochs (such as 1 day). The specific precision is determined by the traffic analysis sampling interval for high-precision traffic statistics or long-epoch traffic statistics when you create or edit a network traffic analysis analyzer.</li>
     * <li>The storage precisions supported by the tuples of the network traffic analysis analyzer are:</li>
     * <li><code>1</code>: 1 minute.</li>
     * <li><code>10</code>: 10 minutes.</li>
     * <li><code>60</code>: 60 minutes (1 hour).</li>
     * <li><code>1440</code>: 1440 minutes (1 day).</li>
     * <li>The storage bucket precision can be used for two typical purposes:</li>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-epoch traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * <li>You can specify a value for this parameter during a query to specify the storage aggregation epoch to query. Examples:</li>
     * <li>Set the value to <code>10</code> to query short-epoch data aggregated at a 10-minute granularity.</li>
     * <li>Set the value to <code>1440</code> to query long-epoch data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                       |</li>
     * </ul>
     * <h3>Response elements</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the result for the current traffic ranking analysis. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>All TR flow log analysis - cross-region TR.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Enum values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource resides.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the network traffic analysis.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenario:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● All TR flow log analysis</td>
     * <td>Fixed value: TRFlowLog</td>
     * <td>TRFlowLog</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources. Valid values:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the transit router (TR).</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the TR.</td>
     * <td>In</td>
     * <td>- In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>Out                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
     * | TupleDimension    | string  | No       | The aggregation dimension for traffic storage.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Tuple2                                      | - Tuple2 </li>
     * <li>Tuple5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
     * | GroupBy           | array   | No   | Specifies the traffic dimensions for aggregation and sorting.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | string  | No   | (In the forwarding router (TR) flow log scenario with adaptive tuples, <code>TupleDimension</code> is not required.) Valid values:</li>
     * <li><code>TransitRouterAttachmentId</code>: the ID of the network instance connection. This parameter is required.<ul>
     * <li><code>TransitRouterId</code>: the ID of the forwarding router instance.</li>
     * <li><code>SourceIp</code>: the source IP address.</li>
     * <li><code>DestinationIp</code>: the destination IP address.</li>
     * <li><code>Dscp</code>: the Differentiated Services Code Point (DSCP).</li>
     * <li><code>Protocol</code>: the network protocol.</li>
     * <li><code>SourcePort</code>: the source port.</li>
     * <li><code>DestinationPort</code>: the destination port.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | [&quot;TransitRouterAttachmentId&quot;]            |  - TransitRouterAttachmentId</li>
     * <li>TransitRouterId</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Dscp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
     * | OrderBy           | string  | Yes   | Specifies the metric used to rank traffic. Valid values:</li>
     * </ul>
     * </li>
     * <li><code>Bytes</code>: bandwidth.</li>
     * <li><code>Packets</code>: number of packets.</li>
     * <li><code>PacketsLostNoRoute</code>: packet loss due to no route.</li>
     * <li><code>PacketsLostBlackhole</code>: packet loss due to blackhole route.</li>
     * <li><code>PacketsLostTTLExpired</code>: packet loss due to TTL timeout.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Bytes                                    | - Bytes</li>
     * <li>Packets</li>
     * <li>PacketsLostNoRoute</li>
     * <li>PacketsLostBlackhole</li>
     * <li>PacketsLostTTLExpired                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | Filter            | array   | No   | Specifies the filter conditions for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | object  | No   | Specifies the filter conditions for traffic as a Key-Value-Operator object.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |</li>
     * </ul>
     * <p>| key               | string  | No   | The conditional label key used for filtering. Valid values:</p>
     * <ul>
     * <li>When querying 2-tuples or when adaptive tuples resolve to 2-tuples, the following keys are supported:<ul>
     * <li><code>TransitRouterAttachmentId</code>: the ID of the network instance connection. This parameter is required. Multiple values are not supported.</li>
     * <li><code>TransitRouterPairAttachmentId</code>: the ID of the peer forwarding router connection. Multiple values are supported.</li>
     * <li><code>TransitRouterId</code>: the ID of the forwarding router instance. Multiple values are supported.</li>
     * <li><code>SourceIp</code>: the source IP address. If Operator is set to like, multiple values are not supported. If Operator is not set to like, multiple values are supported.</li>
     * <li><code>DestinationIp</code>: the destination IP address. If Operator is set to like, multiple values are not supported. If Operator is not set to like, multiple values are supported.</li>
     * <li><code>Dscp</code>: the Differentiated Services Code Point (DSCP). Multiple values are supported.</li>
     * <li>When querying 5-tuples or when adaptive tuples resolve to 5-tuples, the following keys are supported in addition to the 2-tuple keys:<ul>
     * <li><code>Protocol</code>: the network protocol. Multiple values are supported.</li>
     * <li><code>SourcePort</code>: the source port. Multiple values are supported.</li>
     * <li><code>DestinationPort</code>: the destination port. Multiple values are supported.</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li>In the forwarding router scenario, you can also filter by traffic metrics:<ul>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. Multiple values are not supported.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. Multiple values are not supported.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. Multiple values are not supported.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostNoRoute</code>: minimum packet loss due to no route. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostBlackhole</code>: minimum packet loss due to blackhole route. Multiple values are not supported.</li>
     * <li><code>MinPacketsLostTTLExpired</code>: minimum packet loss due to TTL timeout. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostNoRoute</code>: maximum packet loss due to no route. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostBlackhole</code>: maximum packet loss due to blackhole route. Multiple values are not supported.</li>
     * <li><code>MaxPacketsLostTTLExpired</code>: maximum packet loss due to TTL timeout. Multiple values are not supported. | TransitRouterAttachmentId                | - TransitRouterAttachmentId</li>
     * </ul>
     * </li>
     * <li>TransitRouterPairAttachmentId</li>
     * <li>TransitRouterId</li>
     * <li>SourceIp</li>
     * <li>DestinationIp</li>
     * <li>Dscp</li>
     * <li>Protocol</li>
     * <li>SourcePort</li>
     * <li>DestinationPort</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinPackages</li>
     * <li>MaxPackages</li>
     * <li>MinPacketsLostBlackhole</li>
     * <li>MaxPacketsLostBlackhole</li>
     * <li>MinPacketsLostNoRoute</li>
     * <li>MaxPacketsLostNoRoute</li>
     * <li>MinPacketsLostTTLExpired</li>
     * <li>MaxPacketsLostTTLExpired |
     * | value             | array   | No   | The conditional value.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |                                          | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * |                   | string  | No   | The filter value corresponding to the filter key.</li>
     * </ul>
     * <p>If the key is set to TransitRouterAttachmentId, this parameter is required, and the corresponding value is also required.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | tr-attach-dsvbe32hr***                   | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Operator          | string  | No   | Specifies the operator used for character string matching on the specified value based on the key type. Some keys support operators. Valid values (default value: in):
     * ● in: equal to
     * ● not in: not equal to
     * ● like: contains
     * ● The like operator is supported only when the key is one of the following fields:
     *   ○ SourceIp
     *   ○ DestinationIp
     * Other fields support only the in and not in operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
     * | BeginTime         | long    | Yes   | The millisecond UNIX timestamp of the start time for the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1638239092000                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | EndTime           | long    | Yes   | The millisecond UNIX timestamp of the end time for the query.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 1684373700099                            | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Sort              | string  | No   | Specifies the sorting order for network traffic analysis.
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
     * | TopN              | integer | No   | Specifies the number of entries to return for the traffic sorting query.
     * You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of the network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 10                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned in the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | MaxResults        | integer | No   | The paging size. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 20                                       | -                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
     * | StorageInterval   | integer | No   | The storage bucket precision property.
     * The storage bucket precision is used to query data aggregated over a specified storage epoch. Two precision levels are supported: high precision (for example, 1 minute) and long epoch (for example, 1 day). The specific precision is determined by the network traffic analysis sampling interval configured for high-precision or long-epoch traffic statistics when you create or edit a traffic analyzer.</li>
     * <li>The storage precisions supported by the tuples of a traffic analyzer are:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision is active for two typical purposes:<ul>
     * <li>High-precision traffic statistics: aggregation over 1 minute, 10 minutes, or 60 minutes.</li>
     * <li>Long-epoch traffic statistics: aggregation over 1440 minutes (1 day).</li>
     * </ul>
     * </li>
     * <li>You can specify a value for this parameter in a query to define the storage aggregation epoch. Examples:<ul>
     * <li>Set the value to <code>10</code> to query short-epoch data aggregated at a 10-minute granularity.</li>
     * <li>Set the value to <code>1440</code> to query long-epoch data aggregated at a 1-day granularity. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the traffic sorting analysis result. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * <h2>Internet Shared Bandwidth metric analysis.</h2>
     * <h3>Request parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>RegionNo</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The region where the resource is located.</td>
     * <td>cn-shanghai</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficAnalyzerId</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The ID of the traffic analyzer.</td>
     * <td>nta-262****ca07f</td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>TrafficScenario</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The supported analysis scenarios:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Shared bandwidth metric analysis.</td>
     * <td>Fixed value: CbwpMetric</td>
     * <td>CbwpMetric</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Direction</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The traffic direction based on Alibaba Cloud resources.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● In: inbound traffic to the EIP.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>● Out: outbound traffic from the EIP.</td>
     * <td>In</td>
     * <td>-In</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>-Out</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>TupleDimension</td>
     * <td>string</td>
     * <td>No</td>
     * <td>The traffic storage aggregation dimension.</td>
     * <td>Tuple1</td>
     * <td>-Tuple1</td>
     * </tr>
     * <tr>
     * <td>GroupBy</td>
     * <td>array</td>
     * <td>No</td>
     * <td>Supports aggregation and sorting based on multiple specified traffic dimensions.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td></td>
     * <td>string</td>
     * <td>No</td>
     * <td>In the CBWP metric analysis scenario (where <code>TupleDimension</code> is not required), the following dimensions are supported:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><code>PublicIpAddress</code>: the public IP address of the attached EIP.</li>
     * <li><code>BindingResourceType</code>: the type of the instance resource attached to the EIP.</li>
     * <li><code>BindingResourceId</code>: the ID of the instance resource attached to the EIP.</li>
     * <li><code>CbwpId</code>: the ID of the Internet Shared Bandwidth instance.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | [&quot;BindingResourceId&quot;]                    | - BindingResourceId</li>
     * <li>BindingResourceType</li>
     * <li>CbwpId</li>
     * <li>PublicIpAddress                                                                                           |
     * | OrderBy           | string  | Yes   | Supports ranking traffic by the following metrics: </li>
     * <li><code>Bytes</code>: bandwidth</li>
     * <li><code>Packets</code>: number of packets                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Bytes                                    | - Bytes</li>
     * <li>Packets                                                                                                                                                    |
     * | Filter            | array   | No   | Specifies further filtering conditions for traffic to perform focused network traffic analysis.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |                                          | -                                                                                                                                                                       |
     * |                   | object  | No   | The filtering conditions for traffic, which is a Key-Value-Operator object.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |                                          | -                                                                                                                                                                       |</li>
     * </ul>
     * <p>| key               | string  | No   | The supported condition label keys for filtering are as follows:</p>
     * <ul>
     * <li>Filter by condition. Supported keys:<ul>
     * <li><code>PublicIpAddress</code>: the public IP address of the attached EIP. If Operator is set to like, you can specify only one value. If Operator is not set to like, you can specify multiple values.</li>
     * <li><code>BindingResourceType</code>: the type of the instance resource attached to the EIP. You can specify multiple values.</li>
     * <li><code>BindingResourceId</code>: the ID of the instance resource attached to the EIP. You can specify multiple values.</li>
     * <li><code>CbwpId</code>: the ID of the Internet Shared Bandwidth instance. This key is required. You can specify only one value.</li>
     * <li><code>InstanceId</code>: the ID of the EIP attached to the Internet Shared Bandwidth instance. You can specify multiple values.</li>
     * </ul>
     * </li>
     * <li>In the CBWP scenario, you can also filter by traffic metrics:<ul>
     * <li><code>MinBytes</code>: the minimum traffic volume for sorting, in bytes. You can specify only one value.</li>
     * <li><code>MaxBytes</code>: the maximum traffic volume for sorting, in bytes. You can specify only one value.</li>
     * <li><code>MinPackages</code>: the minimum number of packets for sorting. You can specify only one value.</li>
     * <li><code>MaxPackages</code>: the maximum number of packets for sorting. You can specify only one value. | CbwpId                                   | - PublicIpAddress</li>
     * </ul>
     * </li>
     * <li>InstanceId</li>
     * <li>BindingResourceType</li>
     * <li>BindingResourceId</li>
     * <li>CbwpId</li>
     * <li>MinBytes</li>
     * <li>MaxBytes</li>
     * <li>MinPackages</li>
     * <li>MaxPackages             |
     * | value             | array   | No   | The values of the filter condition.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |                                          | -                                                                                                                                                                       |
     * |                   | string  | No   | The filter value that corresponds to the filter key.</li>
     * </ul>
     * <p> This parameter is required when the key is <code>CbwpId</code>. In this case, the value is also required and specifies the ID of a specific Internet Shared Bandwidth instance.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | cbwp-advb35j2jn3***                      | -                                                                                                                                                                       |
     * | Operator          | string  | No   | The operator used for string matching on the specified value based on the key type. Some keys support specific operators. Default value: in.
     * ● in: equal to
     * ● not in: not equal to
     * ● like: contains
     * ● The <code>like</code> operator is supported only when the key is one of the following fields:
     *     - <code>PublicIpAddress</code>
     * Other fields support only the <code>in</code> and <code>not in</code> operators.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | in                                       | - not in</p>
     * <ul>
     * <li>in</li>
     * <li>like                                                                                                                                              |
     * | BeginTime         | long    | Yes  | The start time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | 1638239092000                            | -                                                                                                                                                                       |
     * | EndTime           | long    | Yes  | The end time of the query. The value is a UNIX timestamp in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | 1684373700099                            | -                                                                                                                                                                       |
     * | Sort              | string  | No   | The sorting order for traffic analysis.
     * ● ASC: ascending order.
     * ● DESC: descending order.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | Desc                                     | - Desc</li>
     * <li>Asc                                                                                                                                                         |
     * | TopN              | integer | No   | The number of entries to return for the traffic sorting query.
     * You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance limits of network traffic analysis feature.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | 10                                       | -                                                                                                                                                                       |
     * | Language          | string  | No   | The language. Valid values: zh-CN and en-US.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | zh-CN                                    | - zh-CN</li>
     * <li>en-US                                                                                                                                                      |
     * | NextToken         | string  | No   | The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned by the previous API call.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+ | -                                                                                                                                                                       |
     * | MaxResults        | integer | No   | The number of entries per page. Valid values: 1 to 100. Default value: 20.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | 20                                       | -                                                                                                                                                                       |
     * | StorageInterval   | integer | No   | The storage bucket precision.
     * The storage bucket precision is used to query data within a specified storage aggregation period. Two precision levels are supported: high precision (for example, 1 minute) and long period (for example, 1 day). The specific precision is determined by network traffic analysis sampling interval configured for high-precision or long-period traffic statistics when you create or modify a traffic analyzer.</li>
     * <li>The supported storage precisions for the tuples of a traffic analyzer are:<ul>
     * <li><code>1</code>: 1 minute</li>
     * <li><code>10</code>: 10 minutes</li>
     * <li><code>60</code>: 60 minutes (1 hour)</li>
     * <li><code>1440</code>: 1440 minutes (1 day)</li>
     * </ul>
     * </li>
     * <li>The storage bucket precision is typically used in the following two scenarios:<ul>
     * <li>High-precision traffic statistics: aggregation by 1 minute, 10 minutes, or 60 minutes.</li>
     * <li>Long-period traffic statistics: aggregation by 1440 minutes (1 day).</li>
     * </ul>
     * </li>
     * <li>You can specify a value for this parameter in a query to define the storage aggregation period. Examples:<ul>
     * <li>Set the value to <code>10</code> to query short-period data aggregated by 10 minutes.</li>
     * <li>Set the value to <code>1440</code> to query long-period data aggregated by 1 day. | 10                                       | - 1</li>
     * </ul>
     * </li>
     * <li>10</li>
     * <li>60</li>
     * <li>1440                                                                                                                                        |</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * <th>Valid values</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td></td>
     * <td>object</td>
     * <td>RpcResponse<ArrayList></td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>RequestId</td>
     * <td>string</td>
     * <td>The request ID.</td>
     * <td></td>
     * <td>-</td>
     * </tr>
     * <tr>
     * <td>NisTrafficRankingId</td>
     * <td>string</td>
     * <td>The ID of the traffic ranking analysis result. You must call the DescribeNisTrafficRanking operation to obtain the final analysis result.</td>
     * <td>task-6462a7b4c4a54b****</td>
     * <td>-</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Triggers Network Intelligence Service (NIS) network traffic analysis to execute a traffic sorting node within a specified scope.</p>
     * 
     * @param request StartNisTrafficRankingRequest
     * @return StartNisTrafficRankingResponse
     */
    public StartNisTrafficRankingResponse startNisTrafficRanking(StartNisTrafficRankingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.startNisTrafficRankingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an inspection task.</p>
     * 
     * @param request UpdateNisInspectionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateNisInspectionTaskResponse
     */
    public UpdateNisInspectionTaskResponse updateNisInspectionTaskWithOptions(UpdateNisInspectionTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inspectionTaskId)) {
            query.put("InspectionTaskId", request.inspectionTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateNisInspectionTask"),
            new TeaPair("version", "2021-12-16"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateNisInspectionTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an inspection task.</p>
     * 
     * @param request UpdateNisInspectionTaskRequest
     * @return UpdateNisInspectionTaskResponse
     */
    public UpdateNisInspectionTaskResponse updateNisInspectionTask(UpdateNisInspectionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateNisInspectionTaskWithOptions(request, runtime);
    }
}
