// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215;

import com.aliyun.tea.*;
import com.aliyun.health20261215.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Health";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "central";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-hangzhou", "health-vpc.cn-hangzhou.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("health", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>查询服务事件基础信息</p>
     * 
     * @param request GetIncidentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIncidentResponse
     */
    public GetIncidentResponse getIncidentWithOptions(GetIncidentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("IncidentId", request.incidentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIncident"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIncidentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件基础信息</p>
     * 
     * @param request GetIncidentRequest
     * @return GetIncidentResponse
     */
    public GetIncidentResponse getIncident(GetIncidentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getIncidentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询当前用户的服务事件OpenAPI灰度状态</p>
     * 
     * @param request GetIncidentApiGrayStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIncidentApiGrayStatusResponse
     */
    public GetIncidentApiGrayStatusResponse getIncidentApiGrayStatusWithOptions(GetIncidentApiGrayStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIncidentApiGrayStatus"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIncidentApiGrayStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询当前用户的服务事件OpenAPI灰度状态</p>
     * 
     * @param request GetIncidentApiGrayStatusRequest
     * @return GetIncidentApiGrayStatusResponse
     */
    public GetIncidentApiGrayStatusResponse getIncidentApiGrayStatus(GetIncidentApiGrayStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getIncidentApiGrayStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件影响产品</p>
     * 
     * @param request ListIncidentImpactProductsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentImpactProductsResponse
     */
    public ListIncidentImpactProductsResponse listIncidentImpactProductsWithOptions(ListIncidentImpactProductsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("IncidentId", request.incidentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentImpactProducts"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentImpactProductsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件影响产品</p>
     * 
     * @param request ListIncidentImpactProductsRequest
     * @return ListIncidentImpactProductsResponse
     */
    public ListIncidentImpactProductsResponse listIncidentImpactProducts(ListIncidentImpactProductsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIncidentImpactProductsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件影响地域</p>
     * 
     * @param request ListIncidentImpactRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentImpactRegionsResponse
     */
    public ListIncidentImpactRegionsResponse listIncidentImpactRegionsWithOptions(ListIncidentImpactRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("IncidentId", request.incidentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentImpactRegions"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentImpactRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件影响地域</p>
     * 
     * @param request ListIncidentImpactRegionsRequest
     * @return ListIncidentImpactRegionsResponse
     */
    public ListIncidentImpactRegionsResponse listIncidentImpactRegions(ListIncidentImpactRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIncidentImpactRegionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>分页查询服务事件影响资源</p>
     * 
     * @param request ListIncidentImpactResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentImpactResourcesResponse
     */
    public ListIncidentImpactResourcesResponse listIncidentImpactResourcesWithOptions(ListIncidentImpactResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("IncidentId", request.incidentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentImpactResources"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentImpactResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>分页查询服务事件影响资源</p>
     * 
     * @param request ListIncidentImpactResourcesRequest
     * @return ListIncidentImpactResourcesResponse
     */
    public ListIncidentImpactResourcesResponse listIncidentImpactResources(ListIncidentImpactResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIncidentImpactResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件处理进展</p>
     * 
     * @param request ListIncidentProgressRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentProgressResponse
     */
    public ListIncidentProgressResponse listIncidentProgressWithOptions(ListIncidentProgressRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("IncidentId", request.incidentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentProgress"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentProgressResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件处理进展</p>
     * 
     * @param request ListIncidentProgressRequest
     * @return ListIncidentProgressResponse
     */
    public ListIncidentProgressResponse listIncidentProgress(ListIncidentProgressRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIncidentProgressWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>分页查询服务事件列表（含已完成）</p>
     * 
     * @param request ListIncidentsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentsResponse
     */
    public ListIncidentsResponse listIncidentsWithOptions(ListIncidentsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionCode)) {
            query.put("RegionCode", request.regionCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidents"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>分页查询服务事件列表（含已完成）</p>
     * 
     * @param request ListIncidentsRequest
     * @return ListIncidentsResponse
     */
    public ListIncidentsResponse listIncidents(ListIncidentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIncidentsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询进行中的服务异常事件列表</p>
     * 
     * @param request ListServiceIncidentsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServiceIncidentsResponse
     */
    public ListServiceIncidentsResponse listServiceIncidentsWithOptions(ListServiceIncidentsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionCode)) {
            query.put("RegionCode", request.regionCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServiceIncidents"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServiceIncidentsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询进行中的服务异常事件列表</p>
     * 
     * @param request ListServiceIncidentsRequest
     * @return ListServiceIncidentsResponse
     */
    public ListServiceIncidentsResponse listServiceIncidents(ListServiceIncidentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listServiceIncidentsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件支持的产品数据集</p>
     * 
     * @param request ListSupportedProductsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSupportedProductsResponse
     */
    public ListSupportedProductsResponse listSupportedProductsWithOptions(ListSupportedProductsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSupportedProducts"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSupportedProductsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件支持的产品数据集</p>
     * 
     * @param request ListSupportedProductsRequest
     * @return ListSupportedProductsResponse
     */
    public ListSupportedProductsResponse listSupportedProducts(ListSupportedProductsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listSupportedProductsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件支持的地域数据集</p>
     * 
     * @param request ListSupportedRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSupportedRegionsResponse
     */
    public ListSupportedRegionsResponse listSupportedRegionsWithOptions(ListSupportedRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSupportedRegions"),
            new TeaPair("version", "2026-12-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSupportedRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询服务事件支持的地域数据集</p>
     * 
     * @param request ListSupportedRegionsRequest
     * @return ListSupportedRegionsResponse
     */
    public ListSupportedRegionsResponse listSupportedRegions(ListSupportedRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listSupportedRegionsWithOptions(request, runtime);
    }
}
