// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330;

import com.aliyun.tea.*;
import com.aliyun.cms20240330.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Cms";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-beijing", "metrics.cn-beijing.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-jva", "metrics.cn-zhengzhou-jva.aliyuncs.com"),
            new TeaPair("cn-heyuan", "metrics.cn-heyuan.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "metrics.cn-zhangjiakou.aliyuncs.com"),
            new TeaPair("ap-northeast-2", "metrics.ap-northeast-2.aliyuncs.com"),
            new TeaPair("ap-northeast-1", "metrics.ap-northeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "metrics.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "metrics.ap-southeast-2.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "metrics.ap-southeast-3.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "metrics.ap-southeast-5.aliyuncs.com"),
            new TeaPair("ap-southeast-6", "metrics.ap-southeast-6.aliyuncs.com"),
            new TeaPair("ap-southeast-7", "metrics.ap-southeast-7.aliyuncs.com"),
            new TeaPair("ap-southeast-8", "metrics.ap-southeast-8.aliyuncs.com"),
            new TeaPair("cn-zhongwei", "metrics.cn-zhongwei.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "metrics.cn-wulanchabu.aliyuncs.com"),
            new TeaPair("cn-qingdao", "metrics.cn-qingdao.aliyuncs.com"),
            new TeaPair("cn-wuhan-lr", "metrics.cn-wuhan-lr.aliyuncs.com"),
            new TeaPair("cn-shanghai", "metrics.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-hongkong", "metrics.cn-hongkong.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "metrics.cn-shenzhen.aliyuncs.com"),
            new TeaPair("cn-nanjing", "metrics.cn-nanjing.aliyuncs.com"),
            new TeaPair("cn-fuzhou", "metrics.cn-fuzhou.aliyuncs.com"),
            new TeaPair("cn-chengdu", "metrics.cn-chengdu.aliyuncs.com"),
            new TeaPair("cn-guangzhou", "metrics.cn-guangzhou.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "metrics.cn-huhehaote.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "metrics.cn-hangzhou.aliyuncs.com"),
            new TeaPair("us-southeast-1", "metrics.us-southeast-1.aliyuncs.com"),
            new TeaPair("eu-west-1", "metrics.eu-west-1.aliyuncs.com"),
            new TeaPair("eu-west-2", "metrics.eu-west-2.aliyuncs.com"),
            new TeaPair("eu-west-3", "metrics.eu-west-3.aliyuncs.com"),
            new TeaPair("eu-central-1", "metrics.eu-central-1.aliyuncs.com"),
            new TeaPair("us-east-1", "metrics.us-east-1.aliyuncs.com"),
            new TeaPair("sa-east-1", "metrics.sa-east-1.aliyuncs.com"),
            new TeaPair("us-west-1", "metrics.us-west-1.aliyuncs.com"),
            new TeaPair("na-south-1", "metrics.na-south-1.aliyuncs.com"),
            new TeaPair("me-east-1", "metrics.me-east-1.aliyuncs.com"),
            new TeaPair("ap-south-1", "metrics.ap-south-1.aliyuncs.com"),
            new TeaPair("me-central-1", "metrics.me-central-1.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "metrics.cn-hangzhou-finance.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "metrics.cn-shenzhen-finance-1.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "metrics.cn-beijing-finance-1.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "metrics.cn-shanghai-finance-1.aliyuncs.com"),
            new TeaPair("cn-wulanchabu-gic-1", "metrics.cn-wulanchabu-gic-1.aliyuncs.com"),
            new TeaPair("cn-heyuan-acdr-1", "metrics.cn-heyuan-acdr-1.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "metrics.cn-north-2-gov-1.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("cms", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Activates the contact channel.</p>
     * 
     * @param request ActiveContactChannelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ActiveContactChannelResponse
     */
    public ActiveContactChannelResponse activeContactChannelWithOptions(ActiveContactChannelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.site)) {
            query.put("site", request.site);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ActiveContactChannel"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contacts/action/activate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ActiveContactChannelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Activates the contact channel.</p>
     * 
     * @param request ActiveContactChannelRequest
     * @return ActiveContactChannelResponse
     */
    public ActiveContactChannelResponse activeContactChannel(ActiveContactChannelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.activeContactChannelWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Writes context.</p>
     * 
     * @param request AddContextsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddContextsResponse
     */
    public AddContextsResponse addContextsWithOptions(String workspace, String contextStoreName, AddContextsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            body.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.items)) {
            body.put("items", request.items);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryType)) {
            body.put("memoryType", request.memoryType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddContexts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddContextsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Writes context.</p>
     * 
     * @param request AddContextsRequest
     * @return AddContextsResponse
     */
    public AddContextsResponse addContexts(String workspace, String contextStoreName, AddContextsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addContextsWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds new facts, messages, or metadata to the memory store of a user. The Add Memory endpoint accepts raw text or conversation turns and initiates an asynchronous commit for them so that the memory is ready for subsequent operations such as search, retrieve, and graph queries.</p>
     * 
     * @param request AddMemoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddMemoriesResponse
     */
    public AddMemoriesResponse addMemoriesWithOptions(String workspace, String memoryStoreName, AddMemoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            body.put("agentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("appId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.asyncMode)) {
            body.put("asyncMode", request.asyncMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customInstructions)) {
            body.put("customInstructions", request.customInstructions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.infer)) {
            body.put("infer", request.infer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messages)) {
            body.put("messages", request.messages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metadata)) {
            body.put("metadata", request.metadata);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            body.put("runId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timestamp)) {
            body.put("timestamp", request.timestamp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("userId", request.userId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddMemories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddMemoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds new facts, messages, or metadata to the memory store of a user. The Add Memory endpoint accepts raw text or conversation turns and initiates an asynchronous commit for them so that the memory is ready for subsequent operations such as search, retrieve, and graph queries.</p>
     * 
     * @param request AddMemoriesRequest
     * @return AddMemoriesResponse
     */
    public AddMemoriesResponse addMemories(String workspace, String memoryStoreName, AddMemoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addMemoriesWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Applies a Runbook alert rule template to a specified workspace and creates or updates alert rules based on the matching results.</p>
     * 
     * @param request ApplyAlertRuleTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ApplyAlertRuleTemplateResponse
     */
    public ApplyAlertRuleTemplateResponse applyAlertRuleTemplateWithOptions(ApplyAlertRuleTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.async)) {
            query.put("async", request.async);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("bizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("sourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.body)) {
            body.put("body", request.body);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ApplyAlertRuleTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRuleTemplate/applyAlertRuleTemplate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ApplyAlertRuleTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Applies a Runbook alert rule template to a specified workspace and creates or updates alert rules based on the matching results.</p>
     * 
     * @param request ApplyAlertRuleTemplateRequest
     * @return ApplyAlertRuleTemplateResponse
     */
    public ApplyAlertRuleTemplateResponse applyAlertRuleTemplate(ApplyAlertRuleTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.applyAlertRuleTemplateWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the resource group of a resource.</p>
     * 
     * @param request ChangeResourceGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeResourceGroupResponse
     */
    public ChangeResourceGroupResponse changeResourceGroupWithOptions(ChangeResourceGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            body.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("resourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeResourceGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/resourcegroup"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeResourceGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the resource group of a resource.</p>
     * 
     * @param request ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    public ChangeResourceGroupResponse changeResourceGroup(ChangeResourceGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.changeResourceGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Counts the number of alert history records grouped by specified field values.</p>
     * 
     * @param tmpReq CountAlertHistoriesByFieldsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CountAlertHistoriesByFieldsResponse
     */
    public CountAlertHistoriesByFieldsResponse countAlertHistoriesByFieldsWithOptions(CountAlertHistoriesByFieldsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CountAlertHistoriesByFieldsShrinkRequest request = new CountAlertHistoriesByFieldsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.fieldList)) {
            request.fieldListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.fieldList, "fieldList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelFilter)) {
            request.labelFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelFilter, "labelFilter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notificationFilter)) {
            request.notificationFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notificationFilter, "notificationFilter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayNameKeyWord)) {
            query.put("displayNameKeyWord", request.displayNameKeyWord);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fieldListShrink)) {
            query.put("fieldList", request.fieldListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceKey)) {
            query.put("instanceKey", request.instanceKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilterShrink)) {
            query.put("labelFilter", request.labelFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latestLevel)) {
            query.put("latestLevel", request.latestLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxLevel)) {
            query.put("maxLevel", request.maxLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationFilterShrink)) {
            query.put("notificationFilter", request.notificationFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceGlobalScope)) {
            query.put("observeResourceGlobalScope", request.observeResourceGlobalScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeFrom)) {
            query.put("startTimeFrom", request.startTimeFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeTo)) {
            query.put("startTimeTo", request.startTimeTo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CountAlertHistoriesByFields"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertHistories/countByFields"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CountAlertHistoriesByFieldsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Counts the number of alert history records grouped by specified field values.</p>
     * 
     * @param request CountAlertHistoriesByFieldsRequest
     * @return CountAlertHistoriesByFieldsResponse
     */
    public CountAlertHistoriesByFieldsResponse countAlertHistoriesByFields(CountAlertHistoriesByFieldsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.countAlertHistoriesByFieldsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Aggregates the count distribution of historical alert events based on the specified time range and conditions.</p>
     * 
     * @param tmpReq CountAlertHistoriesByTimeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CountAlertHistoriesByTimeResponse
     */
    public CountAlertHistoriesByTimeResponse countAlertHistoriesByTimeWithOptions(CountAlertHistoriesByTimeRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CountAlertHistoriesByTimeShrinkRequest request = new CountAlertHistoriesByTimeShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelFilter)) {
            request.labelFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelFilter, "labelFilter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notificationFilter)) {
            request.notificationFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notificationFilter, "notificationFilter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayNameKeyWord)) {
            query.put("displayNameKeyWord", request.displayNameKeyWord);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceKey)) {
            query.put("instanceKey", request.instanceKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            query.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilterShrink)) {
            query.put("labelFilter", request.labelFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latestLevel)) {
            query.put("latestLevel", request.latestLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxLevel)) {
            query.put("maxLevel", request.maxLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationFilterShrink)) {
            query.put("notificationFilter", request.notificationFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceGlobalScope)) {
            query.put("observeResourceGlobalScope", request.observeResourceGlobalScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeFrom)) {
            query.put("startTimeFrom", request.startTimeFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeTo)) {
            query.put("startTimeTo", request.startTimeTo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subGroupByField)) {
            query.put("subGroupByField", request.subGroupByField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CountAlertHistoriesByTime"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertHistories/countByTime"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CountAlertHistoriesByTimeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Aggregates the count distribution of historical alert events based on the specified time range and conditions.</p>
     * 
     * @param request CountAlertHistoriesByTimeRequest
     * @return CountAlertHistoriesByTimeResponse
     */
    public CountAlertHistoriesByTimeResponse countAlertHistoriesByTime(CountAlertHistoriesByTimeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.countAlertHistoriesByTimeWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Groups and aggregates alert rules based on specified conditions.</p>
     * 
     * @param tmpReq CountAlertRulesByFieldsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CountAlertRulesByFieldsResponse
     */
    public CountAlertRulesByFieldsResponse countAlertRulesByFieldsWithOptions(CountAlertRulesByFieldsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CountAlertRulesByFieldsShrinkRequest request = new CountAlertRulesByFieldsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.fieldList)) {
            request.fieldListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.fieldList, "fieldList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelFilter)) {
            request.labelFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelFilter, "labelFilter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notificationFilter)) {
            request.notificationFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notificationFilter, "notificationFilter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceType)) {
            query.put("datasourceType", request.datasourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayNameKeyWord)) {
            query.put("displayNameKeyWord", request.displayNameKeyWord);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            query.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fieldListShrink)) {
            query.put("fieldList", request.fieldListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilterShrink)) {
            query.put("labelFilter", request.labelFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationFilterShrink)) {
            query.put("notificationFilter", request.notificationFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceGlobalScope)) {
            query.put("observeResourceGlobalScope", request.observeResourceGlobalScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severityLevels)) {
            query.put("severityLevels", request.severityLevels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CountAlertRulesByFields"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/countByFields"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CountAlertRulesByFieldsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Groups and aggregates alert rules based on specified conditions.</p>
     * 
     * @param request CountAlertRulesByFieldsRequest
     * @return CountAlertRulesByFieldsResponse
     */
    public CountAlertRulesByFieldsResponse countAlertRulesByFields(CountAlertRulesByFieldsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.countAlertRulesByFieldsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>统计单个集成接入事件量</p>
     * 
     * @param request CountIntegrationEventRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CountIntegrationEventResponse
     */
    public CountIntegrationEventResponse countIntegrationEventWithOptions(String alertEventIntegrationPolicyId, CountIntegrationEventRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CountIntegrationEvent"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + "/count"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CountIntegrationEventResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>统计单个集成接入事件量</p>
     * 
     * @param request CountIntegrationEventRequest
     * @return CountIntegrationEventResponse
     */
    public CountIntegrationEventResponse countIntegrationEvent(String alertEventIntegrationPolicyId, CountIntegrationEventRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.countIntegrationEventWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Installs an integration component to perform an integration.</p>
     * 
     * @param request CreateAddonReleaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAddonReleaseResponse
     */
    public CreateAddonReleaseResponse createAddonReleaseWithOptions(String policyId, CreateAddonReleaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            body.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            body.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiVersion)) {
            body.put("apiVersion", request.apiVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityRules)) {
            body.put("entityRules", request.entityRules);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            body.put("envType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentAddonReleaseId)) {
            body.put("parentAddonReleaseId", request.parentAddonReleaseId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.releaseName)) {
            body.put("releaseName", request.releaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.values)) {
            body.put("values", request.values);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAddonRelease"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addon-releases"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAddonReleaseResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Installs an integration component to perform an integration.</p>
     * 
     * @param request CreateAddonReleaseRequest
     * @return CreateAddonReleaseResponse
     */
    public CreateAddonReleaseResponse createAddonRelease(String policyId, CreateAddonReleaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAddonReleaseWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an aggregation task group.</p>
     * 
     * @param request CreateAggTaskGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAggTaskGroupResponse
     */
    public CreateAggTaskGroupResponse createAggTaskGroupWithOptions(String instanceId, CreateAggTaskGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.overrideIfExists)) {
            query.put("overrideIfExists", request.overrideIfExists);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupConfig)) {
            body.put("aggTaskGroupConfig", request.aggTaskGroupConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupConfigType)) {
            body.put("aggTaskGroupConfigType", request.aggTaskGroupConfigType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupName)) {
            body.put("aggTaskGroupName", request.aggTaskGroupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cronExpr)) {
            body.put("cronExpr", request.cronExpr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.delay)) {
            body.put("delay", request.delay);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromTime)) {
            body.put("fromTime", request.fromTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxRetries)) {
            body.put("maxRetries", request.maxRetries);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxRunTimeInSeconds)) {
            body.put("maxRunTimeInSeconds", request.maxRunTimeInSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.precheckString)) {
            body.put("precheckString", request.precheckString);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleMode)) {
            body.put("scheduleMode", request.scheduleMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleTimeExpr)) {
            body.put("scheduleTimeExpr", request.scheduleTimeExpr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetPrometheusId)) {
            body.put("targetPrometheusId", request.targetPrometheusId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toTime)) {
            body.put("toTime", request.toTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAggTaskGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAggTaskGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an aggregation task group.</p>
     * 
     * @param request CreateAggTaskGroupRequest
     * @return CreateAggTaskGroupResponse
     */
    public CreateAggTaskGroupResponse createAggTaskGroup(String instanceId, CreateAggTaskGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAggTaskGroupWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert action integration.</p>
     * 
     * @param request CreateAlertActionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertActionResponse
     */
    public CreateAlertActionResponse createAlertActionWithOptions(CreateAlertActionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertActionId)) {
            body.put("alertActionId", request.alertActionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertActionName)) {
            body.put("alertActionName", request.alertActionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ebParam)) {
            body.put("ebParam", request.ebParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.essParam)) {
            body.put("essParam", request.essParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fc3Param)) {
            body.put("fc3Param", request.fc3Param);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fcParam)) {
            body.put("fcParam", request.fcParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mnsParam)) {
            body.put("mnsParam", request.mnsParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pagerDutyParam)) {
            body.put("pagerDutyParam", request.pagerDutyParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slsParam)) {
            body.put("slsParam", request.slsParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webhookParam)) {
            body.put("webhookParam", request.webhookParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertAction"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertAction"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertActionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert action integration.</p>
     * 
     * @param request CreateAlertActionRequest
     * @return CreateAlertActionResponse
     */
    public CreateAlertActionResponse createAlertAction(CreateAlertActionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertActionWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation creates an event integration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an integration.</p>
     * 
     * @param request CreateAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertEventIntegrationPolicyResponse
     */
    public CreateAlertEventIntegrationPolicyResponse createAlertEventIntegrationPolicyWithOptions(CreateAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation creates an event integration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an integration.</p>
     * 
     * @param request CreateAlertEventIntegrationPolicyRequest
     * @return CreateAlertEventIntegrationPolicyResponse
     */
    public CreateAlertEventIntegrationPolicyResponse createAlertEventIntegrationPolicy(CreateAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertEventIntegrationPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a notification template.</p>
     * 
     * @param request CreateAlertNotifyTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertNotifyTemplateResponse
     */
    public CreateAlertNotifyTemplateResponse createAlertNotifyTemplateWithOptions(CreateAlertNotifyTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateId)) {
            body.put("alertNotifyTemplateId", request.alertNotifyTemplateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateName)) {
            body.put("alertNotifyTemplateName", request.alertNotifyTemplateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.programLang)) {
            body.put("programLang", request.programLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templates)) {
            body.put("templates", request.templates);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertNotifyTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertNotifyTemplate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertNotifyTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a notification template.</p>
     * 
     * @param request CreateAlertNotifyTemplateRequest
     * @return CreateAlertNotifyTemplateResponse
     */
    public CreateAlertNotifyTemplateResponse createAlertNotifyTemplate(CreateAlertNotifyTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertNotifyTemplateWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert chatbot.</p>
     * 
     * @param request CreateAlertRobotRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertRobotResponse
     */
    public CreateAlertRobotResponse createAlertRobotWithOptions(CreateAlertRobotRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.robotId)) {
            body.put("robotId", request.robotId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.robotSignKey)) {
            body.put("robotSignKey", request.robotSignKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("url", request.url);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertRobot"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/robot"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertRobotResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert chatbot.</p>
     * 
     * @param request CreateAlertRobotRequest
     * @return CreateAlertRobotResponse
     */
    public CreateAlertRobotResponse createAlertRobot(CreateAlertRobotRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertRobotWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert rule for CloudMonitor 2.0.</p>
     * 
     * @param request CreateAlertRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertRuleResponse
     */
    public CreateAlertRuleResponse createAlertRuleWithOptions(CreateAlertRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotations)) {
            body.put("annotations", request.annotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            body.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.condition)) {
            body.put("condition", request.condition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasource)) {
            body.put("datasource", request.datasource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            body.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.level)) {
            body.put("level", request.level);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            body.put("message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.send)) {
            body.put("send", request.send);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertRule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an alert rule for CloudMonitor 2.0.</p>
     * 
     * @param request CreateAlertRuleRequest
     * @return CreateAlertRuleResponse
     */
    public CreateAlertRuleResponse createAlertRule(CreateAlertRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertRuleWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a webhook notification recipient.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a webhook.</p>
     * 
     * @param request CreateAlertWebhookRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAlertWebhookResponse
     */
    public CreateAlertWebhookResponse createAlertWebhookWithOptions(CreateAlertWebhookRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contentType)) {
            body.put("contentType", request.contentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.headers)) {
            body.put("headers", request.headers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.method)) {
            body.put("method", request.method);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("url", request.url);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webhookId)) {
            body.put("webhookId", request.webhookId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAlertWebhook"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/webhook"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAlertWebhookResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a webhook notification recipient.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a webhook.</p>
     * 
     * @param request CreateAlertWebhookRequest
     * @return CreateAlertWebhookResponse
     */
    public CreateAlertWebhookResponse createAlertWebhook(CreateAlertWebhookRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAlertWebhookWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a business link.</p>
     * 
     * @param request CreateBizTraceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateBizTraceResponse
     */
    public CreateBizTraceResponse createBizTraceWithOptions(CreateBizTraceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.advancedConfig)) {
            body.put("advancedConfig", request.advancedConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizTraceCode)) {
            body.put("bizTraceCode", request.bizTraceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizTraceName)) {
            body.put("bizTraceName", request.bizTraceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleConfig)) {
            body.put("ruleConfig", request.ruleConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateBizTrace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/bizTrace"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateBizTraceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a business link.</p>
     * 
     * @param request CreateBizTraceRequest
     * @return CreateBizTraceResponse
     */
    public CreateBizTraceResponse createBizTrace(CreateBizTraceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createBizTraceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a conversation.</p>
     * 
     * @param request CreateChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateChatResponse
     */
    public CreateChatResponse createChatWithOptions(CreateChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messages)) {
            body.put("messages", request.messages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            body.put("threadId", request.threadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateChat"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/chat"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateChatResponse());
    }

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a conversation.</p>
     * 
     * @param request CreateChatRequest
     * @return CreateChatResponse
     */
    public CreateChatResponse createChat(CreateChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createChatWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a cloud resource center.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCloudResourceResponse
     */
    public CreateCloudResourceResponse createCloudResourceWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCloudResource"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cloudresource"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCloudResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a cloud resource center.</p>
     * @return CreateCloudResourceResponse
     */
    public CreateCloudResourceResponse createCloudResource() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createCloudResourceWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a contact.</p>
     * 
     * @param request CreateContactRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContactResponse
     */
    public CreateContactResponse createContactWithOptions(CreateContactRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactId)) {
            body.put("contactId", request.contactId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            body.put("email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imUserIds)) {
            body.put("imUserIds", request.imUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            body.put("phone", request.phone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneCode)) {
            body.put("phoneCode", request.phoneCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContact"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contact"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContactResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a contact.</p>
     * 
     * @param request CreateContactRequest
     * @return CreateContactResponse
     */
    public CreateContactResponse createContact(CreateContactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContactWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a contact group.</p>
     * 
     * @param request CreateContactGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContactGroupResponse
     */
    public CreateContactGroupResponse createContactGroupWithOptions(CreateContactGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactGroupId)) {
            body.put("contactGroupId", request.contactGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contacts)) {
            body.put("contacts", request.contacts);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContactGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contactGroup"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContactGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a contact group.</p>
     * 
     * @param request CreateContactGroupRequest
     * @return CreateContactGroupResponse
     */
    public CreateContactGroupResponse createContactGroup(CreateContactGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContactGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a context library.</p>
     * 
     * @param request CreateContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContextStoreResponse
     */
    public CreateContextStoreResponse createContextStoreWithOptions(String workspace, CreateContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextStoreName)) {
            body.put("contextStoreName", request.contextStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            body.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataset)) {
            body.put("dataset", request.dataset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContextStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a context library.</p>
     * 
     * @param request CreateContextStoreRequest
     * @return CreateContextStoreResponse
     */
    public CreateContextStoreResponse createContextStore(String workspace, CreateContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContextStoreWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key.</p>
     * 
     * @param request CreateContextStoreAPIKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateContextStoreAPIKeyResponse
     */
    public CreateContextStoreAPIKeyResponse createContextStoreAPIKeyWithOptions(String workspace, String contextStoreName, CreateContextStoreAPIKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateContextStoreAPIKey"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateContextStoreAPIKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key.</p>
     * 
     * @param request CreateContextStoreAPIKeyRequest
     * @return CreateContextStoreAPIKeyResponse
     */
    public CreateContextStoreAPIKeyResponse createContextStoreAPIKey(String workspace, String contextStoreName, CreateContextStoreAPIKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createContextStoreAPIKeyWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data pipeline.</p>
     * 
     * @param request CreateDataPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataPipelineResponse
     */
    public CreateDataPipelineResponse createDataPipelineWithOptions(String workspace, CreateDataPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            body.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputs)) {
            body.put("outputs", request.outputs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.processors)) {
            body.put("processors", request.processors);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinks)) {
            body.put("sinks", request.sinks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data pipeline.</p>
     * 
     * @param request CreateDataPipelineRequest
     * @return CreateDataPipelineResponse
     */
    public CreateDataPipelineResponse createDataPipeline(String workspace, CreateDataPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDataPipelineWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a dataset.</p>
     * 
     * @param request CreateDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDatasetWithOptions(String workspace, CreateDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("datasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            body.put("schema", request.schema);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataset"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a dataset.</p>
     * 
     * @param request CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDataset(String workspace, CreateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDatasetWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>请通过目标地域的服务访问端点或 SDK 地域配置指定请求地域。服务端从请求上下文读取地域，不通过本接口请求体中的 RegionId 指定。投递功能的地域支持范围由服务端地域配置控制。</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data delivery node that delivers metric data from a specified data source to a destination storage or MSMQ. Supports three delivery types: Prometheus Remote Write, Kafka, and MaxCompute. You can filter metrics by labels to specify the delivery scope and attach custom labels to the delivered metrics.</p>
     * 
     * @param request CreateDeliveryTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeliveryTaskResponse
     */
    public CreateDeliveryTaskResponse createDeliveryTaskWithOptions(CreateDeliveryTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceId)) {
            body.put("dataSourceId", request.dataSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.externalLabels)) {
            body.put("externalLabels", request.externalLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilters)) {
            body.put("labelFilters", request.labelFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFiltersType)) {
            body.put("labelFiltersType", request.labelFiltersType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinkList)) {
            body.put("sinkList", request.sinkList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskDescription)) {
            body.put("taskDescription", request.taskDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            body.put("taskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeliveryTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/delivery-tasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeliveryTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>请通过目标地域的服务访问端点或 SDK 地域配置指定请求地域。服务端从请求上下文读取地域，不通过本接口请求体中的 RegionId 指定。投递功能的地域支持范围由服务端地域配置控制。</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data delivery node that delivers metric data from a specified data source to a destination storage or MSMQ. Supports three delivery types: Prometheus Remote Write, Kafka, and MaxCompute. You can filter metrics by labels to specify the delivery scope and attach custom labels to the delivered metrics.</p>
     * 
     * @param request CreateDeliveryTaskRequest
     * @return CreateDeliveryTaskResponse
     */
    public CreateDeliveryTaskResponse createDeliveryTask(CreateDeliveryTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDeliveryTaskWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill.</p>
     * 
     * @param request CreateDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDigitalEmployeeSkillResponse
     */
    public CreateDigitalEmployeeSkillResponse createDigitalEmployeeSkillWithOptions(String name, CreateDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            body.put("skillName", request.skillName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDigitalEmployeeSkill"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill.</p>
     * 
     * @param request CreateDigitalEmployeeSkillRequest
     * @return CreateDigitalEmployeeSkillResponse
     */
    public CreateDigitalEmployeeSkillResponse createDigitalEmployeeSkill(String name, CreateDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDigitalEmployeeSkillWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates storage for EntityStore.</p>
     * 
     * @param request CreateEntityStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEntityStoreResponse
     */
    public CreateEntityStoreResponse createEntityStoreWithOptions(String workspaceName, CreateEntityStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEntityStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + "/entitystore"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEntityStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates storage for EntityStore.</p>
     * 
     * @param request CreateEntityStoreRequest
     * @return CreateEntityStoreResponse
     */
    public CreateEntityStoreResponse createEntityStore(String workspaceName, CreateEntityStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEntityStoreWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an event integration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an access center policy.</p>
     * 
     * @param request CreateIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateIntegrationPolicyResponse
     */
    public CreateIntegrationPolicyResponse createIntegrationPolicyWithOptions(CreateIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiVersion)) {
            body.put("apiVersion", request.apiVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityGroup)) {
            body.put("entityGroup", request.entityGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyName)) {
            body.put("policyName", request.policyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyType)) {
            body.put("policyType", request.policyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an event integration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an access center policy.</p>
     * 
     * @param request CreateIntegrationPolicyRequest
     * @return CreateIntegrationPolicyResponse
     */
    public CreateIntegrationPolicyResponse createIntegrationPolicy(CreateIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createIntegrationPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a silence policy in a specified workspace. A silence policy filters events by using filterSetting. When the policy is enabled and the current time hits the configured effective period rules, the hit events do not trigger subscribe notifications, direct notifications, or global subscribe notifications, but the events are still stored normally.
     * When you create a silence policy, maintainWindowName and filterSetting are required, and filterSetting must contain at least one condition. You can choose not to configure any effective period. In this case, the policy does not hit any events. If you configure effective, you must also configure at least one of startTime, endTime, or effectTimeRange. Otherwise, the validation failed. If the policy name already exists in the same workspace, InvalidParameterValue is returned. After the policy is created, the silence policy ID is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a silence policy.</p>
     * 
     * @param request CreateMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMaintainWindowResponse
     */
    public CreateMaintainWindowResponse createMaintainWindowWithOptions(CreateMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a silence policy in a specified workspace. A silence policy filters events by using filterSetting. When the policy is enabled and the current time hits the configured effective period rules, the hit events do not trigger subscribe notifications, direct notifications, or global subscribe notifications, but the events are still stored normally.
     * When you create a silence policy, maintainWindowName and filterSetting are required, and filterSetting must contain at least one condition. You can choose not to configure any effective period. In this case, the policy does not hit any events. If you configure effective, you must also configure at least one of startTime, endTime, or effectTimeRange. Otherwise, the validation failed. If the policy name already exists in the same workspace, InvalidParameterValue is returned. After the policy is created, the silence policy ID is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a silence policy.</p>
     * 
     * @param request CreateMaintainWindowRequest
     * @return CreateMaintainWindowResponse
     */
    public CreateMaintainWindowResponse createMaintainWindow(CreateMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMaintainWindowWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a managed OpenTelemetry Collector in a specified workspace, and configures the runtime version, native YAML, customer VPC private endpoint, and optional self-monitoring delivery.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a managed OpenTelemetry Collector in a specified workspace, and configures the runtime version, native YAML, customer VPC private endpoint, and optional self-monitoring delivery.</p>
     * 
     * @param request CreateManagedCollectorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateManagedCollectorResponse
     */
    public CreateManagedCollectorResponse createManagedCollectorWithOptions(String workspace, CreateManagedCollectorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spec)) {
            body.put("spec", request.spec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.telemetry)) {
            body.put("telemetry", request.telemetry);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateManagedCollector"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateManagedCollectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a managed OpenTelemetry Collector in a specified workspace, and configures the runtime version, native YAML, customer VPC private endpoint, and optional self-monitoring delivery.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a managed OpenTelemetry Collector in a specified workspace, and configures the runtime version, native YAML, customer VPC private endpoint, and optional self-monitoring delivery.</p>
     * 
     * @param request CreateManagedCollectorRequest
     * @return CreateManagedCollectorResponse
     */
    public CreateManagedCollectorResponse createManagedCollector(String workspace, CreateManagedCollectorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createManagedCollectorWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a memory store.</p>
     * 
     * @param request CreateMemoryStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMemoryStoreResponse
     */
    public CreateMemoryStoreResponse createMemoryStoreWithOptions(String workspace, CreateMemoryStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customExtractionStrategies)) {
            body.put("customExtractionStrategies", request.customExtractionStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extractionStrategies)) {
            body.put("extractionStrategies", request.extractionStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryStoreName)) {
            body.put("memoryStoreName", request.memoryStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shortTermTtl)) {
            body.put("shortTermTtl", request.shortTermTtl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            body.put("sourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.traceSourceConfig)) {
            body.put("traceSourceConfig", request.traceSourceConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMemoryStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMemoryStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a memory store.</p>
     * 
     * @param request CreateMemoryStoreRequest
     * @return CreateMemoryStoreResponse
     */
    public CreateMemoryStoreResponse createMemoryStore(String workspace, CreateMemoryStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMemoryStoreWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a notification policy in a specified workspace. In the NotifyPolicyConfig request body, notifyStrategy is required, while subscription and responsePlan are optional. Upon successful creation, the generated policy UUID and complete policy details are returned. If a duplicate Policy Name exists in the same workspace, ConflictName is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a notification policy.</p>
     * 
     * @param request CreateNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateNotifyPolicyResponse
     */
    public CreateNotifyPolicyResponse createNotifyPolicyWithOptions(CreateNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy/create"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a notification policy in a specified workspace. In the NotifyPolicyConfig request body, notifyStrategy is required, while subscription and responsePlan are optional. Upon successful creation, the generated policy UUID and complete policy details are returned. If a duplicate Policy Name exists in the same workspace, ConflictName is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a notification policy.</p>
     * 
     * @param request CreateNotifyPolicyRequest
     * @return CreateNotifyPolicyResponse
     */
    public CreateNotifyPolicyResponse createNotifyPolicy(CreateNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createNotifyPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a notification policy.</p>
     * 
     * @param request CreateNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateNotifyStrategyResponse
     */
    public CreateNotifyStrategyResponse createNotifyStrategyWithOptions(CreateNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a notification policy.</p>
     * 
     * @param request CreateNotifyStrategyRequest
     * @return CreateNotifyStrategyResponse
     */
    public CreateNotifyStrategyResponse createNotifyStrategy(CreateNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createNotifyStrategyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request CreateOncallScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOncallScheduleResponse
     */
    public CreateOncallScheduleResponse createOncallScheduleWithOptions(CreateOncallScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleId)) {
            body.put("oncallScheduleId", request.oncallScheduleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleName)) {
            body.put("oncallScheduleName", request.oncallScheduleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rotations)) {
            body.put("rotations", request.rotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shiftRobotId)) {
            body.put("shiftRobotId", request.shiftRobotId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.substitudes)) {
            body.put("substitudes", request.substitudes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOncallSchedule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallschedule"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOncallScheduleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request CreateOncallScheduleRequest
     * @return CreateOncallScheduleResponse
     */
    public CreateOncallScheduleResponse createOncallSchedule(CreateOncallScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createOncallScheduleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a pipeline.</p>
     * 
     * @param request CreatePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePipelineResponse
     */
    public CreatePipelineResponse createPipelineWithOptions(String workspace, CreatePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executePolicy)) {
            body.put("executePolicy", request.executePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipeline)) {
            body.put("pipeline", request.pipeline);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sink)) {
            body.put("sink", request.sink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/pipeline"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a pipeline.</p>
     * 
     * @param request CreatePipelineRequest
     * @return CreatePipelineResponse
     */
    public CreatePipelineResponse createPipeline(String workspace, CreatePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPipelineWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a Prometheus monitoring instance.</p>
     * 
     * @param request CreatePrometheusInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePrometheusInstanceResponse
     */
    public CreatePrometheusInstanceResponse createPrometheusInstanceWithOptions(CreatePrometheusInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.archiveDuration)) {
            body.put("archiveDuration", request.archiveDuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authFreeReadPolicy)) {
            body.put("authFreeReadPolicy", request.authFreeReadPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authFreeWritePolicy)) {
            body.put("authFreeWritePolicy", request.authFreeWritePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryrun)) {
            body.put("dryrun", request.dryrun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeRead)) {
            body.put("enableAuthFreeRead", request.enableAuthFreeRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeWrite)) {
            body.put("enableAuthFreeWrite", request.enableAuthFreeWrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthToken)) {
            body.put("enableAuthToken", request.enableAuthToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paymentType)) {
            body.put("paymentType", request.paymentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstanceName)) {
            body.put("prometheusInstanceName", request.prometheusInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageDuration)) {
            body.put("storageDuration", request.storageDuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePrometheusInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePrometheusInstanceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a Prometheus monitoring instance.</p>
     * 
     * @param request CreatePrometheusInstanceRequest
     * @return CreatePrometheusInstanceResponse
     */
    public CreatePrometheusInstanceResponse createPrometheusInstance(CreatePrometheusInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPrometheusInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Prometheus view.</p>
     * 
     * @param request CreatePrometheusViewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePrometheusViewResponse
     */
    public CreatePrometheusViewResponse createPrometheusViewWithOptions(CreatePrometheusViewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authFreeReadPolicy)) {
            body.put("authFreeReadPolicy", request.authFreeReadPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeRead)) {
            body.put("enableAuthFreeRead", request.enableAuthFreeRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthToken)) {
            body.put("enableAuthToken", request.enableAuthToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstances)) {
            body.put("prometheusInstances", request.prometheusInstances);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusViewName)) {
            body.put("prometheusViewName", request.prometheusViewName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePrometheusView"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-views"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePrometheusViewResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Prometheus view.</p>
     * 
     * @param request CreatePrometheusViewRequest
     * @return CreatePrometheusViewResponse
     */
    public CreatePrometheusViewResponse createPrometheusView(CreatePrometheusViewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPrometheusViewWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a virtual instance for Prometheus monitoring.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a virtual instance for Prometheus monitoring.</p>
     * 
     * @param request CreatePrometheusVirtualInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePrometheusVirtualInstanceResponse
     */
    public CreatePrometheusVirtualInstanceResponse createPrometheusVirtualInstanceWithOptions(CreatePrometheusVirtualInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            body.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            body.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePrometheusVirtualInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/virtual-instances"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePrometheusVirtualInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a virtual instance for Prometheus monitoring.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a virtual instance for Prometheus monitoring.</p>
     * 
     * @param request CreatePrometheusVirtualInstanceRequest
     * @return CreatePrometheusVirtualInstanceResponse
     */
    public CreatePrometheusVirtualInstanceResponse createPrometheusVirtualInstance(CreatePrometheusVirtualInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPrometheusVirtualInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a root cause analysis (RCA) task for an initiated digital employee conversation. Pass <code>incidentUuid</code> when initiating by event, and pass both <code>alertRuleId</code> and <code>transId</code> when initiating by alert.</p>
     * 
     * @param request CreateRcaTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRcaTaskResponse
     */
    public CreateRcaTaskResponse createRcaTaskWithOptions(CreateRcaTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            query.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incidentUuid)) {
            query.put("incidentUuid", request.incidentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rcaRegionId)) {
            query.put("rcaRegionId", request.rcaRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            query.put("threadId", request.threadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transId)) {
            query.put("transId", request.transId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRcaTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rca/task/create"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRcaTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a root cause analysis (RCA) task for an initiated digital employee conversation. Pass <code>incidentUuid</code> when initiating by event, and pass both <code>alertRuleId</code> and <code>transId</code> when initiating by alert.</p>
     * 
     * @param request CreateRcaTaskRequest
     * @return CreateRcaTaskResponse
     */
    public CreateRcaTaskResponse createRcaTask(CreateRcaTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createRcaTaskWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an application observability service.</p>
     * 
     * @param request CreateServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceResponse
     */
    public CreateServiceResponse createServiceWithOptions(String workspace, CreateServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pid)) {
            body.put("pid", request.pid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceName)) {
            body.put("serviceName", request.serviceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceStatus)) {
            body.put("serviceStatus", request.serviceStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceType)) {
            body.put("serviceType", request.serviceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an application observability service.</p>
     * 
     * @param request CreateServiceRequest
     * @return CreateServiceResponse
     */
    public CreateServiceResponse createService(String workspace, CreateServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates application observability and prepares prerequisite resources for integration.</p>
     * 
     * @param request CreateServiceObservabilityRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceObservabilityResponse
     */
    public CreateServiceObservabilityResponse createServiceObservabilityWithOptions(String workspace, String type, CreateServiceObservabilityRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateServiceObservability"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service-observability/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceObservabilityResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates application observability and prepares prerequisite resources for integration.</p>
     * 
     * @param request CreateServiceObservabilityRequest
     * @return CreateServiceObservabilityResponse
     */
    public CreateServiceObservabilityResponse createServiceObservability(String workspace, String type, CreateServiceObservabilityRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceObservabilityWithOptions(workspace, type, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a service association entry to configure associations for the application monitoring service, such as log associations.</p>
     * 
     * @param request CreateServiceRecordRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceRecordResponse
     */
    public CreateServiceRecordResponse createServiceRecordWithOptions(String workspace, String serviceId, CreateServiceRecordRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recordContent)) {
            body.put("recordContent", request.recordContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recordType)) {
            body.put("recordType", request.recordType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateServiceRecord"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/record"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceRecordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a service association entry to configure associations for the application monitoring service, such as log associations.</p>
     * 
     * @param request CreateServiceRecordRequest
     * @return CreateServiceRecordResponse
     */
    public CreateServiceRecordResponse createServiceRecord(String workspace, String serviceId, CreateServiceRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceRecordWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a service task for an application in a specified workspace.
     * Common use cases:</p>
     * <ul>
     * <li>heapdump: Triggers a JVM heap dump.</li>
     * <li>LiveDebug Probe: Dynamically instruments target methods (logs, snapshots, metrics, spans, etc.).</li>
     * <li>LiveDebug Command: Performs one-time proactive inspections (OGNL, decompilation, thread/memory information, etc.).</li>
     * <li>LiveDebug Code Replace: Hot-swaps code.
     * After the task is created, a taskId is returned. You can use GetServiceTask, ListServiceTask, or DeleteServiceTask to manage the task. After a LiveDebug task is created, the configuration is synchronized to ConfigServer.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a ServiceTask (heap dump or LiveDebug diagnostic task) for a specified application.</p>
     * 
     * @param request CreateServiceTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceTaskResponse
     */
    public CreateServiceTaskResponse createServiceTaskWithOptions(String workspace, String serviceId, CreateServiceTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ip)) {
            body.put("ip", request.ip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskConfig)) {
            body.put("taskConfig", request.taskConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateServiceTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/serviceTask/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/task"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a service task for an application in a specified workspace.
     * Common use cases:</p>
     * <ul>
     * <li>heapdump: Triggers a JVM heap dump.</li>
     * <li>LiveDebug Probe: Dynamically instruments target methods (logs, snapshots, metrics, spans, etc.).</li>
     * <li>LiveDebug Command: Performs one-time proactive inspections (OGNL, decompilation, thread/memory information, etc.).</li>
     * <li>LiveDebug Code Replace: Hot-swaps code.
     * After the task is created, a taskId is returned. You can use GetServiceTask, ListServiceTask, or DeleteServiceTask to manage the task. After a LiveDebug task is created, the configuration is synchronized to ConfigServer.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a ServiceTask (heap dump or LiveDebug diagnostic task) for a specified application.</p>
     * 
     * @param request CreateServiceTaskRequest
     * @return CreateServiceTaskResponse
     */
    public CreateServiceTaskResponse createServiceTask(String workspace, String serviceId, CreateServiceTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceTaskWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a subscription.</p>
     * 
     * @param request CreateSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSubscriptionResponse
     */
    public CreateSubscriptionResponse createSubscriptionWithOptions(CreateSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a subscription.</p>
     * 
     * @param request CreateSubscriptionRequest
     * @return CreateSubscriptionResponse
     */
    public CreateSubscriptionResponse createSubscription(CreateSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createSubscriptionWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a session.</p>
     * 
     * @param request CreateThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateThreadResponse
     */
    public CreateThreadResponse createThreadWithOptions(String name, CreateThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateThread"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a session.</p>
     * 
     * @param request CreateThreadRequest
     * @return CreateThreadResponse
     */
    public CreateThreadResponse createThread(String name, CreateThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createThreadWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a ticket for password-free access. You can use the ticket to construct a password-free URL to share console pages with other users or embed them into third-party systems.</p>
     * 
     * @param request CreateTicketRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTicketResponse
     */
    public CreateTicketResponse createTicketWithOptions(CreateTicketRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessTokenExpirationTime)) {
            query.put("accessTokenExpirationTime", request.accessTokenExpirationTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expirationTime)) {
            query.put("expirationTime", request.expirationTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTicket"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tickets"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTicketResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a ticket for password-free access. You can use the ticket to construct a password-free URL to share console pages with other users or embed them into third-party systems.</p>
     * 
     * @param request CreateTicketRequest
     * @return CreateTicketResponse
     */
    public CreateTicketResponse createTicket(CreateTicketRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTicketWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an event processing flow.</p>
     * 
     * @param request CreateTransformerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTransformerResponse
     */
    public CreateTransformerResponse createTransformerWithOptions(CreateTransformerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTransformer"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTransformerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an event processing flow.</p>
     * 
     * @param request CreateTransformerRequest
     * @return CreateTransformerResponse
     */
    public CreateTransformerResponse createTransformer(CreateTransformerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTransformerWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a Umodel configuration in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Umodel configuration.</p>
     * 
     * @param request CreateUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUmodelResponse
     */
    public CreateUmodelResponse createUmodelWithOptions(String workspace, CreateUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUmodel"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateUmodelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a Umodel configuration in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Umodel configuration.</p>
     * 
     * @param request CreateUmodelRequest
     * @return CreateUmodelResponse
     */
    public CreateUmodelResponse createUmodel(String workspace, CreateUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createUmodelWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>First, call ListIntegrationPolicies to query existing integration policies and obtain the <code>policyId</code>. Then, call ListAddonReleases to query the component integration records under the policy and obtain the <code>addonReleaseName</code>. Finally, call this operation to delete the corresponding record. If no integration policy exists, call CreateIntegrationPolicy to create one first.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes addon release information.</p>
     * 
     * @param request DeleteAddonReleaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAddonReleaseResponse
     */
    public DeleteAddonReleaseResponse deleteAddonReleaseWithOptions(String policyId, DeleteAddonReleaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            query.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.force)) {
            query.put("force", request.force);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.releaseName)) {
            query.put("releaseName", request.releaseName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAddonRelease"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addon-releases"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAddonReleaseResponse());
    }

    /**
     * <b>description</b> :
     * <p>First, call ListIntegrationPolicies to query existing integration policies and obtain the <code>policyId</code>. Then, call ListAddonReleases to query the component integration records under the policy and obtain the <code>addonReleaseName</code>. Finally, call this operation to delete the corresponding record. If no integration policy exists, call CreateIntegrationPolicy to create one first.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes addon release information.</p>
     * 
     * @param request DeleteAddonReleaseRequest
     * @return DeleteAddonReleaseResponse
     */
    public DeleteAddonReleaseResponse deleteAddonRelease(String policyId, DeleteAddonReleaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAddonReleaseWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an aggregation task group.</p>
     * 
     * @param request DeleteAggTaskGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAggTaskGroupResponse
     */
    public DeleteAggTaskGroupResponse deleteAggTaskGroupWithOptions(String instanceId, String groupId, DeleteAggTaskGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAggTaskGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAggTaskGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an aggregation task group.</p>
     * 
     * @param request DeleteAggTaskGroupRequest
     * @return DeleteAggTaskGroupResponse
     */
    public DeleteAggTaskGroupResponse deleteAggTaskGroup(String instanceId, String groupId, DeleteAggTaskGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAggTaskGroupWithOptions(instanceId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes alert action integrations.</p>
     * 
     * @param tmpReq DeleteAlertActionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertActionsResponse
     */
    public DeleteAlertActionsResponse deleteAlertActionsWithOptions(DeleteAlertActionsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAlertActionsShrinkRequest request = new DeleteAlertActionsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertActionIds)) {
            request.alertActionIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertActionIds, "alertActionIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertActionIdsShrink)) {
            query.put("alertActionIds", request.alertActionIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertActions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertActions"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertActionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes alert action integrations.</p>
     * 
     * @param request DeleteAlertActionsRequest
     * @return DeleteAlertActionsResponse
     */
    public DeleteAlertActionsResponse deleteAlertActions(DeleteAlertActionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertActionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an integration based on the specified integration ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an integration.</p>
     * 
     * @param request DeleteAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertEventIntegrationPolicyResponse
     */
    public DeleteAlertEventIntegrationPolicyResponse deleteAlertEventIntegrationPolicyWithOptions(String alertEventIntegrationPolicyId, DeleteAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an integration based on the specified integration ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an integration.</p>
     * 
     * @param request DeleteAlertEventIntegrationPolicyRequest
     * @return DeleteAlertEventIntegrationPolicyResponse
     */
    public DeleteAlertEventIntegrationPolicyResponse deleteAlertEventIntegrationPolicy(String alertEventIntegrationPolicyId, DeleteAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertEventIntegrationPolicyWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes notification templates.</p>
     * 
     * @param tmpReq DeleteAlertNotifyTemplatesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertNotifyTemplatesResponse
     */
    public DeleteAlertNotifyTemplatesResponse deleteAlertNotifyTemplatesWithOptions(DeleteAlertNotifyTemplatesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAlertNotifyTemplatesShrinkRequest request = new DeleteAlertNotifyTemplatesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertNotifyTemplateIds)) {
            request.alertNotifyTemplateIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertNotifyTemplateIds, "alertNotifyTemplateIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateIdsShrink)) {
            query.put("alertNotifyTemplateIds", request.alertNotifyTemplateIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertNotifyTemplates"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertNotifyTemplates"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertNotifyTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes notification templates.</p>
     * 
     * @param request DeleteAlertNotifyTemplatesRequest
     * @return DeleteAlertNotifyTemplatesResponse
     */
    public DeleteAlertNotifyTemplatesResponse deleteAlertNotifyTemplates(DeleteAlertNotifyTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertNotifyTemplatesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a chatbot.</p>
     * 
     * @param tmpReq DeleteAlertRobotsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertRobotsResponse
     */
    public DeleteAlertRobotsResponse deleteAlertRobotsWithOptions(DeleteAlertRobotsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAlertRobotsShrinkRequest request = new DeleteAlertRobotsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.robotIds)) {
            request.robotIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.robotIds, "robotIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.robotIdsShrink)) {
            query.put("robotIds", request.robotIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertRobots"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/robots"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertRobotsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a chatbot.</p>
     * 
     * @param request DeleteAlertRobotsRequest
     * @return DeleteAlertRobotsResponse
     */
    public DeleteAlertRobotsResponse deleteAlertRobots(DeleteAlertRobotsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertRobotsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes CloudMonitor 2.0 alert rules.</p>
     * 
     * @param tmpReq DeleteAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertRulesResponse
     */
    public DeleteAlertRulesResponse deleteAlertRulesWithOptions(DeleteAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAlertRulesShrinkRequest request = new DeleteAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertRuleIds)) {
            request.alertRuleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertRuleIds, "alertRuleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleIdsShrink)) {
            query.put("alertRuleIds", request.alertRuleIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/action/delete"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes CloudMonitor 2.0 alert rules.</p>
     * 
     * @param request DeleteAlertRulesRequest
     * @return DeleteAlertRulesResponse
     */
    public DeleteAlertRulesResponse deleteAlertRules(DeleteAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a webhook.</p>
     * 
     * @param tmpReq DeleteAlertWebhooksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAlertWebhooksResponse
     */
    public DeleteAlertWebhooksResponse deleteAlertWebhooksWithOptions(DeleteAlertWebhooksRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAlertWebhooksShrinkRequest request = new DeleteAlertWebhooksShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.webhookIds)) {
            request.webhookIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.webhookIds, "webhookIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.webhookIdsShrink)) {
            query.put("webhookIds", request.webhookIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAlertWebhooks"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/webhooks"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAlertWebhooksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a webhook.</p>
     * 
     * @param request DeleteAlertWebhooksRequest
     * @return DeleteAlertWebhooksResponse
     */
    public DeleteAlertWebhooksResponse deleteAlertWebhooks(DeleteAlertWebhooksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAlertWebhooksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a business link.</p>
     * 
     * @param request DeleteBizTraceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteBizTraceResponse
     */
    public DeleteBizTraceResponse deleteBizTraceWithOptions(String bizTraceId, DeleteBizTraceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteBizTrace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/bizTrace/" + com.aliyun.openapiutil.Client.getEncodeParam(bizTraceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteBizTraceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a business link.</p>
     * 
     * @param request DeleteBizTraceRequest
     * @return DeleteBizTraceResponse
     */
    public DeleteBizTraceResponse deleteBizTrace(String bizTraceId, DeleteBizTraceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteBizTraceWithOptions(bizTraceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a cloud resource center.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCloudResourceResponse
     */
    public DeleteCloudResourceResponse deleteCloudResourceWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCloudResource"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cloudresource"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCloudResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a cloud resource center.</p>
     * @return DeleteCloudResourceResponse
     */
    public DeleteCloudResourceResponse deleteCloudResource() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteCloudResourceWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a contact group.</p>
     * 
     * @param tmpReq DeleteContactGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContactGroupsResponse
     */
    public DeleteContactGroupsResponse deleteContactGroupsWithOptions(DeleteContactGroupsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteContactGroupsShrinkRequest request = new DeleteContactGroupsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.contactGroupIds)) {
            request.contactGroupIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.contactGroupIds, "contactGroupIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactGroupIdsShrink)) {
            query.put("contactGroupIds", request.contactGroupIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContactGroups"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contactGroups"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContactGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a contact group.</p>
     * 
     * @param request DeleteContactGroupsRequest
     * @return DeleteContactGroupsResponse
     */
    public DeleteContactGroupsResponse deleteContactGroups(DeleteContactGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContactGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more contacts.</p>
     * 
     * @param tmpReq DeleteContactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContactsResponse
     */
    public DeleteContactsResponse deleteContactsWithOptions(DeleteContactsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteContactsShrinkRequest request = new DeleteContactsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.contactIds)) {
            request.contactIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.contactIds, "contactIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactIdsShrink)) {
            query.put("contactIds", request.contactIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContacts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contacts"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContactsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more contacts.</p>
     * 
     * @param request DeleteContactsRequest
     * @return DeleteContactsResponse
     */
    public DeleteContactsResponse deleteContacts(DeleteContactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContactsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context.</p>
     * 
     * @param request DeleteContextRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextResponse
     */
    public DeleteContextResponse deleteContextWithOptions(String workspace, String contextStoreName, String contextId, DeleteContextRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContext"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context/" + com.aliyun.openapiutil.Client.getEncodeParam(contextId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context.</p>
     * 
     * @param request DeleteContextRequest
     * @return DeleteContextResponse
     */
    public DeleteContextResponse deleteContext(String workspace, String contextStoreName, String contextId, DeleteContextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextWithOptions(workspace, contextStoreName, contextId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context store.</p>
     * 
     * @param request DeleteContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextStoreResponse
     */
    public DeleteContextStoreResponse deleteContextStoreWithOptions(String workspace, String contextStoreName, DeleteContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContextStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a context store.</p>
     * 
     * @param request DeleteContextStoreRequest
     * @return DeleteContextStoreResponse
     */
    public DeleteContextStoreResponse deleteContextStore(String workspace, String contextStoreName, DeleteContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextStoreWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an API key.</p>
     * 
     * @param request DeleteContextStoreAPIKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextStoreAPIKeyResponse
     */
    public DeleteContextStoreAPIKeyResponse deleteContextStoreAPIKeyWithOptions(String workspace, String contextStoreName, String name, DeleteContextStoreAPIKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContextStoreAPIKey"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextStoreAPIKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an API key.</p>
     * 
     * @param request DeleteContextStoreAPIKeyRequest
     * @return DeleteContextStoreAPIKeyResponse
     */
    public DeleteContextStoreAPIKeyResponse deleteContextStoreAPIKey(String workspace, String contextStoreName, String name, DeleteContextStoreAPIKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextStoreAPIKeyWithOptions(workspace, contextStoreName, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes multiple contexts.</p>
     * 
     * @param request DeleteContextsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteContextsResponse
     */
    public DeleteContextsResponse deleteContextsWithOptions(String workspace, String contextStoreName, DeleteContextsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contextIds)) {
            query.put("contextIds", request.contextIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("filter", request.filter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteContexts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteContextsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes multiple contexts.</p>
     * 
     * @param request DeleteContextsRequest
     * @return DeleteContextsResponse
     */
    public DeleteContextsResponse deleteContexts(String workspace, String contextStoreName, DeleteContextsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteContextsWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a data pipeline.</p>
     * 
     * @param request DeleteDataPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataPipelineResponse
     */
    public DeleteDataPipelineResponse deleteDataPipelineWithOptions(String workspace, String pipelineName, DeleteDataPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a data pipeline.</p>
     * 
     * @param request DeleteDataPipelineRequest
     * @return DeleteDataPipelineResponse
     */
    public DeleteDataPipelineResponse deleteDataPipeline(String workspace, String pipelineName, DeleteDataPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDataPipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDatasetWithOptions(String workspace, String datasetName, DeleteDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataset"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDataset(String workspace, String datasetName, DeleteDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDatasetWithOptions(workspace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a data delivery task.</p>
     * 
     * @param request DeleteDeliveryTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDeliveryTaskResponse
     */
    public DeleteDeliveryTaskResponse deleteDeliveryTaskWithOptions(String taskId, DeleteDeliveryTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDeliveryTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/delivery-task/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDeliveryTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a data delivery task.</p>
     * 
     * @param request DeleteDeliveryTaskRequest
     * @return DeleteDeliveryTaskResponse
     */
    public DeleteDeliveryTaskResponse deleteDeliveryTask(String taskId, DeleteDeliveryTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDeliveryTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDigitalEmployeeResponse
     */
    public DeleteDigitalEmployeeResponse deleteDigitalEmployeeWithOptions(String name, DeleteDigitalEmployeeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDigitalEmployee"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digital-employee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDigitalEmployeeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a digital employee.</p>
     * 
     * @param request DeleteDigitalEmployeeRequest
     * @return DeleteDigitalEmployeeResponse
     */
    public DeleteDigitalEmployeeResponse deleteDigitalEmployee(String name, DeleteDigitalEmployeeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDigitalEmployeeWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a skill.</p>
     * 
     * @param request DeleteDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDigitalEmployeeSkillResponse
     */
    public DeleteDigitalEmployeeSkillResponse deleteDigitalEmployeeSkillWithOptions(String name, String skillName, DeleteDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDigitalEmployeeSkill"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a skill.</p>
     * 
     * @param request DeleteDigitalEmployeeSkillRequest
     * @return DeleteDigitalEmployeeSkillResponse
     */
    public DeleteDigitalEmployeeSkillResponse deleteDigitalEmployeeSkill(String name, String skillName, DeleteDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an architecture document by cognitive dimension and document name, and refreshes the profile summary for the dimension.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an architecture document from the entity profile.</p>
     * 
     * @param request DeleteEntityPortraitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEntityPortraitResponse
     */
    public DeleteEntityPortraitResponse deleteEntityPortraitWithOptions(String workspace, String entityType, String entityId, String dimension, String docSlug, DeleteEntityPortraitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEntityPortrait"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait/" + com.aliyun.openapiutil.Client.getEncodeParam(dimension) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(docSlug) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEntityPortraitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an architecture document by cognitive dimension and document name, and refreshes the profile summary for the dimension.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an architecture document from the entity profile.</p>
     * 
     * @param request DeleteEntityPortraitRequest
     * @return DeleteEntityPortraitResponse
     */
    public DeleteEntityPortraitResponse deleteEntityPortrait(String workspace, String entityType, String entityId, String dimension, String docSlug, DeleteEntityPortraitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEntityPortraitWithOptions(workspace, entityType, entityId, dimension, docSlug, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an EntityStore.</p>
     * 
     * @param request DeleteEntityStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEntityStoreResponse
     */
    public DeleteEntityStoreResponse deleteEntityStoreWithOptions(String workspaceName, DeleteEntityStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEntityStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + "/entitystore"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEntityStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an EntityStore.</p>
     * 
     * @param request DeleteEntityStoreRequest
     * @return DeleteEntityStoreResponse
     */
    public DeleteEntityStoreResponse deleteEntityStore(String workspaceName, DeleteEntityStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEntityStoreWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an event escalation policy in a specified workspace.</p>
     * 
     * @param request DeleteEscalationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEscalationPolicyResponse
     */
    public DeleteEscalationPolicyResponse deleteEscalationPolicyWithOptions(String uuid, DeleteEscalationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEscalationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/escalationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEscalationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an event escalation policy in a specified workspace.</p>
     * 
     * @param request DeleteEscalationPolicyRequest
     * @return DeleteEscalationPolicyResponse
     */
    public DeleteEscalationPolicyResponse deleteEscalationPolicy(String uuid, DeleteEscalationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEscalationPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Integration Center policy.</p>
     * 
     * @param request DeleteIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteIntegrationPolicyResponse
     */
    public DeleteIntegrationPolicyResponse deleteIntegrationPolicyWithOptions(String policyId, DeleteIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.force)) {
            query.put("force", request.force);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteIntegrationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Integration Center policy.</p>
     * 
     * @param request DeleteIntegrationPolicyRequest
     * @return DeleteIntegrationPolicyResponse
     */
    public DeleteIntegrationPolicyResponse deleteIntegrationPolicy(String policyId, DeleteIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteIntegrationPolicyWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified silence policy. After the deletion succeeds, the service refreshes the runtime cache through asynchronous messages. Therefore, events may still be processed according to the pre-deletion policy for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a silence policy.</p>
     * 
     * @param request DeleteMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMaintainWindowResponse
     */
    public DeleteMaintainWindowResponse deleteMaintainWindowWithOptions(String maintainWindowId, DeleteMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows/" + com.aliyun.openapiutil.Client.getEncodeParam(maintainWindowId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified silence policy. After the deletion succeeds, the service refreshes the runtime cache through asynchronous messages. Therefore, events may still be processed according to the pre-deletion policy for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a silence policy.</p>
     * 
     * @param request DeleteMaintainWindowRequest
     * @return DeleteMaintainWindowResponse
     */
    public DeleteMaintainWindowResponse deleteMaintainWindow(String maintainWindowId, DeleteMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMaintainWindowWithOptions(maintainWindowId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Accepts the deletion request for a specified managed Collector and asynchronously cleans up the workloads and private network ingress of the instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Accepts the deletion request for a specified managed Collector and asynchronously cleans up the workloads and private network ingress of the instance.</p>
     * 
     * @param request DeleteManagedCollectorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteManagedCollectorResponse
     */
    public DeleteManagedCollectorResponse deleteManagedCollectorWithOptions(String workspace, String collectorId, DeleteManagedCollectorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteManagedCollector"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector/" + com.aliyun.openapiutil.Client.getEncodeParam(collectorId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteManagedCollectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Accepts the deletion request for a specified managed Collector and asynchronously cleans up the workloads and private network ingress of the instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Accepts the deletion request for a specified managed Collector and asynchronously cleans up the workloads and private network ingress of the instance.</p>
     * 
     * @param request DeleteManagedCollectorRequest
     * @return DeleteManagedCollectorResponse
     */
    public DeleteManagedCollectorResponse deleteManagedCollector(String workspace, String collectorId, DeleteManagedCollectorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteManagedCollectorWithOptions(workspace, collectorId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes memories by filter attributes. At least one filter attribute must be specified. If no filter attributes are specified, a validation error is returned.</p>
     * 
     * @param request DeleteMemoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMemoriesResponse
     */
    public DeleteMemoriesResponse deleteMemoriesWithOptions(String workspace, String memoryStoreName, DeleteMemoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("agentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("appId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            query.put("runId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            query.put("userId", request.userId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMemories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMemoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes memories by filter attributes. At least one filter attribute must be specified. If no filter attributes are specified, a validation error is returned.</p>
     * 
     * @param request DeleteMemoriesRequest
     * @return DeleteMemoriesResponse
     */
    public DeleteMemoriesResponse deleteMemories(String workspace, String memoryStoreName, DeleteMemoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMemoriesWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a single memory.</p>
     * 
     * @param request DeleteMemoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMemoryResponse
     */
    public DeleteMemoryResponse deleteMemoryWithOptions(String workspace, String memoryStoreName, String memoryId, DeleteMemoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMemory"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a single memory.</p>
     * 
     * @param request DeleteMemoryRequest
     * @return DeleteMemoryResponse
     */
    public DeleteMemoryResponse deleteMemory(String workspace, String memoryStoreName, String memoryId, DeleteMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMemoryWithOptions(workspace, memoryStoreName, memoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a memory store.</p>
     * 
     * @param request DeleteMemoryStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMemoryStoreResponse
     */
    public DeleteMemoryStoreResponse deleteMemoryStoreWithOptions(String workspace, String memoryStoreName, DeleteMemoryStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMemoryStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMemoryStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a memory store.</p>
     * 
     * @param request DeleteMemoryStoreRequest
     * @return DeleteMemoryStoreResponse
     */
    public DeleteMemoryStoreResponse deleteMemoryStore(String workspace, String memoryStoreName, DeleteMemoryStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMemoryStoreWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a mission with the specified name.</p>
     * 
     * @param request DeleteMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMissionResponse
     */
    public DeleteMissionResponse deleteMissionWithOptions(String name, DeleteMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMission"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMissionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a mission with the specified name.</p>
     * 
     * @param request DeleteMissionRequest
     * @return DeleteMissionResponse
     */
    public DeleteMissionResponse deleteMission(String name, DeleteMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a notification policy by specifying the workspace and UUID. Returns a success flag to indicate the deletion result and the UUID of the deleted policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a notification policy in a specified workspace. After the policy is deleted, it no longer sends notifications for subscribed events.</p>
     * 
     * @param request DeleteNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNotifyPolicyResponse
     */
    public DeleteNotifyPolicyResponse deleteNotifyPolicyWithOptions(DeleteNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a notification policy by specifying the workspace and UUID. Returns a success flag to indicate the deletion result and the UUID of the deleted policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a notification policy in a specified workspace. After the policy is deleted, it no longer sends notifications for subscribed events.</p>
     * 
     * @param request DeleteNotifyPolicyRequest
     * @return DeleteNotifyPolicyResponse
     */
    public DeleteNotifyPolicyResponse deleteNotifyPolicy(DeleteNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteNotifyPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a notification policy.</p>
     * 
     * @param request DeleteNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNotifyStrategyResponse
     */
    public DeleteNotifyStrategyResponse deleteNotifyStrategyWithOptions(String notifyStrategyId, DeleteNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies/" + com.aliyun.openapiutil.Client.getEncodeParam(notifyStrategyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a notification policy.</p>
     * 
     * @param request DeleteNotifyStrategyRequest
     * @return DeleteNotifyStrategyResponse
     */
    public DeleteNotifyStrategyResponse deleteNotifyStrategy(String notifyStrategyId, DeleteNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteNotifyStrategyWithOptions(notifyStrategyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an on-call schedule.</p>
     * 
     * @param tmpReq DeleteOncallSchedulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOncallSchedulesResponse
     */
    public DeleteOncallSchedulesResponse deleteOncallSchedulesWithOptions(DeleteOncallSchedulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteOncallSchedulesShrinkRequest request = new DeleteOncallSchedulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.oncallScheduleIds)) {
            request.oncallScheduleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.oncallScheduleIds, "oncallScheduleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleIdsShrink)) {
            query.put("oncallScheduleIds", request.oncallScheduleIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOncallSchedules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedule"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOncallSchedulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an on-call schedule.</p>
     * 
     * @param request DeleteOncallSchedulesRequest
     * @return DeleteOncallSchedulesResponse
     */
    public DeleteOncallSchedulesResponse deleteOncallSchedules(DeleteOncallSchedulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteOncallSchedulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a pipeline.</p>
     * 
     * @param request DeletePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePipelineResponse
     */
    public DeletePipelineResponse deletePipelineWithOptions(String workspace, String pipelineName, DeletePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a pipeline.</p>
     * 
     * @param request DeletePipelineRequest
     * @return DeletePipelineResponse
     */
    public DeletePipelineResponse deletePipeline(String workspace, String pipelineName, DeletePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Prometheus instance.</p>
     * 
     * @param request DeletePrometheusInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePrometheusInstanceResponse
     */
    public DeletePrometheusInstanceResponse deletePrometheusInstanceWithOptions(String prometheusInstanceId, DeletePrometheusInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePrometheusInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePrometheusInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Prometheus instance.</p>
     * 
     * @param request DeletePrometheusInstanceRequest
     * @return DeletePrometheusInstanceResponse
     */
    public DeletePrometheusInstanceResponse deletePrometheusInstance(String prometheusInstanceId, DeletePrometheusInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePrometheusInstanceWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Prometheus view instance.</p>
     * 
     * @param request DeletePrometheusViewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePrometheusViewResponse
     */
    public DeletePrometheusViewResponse deletePrometheusViewWithOptions(String prometheusViewId, DeletePrometheusViewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePrometheusView"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-views/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusViewId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePrometheusViewResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Prometheus view instance.</p>
     * 
     * @param request DeletePrometheusViewRequest
     * @return DeletePrometheusViewResponse
     */
    public DeletePrometheusViewResponse deletePrometheusView(String prometheusViewId, DeletePrometheusViewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePrometheusViewWithOptions(prometheusViewId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a Prometheus virtual instance by virtual instance ID.</p>
     * 
     * @param request DeletePrometheusVirtualInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePrometheusVirtualInstanceResponse
     */
    public DeletePrometheusVirtualInstanceResponse deletePrometheusVirtualInstanceWithOptions(String prometheusInstanceId, DeletePrometheusVirtualInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePrometheusVirtualInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/virtual-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePrometheusVirtualInstanceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a Prometheus virtual instance by virtual instance ID.</p>
     * 
     * @param request DeletePrometheusVirtualInstanceRequest
     * @return DeletePrometheusVirtualInstanceResponse
     */
    public DeletePrometheusVirtualInstanceResponse deletePrometheusVirtualInstance(String prometheusInstanceId, DeletePrometheusVirtualInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePrometheusVirtualInstanceWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes RUM symbol files.</p>
     * 
     * @param request DeleteRumSymbolFilesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteRumSymbolFilesResponse
     */
    public DeleteRumSymbolFilesResponse deleteRumSymbolFilesWithOptions(DeleteRumSymbolFilesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filePaths)) {
            body.put("filePaths", request.filePaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteRumSymbolFiles"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rum/symbolFiles/delete"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteRumSymbolFilesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes RUM symbol files.</p>
     * 
     * @param request DeleteRumSymbolFilesRequest
     * @return DeleteRumSymbolFilesResponse
     */
    public DeleteRumSymbolFilesResponse deleteRumSymbolFiles(DeleteRumSymbolFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteRumSymbolFilesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the application observability service.</p>
     * 
     * @param request DeleteServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceResponse
     */
    public DeleteServiceResponse deleteServiceWithOptions(String workspace, String serviceId, DeleteServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the application observability service.</p>
     * 
     * @param request DeleteServiceRequest
     * @return DeleteServiceResponse
     */
    public DeleteServiceResponse deleteService(String workspace, String serviceId, DeleteServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an application observability instance.</p>
     * 
     * @param request DeleteServiceObservabilityRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceObservabilityResponse
     */
    public DeleteServiceObservabilityResponse deleteServiceObservabilityWithOptions(String workspace, String type, DeleteServiceObservabilityRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteServiceObservability"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service-observability/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceObservabilityResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an application observability instance.</p>
     * 
     * @param request DeleteServiceObservabilityRequest
     * @return DeleteServiceObservabilityResponse
     */
    public DeleteServiceObservabilityResponse deleteServiceObservability(String workspace, String type, DeleteServiceObservabilityRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceObservabilityWithOptions(workspace, type, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an existing service association entry.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a service association entry.</p>
     * 
     * @param request DeleteServiceRecordRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceRecordResponse
     */
    public DeleteServiceRecordResponse deleteServiceRecordWithOptions(String workspace, String serviceId, DeleteServiceRecordRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recordType)) {
            query.put("recordType", request.recordType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteServiceRecord"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/record"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an existing service association entry.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a service association entry.</p>
     * 
     * @param request DeleteServiceRecordRequest
     * @return DeleteServiceRecordResponse
     */
    public DeleteServiceRecordResponse deleteServiceRecord(String workspace, String serviceId, DeleteServiceRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceRecordWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified service task by task ID.
     * heapdump: also deletes the corresponding heap dump record.
     * LiveDebug: synchronously updates the live_debug aggregation configuration on ConfigServer after the task record is deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a ServiceTask under a specified application.</p>
     * 
     * @param request DeleteServiceTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceTaskResponse
     */
    public DeleteServiceTaskResponse deleteServiceTaskWithOptions(String workspace, String serviceId, String taskId, DeleteServiceTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteServiceTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/serviceTask/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/task/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified service task by task ID.
     * heapdump: also deletes the corresponding heap dump record.
     * LiveDebug: synchronously updates the live_debug aggregation configuration on ConfigServer after the task record is deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a ServiceTask under a specified application.</p>
     * 
     * @param request DeleteServiceTaskRequest
     * @return DeleteServiceTaskResponse
     */
    public DeleteServiceTaskResponse deleteServiceTask(String workspace, String serviceId, String taskId, DeleteServiceTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceTaskWithOptions(workspace, serviceId, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a subscription.</p>
     * 
     * @param request DeleteSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSubscriptionResponse
     */
    public DeleteSubscriptionResponse deleteSubscriptionWithOptions(String subscriptionId, DeleteSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions/" + com.aliyun.openapiutil.Client.getEncodeParam(subscriptionId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a subscription.</p>
     * 
     * @param request DeleteSubscriptionRequest
     * @return DeleteSubscriptionResponse
     */
    public DeleteSubscriptionResponse deleteSubscription(String subscriptionId, DeleteSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSubscriptionWithOptions(subscriptionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified subscription and notification policy based on the workspace identifier and policy UUID.</p>
     * 
     * @param request DeleteSubscriptionAndNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSubscriptionAndNotifyStrategyResponse
     */
    public DeleteSubscriptionAndNotifyStrategyResponse deleteSubscriptionAndNotifyStrategyWithOptions(DeleteSubscriptionAndNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSubscriptionAndNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/strategy/subscription-and-notify/deleteV2"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSubscriptionAndNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified subscription and notification policy based on the workspace identifier and policy UUID.</p>
     * 
     * @param request DeleteSubscriptionAndNotifyStrategyRequest
     * @return DeleteSubscriptionAndNotifyStrategyResponse
     */
    public DeleteSubscriptionAndNotifyStrategyResponse deleteSubscriptionAndNotifyStrategy(DeleteSubscriptionAndNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSubscriptionAndNotifyStrategyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session.</p>
     * 
     * @param request DeleteThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteThreadResponse
     */
    public DeleteThreadResponse deleteThreadWithOptions(String name, String threadId, DeleteThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteThread"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session.</p>
     * 
     * @param request DeleteThreadRequest
     * @return DeleteThreadResponse
     */
    public DeleteThreadResponse deleteThread(String name, String threadId, DeleteThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an event processing flow by ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an event processing flow.</p>
     * 
     * @param request DeleteTransformerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteTransformerResponse
     */
    public DeleteTransformerResponse deleteTransformerWithOptions(String transformerId, DeleteTransformerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteTransformer"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers/" + com.aliyun.openapiutil.Client.getEncodeParam(transformerId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteTransformerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an event processing flow by ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an event processing flow.</p>
     * 
     * @param request DeleteTransformerRequest
     * @return DeleteTransformerResponse
     */
    public DeleteTransformerResponse deleteTransformer(String transformerId, DeleteTransformerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteTransformerWithOptions(transformerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Umodel from a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Umodel configuration.</p>
     * 
     * @param request DeleteUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUmodelResponse
     */
    public DeleteUmodelResponse deleteUmodelWithOptions(String workspace, DeleteUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUmodel"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUmodelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a Umodel from a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a Umodel configuration.</p>
     * 
     * @param request DeleteUmodelRequest
     * @return DeleteUmodelResponse
     */
    public DeleteUmodelResponse deleteUmodel(String workspace, DeleteUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteUmodelWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a public Umodel schema reference.</p>
     * 
     * @param request DeleteUmodelCommonSchemaRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUmodelCommonSchemaRefResponse
     */
    public DeleteUmodelCommonSchemaRefResponse deleteUmodelCommonSchemaRefWithOptions(String workspace, DeleteUmodelCommonSchemaRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            query.put("group", request.group);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUmodelCommonSchemaRef"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/common-schema-ref"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUmodelCommonSchemaRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a public Umodel schema reference.</p>
     * 
     * @param request DeleteUmodelCommonSchemaRefRequest
     * @return DeleteUmodelCommonSchemaRefResponse
     */
    public DeleteUmodelCommonSchemaRefResponse deleteUmodelCommonSchemaRef(String workspace, DeleteUmodelCommonSchemaRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteUmodelCommonSchemaRefWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes Umodel data in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes Umodel elements.</p>
     * 
     * @param request DeleteUmodelDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUmodelDataResponse
     */
    public DeleteUmodelDataResponse deleteUmodelDataWithOptions(String workspace, DeleteUmodelDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.domain)) {
            query.put("domain", request.domain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            query.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUmodelData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/data"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUmodelDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes Umodel data in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes Umodel elements.</p>
     * 
     * @param request DeleteUmodelDataRequest
     * @return DeleteUmodelDataResponse
     */
    public DeleteUmodelDataResponse deleteUmodelData(String workspace, DeleteUmodelDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteUmodelDataWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a workspace.</p>
     * 
     * @param request DeleteWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteWorkspaceResponse
     */
    public DeleteWorkspaceResponse deleteWorkspaceWithOptions(String workspaceName, DeleteWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteWorkspace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a workspace.</p>
     * 
     * @param request DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    public DeleteWorkspaceResponse deleteWorkspace(String workspaceName, DeleteWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteWorkspaceWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the regions that support internal network probing.</p>
     * 
     * @param request DescribeIntranetRegionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeIntranetRegionsResponse
     */
    public DescribeIntranetRegionsResponse describeIntranetRegionsWithOptions(DescribeIntranetRegionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeIntranetRegions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/synthetics/intranet/regions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeIntranetRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the regions that support internal network probing.</p>
     * 
     * @param request DescribeIntranetRegionsRequest
     * @return DescribeIntranetRegionsResponse
     */
    public DescribeIntranetRegionsResponse describeIntranetRegions(DescribeIntranetRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeIntranetRegionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Previews the monitoring metrics data within a specified time range.</p>
     * 
     * @param request DescribeMetricDataForAlertPreviewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeMetricDataForAlertPreviewResponse
     */
    public DescribeMetricDataForAlertPreviewResponse describeMetricDataForAlertPreviewWithOptions(DescribeMetricDataForAlertPreviewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comparator)) {
            query.put("comparator", request.comparator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conditionConfig)) {
            query.put("conditionConfig", request.conditionConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasource)) {
            query.put("datasource", request.datasource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceConfig)) {
            query.put("datasourceConfig", request.datasourceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forecastHorizonSecs)) {
            query.put("forecastHorizonSecs", request.forecastHorizonSecs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            query.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.previewAction)) {
            query.put("previewAction", request.previewAction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryConfig)) {
            query.put("queryConfig", request.queryConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryIndex)) {
            query.put("queryIndex", request.queryIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            query.put("threshold", request.threshold);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeMetricDataForAlertPreview"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/metric/preview/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeMetricDataForAlertPreviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Previews the monitoring metrics data within a specified time range.</p>
     * 
     * @param request DescribeMetricDataForAlertPreviewRequest
     * @return DescribeMetricDataForAlertPreviewResponse
     */
    public DescribeMetricDataForAlertPreviewResponse describeMetricDataForAlertPreview(DescribeMetricDataForAlertPreviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeMetricDataForAlertPreviewWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of monitoring metrics metadata in CloudMonitor.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries metadata.</p>
     * 
     * @param tmpReq DescribeMetricMetaListRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeMetricMetaListResponse
     */
    public DescribeMetricMetaListResponse describeMetricMetaListWithOptions(DescribeMetricMetaListRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeMetricMetaListShrinkRequest request = new DescribeMetricMetaListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labels)) {
            request.labelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labels, "labels", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywords)) {
            query.put("keywords", request.keywords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelsShrink)) {
            query.put("labels", request.labelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metaFormat)) {
            query.put("metaFormat", request.metaFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricName)) {
            query.put("metricName", request.metricName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeMetricMetaList"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/describe-metric-meta-list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeMetricMetaListResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of monitoring metrics metadata in CloudMonitor.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries metadata.</p>
     * 
     * @param request DescribeMetricMetaListRequest
     * @return DescribeMetricMetaListResponse
     */
    public DescribeMetricMetaListResponse describeMetricMetaList(DescribeMetricMetaListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeMetricMetaListWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询通知目标</p>
     * 
     * @param request DescribeNotificationTargetsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNotificationTargetsResponse
     */
    public DescribeNotificationTargetsResponse describeNotificationTargetsWithOptions(DescribeNotificationTargetsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.address)) {
            query.put("address", request.address);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channelType)) {
            query.put("channelType", request.channelType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNotificationTargets"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notificationTargets"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNotificationTargetsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询通知目标</p>
     * 
     * @param request DescribeNotificationTargetsRequest
     * @return DescribeNotificationTargetsResponse
     */
    public DescribeNotificationTargetsResponse describeNotificationTargets(DescribeNotificationTargetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeNotificationTargetsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(DescribeRegionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/regions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeRegionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the vSwitches in a specified region and virtual private cloud (VPC), and returns whether each vSwitch supports internal network probing.</p>
     * 
     * @param request DescribeVswitchForIntranetSyntheticRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeVswitchForIntranetSyntheticResponse
     */
    public DescribeVswitchForIntranetSyntheticResponse describeVswitchForIntranetSyntheticWithOptions(DescribeVswitchForIntranetSyntheticRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeVswitchForIntranetSynthetic"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/synthetics/intranet/vswitch"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeVswitchForIntranetSyntheticResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the vSwitches in a specified region and virtual private cloud (VPC), and returns whether each vSwitch supports internal network probing.</p>
     * 
     * @param request DescribeVswitchForIntranetSyntheticRequest
     * @return DescribeVswitchForIntranetSyntheticResponse
     */
    public DescribeVswitchForIntranetSyntheticResponse describeVswitchForIntranetSynthetic(DescribeVswitchForIntranetSyntheticRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeVswitchForIntranetSyntheticWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pauses the integration feature based on the specified integration UUID.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses an integration.</p>
     * 
     * @param request DisableAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableAlertEventIntegrationPolicyResponse
     */
    public DisableAlertEventIntegrationPolicyResponse disableAlertEventIntegrationPolicyWithOptions(String alertEventIntegrationPolicyId, DisableAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pauses the integration feature based on the specified integration UUID.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses an integration.</p>
     * 
     * @param request DisableAlertEventIntegrationPolicyRequest
     * @return DisableAlertEventIntegrationPolicyResponse
     */
    public DisableAlertEventIntegrationPolicyResponse disableAlertEventIntegrationPolicy(String alertEventIntegrationPolicyId, DisableAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableAlertEventIntegrationPolicyWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disables CloudMonitor 2.0 alert rules.</p>
     * 
     * @param tmpReq DisableAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableAlertRulesResponse
     */
    public DisableAlertRulesResponse disableAlertRulesWithOptions(DisableAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DisableAlertRulesShrinkRequest request = new DisableAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertRuleIds)) {
            request.alertRuleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertRuleIds, "alertRuleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleIdsShrink)) {
            query.put("alertRuleIds", request.alertRuleIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/action/disable"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disables CloudMonitor 2.0 alert rules.</p>
     * 
     * @param request DisableAlertRulesRequest
     * @return DisableAlertRulesResponse
     */
    public DisableAlertRulesResponse disableAlertRules(DisableAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>暂停升级</p>
     * 
     * @param request DisableEscalationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableEscalationPolicyResponse
     */
    public DisableEscalationPolicyResponse disableEscalationPolicyWithOptions(String uuid, DisableEscalationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableEscalationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/escalationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableEscalationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>暂停升级</p>
     * 
     * @param request DisableEscalationPolicyRequest
     * @return DisableEscalationPolicyResponse
     */
    public DisableEscalationPolicyResponse disableEscalationPolicy(String uuid, DisableEscalationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableEscalationPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pauses a specified silence policy. After the pause succeeds, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, the policy no longer participates in event silencing evaluation, but events may still be processed based on the pre-pause state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a silence policy.</p>
     * 
     * @param request DisableMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableMaintainWindowResponse
     */
    public DisableMaintainWindowResponse disableMaintainWindowWithOptions(String maintainWindowId, DisableMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows/" + com.aliyun.openapiutil.Client.getEncodeParam(maintainWindowId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pauses a specified silence policy. After the pause succeeds, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, the policy no longer participates in event silencing evaluation, but events may still be processed based on the pre-pause state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a silence policy.</p>
     * 
     * @param request DisableMaintainWindowRequest
     * @return DisableMaintainWindowResponse
     */
    public DisableMaintainWindowResponse disableMaintainWindow(String maintainWindowId, DisableMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableMaintainWindowWithOptions(maintainWindowId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Disables a notification policy by specifying the workspace and UUID path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables a specified notification policy. A disabled policy stops sending notifications but retains all configurations and can be re-enabled.</p>
     * 
     * @param request DisableNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableNotifyPolicyResponse
     */
    public DisableNotifyPolicyResponse disableNotifyPolicyWithOptions(String uuid, DisableNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Disables a notification policy by specifying the workspace and UUID path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables a specified notification policy. A disabled policy stops sending notifications but retains all configurations and can be re-enabled.</p>
     * 
     * @param request DisableNotifyPolicyRequest
     * @return DisableNotifyPolicyResponse
     */
    public DisableNotifyPolicyResponse disableNotifyPolicy(String uuid, DisableNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableNotifyPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Pauses a notification policy.</p>
     * 
     * @param request DisableNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableNotifyStrategyResponse
     */
    public DisableNotifyStrategyResponse disableNotifyStrategyWithOptions(String notifyStrategyId, DisableNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies/" + com.aliyun.openapiutil.Client.getEncodeParam(notifyStrategyId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Pauses a notification policy.</p>
     * 
     * @param request DisableNotifyStrategyRequest
     * @return DisableNotifyStrategyResponse
     */
    public DisableNotifyStrategyResponse disableNotifyStrategy(String notifyStrategyId, DisableNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableNotifyStrategyWithOptions(notifyStrategyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disables a subscription.</p>
     * 
     * @param request DisableSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableSubscriptionResponse
     */
    public DisableSubscriptionResponse disableSubscriptionWithOptions(String subscriptionId, DisableSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions/" + com.aliyun.openapiutil.Client.getEncodeParam(subscriptionId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disables a subscription.</p>
     * 
     * @param request DisableSubscriptionRequest
     * @return DisableSubscriptionResponse
     */
    public DisableSubscriptionResponse disableSubscription(String subscriptionId, DisableSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableSubscriptionWithOptions(subscriptionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disables the subscription and notification policies in a specified workspace.</p>
     * 
     * @param request DisableSubscriptionAndNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableSubscriptionAndNotifyStrategyResponse
     */
    public DisableSubscriptionAndNotifyStrategyResponse disableSubscriptionAndNotifyStrategyWithOptions(String uuid, DisableSubscriptionAndNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableSubscriptionAndNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/strategy/subscription-and-notify/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableSubscriptionAndNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disables the subscription and notification policies in a specified workspace.</p>
     * 
     * @param request DisableSubscriptionAndNotifyStrategyRequest
     * @return DisableSubscriptionAndNotifyStrategyResponse
     */
    public DisableSubscriptionAndNotifyStrategyResponse disableSubscriptionAndNotifyStrategy(String uuid, DisableSubscriptionAndNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableSubscriptionAndNotifyStrategyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disables an event processing flow.</p>
     * 
     * @param request DisableTransformerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableTransformerResponse
     */
    public DisableTransformerResponse disableTransformerWithOptions(String transformerId, DisableTransformerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableTransformer"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers/" + com.aliyun.openapiutil.Client.getEncodeParam(transformerId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableTransformerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disables an event processing flow.</p>
     * 
     * @param request DisableTransformerRequest
     * @return DisableTransformerResponse
     */
    public DisableTransformerResponse disableTransformer(String transformerId, DisableTransformerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableTransformerWithOptions(transformerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Starts an integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Starts an integration.</p>
     * 
     * @param request EnableAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableAlertEventIntegrationPolicyResponse
     */
    public EnableAlertEventIntegrationPolicyResponse enableAlertEventIntegrationPolicyWithOptions(String alertEventIntegrationPolicyId, EnableAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Starts an integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Starts an integration.</p>
     * 
     * @param request EnableAlertEventIntegrationPolicyRequest
     * @return EnableAlertEventIntegrationPolicyResponse
     */
    public EnableAlertEventIntegrationPolicyResponse enableAlertEventIntegrationPolicy(String alertEventIntegrationPolicyId, EnableAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableAlertEventIntegrationPolicyWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables CloudMonitor 2.0 alert rules.</p>
     * 
     * @param tmpReq EnableAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableAlertRulesResponse
     */
    public EnableAlertRulesResponse enableAlertRulesWithOptions(EnableAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        EnableAlertRulesShrinkRequest request = new EnableAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertRuleIds)) {
            request.alertRuleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertRuleIds, "alertRuleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleIdsShrink)) {
            query.put("alertRuleIds", request.alertRuleIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/action/enable"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables CloudMonitor 2.0 alert rules.</p>
     * 
     * @param request EnableAlertRulesRequest
     * @return EnableAlertRulesResponse
     */
    public EnableAlertRulesResponse enableAlertRules(EnableAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables an upgrade policy in a workspace by policy ID.</p>
     * 
     * @param request EnableEscalationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableEscalationPolicyResponse
     */
    public EnableEscalationPolicyResponse enableEscalationPolicyWithOptions(String uuid, EnableEscalationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableEscalationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/escalationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableEscalationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables an upgrade policy in a workspace by policy ID.</p>
     * 
     * @param request EnableEscalationPolicyRequest
     * @return EnableEscalationPolicyResponse
     */
    public EnableEscalationPolicyResponse enableEscalationPolicy(String uuid, EnableEscalationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableEscalationPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Enables a specified silence policy. After the policy is enabled, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, events that hit the filter conditions of the policy and fall within the effective period do not trigger notifications. However, events may still be processed based on the pre-enablement state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables a silence policy.</p>
     * 
     * @param request EnableMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableMaintainWindowResponse
     */
    public EnableMaintainWindowResponse enableMaintainWindowWithOptions(String maintainWindowId, EnableMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows/" + com.aliyun.openapiutil.Client.getEncodeParam(maintainWindowId) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Enables a specified silence policy. After the policy is enabled, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, events that hit the filter conditions of the policy and fall within the effective period do not trigger notifications. However, events may still be processed based on the pre-enablement state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables a silence policy.</p>
     * 
     * @param request EnableMaintainWindowRequest
     * @return EnableMaintainWindowResponse
     */
    public EnableMaintainWindowResponse enableMaintainWindow(String maintainWindowId, EnableMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableMaintainWindowWithOptions(maintainWindowId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Enables a notification policy by specifying the workspace and UUID as path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables a disabled notification policy in a specified workspace. After the policy is enabled, it resumes sending notifications for subscribed events.</p>
     * 
     * @param request EnableNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableNotifyPolicyResponse
     */
    public EnableNotifyPolicyResponse enableNotifyPolicyWithOptions(String uuid, EnableNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Enables a notification policy by specifying the workspace and UUID as path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables a disabled notification policy in a specified workspace. After the policy is enabled, it resumes sending notifications for subscribed events.</p>
     * 
     * @param request EnableNotifyPolicyRequest
     * @return EnableNotifyPolicyResponse
     */
    public EnableNotifyPolicyResponse enableNotifyPolicy(String uuid, EnableNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableNotifyPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables a notification policy.</p>
     * 
     * @param request EnableNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableNotifyStrategyResponse
     */
    public EnableNotifyStrategyResponse enableNotifyStrategyWithOptions(String notifyStrategyId, EnableNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies/" + com.aliyun.openapiutil.Client.getEncodeParam(notifyStrategyId) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables a notification policy.</p>
     * 
     * @param request EnableNotifyStrategyRequest
     * @return EnableNotifyStrategyResponse
     */
    public EnableNotifyStrategyResponse enableNotifyStrategy(String notifyStrategyId, EnableNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableNotifyStrategyWithOptions(notifyStrategyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Starts a subscription.</p>
     * 
     * @param request EnableSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableSubscriptionResponse
     */
    public EnableSubscriptionResponse enableSubscriptionWithOptions(String subscriptionId, EnableSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions/" + com.aliyun.openapiutil.Client.getEncodeParam(subscriptionId) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Starts a subscription.</p>
     * 
     * @param request EnableSubscriptionRequest
     * @return EnableSubscriptionResponse
     */
    public EnableSubscriptionResponse enableSubscription(String subscriptionId, EnableSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableSubscriptionWithOptions(subscriptionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enable SubscriptionAndNotifyStrategy</p>
     * 
     * @param request EnableSubscriptionAndNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableSubscriptionAndNotifyStrategyResponse
     */
    public EnableSubscriptionAndNotifyStrategyResponse enableSubscriptionAndNotifyStrategyWithOptions(String uuid, EnableSubscriptionAndNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableSubscriptionAndNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/strategy/subscription-and-notify/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableSubscriptionAndNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enable SubscriptionAndNotifyStrategy</p>
     * 
     * @param request EnableSubscriptionAndNotifyStrategyRequest
     * @return EnableSubscriptionAndNotifyStrategyResponse
     */
    public EnableSubscriptionAndNotifyStrategyResponse enableSubscriptionAndNotifyStrategy(String uuid, EnableSubscriptionAndNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableSubscriptionAndNotifyStrategyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Reports one or more custom events to CloudMonitor through event integration.</p>
     * 
     * @param request EnqueueCustomEventRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnqueueCustomEventResponse
     */
    public EnqueueCustomEventResponse enqueueCustomEventWithOptions(String enqueueId, EnqueueCustomEventRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.debug)) {
            query.put("debug", request.debug);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sign)) {
            query.put("sign", request.sign);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timestamp)) {
            query.put("timestamp", request.timestamp);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnqueueCustomEvent"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/enqueue/" + com.aliyun.openapiutil.Client.getEncodeParam(enqueueId) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnqueueCustomEventResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Reports one or more custom events to CloudMonitor through event integration.</p>
     * 
     * @param request EnqueueCustomEventRequest
     * @return EnqueueCustomEventResponse
     */
    public EnqueueCustomEventResponse enqueueCustomEvent(String enqueueId, EnqueueCustomEventRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enqueueCustomEventWithOptions(enqueueId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves or creates a shared Prometheus instance for a workspace. If the instance does not exist, it is created. If it already exists, the existing instance is returned. Currently, only shareScope=Workspace is supported. A workspace corresponds to only one shared instance in the requested region, and the instance name is generated by the server. The caller identity is the user. If the workspace does not exist, a 404 error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves or creates a shared Prometheus instance for a workspace.</p>
     * 
     * @param request EnsureSharedPrometheusInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnsureSharedPrometheusInstanceResponse
     */
    public EnsureSharedPrometheusInstanceResponse ensureSharedPrometheusInstanceWithOptions(EnsureSharedPrometheusInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.shareScope)) {
            body.put("shareScope", request.shareScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnsureSharedPrometheusInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/shared-prometheus-instances"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnsureSharedPrometheusInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves or creates a shared Prometheus instance for a workspace. If the instance does not exist, it is created. If it already exists, the existing instance is returned. Currently, only shareScope=Workspace is supported. A workspace corresponds to only one shared instance in the requested region, and the instance name is generated by the server. The caller identity is the user. If the workspace does not exist, a 404 error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves or creates a shared Prometheus instance for a workspace.</p>
     * 
     * @param request EnsureSharedPrometheusInstanceRequest
     * @return EnsureSharedPrometheusInstanceResponse
     */
    public EnsureSharedPrometheusInstanceResponse ensureSharedPrometheusInstance(EnsureSharedPrometheusInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.ensureSharedPrometheusInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Executes SQL, SPL, and other query operations.</p>
     * 
     * @param request ExecuteQueryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExecuteQueryResponse
     */
    public ExecuteQueryResponse executeQueryWithOptions(String workspace, String datasetName, ExecuteQueryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExecuteQuery"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + "/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExecuteQueryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes SQL, SPL, and other query operations.</p>
     * 
     * @param request ExecuteQueryRequest
     * @return ExecuteQueryResponse
     */
    public ExecuteQueryResponse executeQuery(String workspace, String datasetName, ExecuteQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.executeQueryWithOptions(workspace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports CloudMonitor 2.0 alert rules in batches based on the specified list of alert rule IDs.</p>
     * 
     * @param tmpReq ExportAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportAlertRulesResponse
     */
    public ExportAlertRulesResponse exportAlertRulesWithOptions(ExportAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExportAlertRulesShrinkRequest request = new ExportAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertRuleIds)) {
            request.alertRuleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertRuleIds, "alertRuleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleIdsShrink)) {
            query.put("alertRuleIds", request.alertRuleIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.format)) {
            query.put("format", request.format);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/action/export"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports CloudMonitor 2.0 alert rules in batches based on the specified list of alert rule IDs.</p>
     * 
     * @param request ExportAlertRulesRequest
     * @return ExportAlertRulesResponse
     */
    public ExportAlertRulesResponse exportAlertRules(ExportAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.exportAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an add-on.</p>
     * 
     * @param request GetAddonRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAddonResponse
     */
    public GetAddonResponse getAddonWithOptions(String addonName, GetAddonRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAddon"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/addons/" + com.aliyun.openapiutil.Client.getEncodeParam(addonName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAddonResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an add-on.</p>
     * 
     * @param request GetAddonRequest
     * @return GetAddonResponse
     */
    public GetAddonResponse getAddon(String addonName, GetAddonRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAddonWithOptions(addonName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries alert rule templates by add-on name and returns information such as the rule name, alert severity, PromQL expression for the conditional trigger, and duration.</p>
     * 
     * @param request GetAddonAlertTemplatesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAddonAlertTemplatesResponse
     */
    public GetAddonAlertTemplatesResponse getAddonAlertTemplatesWithOptions(String addonName, GetAddonAlertTemplatesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonVersion)) {
            query.put("addonVersion", request.addonVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentType)) {
            query.put("environmentType", request.environmentType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAddonAlertTemplates"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/addons/" + com.aliyun.openapiutil.Client.getEncodeParam(addonName) + "/alert-templates"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAddonAlertTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries alert rule templates by add-on name and returns information such as the rule name, alert severity, PromQL expression for the conditional trigger, and duration.</p>
     * 
     * @param request GetAddonAlertTemplatesRequest
     * @return GetAddonAlertTemplatesResponse
     */
    public GetAddonAlertTemplatesResponse getAddonAlertTemplates(String addonName, GetAddonAlertTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAddonAlertTemplatesWithOptions(addonName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of modifying the alert template <code>123456</code> of version <code>1</code>. The alert level is changed to <code>Critical</code>, the statistical method to <code>Average</code>, the threshold comparison operator to <code>GreaterThanOrEqualToThreshold</code>, the threshold to <code>90</code>, and the number of retries to <code>3</code>. The response indicates that the alert template was successfully modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the schema details of an add-on.</p>
     * 
     * @param request GetAddonCodeTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAddonCodeTemplateResponse
     */
    public GetAddonCodeTemplateResponse getAddonCodeTemplateWithOptions(String addonName, GetAddonCodeTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentType)) {
            query.put("environmentType", request.environmentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAddonCodeTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/addons/" + com.aliyun.openapiutil.Client.getEncodeParam(addonName) + "/alert-code-template"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAddonCodeTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of modifying the alert template <code>123456</code> of version <code>1</code>. The alert level is changed to <code>Critical</code>, the statistical method to <code>Average</code>, the threshold comparison operator to <code>GreaterThanOrEqualToThreshold</code>, the threshold to <code>90</code>, and the number of retries to <code>3</code>. The response indicates that the alert template was successfully modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the schema details of an add-on.</p>
     * 
     * @param request GetAddonCodeTemplateRequest
     * @return GetAddonCodeTemplateResponse
     */
    public GetAddonCodeTemplateResponse getAddonCodeTemplate(String addonName, GetAddonCodeTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAddonCodeTemplateWithOptions(addonName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an add-on release to check the accessed state.</p>
     * 
     * @param request GetAddonReleaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAddonReleaseResponse
     */
    public GetAddonReleaseResponse getAddonReleaseWithOptions(String releaseName, String policyId, GetAddonReleaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAddonRelease"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addon-releases/" + com.aliyun.openapiutil.Client.getEncodeParam(releaseName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAddonReleaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an add-on release to check the accessed state.</p>
     * 
     * @param request GetAddonReleaseRequest
     * @return GetAddonReleaseResponse
     */
    public GetAddonReleaseResponse getAddonRelease(String releaseName, String policyId, GetAddonReleaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAddonReleaseWithOptions(releaseName, policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the schema information of an add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the schema details of an add-on.</p>
     * 
     * @param request GetAddonSchemaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAddonSchemaResponse
     */
    public GetAddonSchemaResponse getAddonSchemaWithOptions(String addonName, GetAddonSchemaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiVersion)) {
            query.put("apiVersion", request.apiVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentType)) {
            query.put("environmentType", request.environmentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAddonSchema"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/addons/" + com.aliyun.openapiutil.Client.getEncodeParam(addonName) + "/schema"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAddonSchemaResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the schema information of an add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the schema details of an add-on.</p>
     * 
     * @param request GetAddonSchemaRequest
     * @return GetAddonSchemaResponse
     */
    public GetAddonSchemaResponse getAddonSchema(String addonName, GetAddonSchemaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAddonSchemaWithOptions(addonName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an aggregation task group.</p>
     * 
     * @param request GetAggTaskGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAggTaskGroupResponse
     */
    public GetAggTaskGroupResponse getAggTaskGroupWithOptions(String instanceId, String groupId, GetAggTaskGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAggTaskGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAggTaskGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an aggregation task group.</p>
     * 
     * @param request GetAggTaskGroupRequest
     * @return GetAggTaskGroupResponse
     */
    public GetAggTaskGroupResponse getAggTaskGroup(String instanceId, String groupId, GetAggTaskGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAggTaskGroupWithOptions(instanceId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves alert action integrations.</p>
     * 
     * @param request GetAlertActionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAlertActionResponse
     */
    public GetAlertActionResponse getAlertActionWithOptions(String alertActionId, GetAlertActionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAlertAction"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertAction/" + com.aliyun.openapiutil.Client.getEncodeParam(alertActionId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAlertActionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves alert action integrations.</p>
     * 
     * @param request GetAlertActionRequest
     * @return GetAlertActionResponse
     */
    public GetAlertActionResponse getAlertAction(String alertActionId, GetAlertActionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAlertActionWithOptions(alertActionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves an integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an integration.</p>
     * 
     * @param request GetAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAlertEventIntegrationPolicyResponse
     */
    public GetAlertEventIntegrationPolicyResponse getAlertEventIntegrationPolicyWithOptions(String alertEventIntegrationPolicyId, GetAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves an integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an integration.</p>
     * 
     * @param request GetAlertEventIntegrationPolicyRequest
     * @return GetAlertEventIntegrationPolicyResponse
     */
    public GetAlertEventIntegrationPolicyResponse getAlertEventIntegrationPolicy(String alertEventIntegrationPolicyId, GetAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAlertEventIntegrationPolicyWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an alert rule template by template ID or unique identifier.</p>
     * 
     * @param request GetAlertRuleTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAlertRuleTemplateResponse
     */
    public GetAlertRuleTemplateResponse getAlertRuleTemplateWithOptions(GetAlertRuleTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAlertRuleTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRuleTemplate/detail"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAlertRuleTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an alert rule template by template ID or unique identifier.</p>
     * 
     * @param request GetAlertRuleTemplateRequest
     * @return GetAlertRuleTemplateResponse
     */
    public GetAlertRuleTemplateResponse getAlertRuleTemplate(GetAlertRuleTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAlertRuleTemplateWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of alert rule templates in a specified ARMS source region for the current account to evaluate the template scale before synchronization to CloudMonitor 2.0.</p>
     * 
     * @param request GetAlertRuleTemplateArmsCountRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAlertRuleTemplateArmsCountResponse
     */
    public GetAlertRuleTemplateArmsCountResponse getAlertRuleTemplateArmsCountWithOptions(GetAlertRuleTemplateArmsCountRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.syncRegionId)) {
            query.put("syncRegionId", request.syncRegionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAlertRuleTemplateArmsCount"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/arms/count"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAlertRuleTemplateArmsCountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of alert rule templates in a specified ARMS source region for the current account to evaluate the template scale before synchronization to CloudMonitor 2.0.</p>
     * 
     * @param request GetAlertRuleTemplateArmsCountRequest
     * @return GetAlertRuleTemplateArmsCountResponse
     */
    public GetAlertRuleTemplateArmsCountResponse getAlertRuleTemplateArmsCount(GetAlertRuleTemplateArmsCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAlertRuleTemplateArmsCountWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Downloads a specified file and returns the file content based on the digital human name and the relative path of the artifact file.</p>
     * 
     * @param request GetArtifactRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetArtifactResponse
     */
    public GetArtifactResponse getArtifactWithOptions(String name, GetArtifactRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetArtifact"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifact"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "binary")
        ));
        GetArtifactResponse res = new GetArtifactResponse();
        java.util.Map<String, Object> tmp = com.aliyun.teautil.Common.assertAsMap(this.callApi(params, req, runtime));
        if (!com.aliyun.teautil.Common.isUnset(tmp.get("body"))) {
            java.io.InputStream respBody = com.aliyun.teautil.Common.assertAsReadable(tmp.get("body"));
            res.body = respBody;
        }

        if (!com.aliyun.teautil.Common.isUnset(tmp.get("headers"))) {
            java.util.Map<String, Object> respHeaders = com.aliyun.teautil.Common.assertAsMap(tmp.get("headers"));
            res.headers = com.aliyun.teautil.Common.stringifyMapValue(respHeaders);
        }

        if (!com.aliyun.teautil.Common.isUnset(tmp.get("statusCode"))) {
            Integer statusCode = com.aliyun.teautil.Common.assertAsInteger(tmp.get("statusCode"));
            res.statusCode = statusCode;
        }

        return res;
    }

    /**
     * <b>summary</b> : 
     * <p>Downloads a specified file and returns the file content based on the digital human name and the relative path of the artifact file.</p>
     * 
     * @param request GetArtifactRequest
     * @return GetArtifactResponse
     */
    public GetArtifactResponse getArtifact(String name, GetArtifactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getArtifactWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the business trace.</p>
     * 
     * @param request GetBizTraceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBizTraceResponse
     */
    public GetBizTraceResponse getBizTraceWithOptions(String bizTraceId, GetBizTraceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBizTrace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/bizTrace/" + com.aliyun.openapiutil.Client.getEncodeParam(bizTraceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBizTraceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the business trace.</p>
     * 
     * @param request GetBizTraceRequest
     * @return GetBizTraceResponse
     */
    public GetBizTraceResponse getBizTrace(String bizTraceId, GetBizTraceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getBizTraceWithOptions(bizTraceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the cloud resource center.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCloudResourceResponse
     */
    public GetCloudResourceResponse getCloudResourceWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCloudResource"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cloudresource"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCloudResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the cloud resource center.</p>
     * @return GetCloudResourceResponse
     */
    public GetCloudResourceResponse getCloudResource() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCloudResourceWithOptions(headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries all entities of a specific cloud service within a specified time range.</li>
     * <li>The from and to parameters specify the time range for the query, represented by timestamps in seconds.</li>
     * <li>The spl parameter supports filtering or selecting required entities and their properties by using entityStore query statements.</li>
     * <li>If you need only specific fields, you can use the project clause in spl to filter them.</li>
     * <li>The response contains the specific property values of each entity and the corresponding list of property names for easy parsing and processing.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries all entities of a specific cloud service within a specified time range.</p>
     * 
     * @param request GetCloudResourceDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCloudResourceDataResponse
     */
    public GetCloudResourceDataResponse getCloudResourceDataWithOptions(GetCloudResourceDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("to", request.to);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCloudResourceData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cloudresource/data"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCloudResourceDataResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries all entities of a specific cloud service within a specified time range.</li>
     * <li>The from and to parameters specify the time range for the query, represented by timestamps in seconds.</li>
     * <li>The spl parameter supports filtering or selecting required entities and their properties by using entityStore query statements.</li>
     * <li>If you need only specific fields, you can use the project clause in spl to filter them.</li>
     * <li>The response contains the specific property values of each entity and the corresponding list of property names for easy parsing and processing.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries all entities of a specific cloud service within a specified time range.</p>
     * 
     * @param request GetCloudResourceDataRequest
     * @return GetCloudResourceDataResponse
     */
    public GetCloudResourceDataResponse getCloudResourceData(GetCloudResourceDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCloudResourceDataWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You cannot specify both the product and service parameters at the same time.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks the activation status of the Prometheus service or product.</p>
     * 
     * @param request GetCmsServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCmsServiceResponse
     */
    public GetCmsServiceResponse getCmsServiceWithOptions(GetCmsServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.product)) {
            query.put("product", request.product);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.service)) {
            query.put("service", request.service);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCmsService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cmsservice"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCmsServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>You cannot specify both the product and service parameters at the same time.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks the activation status of the Prometheus service or product.</p>
     * 
     * @param request GetCmsServiceRequest
     * @return GetCmsServiceResponse
     */
    public GetCmsServiceResponse getCmsService(GetCmsServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCmsServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a single context.</p>
     * 
     * @param request GetContextRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetContextResponse
     */
    public GetContextResponse getContextWithOptions(String workspace, String contextStoreName, String contextId, GetContextRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.formatted)) {
            query.put("formatted", request.formatted);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetContext"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context/" + com.aliyun.openapiutil.Client.getEncodeParam(contextId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetContextResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a single context.</p>
     * 
     * @param request GetContextRequest
     * @return GetContextResponse
     */
    public GetContextResponse getContext(String workspace, String contextStoreName, String contextId, GetContextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getContextWithOptions(workspace, contextStoreName, contextId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the context store.</p>
     * 
     * @param request GetContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetContextStoreResponse
     */
    public GetContextStoreResponse getContextStoreWithOptions(String workspace, String contextStoreName, GetContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetContextStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetContextStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the context store.</p>
     * 
     * @param request GetContextStoreRequest
     * @return GetContextStoreResponse
     */
    public GetContextStoreResponse getContextStore(String workspace, String contextStoreName, GetContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getContextStoreWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration and running status of a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a data pipeline.</p>
     * 
     * @param request GetDataPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataPipelineResponse
     */
    public GetDataPipelineResponse getDataPipelineWithOptions(String workspace, String pipelineName, GetDataPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration and running status of a data pipeline in a specified workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a data pipeline.</p>
     * 
     * @param request GetDataPipelineRequest
     * @return GetDataPipelineResponse
     */
    public GetDataPipelineResponse getDataPipeline(String workspace, String pipelineName, GetDataPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDataPipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。
     * 调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDatasetWithOptions(String workspace, String datasetName, GetDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataset"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。
     * 调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDataset(String workspace, String datasetName, GetDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDatasetWithOptions(workspace, datasetName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a data delivery task.</p>
     * 
     * @param request GetDeliveryTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeliveryTaskResponse
     */
    public GetDeliveryTaskResponse getDeliveryTaskWithOptions(String taskId, GetDeliveryTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeliveryTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/delivery-task/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeliveryTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a data delivery task.</p>
     * 
     * @param request GetDeliveryTaskRequest
     * @return GetDeliveryTaskResponse
     */
    public GetDeliveryTaskResponse getDeliveryTask(String taskId, GetDeliveryTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDeliveryTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a skill.</p>
     * 
     * @param request GetDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDigitalEmployeeSkillResponse
     */
    public GetDigitalEmployeeSkillResponse getDigitalEmployeeSkillWithOptions(String name, String skillName, GetDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDigitalEmployeeSkill"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a skill.</p>
     * 
     * @param request GetDigitalEmployeeSkillRequest
     * @return GetDigitalEmployeeSkillResponse
     */
    public GetDigitalEmployeeSkillResponse getDigitalEmployeeSkill(String name, String skillName, GetDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Reads the cognitive profile of an entity. The results provide the architecture source text, extraction progress, and summary by dimension. Inspection source text is not included in the profile sections.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the cognitive profile of an entity.</p>
     * 
     * @param request GetEntityPortraitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEntityPortraitResponse
     */
    public GetEntityPortraitResponse getEntityPortraitWithOptions(String workspace, String entityType, String entityId, GetEntityPortraitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dims)) {
            query.put("dims", request.dims);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEntityPortrait"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEntityPortraitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Reads the cognitive profile of an entity. The results provide the architecture source text, extraction progress, and summary by dimension. Inspection source text is not included in the profile sections.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the cognitive profile of an entity.</p>
     * 
     * @param request GetEntityPortraitRequest
     * @return GetEntityPortraitResponse
     */
    public GetEntityPortraitResponse getEntityPortrait(String workspace, String entityType, String entityId, GetEntityPortraitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEntityPortraitWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Returns the fact nodes in an entity portrait and the relationships between these nodes. You can filter the results by dimension, fact type, and text.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the fact graph for an entity portrait.</p>
     * 
     * @param request GetEntityPortraitGraphRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEntityPortraitGraphResponse
     */
    public GetEntityPortraitGraphResponse getEntityPortraitGraphWithOptions(String workspace, String entityType, String entityId, GetEntityPortraitGraphRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dimension)) {
            query.put("dimension", request.dimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.factType)) {
            query.put("factType", request.factType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            query.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.q)) {
            query.put("q", request.q);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEntityPortraitGraph"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait/graph"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEntityPortraitGraphResponse());
    }

    /**
     * <b>description</b> :
     * <p>Returns the fact nodes in an entity portrait and the relationships between these nodes. You can filter the results by dimension, fact type, and text.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the fact graph for an entity portrait.</p>
     * 
     * @param request GetEntityPortraitGraphRequest
     * @return GetEntityPortraitGraphResponse
     */
    public GetEntityPortraitGraphResponse getEntityPortraitGraph(String workspace, String entityType, String entityId, GetEntityPortraitGraphRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEntityPortraitGraphWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Checks whether an entity portrait is initialized and tracks the refresh progress of facts, documents, and dimensions.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the status of an entity portrait.</p>
     * 
     * @param request GetEntityPortraitStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEntityPortraitStatusResponse
     */
    public GetEntityPortraitStatusResponse getEntityPortraitStatusWithOptions(String workspace, String entityType, String entityId, GetEntityPortraitStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEntityPortraitStatus"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait/status"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEntityPortraitStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>Checks whether an entity portrait is initialized and tracks the refresh progress of facts, documents, and dimensions.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the status of an entity portrait.</p>
     * 
     * @param request GetEntityPortraitStatusRequest
     * @return GetEntityPortraitStatusResponse
     */
    public GetEntityPortraitStatusResponse getEntityPortraitStatus(String workspace, String entityType, String entityId, GetEntityPortraitStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEntityPortraitStatusWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage information of an EntityStore.</p>
     * 
     * @param request GetEntityStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEntityStoreResponse
     */
    public GetEntityStoreResponse getEntityStoreWithOptions(String workspaceName, GetEntityStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEntityStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + "/entitystore"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEntityStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage information of an EntityStore.</p>
     * 
     * @param request GetEntityStoreRequest
     * @return GetEntityStoreResponse
     */
    public GetEntityStoreResponse getEntityStore(String workspaceName, GetEntityStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEntityStoreWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the entity and relationship data in a specified workspace, and returns the entity data within a specific time range.</p>
     * 
     * @param request GetEntityStoreDataRequest
     * @param headers GetEntityStoreDataHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEntityStoreDataResponse
     */
    public GetEntityStoreDataResponse getEntityStoreDataWithOptions(String workspace, GetEntityStoreDataRequest request, GetEntityStoreDataHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            body.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            body.put("to", request.to);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.acceptEncoding)) {
            realHeaders.put("acceptEncoding", com.aliyun.teautil.Common.toJSONString(headers.acceptEncoding));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEntityStoreData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entitiesAndRelations"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEntityStoreDataResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the entity and relationship data in a specified workspace, and returns the entity data within a specific time range.</p>
     * 
     * @param request GetEntityStoreDataRequest
     * @return GetEntityStoreDataResponse
     */
    public GetEntityStoreDataResponse getEntityStoreData(String workspace, GetEntityStoreDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetEntityStoreDataHeaders headers = new GetEntityStoreDataHeaders();
        return this.getEntityStoreDataWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the upgrade policy.</p>
     * 
     * @param request GetEscalationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEscalationPolicyResponse
     */
    public GetEscalationPolicyResponse getEscalationPolicyWithOptions(String uuid, GetEscalationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEscalationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/escalationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEscalationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the upgrade policy.</p>
     * 
     * @param request GetEscalationPolicyRequest
     * @return GetEscalationPolicyResponse
     */
    public GetEscalationPolicyResponse getEscalationPolicy(String uuid, GetEscalationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEscalationPolicyWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified incident.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an incident.</p>
     * 
     * @param request GetIncidentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIncidentResponse
     */
    public GetIncidentResponse getIncidentWithOptions(String uuid, GetIncidentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIncident"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/get"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIncidentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified incident.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of an incident.</p>
     * 
     * @param request GetIncidentRequest
     * @return GetIncidentResponse
     */
    public GetIncidentResponse getIncident(String uuid, GetIncidentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getIncidentWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries access center policy information.</p>
     * 
     * @param request GetIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIntegrationPolicyResponse
     */
    public GetIntegrationPolicyResponse getIntegrationPolicyWithOptions(String policyId, GetIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIntegrationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries access center policy information.</p>
     * 
     * @param request GetIntegrationPolicyRequest
     * @return GetIntegrationPolicyResponse
     */
    public GetIntegrationPolicyResponse getIntegrationPolicy(String policyId, GetIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getIntegrationPolicyWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the integration center version associated with a container cluster.</p>
     * 
     * @param request GetIntegrationVersionForCSRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIntegrationVersionForCSResponse
     */
    public GetIntegrationVersionForCSResponse getIntegrationVersionForCSWithOptions(GetIntegrationVersionForCSRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clusterId)) {
            query.put("clusterId", request.clusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clusterType)) {
            query.put("clusterType", request.clusterType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIntegrationVersionForCS"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-version/cs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIntegrationVersionForCSResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the integration based on the specified ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the integration center version associated with a container cluster.</p>
     * 
     * @param request GetIntegrationVersionForCSRequest
     * @return GetIntegrationVersionForCSResponse
     */
    public GetIntegrationVersionForCSResponse getIntegrationVersionForCS(GetIntegrationVersionForCSRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getIntegrationVersionForCSWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the detailed configuration of a specified silence policy, including the policy name, description, enabled status, filter conditions, effective period configuration, creation time, and update time. The current query result does not return workspaceFilterSetting. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a silence policy.</p>
     * 
     * @param request GetMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMaintainWindowResponse
     */
    public GetMaintainWindowResponse getMaintainWindowWithOptions(String maintainWindowId, GetMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows/" + com.aliyun.openapiutil.Client.getEncodeParam(maintainWindowId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the detailed configuration of a specified silence policy, including the policy name, description, enabled status, filter conditions, effective period configuration, creation time, and update time. The current query result does not return workspaceFilterSetting. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a silence policy.</p>
     * 
     * @param request GetMaintainWindowRequest
     * @return GetMaintainWindowResponse
     */
    public GetMaintainWindowResponse getMaintainWindow(String maintainWindowId, GetMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMaintainWindowWithOptions(maintainWindowId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, current revision, effective version, private endpoint, and self-monitoring delivery results of a specified managed Collector, and optionally retrieves the effective native YAML configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, current revision, effective version, private endpoint, and self-monitoring delivery results of a specified managed Collector, and optionally retrieves the effective native YAML configuration.</p>
     * 
     * @param request GetManagedCollectorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetManagedCollectorResponse
     */
    public GetManagedCollectorResponse getManagedCollectorWithOptions(String workspace, String collectorId, GetManagedCollectorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.includeConfig)) {
            query.put("includeConfig", request.includeConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetManagedCollector"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector/" + com.aliyun.openapiutil.Client.getEncodeParam(collectorId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetManagedCollectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, current revision, effective version, private endpoint, and self-monitoring delivery results of a specified managed Collector, and optionally retrieves the effective native YAML configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, current revision, effective version, private endpoint, and self-monitoring delivery results of a specified managed Collector, and optionally retrieves the effective native YAML configuration.</p>
     * 
     * @param request GetManagedCollectorRequest
     * @return GetManagedCollectorResponse
     */
    public GetManagedCollectorResponse getManagedCollector(String workspace, String collectorId, GetManagedCollectorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getManagedCollectorWithOptions(workspace, collectorId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves all memories.</p>
     * 
     * @param request GetMemoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMemoriesResponse
     */
    public GetMemoriesResponse getMemoriesWithOptions(String workspace, String memoryStoreName, GetMemoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            body.put("agentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("appId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filters)) {
            body.put("filters", request.filters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            body.put("page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            body.put("runId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("userId", request.userId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMemories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMemoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves all memories.</p>
     * 
     * @param request GetMemoriesRequest
     * @return GetMemoriesResponse
     */
    public GetMemoriesResponse getMemories(String workspace, String memoryStoreName, GetMemoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMemoriesWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single memory.</p>
     * 
     * @param request GetMemoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMemoryResponse
     */
    public GetMemoryResponse getMemoryWithOptions(String workspace, String memoryStoreName, String memoryId, GetMemoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMemory"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a single memory.</p>
     * 
     * @param request GetMemoryRequest
     * @return GetMemoryResponse
     */
    public GetMemoryResponse getMemory(String workspace, String memoryStoreName, String memoryId, GetMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMemoryWithOptions(workspace, memoryStoreName, memoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the memory history.</p>
     * 
     * @param request GetMemoryHistoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMemoryHistoryResponse
     */
    public GetMemoryHistoryResponse getMemoryHistoryWithOptions(String workspace, String memoryStoreName, String memoryId, GetMemoryHistoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMemoryHistory"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryId) + "/history"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMemoryHistoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the memory history.</p>
     * 
     * @param request GetMemoryHistoryRequest
     * @return GetMemoryHistoryResponse
     */
    public GetMemoryHistoryResponse getMemoryHistory(String workspace, String memoryStoreName, String memoryId, GetMemoryHistoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMemoryHistoryWithOptions(workspace, memoryStoreName, memoryId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Typically used in conjunction with the QueryMetricMeta operation to query metrics and the QueryMetricList or QueryMetricLast operation to query monitoring data.</p>
     * <h2>Request type</h2>
     * <p>POST|GET</p>
     * 
     * <b>summary</b> : 
     * <p>Queries memory stores.</p>
     * 
     * @param request GetMemoryStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMemoryStoreResponse
     */
    public GetMemoryStoreResponse getMemoryStoreWithOptions(String workspace, String memoryStoreName, GetMemoryStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMemoryStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMemoryStoreResponse());
    }

    /**
     * <b>description</b> :
     * <p>Typically used in conjunction with the QueryMetricMeta operation to query metrics and the QueryMetricList or QueryMetricLast operation to query monitoring data.</p>
     * <h2>Request type</h2>
     * <p>POST|GET</p>
     * 
     * <b>summary</b> : 
     * <p>Queries memory stores.</p>
     * 
     * @param request GetMemoryStoreRequest
     * @return GetMemoryStoreResponse
     */
    public GetMemoryStoreResponse getMemoryStore(String workspace, String memoryStoreName, GetMemoryStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMemoryStoreWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a long-term task (Mission) by name, including associated digital workers, scheduling blueprints, runtime configurations, and notification configurations.</p>
     * 
     * @param request GetMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMissionResponse
     */
    public GetMissionResponse getMissionWithOptions(String name, GetMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMission"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMissionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a long-term task (Mission) by name, including associated digital workers, scheduling blueprints, runtime configurations, and notification configurations.</p>
     * 
     * @param request GetMissionRequest
     * @return GetMissionResponse
     */
    public GetMissionResponse getMission(String name, GetMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified notification policy by using the workspace ID and UUID. If the UUID does not exist, a ResourceNotFound error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a notification policy.</p>
     * 
     * @param request GetNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNotifyPolicyResponse
     */
    public GetNotifyPolicyResponse getNotifyPolicyWithOptions(GetNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified notification policy by using the workspace ID and UUID. If the UUID does not exist, a ResourceNotFound error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a notification policy.</p>
     * 
     * @param request GetNotifyPolicyRequest
     * @return GetNotifyPolicyResponse
     */
    public GetNotifyPolicyResponse getNotifyPolicy(GetNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getNotifyPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a notification policy.</p>
     * 
     * @param request GetNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNotifyStrategyResponse
     */
    public GetNotifyStrategyResponse getNotifyStrategyWithOptions(String notifyStrategyId, GetNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies/" + com.aliyun.openapiutil.Client.getEncodeParam(notifyStrategyId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a notification policy.</p>
     * 
     * @param request GetNotifyStrategyRequest
     * @return GetNotifyStrategyResponse
     */
    public GetNotifyStrategyResponse getNotifyStrategy(String notifyStrategyId, GetNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getNotifyStrategyWithOptions(notifyStrategyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the on-call schedule.</p>
     * 
     * @param request GetOncallScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOncallScheduleResponse
     */
    public GetOncallScheduleResponse getOncallScheduleWithOptions(String oncallScheduleId, GetOncallScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOncallSchedule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedule/" + com.aliyun.openapiutil.Client.getEncodeParam(oncallScheduleId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOncallScheduleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the on-call schedule.</p>
     * 
     * @param request GetOncallScheduleRequest
     * @return GetOncallScheduleResponse
     */
    public GetOncallScheduleResponse getOncallSchedule(String oncallScheduleId, GetOncallScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOncallScheduleWithOptions(oncallScheduleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries pipelines.</p>
     * 
     * @param request GetPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPipelineResponse
     */
    public GetPipelineResponse getPipelineWithOptions(String workspace, String pipelineName, GetPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries pipelines.</p>
     * 
     * @param request GetPipelineRequest
     * @return GetPipelineResponse
     */
    public GetPipelineResponse getPipeline(String workspace, String pipelineName, GetPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified Prometheus instance.</p>
     * 
     * @param request GetPrometheusInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPrometheusInstanceResponse
     */
    public GetPrometheusInstanceResponse getPrometheusInstanceWithOptions(String prometheusInstanceId, GetPrometheusInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPrometheusInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPrometheusInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified Prometheus instance.</p>
     * 
     * @param request GetPrometheusInstanceRequest
     * @return GetPrometheusInstanceResponse
     */
    public GetPrometheusInstanceResponse getPrometheusInstance(String prometheusInstanceId, GetPrometheusInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPrometheusInstanceWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Prometheus user configurations.</p>
     * 
     * @param request GetPrometheusUserSettingRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPrometheusUserSettingResponse
     */
    public GetPrometheusUserSettingResponse getPrometheusUserSettingWithOptions(GetPrometheusUserSettingRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPrometheusUserSetting"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-user-setting"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPrometheusUserSettingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Prometheus user configurations.</p>
     * 
     * @param request GetPrometheusUserSettingRequest
     * @return GetPrometheusUserSettingResponse
     */
    public GetPrometheusUserSettingResponse getPrometheusUserSetting(GetPrometheusUserSettingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPrometheusUserSettingWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified Prometheus view instance.</p>
     * 
     * @param request GetPrometheusViewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPrometheusViewResponse
     */
    public GetPrometheusViewResponse getPrometheusViewWithOptions(String prometheusViewId, GetPrometheusViewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPrometheusView"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-views/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusViewId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPrometheusViewResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified Prometheus view instance.</p>
     * 
     * @param request GetPrometheusViewRequest
     * @return GetPrometheusViewResponse
     */
    public GetPrometheusViewResponse getPrometheusView(String prometheusViewId, GetPrometheusViewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPrometheusViewWithOptions(prometheusViewId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature parameters required for uploading RUM symbol files.</p>
     * 
     * @param request GetRumSymbolFileParamsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRumSymbolFileParamsResponse
     */
    public GetRumSymbolFileParamsResponse getRumSymbolFileParamsWithOptions(GetRumSymbolFileParamsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.debugId)) {
            body.put("debugId", request.debugId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileKind)) {
            body.put("fileKind", request.fileKind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileName)) {
            body.put("fileName", request.fileName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRumSymbolFileParams"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rum/symbolFile/upload/policies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRumSymbolFileParamsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature parameters required for uploading RUM symbol files.</p>
     * 
     * @param request GetRumSymbolFileParamsRequest
     * @return GetRumSymbolFileParamsResponse
     */
    public GetRumSymbolFileParamsResponse getRumSymbolFileParams(GetRumSymbolFileParamsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRumSymbolFileParamsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the symbol files uploaded by Real User Monitoring (RUM) users, and supports filtering by platform, file type, version, and keywords.</p>
     * 
     * @param request GetRumSymbolFilesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRumSymbolFilesResponse
     */
    public GetRumSymbolFilesResponse getRumSymbolFilesWithOptions(GetRumSymbolFilesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactType)) {
            body.put("artifactType", request.artifactType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keywords)) {
            body.put("keywords", request.keywords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            body.put("platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRumSymbolFiles"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rum/symbolFiles/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRumSymbolFilesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the symbol files uploaded by Real User Monitoring (RUM) users, and supports filtering by platform, file type, version, and keywords.</p>
     * 
     * @param request GetRumSymbolFilesRequest
     * @return GetRumSymbolFilesResponse
     */
    public GetRumSymbolFilesResponse getRumSymbolFiles(GetRumSymbolFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRumSymbolFilesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the symbolicated stack trace for Real User Monitoring (RUM).</p>
     * 
     * @param request GetRumSymbolicStackRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRumSymbolicStackResponse
     */
    public GetRumSymbolicStackResponse getRumSymbolicStackWithOptions(GetRumSymbolicStackRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileInfo)) {
            body.put("fileInfo", request.fileInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.images)) {
            body.put("images", request.images);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pid)) {
            body.put("pid", request.pid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stack)) {
            body.put("stack", request.stack);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stackType)) {
            body.put("stackType", request.stackType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            body.put("threadId", request.threadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRumSymbolicStack"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rum/symbolic"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRumSymbolicStackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the symbolicated stack trace for Real User Monitoring (RUM).</p>
     * 
     * @param request GetRumSymbolicStackRequest
     * @return GetRumSymbolicStackResponse
     */
    public GetRumSymbolicStackResponse getRumSymbolicStack(GetRumSymbolicStackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRumSymbolicStackWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application observability service.</p>
     * 
     * @param request GetServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceResponse
     */
    public GetServiceResponse getServiceWithOptions(String workspace, String serviceId, GetServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application observability service.</p>
     * 
     * @param request GetServiceRequest
     * @return GetServiceResponse
     */
    public GetServiceResponse getService(String workspace, String serviceId, GetServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application monitoring dictionary in a specified workspace and returns the text corresponding to exception, SQL, or API codes by application.</p>
     * 
     * @param request GetServiceDictionaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceDictionaryResponse
     */
    public GetServiceDictionaryResponse getServiceDictionaryWithOptions(String workspace, String type, GetServiceDictionaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.metaKeys)) {
            body.put("metaKeys", request.metaKeys);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metaType)) {
            body.put("metaType", request.metaType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceDictionary"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service-dictionary/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceDictionaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application monitoring dictionary in a specified workspace and returns the text corresponding to exception, SQL, or API codes by application.</p>
     * 
     * @param request GetServiceDictionaryRequest
     * @return GetServiceDictionaryResponse
     */
    public GetServiceDictionaryResponse getServiceDictionary(String workspace, String type, GetServiceDictionaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceDictionaryWithOptions(workspace, type, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the application observability instance.</p>
     * 
     * @param request GetServiceObservabilityRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceObservabilityResponse
     */
    public GetServiceObservabilityResponse getServiceObservabilityWithOptions(String workspace, String type, GetServiceObservabilityRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceObservability"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service-observability/" + com.aliyun.openapiutil.Client.getEncodeParam(type) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceObservabilityResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the application observability instance.</p>
     * 
     * @param request GetServiceObservabilityRequest
     * @return GetServiceObservabilityResponse
     */
    public GetServiceObservabilityResponse getServiceObservability(String workspace, String type, GetServiceObservabilityRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceObservabilityWithOptions(workspace, type, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves service association entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries service association entries.</p>
     * 
     * @param request GetServiceRecordRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceRecordResponse
     */
    public GetServiceRecordResponse getServiceRecordWithOptions(String workspace, String serviceId, GetServiceRecordRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recordType)) {
            query.put("recordType", request.recordType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceRecord"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/record"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves service association entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries service association entries.</p>
     * 
     * @param request GetServiceRecordRequest
     * @return GetServiceRecordResponse
     */
    public GetServiceRecordResponse getServiceRecord(String workspace, String serviceId, GetServiceRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceRecordWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a single service task based on the task ID. The response content varies depending on the task type. For heapdump, the response returns heap dump task information. For LiveDebug, the response returns task records and fields such as taskConfig (extraInfo).</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single service task under a specified application.</p>
     * 
     * @param request GetServiceTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceTaskResponse
     */
    public GetServiceTaskResponse getServiceTaskWithOptions(String workspace, String serviceId, String taskId, GetServiceTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetServiceTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/serviceTask/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/task/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a single service task based on the task ID. The response content varies depending on the task type. For heapdump, the response returns heap dump task information. For LiveDebug, the response returns task records and fields such as taskConfig (extraInfo).</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single service task under a specified application.</p>
     * 
     * @param request GetServiceTaskRequest
     * @return GetServiceTaskResponse
     */
    public GetServiceTaskResponse getServiceTask(String workspace, String serviceId, String taskId, GetServiceTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceTaskWithOptions(workspace, serviceId, taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configuration and status of a single site monitoring task by task ID.</p>
     * 
     * @param request GetSiteMonitorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSiteMonitorResponse
     */
    public GetSiteMonitorResponse getSiteMonitorWithOptions(String taskId, GetSiteMonitorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSiteMonitor"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/sitemonitor/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSiteMonitorResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configuration and status of a single site monitoring task by task ID.</p>
     * 
     * @param request GetSiteMonitorRequest
     * @return GetSiteMonitorResponse
     */
    public GetSiteMonitorResponse getSiteMonitor(String taskId, GetSiteMonitorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSiteMonitorWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a subscription.</p>
     * 
     * @param request GetSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubscriptionResponse
     */
    public GetSubscriptionResponse getSubscriptionWithOptions(String subscriptionId, GetSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions/" + com.aliyun.openapiutil.Client.getEncodeParam(subscriptionId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a subscription.</p>
     * 
     * @param request GetSubscriptionRequest
     * @return GetSubscriptionResponse
     */
    public GetSubscriptionResponse getSubscription(String subscriptionId, GetSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSubscriptionWithOptions(subscriptionId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified subscription and notification policy based on the workspace and policy ID.</p>
     * 
     * @param request GetSubscriptionAndNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubscriptionAndNotifyStrategyResponse
     */
    public GetSubscriptionAndNotifyStrategyResponse getSubscriptionAndNotifyStrategyWithOptions(GetSubscriptionAndNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubscriptionAndNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/strategy/subscription-and-notify/get"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubscriptionAndNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified subscription and notification policy based on the workspace and policy ID.</p>
     * 
     * @param request GetSubscriptionAndNotifyStrategyRequest
     * @return GetSubscriptionAndNotifyStrategyResponse
     */
    public GetSubscriptionAndNotifyStrategyResponse getSubscriptionAndNotifyStrategy(GetSubscriptionAndNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSubscriptionAndNotifyStrategyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session.</p>
     * 
     * @param request GetThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetThreadResponse
     */
    public GetThreadResponse getThreadWithOptions(String name, String threadId, GetThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetThread"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a session.</p>
     * 
     * @param request GetThreadRequest
     * @return GetThreadResponse
     */
    public GetThreadResponse getThread(String name, String threadId, GetThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves session data.</p>
     * 
     * @param request GetThreadDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetThreadDataResponse
     */
    public GetThreadDataResponse getThreadDataWithOptions(String name, String threadId, GetThreadDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetThreadData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + "/data"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetThreadDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves session data.</p>
     * 
     * @param request GetThreadDataRequest
     * @return GetThreadDataResponse
     */
    public GetThreadDataResponse getThreadData(String name, String threadId, GetThreadDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getThreadDataWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves Umodel configuration information.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves Umodel configuration information.</p>
     * 
     * @param request GetUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUmodelResponse
     */
    public GetUmodelResponse getUmodelWithOptions(String workspace, GetUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUmodel"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUmodelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves Umodel configuration information.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves Umodel configuration information.</p>
     * 
     * @param request GetUmodelRequest
     * @return GetUmodelResponse
     */
    public GetUmodelResponse getUmodel(String workspace, GetUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getUmodelWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the referenced public Umodel schema.</p>
     * 
     * @param request GetUmodelCommonSchemaRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUmodelCommonSchemaRefResponse
     */
    public GetUmodelCommonSchemaRefResponse getUmodelCommonSchemaRefWithOptions(String workspace, GetUmodelCommonSchemaRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUmodelCommonSchemaRef"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/common-schema-ref"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUmodelCommonSchemaRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the referenced public Umodel schema.</p>
     * 
     * @param request GetUmodelCommonSchemaRefRequest
     * @return GetUmodelCommonSchemaRefResponse
     */
    public GetUmodelCommonSchemaRefResponse getUmodelCommonSchemaRef(String workspace, GetUmodelCommonSchemaRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getUmodelCommonSchemaRefWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the graph data associated with a Umodel.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves graph data associated with a Umodel.</p>
     * 
     * @param request GetUmodelDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUmodelDataResponse
     */
    public GetUmodelDataResponse getUmodelDataWithOptions(String workspace, GetUmodelDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.method)) {
            query.put("method", request.method);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("content", request.content);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUmodelData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/graph"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUmodelDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the graph data associated with a Umodel.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves graph data associated with a Umodel.</p>
     * 
     * @param request GetUmodelDataRequest
     * @return GetUmodelDataResponse
     */
    public GetUmodelDataResponse getUmodelData(String workspace, GetUmodelDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getUmodelDataWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a workspace.</p>
     * 
     * @param request GetWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkspaceResponse
     */
    public GetWorkspaceResponse getWorkspaceWithOptions(String workspaceName, GetWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkspace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a workspace.</p>
     * 
     * @param request GetWorkspaceRequest
     * @return GetWorkspaceResponse
     */
    public GetWorkspaceResponse getWorkspace(String workspaceName, GetWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getWorkspaceWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes the synthetic monitoring resources in a workspace.</p>
     * 
     * @param request InitializeSyntheticsResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitializeSyntheticsResourcesResponse
     */
    public InitializeSyntheticsResourcesResponse initializeSyntheticsResourcesWithOptions(InitializeSyntheticsResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceRegion)) {
            query.put("workspaceRegion", request.workspaceRegion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitializeSyntheticsResources"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/synthetics/initialization"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitializeSyntheticsResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes the synthetic monitoring resources in a workspace.</p>
     * 
     * @param request InitializeSyntheticsResourcesRequest
     * @return InitializeSyntheticsResourcesResponse
     */
    public InitializeSyntheticsResourcesResponse initializeSyntheticsResources(InitializeSyntheticsResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.initializeSyntheticsResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of integration configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the releases of an add-on.</p>
     * 
     * @param request ListAddonReleasesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAddonReleasesResponse
     */
    public ListAddonReleasesResponse listAddonReleasesWithOptions(String policyId, ListAddonReleasesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            query.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentAddonReleaseId)) {
            query.put("parentAddonReleaseId", request.parentAddonReleaseId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAddonReleases"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addon-releases"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAddonReleasesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of integration configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the releases of an add-on.</p>
     * 
     * @param request ListAddonReleasesRequest
     * @return ListAddonReleasesResponse
     */
    public ListAddonReleasesResponse listAddonReleases(String policyId, ListAddonReleasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAddonReleasesWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the grouped product list in the new Integration Center.</p>
     * 
     * @param request ListAddonsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAddonsResponse
     */
    public ListAddonsResponse listAddonsWithOptions(ListAddonsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiVersion)) {
            query.put("apiVersion", request.apiVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regexp)) {
            query.put("regexp", request.regexp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.search)) {
            query.put("search", request.search);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAddons"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/addons"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAddonsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the grouped product list in the new Integration Center.</p>
     * 
     * @param request ListAddonsRequest
     * @return ListAddonsResponse
     */
    public ListAddonsResponse listAddons(ListAddonsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAddonsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of aggregation task groups.</p>
     * 
     * @param tmpReq ListAggTaskGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAggTaskGroupsResponse
     */
    public ListAggTaskGroupsResponse listAggTaskGroupsWithOptions(String instanceId, ListAggTaskGroupsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAggTaskGroupsShrinkRequest request = new ListAggTaskGroupsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterAggTaskGroupIds)) {
            query.put("filterAggTaskGroupIds", request.filterAggTaskGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterAggTaskGroupNames)) {
            query.put("filterAggTaskGroupNames", request.filterAggTaskGroupNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetPrometheusId)) {
            query.put("targetPrometheusId", request.targetPrometheusId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAggTaskGroups"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAggTaskGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of aggregation task groups.</p>
     * 
     * @param request ListAggTaskGroupsRequest
     * @return ListAggTaskGroupsResponse
     */
    public ListAggTaskGroupsResponse listAggTaskGroups(String instanceId, ListAggTaskGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAggTaskGroupsWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for available AI Agent registration records for selection when you subscribe to events.</p>
     * 
     * @param request ListAiAgentRegistrationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiAgentRegistrationsResponse
     */
    public ListAiAgentRegistrationsResponse listAiAgentRegistrationsWithOptions(ListAiAgentRegistrationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiAgentRegistrations"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/agent/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiAgentRegistrationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for available AI Agent registration records for selection when you subscribe to events.</p>
     * 
     * @param request ListAiAgentRegistrationsRequest
     * @return ListAiAgentRegistrationsResponse
     */
    public ListAiAgentRegistrationsResponse listAiAgentRegistrations(ListAiAgentRegistrationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAiAgentRegistrationsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries alert action integrations.</p>
     * 
     * @param tmpReq ListAlertActionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertActionsResponse
     */
    public ListAlertActionsResponse listAlertActionsWithOptions(ListAlertActionsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertActionsShrinkRequest request = new ListAlertActionsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertActionIds)) {
            request.alertActionIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertActionIds, "alertActionIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertActionIdsShrink)) {
            query.put("alertActionIds", request.alertActionIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertActionName)) {
            query.put("alertActionName", request.alertActionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertActions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertActions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertActionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries alert action integrations.</p>
     * 
     * @param request ListAlertActionsRequest
     * @return ListAlertActionsResponse
     */
    public ListAlertActionsResponse listAlertActions(ListAlertActionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertActionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of integrations.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists integrations.</p>
     * 
     * @param request ListAlertEventIntegrationPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertEventIntegrationPoliciesResponse
     */
    public ListAlertEventIntegrationPoliciesResponse listAlertEventIntegrationPoliciesWithOptions(ListAlertEventIntegrationPoliciesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertEventIntegrationPolicyId)) {
            query.put("alertEventIntegrationPolicyId", request.alertEventIntegrationPolicyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertEventIntegrationPolicyName)) {
            query.put("alertEventIntegrationPolicyName", request.alertEventIntegrationPolicyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertEventIntegrationPolicies"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertEventIntegrationPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of integrations.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists integrations.</p>
     * 
     * @param request ListAlertEventIntegrationPoliciesRequest
     * @return ListAlertEventIntegrationPoliciesResponse
     */
    public ListAlertEventIntegrationPoliciesResponse listAlertEventIntegrationPolicies(ListAlertEventIntegrationPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertEventIntegrationPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query by paging to retrieve the monitoring alert history records in CloudMonitor 2.0. You can filter the records by multiple dimensions such as alert rule, alert status, alert level, alert object, workspace, time range, label, notification recipient, observed object type, and data source type. You can also use the structured filter parameter to implement more flexible combined queries.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query by paging to retrieve the monitoring alert history records in CloudMonitor 2.0.</p>
     * 
     * @param tmpReq ListAlertHistoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertHistoriesResponse
     */
    public ListAlertHistoriesResponse listAlertHistoriesWithOptions(ListAlertHistoriesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertHistoriesShrinkRequest request = new ListAlertHistoriesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelFilter)) {
            request.labelFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelFilter, "labelFilter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notificationFilter)) {
            request.notificationFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notificationFilter, "notificationFilter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertHistoryId)) {
            query.put("alertHistoryId", request.alertHistoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cmsNamespace)) {
            query.put("cmsNamespace", request.cmsNamespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cmsProductCategory)) {
            query.put("cmsProductCategory", request.cmsProductCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayNameKeyWord)) {
            query.put("displayNameKeyWord", request.displayNameKeyWord);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceKey)) {
            query.put("instanceKey", request.instanceKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilterShrink)) {
            query.put("labelFilter", request.labelFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latestLevel)) {
            query.put("latestLevel", request.latestLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxLevel)) {
            query.put("maxLevel", request.maxLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.migrationStatus)) {
            query.put("migrationStatus", request.migrationStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationFilterShrink)) {
            query.put("notificationFilter", request.notificationFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeRelationType)) {
            query.put("observeRelationType", request.observeRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceDomain)) {
            query.put("observeResourceDomain", request.observeResourceDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceGlobalScope)) {
            query.put("observeResourceGlobalScope", request.observeResourceGlobalScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeFrom)) {
            query.put("startTimeFrom", request.startTimeFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeTo)) {
            query.put("startTimeTo", request.startTimeTo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertHistories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertHistories"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertHistoriesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query by paging to retrieve the monitoring alert history records in CloudMonitor 2.0. You can filter the records by multiple dimensions such as alert rule, alert status, alert level, alert object, workspace, time range, label, notification recipient, observed object type, and data source type. You can also use the structured filter parameter to implement more flexible combined queries.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query by paging to retrieve the monitoring alert history records in CloudMonitor 2.0.</p>
     * 
     * @param request ListAlertHistoriesRequest
     * @return ListAlertHistoriesResponse
     */
    public ListAlertHistoriesResponse listAlertHistories(ListAlertHistoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertHistoriesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the alert metric groups in CloudMonitor 2.0.</p>
     * 
     * @param request ListAlertMetricGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertMetricGroupsResponse
     */
    public ListAlertMetricGroupsResponse listAlertMetricGroupsWithOptions(ListAlertMetricGroupsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertMetricGroupId)) {
            query.put("alertMetricGroupId", request.alertMetricGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertMetricGroupIdPrefix)) {
            query.put("alertMetricGroupIdPrefix", request.alertMetricGroupIdPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceType)) {
            query.put("datasourceType", request.datasourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDetails)) {
            query.put("includeDetails", request.includeDetails);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertMetricGroups"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertMetricGroups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertMetricGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the alert metric groups in CloudMonitor 2.0.</p>
     * 
     * @param request ListAlertMetricGroupsRequest
     * @return ListAlertMetricGroupsResponse
     */
    public ListAlertMetricGroupsResponse listAlertMetricGroups(ListAlertMetricGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertMetricGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of alert metrics for CloudMonitor 2.0.</p>
     * 
     * @param request ListAlertMetricsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertMetricsResponse
     */
    public ListAlertMetricsResponse listAlertMetricsWithOptions(ListAlertMetricsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertMetricId)) {
            query.put("alertMetricId", request.alertMetricId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            query.put("group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDetails)) {
            query.put("includeDetails", request.includeDetails);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertMetrics"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertMetrics"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertMetricsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of alert metrics for CloudMonitor 2.0.</p>
     * 
     * @param request ListAlertMetricsRequest
     * @return ListAlertMetricsResponse
     */
    public ListAlertMetricsResponse listAlertMetrics(ListAlertMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertMetricsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries notification templates.</p>
     * 
     * @param tmpReq ListAlertNotifyTemplatesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertNotifyTemplatesResponse
     */
    public ListAlertNotifyTemplatesResponse listAlertNotifyTemplatesWithOptions(ListAlertNotifyTemplatesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertNotifyTemplatesShrinkRequest request = new ListAlertNotifyTemplatesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.alertNotifyTemplateIds)) {
            request.alertNotifyTemplateIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.alertNotifyTemplateIds, "alertNotifyTemplateIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateIdsShrink)) {
            query.put("alertNotifyTemplateIds", request.alertNotifyTemplateIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateName)) {
            query.put("alertNotifyTemplateName", request.alertNotifyTemplateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.programLang)) {
            query.put("programLang", request.programLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertNotifyTemplates"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertNotifyTemplate"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertNotifyTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries notification templates.</p>
     * 
     * @param request ListAlertNotifyTemplatesRequest
     * @return ListAlertNotifyTemplatesResponse
     */
    public ListAlertNotifyTemplatesResponse listAlertNotifyTemplates(ListAlertNotifyTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertNotifyTemplatesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the list of alert robots under the current account. Alert robots act as webhook receivers for alert notifications and support types such as DingTalk, DingTalk Cool App, Lark, Slack, and WeChat. You can filter the results by robot ID, name, type, and workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries alert robots.</p>
     * 
     * @param tmpReq ListAlertRobotsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertRobotsResponse
     */
    public ListAlertRobotsResponse listAlertRobotsWithOptions(ListAlertRobotsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertRobotsShrinkRequest request = new ListAlertRobotsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.robotIds)) {
            request.robotIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.robotIds, "robotIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.types)) {
            request.typesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.types, "types", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.robotIdsShrink)) {
            query.put("robotIds", request.robotIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typesShrink)) {
            query.put("types", request.typesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertRobots"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/robots"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertRobotsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the list of alert robots under the current account. Alert robots act as webhook receivers for alert notifications and support types such as DingTalk, DingTalk Cool App, Lark, Slack, and WeChat. You can filter the results by robot ID, name, type, and workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries alert robots.</p>
     * 
     * @param request ListAlertRobotsRequest
     * @return ListAlertRobotsResponse
     */
    public ListAlertRobotsResponse listAlertRobots(ListAlertRobotsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertRobotsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of alert rule templates.</p>
     * 
     * @param request ListAlertRuleTemplatesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertRuleTemplatesResponse
     */
    public ListAlertRuleTemplatesResponse listAlertRuleTemplatesWithOptions(ListAlertRuleTemplatesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleTemplateId)) {
            query.put("alertRuleTemplateId", request.alertRuleTemplateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDetails)) {
            query.put("includeDetails", request.includeDetails);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertRuleTemplates"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRuleTemplates"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertRuleTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of alert rule templates.</p>
     * 
     * @param request ListAlertRuleTemplatesRequest
     * @return ListAlertRuleTemplatesResponse
     */
    public ListAlertRuleTemplatesResponse listAlertRuleTemplates(ListAlertRuleTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertRuleTemplatesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询云监控2.0告警规则</p>
     * 
     * @param tmpReq ListAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertRulesResponse
     */
    public ListAlertRulesResponse listAlertRulesWithOptions(ListAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertRulesShrinkRequest request = new ListAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelFilter)) {
            request.labelFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelFilter, "labelFilter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notificationFilter)) {
            request.notificationFilterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notificationFilter, "notificationFilter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasourceType)) {
            query.put("datasourceType", request.datasourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayNameKeyWord)) {
            query.put("displayNameKeyWord", request.displayNameKeyWord);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            query.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilterShrink)) {
            query.put("labelFilter", request.labelFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationFilterShrink)) {
            query.put("notificationFilter", request.notificationFilterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyStrategyId)) {
            query.put("notifyStrategyId", request.notifyStrategyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceGlobalScope)) {
            query.put("observeResourceGlobalScope", request.observeResourceGlobalScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceInstanceId)) {
            query.put("observeResourceInstanceId", request.observeResourceInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.observeResourceType)) {
            query.put("observeResourceType", request.observeResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severityLevels)) {
            query.put("severityLevels", request.severityLevels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询云监控2.0告警规则</p>
     * 
     * @param request ListAlertRulesRequest
     * @return ListAlertRulesResponse
     */
    public ListAlertRulesResponse listAlertRules(ListAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries webhooks.</p>
     * 
     * @param tmpReq ListAlertWebhooksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertWebhooksResponse
     */
    public ListAlertWebhooksResponse listAlertWebhooksWithOptions(ListAlertWebhooksRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAlertWebhooksShrinkRequest request = new ListAlertWebhooksShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.webhookIds)) {
            request.webhookIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.webhookIds, "webhookIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webhookIdsShrink)) {
            query.put("webhookIds", request.webhookIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertWebhooks"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/webhooks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertWebhooksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries webhooks.</p>
     * 
     * @param request ListAlertWebhooksRequest
     * @return ListAlertWebhooksResponse
     */
    public ListAlertWebhooksResponse listAlertWebhooks(ListAlertWebhooksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAlertWebhooksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the artifacts of a specified digital worker.</p>
     * 
     * @param request ListArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifactsWithOptions(String name, ListArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.artifactPath)) {
            query.put("artifactPath", request.artifactPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListArtifacts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListArtifactsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the artifacts of a specified digital worker.</p>
     * 
     * @param request ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifacts(String name, ListArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listArtifactsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of business links.</p>
     * 
     * @param request ListBizTracesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBizTracesResponse
     */
    public ListBizTracesResponse listBizTracesWithOptions(ListBizTracesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBizTraces"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/bizTraces"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBizTracesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of business links.</p>
     * 
     * @param request ListBizTracesRequest
     * @return ListBizTracesResponse
     */
    public ListBizTracesResponse listBizTraces(ListBizTracesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listBizTracesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries contact groups.</p>
     * 
     * @param tmpReq ListContactGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContactGroupsResponse
     */
    public ListContactGroupsResponse listContactGroupsWithOptions(ListContactGroupsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListContactGroupsShrinkRequest request = new ListContactGroupsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.contactGroupIds)) {
            request.contactGroupIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.contactGroupIds, "contactGroupIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactGroupIdsShrink)) {
            query.put("contactGroupIds", request.contactGroupIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListContactGroups"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contactGroups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContactGroupsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries contact groups.</p>
     * 
     * @param request ListContactGroupsRequest
     * @return ListContactGroupsResponse
     */
    public ListContactGroupsResponse listContactGroups(ListContactGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContactGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating the alert contact group <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the alert contacts.</p>
     * 
     * @param tmpReq ListContactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContactsResponse
     */
    public ListContactsResponse listContactsWithOptions(ListContactsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListContactsShrinkRequest request = new ListContactsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.contactIds)) {
            request.contactIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.contactIds, "contactIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactIdsShrink)) {
            query.put("contactIds", request.contactIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            query.put("email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("groupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            query.put("phone", request.phone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryUngroupedContacts)) {
            query.put("queryUngroupedContacts", request.queryUngroupedContacts);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListContacts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contact"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating the alert contact group <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the alert contacts.</p>
     * 
     * @param request ListContactsRequest
     * @return ListContactsResponse
     */
    public ListContactsResponse listContacts(ListContactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContactsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 再通过 ListContextStores 查询上下文库，或通过 CreateContextStore 创建上下文库，使用实际的 workspace 和 contextStoreName 查询其 API Key。</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of API keys.</p>
     * 
     * @param request ListContextStoreAPIKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContextStoreAPIKeysResponse
     */
    public ListContextStoreAPIKeysResponse listContextStoreAPIKeysWithOptions(String workspace, String contextStoreName, ListContextStoreAPIKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListContextStoreAPIKeys"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/apikey"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContextStoreAPIKeysResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 再通过 ListContextStores 查询上下文库，或通过 CreateContextStore 创建上下文库，使用实际的 workspace 和 contextStoreName 查询其 API Key。</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of API keys.</p>
     * 
     * @param request ListContextStoreAPIKeysRequest
     * @return ListContextStoreAPIKeysResponse
     */
    public ListContextStoreAPIKeysResponse listContextStoreAPIKeys(String workspace, String contextStoreName, ListContextStoreAPIKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContextStoreAPIKeysWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of context stores.</p>
     * 
     * @param request ListContextStoresRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListContextStoresResponse
     */
    public ListContextStoresResponse listContextStoresWithOptions(String workspace, ListContextStoresRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contextStoreName)) {
            query.put("contextStoreName", request.contextStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            query.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListContextStores"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListContextStoresResponse());
    }

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of context stores.</p>
     * 
     * @param request ListContextStoresRequest
     * @return ListContextStoresResponse
     */
    public ListContextStoresResponse listContextStores(String workspace, ListContextStoresRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listContextStoresWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the most recent raw events reported by users.</p>
     * 
     * @param request ListCustomRawEventTopNRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCustomRawEventTopNResponse
     */
    public ListCustomRawEventTopNResponse listCustomRawEventTopNWithOptions(String enqueueId, ListCustomRawEventTopNRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCustomRawEventTopN"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/enqueue/" + com.aliyun.openapiutil.Client.getEncodeParam(enqueueId) + "/topn"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCustomRawEventTopNResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the most recent raw events reported by users.</p>
     * 
     * @param request ListCustomRawEventTopNRequest
     * @return ListCustomRawEventTopNResponse
     */
    public ListCustomRawEventTopNResponse listCustomRawEventTopN(String enqueueId, ListCustomRawEventTopNRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listCustomRawEventTopNWithOptions(enqueueId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries data pipelines in a specified workspace by using paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of data pipelines.</p>
     * 
     * @param request ListDataPipelinesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataPipelinesResponse
     */
    public ListDataPipelinesResponse listDataPipelinesWithOptions(String workspace, ListDataPipelinesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataPipelines"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataPipelinesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries data pipelines in a specified workspace by using paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of data pipelines.</p>
     * 
     * @param request ListDataPipelinesRequest
     * @return ListDataPipelinesResponse
     */
    public ListDataPipelinesResponse listDataPipelines(String workspace, ListDataPipelinesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDataPipelinesWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists datasets.</p>
     * 
     * @param request ListDatasetsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasetsWithOptions(String workspace, ListDatasetsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("datasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDatasets"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatasetsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists datasets.</p>
     * 
     * @param request ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasets(String workspace, ListDatasetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDatasetsWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of data delivery tasks.</p>
     * 
     * @param tmpReq ListDeliveryTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDeliveryTasksResponse
     */
    public ListDeliveryTasksResponse listDeliveryTasksWithOptions(ListDeliveryTasksRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListDeliveryTasksShrinkRequest request = new ListDeliveryTasksShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyWords)) {
            query.put("keyWords", request.keyWords);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDeliveryTasks"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/delivery-tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDeliveryTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of data delivery tasks.</p>
     * 
     * @param request ListDeliveryTasksRequest
     * @return ListDeliveryTasksResponse
     */
    public ListDeliveryTasksResponse listDeliveryTasks(ListDeliveryTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDeliveryTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists historical skill versions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the skill versions.</p>
     * 
     * @param request ListDigitalEmployeeSkillVersionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    public ListDigitalEmployeeSkillVersionsResponse listDigitalEmployeeSkillVersionsWithOptions(String name, String skillName, ListDigitalEmployeeSkillVersionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDigitalEmployeeSkillVersions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + "/versions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDigitalEmployeeSkillVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists historical skill versions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the skill versions.</p>
     * 
     * @param request ListDigitalEmployeeSkillVersionsRequest
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    public ListDigitalEmployeeSkillVersionsResponse listDigitalEmployeeSkillVersions(String name, String skillName, ListDigitalEmployeeSkillVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDigitalEmployeeSkillVersionsWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skills.</p>
     * 
     * @param request ListDigitalEmployeeSkillsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDigitalEmployeeSkillsResponse
     */
    public ListDigitalEmployeeSkillsResponse listDigitalEmployeeSkillsWithOptions(String name, ListDigitalEmployeeSkillsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            query.put("skillName", request.skillName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDigitalEmployeeSkills"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skills"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDigitalEmployeeSkillsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists skills.</p>
     * 
     * @param request ListDigitalEmployeeSkillsRequest
     * @return ListDigitalEmployeeSkillsResponse
     */
    public ListDigitalEmployeeSkillsResponse listDigitalEmployeeSkills(String name, ListDigitalEmployeeSkillsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDigitalEmployeeSkillsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query of alert upgrade policies in a specified workspace. Supports paging and filtering by policy name, policy ID, and enabling status.</p>
     * 
     * @param request ListEscalationPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEscalationPoliciesResponse
     */
    public ListEscalationPoliciesResponse listEscalationPoliciesWithOptions(ListEscalationPoliciesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("uuid", request.uuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEscalationPolicies"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/escalationPolicies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEscalationPoliciesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query of alert upgrade policies in a specified workspace. Supports paging and filtering by policy name, policy ID, and enabling status.</p>
     * 
     * @param request ListEscalationPoliciesRequest
     * @return ListEscalationPoliciesResponse
     */
    public ListEscalationPoliciesResponse listEscalationPolicies(ListEscalationPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEscalationPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of event tag cache keys.</p>
     * 
     * @param request ListEventLabelCacheKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEventLabelCacheKeysResponse
     */
    public ListEventLabelCacheKeysResponse listEventLabelCacheKeysWithOptions(ListEventLabelCacheKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEventLabelCacheKeys"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/label/keys"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEventLabelCacheKeysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of event tag cache keys.</p>
     * 
     * @param request ListEventLabelCacheKeysRequest
     * @return ListEventLabelCacheKeysResponse
     */
    public ListEventLabelCacheKeysResponse listEventLabelCacheKeys(ListEventLabelCacheKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEventLabelCacheKeysWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of cached event tag values.</p>
     * 
     * @param request ListEventLabelCacheValuesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEventLabelCacheValuesResponse
     */
    public ListEventLabelCacheValuesResponse listEventLabelCacheValuesWithOptions(ListEventLabelCacheValuesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            query.put("value", request.value);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEventLabelCacheValues"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/label/values"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEventLabelCacheValuesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of cached event tag values.</p>
     * 
     * @param request ListEventLabelCacheValuesRequest
     * @return ListEventLabelCacheValuesResponse
     */
    public ListEventLabelCacheValuesResponse listEventLabelCacheValues(ListEventLabelCacheValuesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEventLabelCacheValuesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Returns the lists of keys for all field types (label, annotation, and resource.tag) at once, grouped by type. This is suitable for loading all autocomplete options on the frontend.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries event metadata cache keys, grouped by label, annotation, and resource tag. The number of keys returned per group is limited by maxResults.</p>
     * 
     * @param request ListEventMetaCacheAllKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEventMetaCacheAllKeysResponse
     */
    public ListEventMetaCacheAllKeysResponse listEventMetaCacheAllKeysWithOptions(ListEventMetaCacheAllKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEventMetaCacheAllKeys"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/eventMetaCacheAllKeys"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEventMetaCacheAllKeysResponse());
    }

    /**
     * <b>description</b> :
     * <p>Returns the lists of keys for all field types (label, annotation, and resource.tag) at once, grouped by type. This is suitable for loading all autocomplete options on the frontend.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries event metadata cache keys, grouped by label, annotation, and resource tag. The number of keys returned per group is limited by maxResults.</p>
     * 
     * @param request ListEventMetaCacheAllKeysRequest
     * @return ListEventMetaCacheAllKeysResponse
     */
    public ListEventMetaCacheAllKeysResponse listEventMetaCacheAllKeys(ListEventMetaCacheAllKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEventMetaCacheAllKeysWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the values for a specified key in user event metadata by field type and key, with support for pagination and fuzzy search.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the values in the event metadata cache by field type and key name, with support for pagination and fuzzy search.</p>
     * 
     * @param request ListEventMetaCacheValuesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEventMetaCacheValuesResponse
     */
    public ListEventMetaCacheValuesResponse listEventMetaCacheValuesWithOptions(ListEventMetaCacheValuesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fieldType)) {
            query.put("fieldType", request.fieldType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEventMetaCacheValues"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/eventMetaCacheValue"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEventMetaCacheValuesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the values for a specified key in user event metadata by field type and key, with support for pagination and fuzzy search.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the values in the event metadata cache by field type and key name, with support for pagination and fuzzy search.</p>
     * 
     * @param request ListEventMetaCacheValuesRequest
     * @return ListEventMetaCacheValuesResponse
     */
    public ListEventMetaCacheValuesResponse listEventMetaCacheValues(ListEventMetaCacheValuesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEventMetaCacheValuesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the events associated with a specified incident.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the events associated with an incident.</p>
     * 
     * @param request ListIncidentEventsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentEventsResponse
     */
    public ListIncidentEventsResponse listIncidentEventsWithOptions(ListIncidentEventsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.arrayIndex)) {
            query.put("arrayIndex", request.arrayIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dimension)) {
            query.put("dimension", request.dimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupBy)) {
            query.put("groupBy", request.groupBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incidentUuid)) {
            query.put("incidentUuid", request.incidentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            query.put("labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceDomain)) {
            query.put("resourceDomain", request.resourceDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceEntityId)) {
            query.put("resourceEntityId", request.resourceEntityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceEntityType)) {
            query.put("resourceEntityType", request.resourceEntityType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceProps)) {
            query.put("resourceProps", request.resourceProps);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTags)) {
            query.put("resourceTags", request.resourceTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severity)) {
            query.put("severity", request.severity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textIndex)) {
            query.put("textIndex", request.textIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentEvents"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident/event"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentEventsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the events associated with a specified incident.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the events associated with an incident.</p>
     * 
     * @param request ListIncidentEventsRequest
     * @return ListIncidentEventsResponse
     */
    public ListIncidentEventsResponse listIncidentEvents(ListIncidentEventsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIncidentEventsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the timeline of a specified incident. If no time range is specified, the timeline of the last 30 days is queried by default.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the timeline of a specified incident.</p>
     * 
     * @param request ListIncidentTimelinesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentTimelinesResponse
     */
    public ListIncidentTimelinesResponse listIncidentTimelinesWithOptions(ListIncidentTimelinesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.changeType)) {
            query.put("changeType", request.changeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incidentUuid)) {
            query.put("incidentUuid", request.incidentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operator)) {
            query.put("operator", request.operator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidentTimelines"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident/timeline"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentTimelinesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the timeline of a specified incident. If no time range is specified, the timeline of the last 30 days is queried by default.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the timeline of a specified incident.</p>
     * 
     * @param request ListIncidentTimelinesRequest
     * @return ListIncidentTimelinesResponse
     */
    public ListIncidentTimelinesResponse listIncidentTimelines(ListIncidentTimelinesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIncidentTimelinesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of incidents.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of incidents.</p>
     * 
     * @param request ListIncidentsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIncidentsResponse
     */
    public ListIncidentsResponse listIncidentsWithOptions(ListIncidentsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.arrayIndex)) {
            query.put("arrayIndex", request.arrayIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operator)) {
            query.put("operator", request.operator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.owner)) {
            query.put("owner", request.owner);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.participant)) {
            query.put("participant", request.participant);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planId)) {
            query.put("planId", request.planId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relatedIncidentUuid)) {
            query.put("relatedIncidentUuid", request.relatedIncidentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceDomain)) {
            query.put("resourceDomain", request.resourceDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceEntityId)) {
            query.put("resourceEntityId", request.resourceEntityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceEntityType)) {
            query.put("resourceEntityType", request.resourceEntityType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceProps)) {
            query.put("resourceProps", request.resourceProps);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTags)) {
            query.put("resourceTags", request.resourceTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rootCauseCategory)) {
            query.put("rootCauseCategory", request.rootCauseCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severity)) {
            query.put("severity", request.severity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solution)) {
            query.put("solution", request.solution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("state", request.state);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            query.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textIndex)) {
            query.put("textIndex", request.textIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIncidents"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIncidentsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of incidents.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of incidents.</p>
     * 
     * @param request ListIncidentsRequest
     * @return ListIncidentsResponse
     */
    public ListIncidentsResponse listIncidents(ListIncidentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIncidentsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of integrations.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of integration center policies.</p>
     * 
     * @param tmpReq ListIntegrationPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPoliciesResponse
     */
    public ListIntegrationPoliciesResponse listIntegrationPoliciesWithOptions(ListIntegrationPoliciesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListIntegrationPoliciesShrinkRequest request = new ListIntegrationPoliciesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            query.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bindResourceId)) {
            query.put("bindResourceId", request.bindResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityGroupIds)) {
            query.put("entityGroupIds", request.entityGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterRegionIds)) {
            query.put("filterRegionIds", request.filterRegionIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("policyId", request.policyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyName)) {
            query.put("policyName", request.policyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyType)) {
            query.put("policyType", request.policyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstanceId)) {
            query.put("prometheusInstanceId", request.prometheusInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicies"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of integrations.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of integration center policies.</p>
     * 
     * @param request ListIntegrationPoliciesRequest
     * @return ListIntegrationPoliciesResponse
     */
    public ListIntegrationPoliciesResponse listIntegrationPolicies(ListIntegrationPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of add-ons installed for the current policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of add-ons installed for the current policy.</p>
     * 
     * @param request ListIntegrationPolicyAddonsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyAddonsResponse
     */
    public ListIntegrationPolicyAddonsResponse listIntegrationPolicyAddonsWithOptions(String policyId, ListIntegrationPolicyAddonsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyAddons"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addons"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyAddonsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of add-ons installed for the current policy.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of add-ons installed for the current policy.</p>
     * 
     * @param request ListIntegrationPolicyAddonsRequest
     * @return ListIntegrationPolicyAddonsResponse
     */
    public ListIntegrationPolicyAddonsResponse listIntegrationPolicyAddons(String policyId, ListIntegrationPolicyAddonsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyAddonsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the collector information of an Access Center policy.</p>
     * 
     * @param request ListIntegrationPolicyCollectorsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyCollectorsResponse
     */
    public ListIntegrationPolicyCollectorsResponse listIntegrationPolicyCollectorsWithOptions(String policyId, ListIntegrationPolicyCollectorsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonReleaseName)) {
            query.put("addonReleaseName", request.addonReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.collectorType)) {
            query.put("collectorType", request.collectorType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyCollectors"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/collectors"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyCollectorsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the collector information of an Access Center policy.</p>
     * 
     * @param request ListIntegrationPolicyCollectorsRequest
     * @return ListIntegrationPolicyCollectorsResponse
     */
    public ListIntegrationPolicyCollectorsResponse listIntegrationPolicyCollectors(String policyId, ListIntegrationPolicyCollectorsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyCollectorsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the custom service discovery rules for an integration center policy.</p>
     * 
     * @param request ListIntegrationPolicyCustomScrapeJobRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyCustomScrapeJobRulesResponse
     */
    public ListIntegrationPolicyCustomScrapeJobRulesResponse listIntegrationPolicyCustomScrapeJobRulesWithOptions(String policyId, ListIntegrationPolicyCustomScrapeJobRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonReleaseName)) {
            query.put("addonReleaseName", request.addonReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.collectorReleaseName)) {
            query.put("collectorReleaseName", request.collectorReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptYaml)) {
            query.put("encryptYaml", request.encryptYaml);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyCustomScrapeJobRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/custom-scrape-job-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyCustomScrapeJobRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the custom service discovery rules for an integration center policy.</p>
     * 
     * @param request ListIntegrationPolicyCustomScrapeJobRulesRequest
     * @return ListIntegrationPolicyCustomScrapeJobRulesResponse
     */
    public ListIntegrationPolicyCustomScrapeJobRulesResponse listIntegrationPolicyCustomScrapeJobRules(String policyId, ListIntegrationPolicyCustomScrapeJobRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyCustomScrapeJobRulesWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the alert template list. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of dashboards.</p>
     * 
     * @param request ListIntegrationPolicyDashboardsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyDashboardsResponse
     */
    public ListIntegrationPolicyDashboardsResponse listIntegrationPolicyDashboardsWithOptions(String policyId, ListIntegrationPolicyDashboardsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            query.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            query.put("scene", request.scene);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyDashboards"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/dashboards"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyDashboardsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the alert template list. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of dashboards.</p>
     * 
     * @param request ListIntegrationPolicyDashboardsRequest
     * @return ListIntegrationPolicyDashboardsResponse
     */
    public ListIntegrationPolicyDashboardsResponse listIntegrationPolicyDashboards(String policyId, ListIntegrationPolicyDashboardsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyDashboardsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying alert templates. The response indicates that the alert template list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the PodMonitor resources of an Integration Center policy.</p>
     * 
     * @param request ListIntegrationPolicyPodMonitorsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyPodMonitorsResponse
     */
    public ListIntegrationPolicyPodMonitorsResponse listIntegrationPolicyPodMonitorsWithOptions(String policyId, ListIntegrationPolicyPodMonitorsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonReleaseName)) {
            query.put("addonReleaseName", request.addonReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.collectorReleaseName)) {
            query.put("collectorReleaseName", request.collectorReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptYaml)) {
            query.put("encryptYaml", request.encryptYaml);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyPodMonitors"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/pod-monitors"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyPodMonitorsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying alert templates. The response indicates that the alert template list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the PodMonitor resources of an Integration Center policy.</p>
     * 
     * @param request ListIntegrationPolicyPodMonitorsRequest
     * @return ListIntegrationPolicyPodMonitorsResponse
     */
    public ListIntegrationPolicyPodMonitorsResponse listIntegrationPolicyPodMonitors(String policyId, ListIntegrationPolicyPodMonitorsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyPodMonitorsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the resource information of the access center policy.</p>
     * 
     * @param tmpReq ListIntegrationPolicyResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyResourcesResponse
     */
    public ListIntegrationPolicyResourcesResponse listIntegrationPolicyResourcesWithOptions(String policyId, ListIntegrationPolicyResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListIntegrationPolicyResourcesShrinkRequest request = new ListIntegrationPolicyResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.labelSelectors)) {
            request.labelSelectorsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.labelSelectors, "labelSelectors", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            query.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelSelectorsShrink)) {
            query.put("labelSelectors", request.labelSelectorsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyResources"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/resources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the resource information of the access center policy.</p>
     * 
     * @param request ListIntegrationPolicyResourcesRequest
     * @return ListIntegrationPolicyResourcesResponse
     */
    public ListIntegrationPolicyResourcesResponse listIntegrationPolicyResources(String policyId, ListIntegrationPolicyResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyResourcesWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the ServiceMonitor information of an Integration Center policy.</p>
     * 
     * @param request ListIntegrationPolicyServiceMonitorsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyServiceMonitorsResponse
     */
    public ListIntegrationPolicyServiceMonitorsResponse listIntegrationPolicyServiceMonitorsWithOptions(String policyId, ListIntegrationPolicyServiceMonitorsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonReleaseName)) {
            query.put("addonReleaseName", request.addonReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.collectorReleaseName)) {
            query.put("collectorReleaseName", request.collectorReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptYaml)) {
            query.put("encryptYaml", request.encryptYaml);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyServiceMonitors"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/service-monitors"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyServiceMonitorsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the ServiceMonitor information of an Integration Center policy.</p>
     * 
     * @param request ListIntegrationPolicyServiceMonitorsRequest
     * @return ListIntegrationPolicyServiceMonitorsResponse
     */
    public ListIntegrationPolicyServiceMonitorsResponse listIntegrationPolicyServiceMonitors(String policyId, ListIntegrationPolicyServiceMonitorsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyServiceMonitorsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>During the effective period of the policy, no notifications are sent for any alerts that occur in the application group. This topic provides an example of creating a pause alert notification policy named <code>PauseNotify</code> for the application group <code>7301****</code>. The application group will pause alerts from <code>1622949300000</code> to <code>1623208500000</code> (UTC+8 <code>2021-06-06 11:15:00</code> to <code>2021-06-09 11:15:00</code>).</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the storage requirement information of the integration center policy.</p>
     * 
     * @param request ListIntegrationPolicyStorageRequirementsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIntegrationPolicyStorageRequirementsResponse
     */
    public ListIntegrationPolicyStorageRequirementsResponse listIntegrationPolicyStorageRequirementsWithOptions(String policyId, ListIntegrationPolicyStorageRequirementsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonName)) {
            query.put("addonName", request.addonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.addonReleaseName)) {
            query.put("addonReleaseName", request.addonReleaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageType)) {
            query.put("storageType", request.storageType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIntegrationPolicyStorageRequirements"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/storage-requirements"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIntegrationPolicyStorageRequirementsResponse());
    }

    /**
     * <b>description</b> :
     * <p>During the effective period of the policy, no notifications are sent for any alerts that occur in the application group. This topic provides an example of creating a pause alert notification policy named <code>PauseNotify</code> for the application group <code>7301****</code>. The application group will pause alerts from <code>1622949300000</code> to <code>1623208500000</code> (UTC+8 <code>2021-06-06 11:15:00</code> to <code>2021-06-09 11:15:00</code>).</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the storage requirement information of the integration center policy.</p>
     * 
     * @param request ListIntegrationPolicyStorageRequirementsRequest
     * @return ListIntegrationPolicyStorageRequirementsResponse
     */
    public ListIntegrationPolicyStorageRequirementsResponse listIntegrationPolicyStorageRequirements(String policyId, ListIntegrationPolicyStorageRequirementsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIntegrationPolicyStorageRequirementsWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of silence policies in a specified workspace. Supports fuzzy matching by policy name, exact matching by policy ID, and filtering by enabled status. Also supports sorting by creation time, update time, or enabled status. Returns an empty list normally if no matching item is found. List items do not include workspaceFilterSetting.
     * When the number of returned items reaches maxResults, the response may contain a non-empty nextToken. A non-empty nextToken only indicates that you can continue to query, but does not guarantee that the next page contains data. An empty nextToken indicates the end of paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of silence policies.</p>
     * 
     * @param request ListMaintainWindowsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMaintainWindowsResponse
     */
    public ListMaintainWindowsResponse listMaintainWindowsWithOptions(ListMaintainWindowsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maintainWindowId)) {
            query.put("maintainWindowId", request.maintainWindowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maintainWindowName)) {
            query.put("maintainWindowName", request.maintainWindowName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMaintainWindows"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMaintainWindowsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of silence policies in a specified workspace. Supports fuzzy matching by policy name, exact matching by policy ID, and filtering by enabled status. Also supports sorting by creation time, update time, or enabled status. Returns an empty list normally if no matching item is found. List items do not include workspaceFilterSetting.
     * When the number of returned items reaches maxResults, the response may contain a non-empty nextToken. A non-empty nextToken only indicates that you can continue to query, but does not guarantee that the next page contains data. An empty nextToken indicates the end of paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of silence policies.</p>
     * 
     * @param request ListMaintainWindowsRequest
     * @return ListMaintainWindowsResponse
     */
    public ListMaintainWindowsResponse listMaintainWindows(ListMaintainWindowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMaintainWindowsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to retrieve the available Collector versions, recommendation marks, initial YAML examples, and supported components in the current region. Paging is supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the available Collector versions, recommendation marks, initial YAML examples, and supported components in the current region. Paging is supported.</p>
     * 
     * @param request ListManagedCollectorRuntimeVersionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListManagedCollectorRuntimeVersionsResponse
     */
    public ListManagedCollectorRuntimeVersionsResponse listManagedCollectorRuntimeVersionsWithOptions(String workspace, ListManagedCollectorRuntimeVersionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListManagedCollectorRuntimeVersions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector/runtime/versions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListManagedCollectorRuntimeVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to retrieve the available Collector versions, recommendation marks, initial YAML examples, and supported components in the current region. Paging is supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the available Collector versions, recommendation marks, initial YAML examples, and supported components in the current region. Paging is supported.</p>
     * 
     * @param request ListManagedCollectorRuntimeVersionsRequest
     * @return ListManagedCollectorRuntimeVersionsResponse
     */
    public ListManagedCollectorRuntimeVersionsResponse listManagedCollectorRuntimeVersions(String workspace, ListManagedCollectorRuntimeVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listManagedCollectorRuntimeVersionsWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of managed Collector instances in a specified workspace. Supports paging and filtering by name, VPC, and status.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query of managed Collector instances in a specified workspace. Supports paging and filtering by name, VPC, and status.</p>
     * 
     * @param request ListManagedCollectorsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListManagedCollectorsResponse
     */
    public ListManagedCollectorsResponse listManagedCollectorsWithOptions(String workspace, ListManagedCollectorsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("vpcId", request.vpcId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListManagedCollectors"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListManagedCollectorsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of managed Collector instances in a specified workspace. Supports paging and filtering by name, VPC, and status.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query of managed Collector instances in a specified workspace. Supports paging and filtering by name, VPC, and status.</p>
     * 
     * @param request ListManagedCollectorsRequest
     * @return ListManagedCollectorsResponse
     */
    public ListManagedCollectorsResponse listManagedCollectors(String workspace, ListManagedCollectorsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listManagedCollectorsWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of memory stores.</p>
     * 
     * @param request ListMemoryStoresRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMemoryStoresResponse
     */
    public ListMemoryStoresResponse listMemoryStoresWithOptions(String workspace, ListMemoryStoresRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memoryStoreName)) {
            query.put("memoryStoreName", request.memoryStoreName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMemoryStores"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMemoryStoresResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of memory stores.</p>
     * 
     * @param request ListMemoryStoresRequest
     * @return ListMemoryStoresResponse
     */
    public ListMemoryStoresResponse listMemoryStores(String workspace, ListMemoryStoresRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMemoryStoresWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Executes a paged query for missions visible to the invoker, supporting paging and exact filtering by digital employee name.</p>
     * 
     * @param request ListMissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMissionsResponse
     */
    public ListMissionsResponse listMissionsWithOptions(ListMissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            query.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMissions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/missions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes a paged query for missions visible to the invoker, supporting paging and exact filtering by digital employee name.</p>
     * 
     * @param request ListMissionsRequest
     * @return ListMissionsResponse
     */
    public ListMissionsResponse listMissions(ListMissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMissionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries notification policies in a specified workspace by using paging and supports fuzzy filtering by name. The response contains a list of NotifyPolicySummary lightweight views.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists notification policies.</p>
     * 
     * @param request ListNotifyPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListNotifyPoliciesResponse
     */
    public ListNotifyPoliciesResponse listNotifyPoliciesWithOptions(ListNotifyPoliciesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderDesc)) {
            query.put("orderDesc", request.orderDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListNotifyPolicies"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListNotifyPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries notification policies in a specified workspace by using paging and supports fuzzy filtering by name. The response contains a list of NotifyPolicySummary lightweight views.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists notification policies.</p>
     * 
     * @param request ListNotifyPoliciesRequest
     * @return ListNotifyPoliciesResponse
     */
    public ListNotifyPoliciesResponse listNotifyPolicies(ListNotifyPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listNotifyPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the on-call personnel at a specified time.</p>
     * 
     * @param request ListOncallContactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOncallContactsResponse
     */
    public ListOncallContactsResponse listOncallContactsWithOptions(String oncallScheduleId, ListOncallContactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.timestamp)) {
            query.put("timestamp", request.timestamp);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOncallContacts"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedule/" + com.aliyun.openapiutil.Client.getEncodeParam(oncallScheduleId) + "/contacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOncallContactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the on-call personnel at a specified time.</p>
     * 
     * @param request ListOncallContactsRequest
     * @return ListOncallContactsResponse
     */
    public ListOncallContactsResponse listOncallContacts(String oncallScheduleId, ListOncallContactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOncallContactsWithOptions(oncallScheduleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries on-call schedules.</p>
     * 
     * @param tmpReq ListOncallSchedulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOncallSchedulesResponse
     */
    public ListOncallSchedulesResponse listOncallSchedulesWithOptions(ListOncallSchedulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListOncallSchedulesShrinkRequest request = new ListOncallSchedulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.oncallScheduleIds)) {
            request.oncallScheduleIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.oncallScheduleIds, "oncallScheduleIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleIdsShrink)) {
            query.put("oncallScheduleIds", request.oncallScheduleIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleName)) {
            query.put("oncallScheduleName", request.oncallScheduleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOncallSchedules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOncallSchedulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries on-call schedules.</p>
     * 
     * @param request ListOncallSchedulesRequest
     * @return ListOncallSchedulesResponse
     */
    public ListOncallSchedulesResponse listOncallSchedules(ListOncallSchedulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOncallSchedulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists pipelines.</p>
     * 
     * @param request ListPipelinesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPipelinesResponse
     */
    public ListPipelinesResponse listPipelinesWithOptions(String workspace, ListPipelinesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            query.put("pipelineName", request.pipelineName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPipelines"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/pipeline"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPipelinesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists pipelines.</p>
     * 
     * @param request ListPipelinesRequest
     * @return ListPipelinesResponse
     */
    public ListPipelinesResponse listPipelines(String workspace, ListPipelinesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPipelinesWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus clusters.</p>
     * 
     * @param tmpReq ListPrometheusClustersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusClustersResponse
     */
    public ListPrometheusClustersResponse listPrometheusClustersWithOptions(ListPrometheusClustersRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListPrometheusClustersShrinkRequest request = new ListPrometheusClustersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusClusterName)) {
            query.put("prometheusClusterName", request.prometheusClusterName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusClusters"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-clusters"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusClustersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus clusters.</p>
     * 
     * @param request ListPrometheusClustersRequest
     * @return ListPrometheusClustersResponse
     */
    public ListPrometheusClustersResponse listPrometheusClusters(ListPrometheusClustersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusClustersWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of dashboards for a Managed Service for Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of dashboards for a Managed Service for Prometheus instance.</p>
     * 
     * @param request ListPrometheusDashboardsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusDashboardsResponse
     */
    public ListPrometheusDashboardsResponse listPrometheusDashboardsWithOptions(String prometheusInstanceId, ListPrometheusDashboardsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusDashboards"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + "/dashboards"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusDashboardsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the list of dashboards for a Managed Service for Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of dashboards for a Managed Service for Prometheus instance.</p>
     * 
     * @param request ListPrometheusDashboardsRequest
     * @return ListPrometheusDashboardsResponse
     */
    public ListPrometheusDashboardsResponse listPrometheusDashboards(String prometheusInstanceId, ListPrometheusDashboardsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusDashboardsWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus instances.</p>
     * 
     * @param tmpReq ListPrometheusInstancesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusInstancesResponse
     */
    public ListPrometheusInstancesResponse listPrometheusInstancesWithOptions(ListPrometheusInstancesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListPrometheusInstancesShrinkRequest request = new ListPrometheusInstancesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterRegionIds)) {
            query.put("filterRegionIds", request.filterRegionIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstanceIds)) {
            query.put("prometheusInstanceIds", request.prometheusInstanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstanceName)) {
            query.put("prometheusInstanceName", request.prometheusInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusInstances"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusInstancesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus instances.</p>
     * 
     * @param request ListPrometheusInstancesRequest
     * @return ListPrometheusInstancesResponse
     */
    public ListPrometheusInstancesResponse listPrometheusInstances(ListPrometheusInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusInstancesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the top N metrics of a Prometheus instance.</p>
     * 
     * @param request ListPrometheusMetricsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusMetricsResponse
     */
    public ListPrometheusMetricsResponse listPrometheusMetricsWithOptions(String prometheusInstanceId, ListPrometheusMetricsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliyunLang)) {
            query.put("aliyunLang", request.aliyunLang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusMetrics"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + "/metrics"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusMetricsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the top N metrics of a Prometheus instance.</p>
     * 
     * @param request ListPrometheusMetricsRequest
     * @return ListPrometheusMetricsResponse
     */
    public ListPrometheusMetricsResponse listPrometheusMetrics(String prometheusInstanceId, ListPrometheusMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusMetricsWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * @param tmpReq ListPrometheusViewsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusViewsResponse
     */
    public ListPrometheusViewsResponse listPrometheusViewsWithOptions(ListPrometheusViewsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListPrometheusViewsShrinkRequest request = new ListPrometheusViewsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterRegionIds)) {
            query.put("filterRegionIds", request.filterRegionIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusViewIds)) {
            query.put("prometheusViewIds", request.prometheusViewIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusViewName)) {
            query.put("prometheusViewName", request.prometheusViewName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusViews"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-views"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusViewsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * @param request ListPrometheusViewsRequest
     * @return ListPrometheusViewsResponse
     */
    public ListPrometheusViewsResponse listPrometheusViews(ListPrometheusViewsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusViewsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves Prometheus virtual instances.</p>
     * 
     * @param request ListPrometheusVirtualInstancesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrometheusVirtualInstancesResponse
     */
    public ListPrometheusVirtualInstancesResponse listPrometheusVirtualInstancesWithOptions(ListPrometheusVirtualInstancesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenantId)) {
            query.put("tenantId", request.tenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrometheusVirtualInstances"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/virtual-instances"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrometheusVirtualInstancesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves Prometheus virtual instances.</p>
     * 
     * @param request ListPrometheusVirtualInstancesRequest
     * @return ListPrometheusVirtualInstancesResponse
     */
    public ListPrometheusVirtualInstancesResponse listPrometheusVirtualInstances(ListPrometheusVirtualInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrometheusVirtualInstancesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries root cause analysis (RCA) tasks in a specified workspace. Provide a task ID to query a single task. Pagination is supported when querying by incident ID, or by specifying both an alert rule ID and an alert flow ID.</p>
     * 
     * @param request ListRcaTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRcaTasksResponse
     */
    public ListRcaTasksResponse listRcaTasksWithOptions(ListRcaTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertRuleId)) {
            query.put("alertRuleId", request.alertRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incidentUuid)) {
            query.put("incidentUuid", request.incidentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("taskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transId)) {
            query.put("transId", request.transId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRcaTasks"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/rca/task/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRcaTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries root cause analysis (RCA) tasks in a specified workspace. Provide a task ID to query a single task. Pagination is supported when querying by incident ID, or by specifying both an alert rule ID and an alert flow ID.</p>
     * 
     * @param request ListRcaTasksRequest
     * @return ListRcaTasksResponse
     */
    public ListRcaTasksResponse listRcaTasks(ListRcaTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listRcaTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a paginated list of service association entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists service association entries.</p>
     * 
     * @param request ListServiceRecordsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServiceRecordsResponse
     */
    public ListServiceRecordsResponse listServiceRecordsWithOptions(String workspace, ListServiceRecordsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recordType)) {
            query.put("recordType", request.recordType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.search)) {
            query.put("search", request.search);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServiceRecords"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service-records"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServiceRecordsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a paginated list of service association entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists service association entries.</p>
     * 
     * @param request ListServiceRecordsRequest
     * @return ListServiceRecordsResponse
     */
    public ListServiceRecordsResponse listServiceRecords(String workspace, ListServiceRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listServiceRecordsWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists service tasks under an application by task type.</p>
     * <ul>
     * <li>type=heapdump: returns a list of heap dump tasks.</li>
     * <li>type=pprof: returns a list of pprof dumps (requires searchCondition).</li>
     * <li>type=live_debug_*: returns a list of corresponding LiveDebug tasks.
     * Supports pagination with nextToken and maxResults, and filtering with searchCondition.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Lists service tasks.</p>
     * 
     * @param request ListServiceTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServiceTaskResponse
     */
    public ListServiceTaskResponse listServiceTaskWithOptions(String workspace, String serviceId, ListServiceTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchCondition)) {
            query.put("searchCondition", request.searchCondition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServiceTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/serviceTask/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServiceTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists service tasks under an application by task type.</p>
     * <ul>
     * <li>type=heapdump: returns a list of heap dump tasks.</li>
     * <li>type=pprof: returns a list of pprof dumps (requires searchCondition).</li>
     * <li>type=live_debug_*: returns a list of corresponding LiveDebug tasks.
     * Supports pagination with nextToken and maxResults, and filtering with searchCondition.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Lists service tasks.</p>
     * 
     * @param request ListServiceTaskRequest
     * @return ListServiceTaskResponse
     */
    public ListServiceTaskResponse listServiceTask(String workspace, String serviceId, ListServiceTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listServiceTaskWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries application observability services in batches.</p>
     * 
     * @param tmpReq ListServicesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServicesResponse
     */
    public ListServicesResponse listServicesWithOptions(String workspace, ListServicesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListServicesShrinkRequest request = new ListServicesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceName)) {
            query.put("serviceName", request.serviceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceType)) {
            query.put("serviceType", request.serviceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServices"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/services"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServicesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries application observability services in batches.</p>
     * 
     * @param request ListServicesRequest
     * @return ListServicesResponse
     */
    public ListServicesResponse listServices(String workspace, ListServicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listServicesWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the subscription and notification policies in a specified workspace by using paging.</p>
     * 
     * @param request ListSubscriptionAndNotifyStrategiesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSubscriptionAndNotifyStrategiesResponse
     */
    public ListSubscriptionAndNotifyStrategiesResponse listSubscriptionAndNotifyStrategiesWithOptions(ListSubscriptionAndNotifyStrategiesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderDesc)) {
            query.put("orderDesc", request.orderDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSubscriptionAndNotifyStrategies"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/strategy/subscription-and-notify/listV2"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSubscriptionAndNotifyStrategiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the subscription and notification policies in a specified workspace by using paging.</p>
     * 
     * @param request ListSubscriptionAndNotifyStrategiesRequest
     * @return ListSubscriptionAndNotifyStrategiesResponse
     */
    public ListSubscriptionAndNotifyStrategiesResponse listSubscriptionAndNotifyStrategies(ListSubscriptionAndNotifyStrategiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSubscriptionAndNotifyStrategiesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries subscriptions.</p>
     * 
     * @param request ListSubscriptionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSubscriptionsResponse
     */
    public ListSubscriptionsResponse listSubscriptionsWithOptions(ListSubscriptionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentUuid)) {
            query.put("agentUuid", request.agentUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyStrategyUuid)) {
            query.put("notifyStrategyUuid", request.notifyStrategyUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionId)) {
            query.put("subscriptionId", request.subscriptionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionName)) {
            query.put("subscriptionName", request.subscriptionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("subscriptionType", request.subscriptionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.unbound)) {
            query.put("unbound", request.unbound);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSubscriptions"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSubscriptionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries subscriptions.</p>
     * 
     * @param request ListSubscriptionsRequest
     * @return ListSubscriptionsResponse
     */
    public ListSubscriptionsResponse listSubscriptions(ListSubscriptionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSubscriptionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists tag keys.</p>
     * 
     * @param request ListTagKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagKeysResponse
     */
    public ListTagKeysResponse listTagKeysWithOptions(ListTagKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagKeys"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tag-keys"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagKeysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists tag keys.</p>
     * 
     * @param request ListTagKeysRequest
     * @return ListTagKeysResponse
     */
    public ListTagKeysResponse listTagKeys(ListTagKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTagKeysWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries tags.</p>
     * 
     * @param tmpReq ListTagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListTagResourcesShrinkRequest request = new ListTagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "resourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("resourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries tags.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries tag values by resource type and tag key, and supports filtering by tag category and pagination.</p>
     * 
     * @param request ListTagValuesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagValuesResponse
     */
    public ListTagValuesResponse listTagValuesWithOptions(ListTagValuesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagValues"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tag-values"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagValuesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries tag values by resource type and tag key, and supports filtering by tag category and pagination.</p>
     * 
     * @param request ListTagValuesRequest
     * @return ListTagValuesResponse
     */
    public ListTagValuesResponse listTagValues(ListTagValuesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTagValuesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists sessions.</p>
     * 
     * @param tmpReq ListThreadsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListThreadsResponse
     */
    public ListThreadsResponse listThreadsWithOptions(String name, ListThreadsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListThreadsShrinkRequest request = new ListThreadsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "filter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeMission)) {
            query.put("includeMission", request.includeMission);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threadId)) {
            query.put("threadId", request.threadId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListThreads"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/threads"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListThreadsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists sessions.</p>
     * 
     * @param request ListThreadsRequest
     * @return ListThreadsResponse
     */
    public ListThreadsResponse listThreads(String name, ListThreadsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listThreadsWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries event processing flows.</p>
     * 
     * @param request ListTransformersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTransformersResponse
     */
    public ListTransformersResponse listTransformersWithOptions(ListTransformersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transformerId)) {
            query.put("transformerId", request.transformerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transformerName)) {
            query.put("transformerName", request.transformerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTransformers"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTransformersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries event processing flows.</p>
     * 
     * @param request ListTransformersRequest
     * @return ListTransformersResponse
     */
    public ListTransformersResponse listTransformers(ListTransformersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTransformersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the delivery history of alert notifications in a specified workspace by using paging. You can filter the results by notification channel, alert severity, subscription, alert rule, recipient, delivery result, and time range.</p>
     * 
     * @param request ListUserNotifyHistoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUserNotifyHistoriesResponse
     */
    public ListUserNotifyHistoriesResponse listUserNotifyHistoriesWithOptions(ListUserNotifyHistoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.batchId)) {
            query.put("batchId", request.batchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            query.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channelCategory)) {
            query.put("channelCategory", request.channelCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("from", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            query.put("group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incidentId)) {
            query.put("incidentId", request.incidentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeNoChannel)) {
            query.put("includeNoChannel", request.includeNoChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isDesc)) {
            query.put("isDesc", request.isDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyStrategyId)) {
            query.put("notifyStrategyId", request.notifyStrategyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyStrategyName)) {
            query.put("notifyStrategyName", request.notifyStrategyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.receiver)) {
            query.put("receiver", request.receiver);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleId)) {
            query.put("ruleId", request.ruleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            query.put("ruleName", request.ruleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendType)) {
            query.put("sendType", request.sendType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severity)) {
            query.put("severity", request.severity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionId)) {
            query.put("subscriptionId", request.subscriptionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionName)) {
            query.put("subscriptionName", request.subscriptionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.success)) {
            query.put("success", request.success);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("to", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUserNotifyHistories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/userHistories"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUserNotifyHistoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the delivery history of alert notifications in a specified workspace by using paging. You can filter the results by notification channel, alert severity, subscription, alert rule, recipient, delivery result, and time range.</p>
     * 
     * @param request ListUserNotifyHistoriesRequest
     * @return ListUserNotifyHistoriesResponse
     */
    public ListUserNotifyHistoriesResponse listUserNotifyHistories(ListUserNotifyHistoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listUserNotifyHistoriesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries installed add-on releases in the current region by workspace, add-on name, and environment type. Returns the release status, associated storage, and the entity query statement after intersecting with the entity types bound to the add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the releases in the current region by workspace and add-on name. The region is determined only by the endpoint.</p>
     * 
     * @param tmpReq ListWorkspaceAddonReleasesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspaceAddonReleasesResponse
     */
    public ListWorkspaceAddonReleasesResponse listWorkspaceAddonReleasesWithOptions(String workspace, ListWorkspaceAddonReleasesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListWorkspaceAddonReleasesShrinkRequest request = new ListWorkspaceAddonReleasesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.addonName)) {
            request.addonNameShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.addonName, "addonName", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonNameShrink)) {
            query.put("addonName", request.addonNameShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            query.put("envType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaceAddonReleases"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/addon-releases"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspaceAddonReleasesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries installed add-on releases in the current region by workspace, add-on name, and environment type. Returns the release status, associated storage, and the entity query statement after intersecting with the entity types bound to the add-on.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the releases in the current region by workspace and add-on name. The region is determined only by the endpoint.</p>
     * 
     * @param request ListWorkspaceAddonReleasesRequest
     * @return ListWorkspaceAddonReleasesResponse
     */
    public ListWorkspaceAddonReleasesResponse listWorkspaceAddonReleases(String workspace, ListWorkspaceAddonReleasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listWorkspaceAddonReleasesWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of workspaces.</p>
     * 
     * @param tmpReq ListWorkspacesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspacesWithOptions(ListWorkspacesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListWorkspacesShrinkRequest request = new ListWorkspacesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "tags", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.workspaceNameList)) {
            request.workspaceNameListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.workspaceNameList, "workspaceNameList", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("workspaceName", request.workspaceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceNameListShrink)) {
            query.put("workspaceNameList", request.workspaceNameListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaces"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspacesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of workspaces.</p>
     * 
     * @param request ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspaces(ListWorkspacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listWorkspacesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Manages alert rules.</p>
     * 
     * @param tmpReq ManageAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ManageAlertRulesResponse
     */
    public ManageAlertRulesResponse manageAlertRulesWithOptions(ManageAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ManageAlertRulesShrinkRequest request = new ManageAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.body)) {
            request.bodyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.body, "body", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callSource)) {
            query.put("callSource", request.callSource);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bodyShrink)) {
            body.put("body", request.bodyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ManageAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/manageAlertRules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ManageAlertRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Manages alert rules.</p>
     * 
     * @param request ManageAlertRulesRequest
     * @return ManageAlertRulesResponse
     */
    public ManageAlertRulesResponse manageAlertRules(ManageAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.manageAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Simulates a CloudMonitor system event and returns the ID generated for the event.</p>
     * 
     * @param request MockSystemEventRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MockSystemEventResponse
     */
    public MockSystemEventResponse mockSystemEventWithOptions(MockSystemEventRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MockSystemEvent"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/event/dryrun"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MockSystemEventResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Simulates a CloudMonitor system event and returns the ID generated for the event.</p>
     * 
     * @param request MockSystemEventRequest
     * @return MockSystemEventResponse
     */
    public MockSystemEventResponse mockSystemEvent(MockSystemEventRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.mockSystemEventWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Activates CloudMonitor services, including Hybrid Cloud Monitoring, Managed Service for Prometheus, and Simple Log Service.</p>
     * 
     * @param request OpenCmsServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenCmsServiceResponse
     */
    public OpenCmsServiceResponse openCmsServiceWithOptions(OpenCmsServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenCmsService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/cmsservice"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenCmsServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Activates CloudMonitor services, including Hybrid Cloud Monitoring, Managed Service for Prometheus, and Simple Log Service.</p>
     * 
     * @param request OpenCmsServiceRequest
     * @return OpenCmsServiceResponse
     */
    public OpenCmsServiceResponse openCmsService(OpenCmsServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.openCmsServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Partially updates a CloudMonitor 2.0 alert rule. You do not need to specify all fields of the rule. Only the fields with specified values are updated, and the fields without specified values remain unchanged.</p>
     * 
     * @param request PatchAlertRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchAlertRuleResponse
     */
    public PatchAlertRuleResponse patchAlertRuleWithOptions(String alertRuleId, PatchAlertRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotations)) {
            body.put("annotations", request.annotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.condition)) {
            body.put("condition", request.condition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            body.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.level)) {
            body.put("level", request.level);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            body.put("message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.send)) {
            body.put("send", request.send);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchAlertRule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/" + com.aliyun.openapiutil.Client.getEncodeParam(alertRuleId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PatchAlertRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Partially updates a CloudMonitor 2.0 alert rule. You do not need to specify all fields of the rule. Only the fields with specified values are updated, and the fields without specified values remain unchanged.</p>
     * 
     * @param request PatchAlertRuleRequest
     * @return PatchAlertRuleResponse
     */
    public PatchAlertRuleResponse patchAlertRule(String alertRuleId, PatchAlertRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.patchAlertRuleWithOptions(alertRuleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Compiles the candidate configuration and queries read-only samples grouped by dataset within a specified time window.</p>
     * 
     * <b>summary</b> : 
     * <p>Previews a data pipeline.</p>
     * 
     * @param request PreviewDataPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PreviewDataPipelineResponse
     */
    public PreviewDataPipelineResponse previewDataPipelineWithOptions(String workspace, PreviewDataPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromTime)) {
            body.put("fromTime", request.fromTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            body.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputs)) {
            body.put("outputs", request.outputs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipelineName)) {
            body.put("pipelineName", request.pipelineName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.processors)) {
            body.put("processors", request.processors);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinks)) {
            body.put("sinks", request.sinks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toTime)) {
            body.put("toTime", request.toTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PreviewDataPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline/preview"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PreviewDataPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Compiles the candidate configuration and queries read-only samples grouped by dataset within a specified time window.</p>
     * 
     * <b>summary</b> : 
     * <p>Previews a data pipeline.</p>
     * 
     * @param request PreviewDataPipelineRequest
     * @return PreviewDataPipelineResponse
     */
    public PreviewDataPipelineResponse previewDataPipeline(String workspace, PreviewDataPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.previewDataPipelineWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Renders the provided Go template content with the specified context data and returns the rendering results for each template. Supports previewing multiple templates simultaneously, such as title and content, to enable real-time preview in frontend template editors.</p>
     * 
     * <b>summary</b> : 
     * <p>Renders the provided Go template content with the specified context data and returns the rendering results for each template. Supports previewing multiple templates simultaneously, such as title and content, to enable real-time preview in frontend template editors.</p>
     * 
     * @param request PreviewNotifyTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PreviewNotifyTemplateResponse
     */
    public PreviewNotifyTemplateResponse previewNotifyTemplateWithOptions(PreviewNotifyTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.data)) {
            body.put("data", request.data);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templates)) {
            body.put("templates", request.templates);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PreviewNotifyTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/template/batchRender"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PreviewNotifyTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <p>Renders the provided Go template content with the specified context data and returns the rendering results for each template. Supports previewing multiple templates simultaneously, such as title and content, to enable real-time preview in frontend template editors.</p>
     * 
     * <b>summary</b> : 
     * <p>Renders the provided Go template content with the specified context data and returns the rendering results for each template. Supports previewing multiple templates simultaneously, such as title and content, to enable real-time preview in frontend template editors.</p>
     * 
     * @param request PreviewNotifyTemplateRequest
     * @return PreviewNotifyTemplateResponse
     */
    public PreviewNotifyTemplateResponse previewNotifyTemplate(PreviewNotifyTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.previewNotifyTemplateWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Proxies API access for member accounts.</p>
     * 
     * @param request ProxyApiForMemberAccountRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ProxyApiForMemberAccountResponse
     */
    public ProxyApiForMemberAccountResponse proxyApiForMemberAccountWithOptions(String proxyApi, String memberAccountId, ProxyApiForMemberAccountRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", request.body)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ProxyApiForMemberAccount"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/member-account-proxy/" + com.aliyun.openapiutil.Client.getEncodeParam(proxyApi) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(memberAccountId) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ProxyApiForMemberAccountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Proxies API access for member accounts.</p>
     * 
     * @param request ProxyApiForMemberAccountRequest
     * @return ProxyApiForMemberAccountResponse
     */
    public ProxyApiForMemberAccountResponse proxyApiForMemberAccount(String proxyApi, String memberAccountId, ProxyApiForMemberAccountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.proxyApiForMemberAccountWithOptions(proxyApi, memberAccountId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Executes handling commands such as claiming, unclaiming, or closing a specified event, or queries event details or a list of events based on the command.</p>
     * 
     * @param request PutIncidentCommandRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PutIncidentCommandResponse
     */
    public PutIncidentCommandResponse putIncidentCommandWithOptions(String uuid, PutIncidentCommandRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commandContent)) {
            query.put("commandContent", request.commandContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.session)) {
            query.put("session", request.session);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            query.put("token", request.token);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PutIncidentCommand"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PutIncidentCommandResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes handling commands such as claiming, unclaiming, or closing a specified event, or queries event details or a list of events based on the command.</p>
     * 
     * @param request PutIncidentCommandRequest
     * @return PutIncidentCommandResponse
     */
    public PutIncidentCommandResponse putIncidentCommand(String uuid, PutIncidentCommandRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.putIncidentCommandWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a workspace.</p>
     * 
     * @param request PutWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PutWorkspaceResponse
     */
    public PutWorkspaceResponse putWorkspaceWithOptions(String workspaceName, PutWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("DryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slsProject)) {
            body.put("slsProject", request.slsProject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PutWorkspace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceName) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PutWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a workspace.</p>
     * 
     * @param request PutWorkspaceRequest
     * @return PutWorkspaceResponse
     */
    public PutWorkspaceResponse putWorkspace(String workspaceName, PutWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.putWorkspaceWithOptions(workspaceName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the list of alert templates. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries alert rules.</p>
     * 
     * @param tmpReq QueryAlertRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryAlertRulesResponse
     */
    public QueryAlertRulesResponse queryAlertRulesWithOptions(QueryAlertRulesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryAlertRulesShrinkRequest request = new QueryAlertRulesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.body)) {
            request.bodyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.body, "body", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryJson)) {
            query.put("queryJson", request.queryJson);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bodyShrink)) {
            body.put("body", request.bodyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryAlertRules"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/queryAlertRules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryAlertRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the list of alert templates. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries alert rules.</p>
     * 
     * @param request QueryAlertRulesRequest
     * @return QueryAlertRulesResponse
     */
    public QueryAlertRulesResponse queryAlertRules(QueryAlertRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryAlertRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves factual evidence from an entity profile based on observed anomalies or issues. You can restrict the cognitive dimension and time range.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries evidence for an entity profile.</p>
     * 
     * @param request QueryEntityPortraitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryEntityPortraitResponse
     */
    public QueryEntityPortraitResponse queryEntityPortraitWithOptions(String workspace, String entityType, String entityId, QueryEntityPortraitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dimension)) {
            body.put("dimension", request.dimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lookbackDays)) {
            body.put("lookbackDays", request.lookbackDays);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needRawEvidence)) {
            body.put("needRawEvidence", request.needRawEvidence);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strictTimeFilter)) {
            body.put("strictTimeFilter", request.strictTimeFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.symptom)) {
            body.put("symptom", request.symptom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tokenBudget)) {
            body.put("tokenBudget", request.tokenBudget);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryEntityPortrait"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryEntityPortraitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves factual evidence from an entity profile based on observed anomalies or issues. You can restrict the cognitive dimension and time range.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries evidence for an entity profile.</p>
     * 
     * @param request QueryEntityPortraitRequest
     * @return QueryEntityPortraitResponse
     */
    public QueryEntityPortraitResponse queryEntityPortrait(String workspace, String entityType, String entityId, QueryEntityPortraitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryEntityPortraitWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Answers a question based on an entity portrait and returns the facts, portraits, and behavioral directives cited in the answer.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs inference based on an entity portrait.</p>
     * 
     * @param request ReflectEntityPortraitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReflectEntityPortraitResponse
     */
    public ReflectEntityPortraitResponse reflectEntityPortraitWithOptions(String workspace, String entityType, String entityId, ReflectEntityPortraitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dimension)) {
            body.put("dimension", request.dimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxTokens)) {
            body.put("maxTokens", request.maxTokens);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.question)) {
            body.put("question", request.question);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseSchema)) {
            body.put("responseSchema", request.responseSchema);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReflectEntityPortrait"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait/reflect"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReflectEntityPortraitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Answers a question based on an entity portrait and returns the facts, portraits, and behavioral directives cited in the answer.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs inference based on an entity portrait.</p>
     * 
     * @param request ReflectEntityPortraitRequest
     * @return ReflectEntityPortraitResponse
     */
    public ReflectEntityPortraitResponse reflectEntityPortrait(String workspace, String entityType, String entityId, ReflectEntityPortraitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.reflectEntityPortraitWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Renders CloudMonitor 2.0 alert metrics.</p>
     * 
     * @param tmpReq RenderAlertMetricRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RenderAlertMetricResponse
     */
    public RenderAlertMetricResponse renderAlertMetricWithOptions(String alertMetricId, RenderAlertMetricRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        RenderAlertMetricShrinkRequest request = new RenderAlertMetricShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterValues)) {
            request.filterValuesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterValues, "filterValues", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.paramValues)) {
            request.paramValuesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.paramValues, "paramValues", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterValuesShrink)) {
            query.put("filterValues", request.filterValuesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramValuesShrink)) {
            query.put("paramValues", request.paramValuesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RenderAlertMetric"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertMetrics/" + com.aliyun.openapiutil.Client.getEncodeParam(alertMetricId) + "/render"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RenderAlertMetricResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Renders CloudMonitor 2.0 alert metrics.</p>
     * 
     * @param request RenderAlertMetricRequest
     * @return RenderAlertMetricResponse
     */
    public RenderAlertMetricResponse renderAlertMetric(String alertMetricId, RenderAlertMetricRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.renderAlertMetricWithOptions(alertMetricId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Resends the activation link.</p>
     * 
     * @param request ResendVerifyActivateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResendVerifyActivateResponse
     */
    public ResendVerifyActivateResponse resendVerifyActivateWithOptions(String contactId, ResendVerifyActivateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channelType)) {
            body.put("channelType", request.channelType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResendVerifyActivate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contact/" + com.aliyun.openapiutil.Client.getEncodeParam(contactId) + "/action/reSendVerifyActivate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResendVerifyActivateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Resends the activation link.</p>
     * 
     * @param request ResendVerifyActivateRequest
     * @return ResendVerifyActivateResponse
     */
    public ResendVerifyActivateResponse resendVerifyActivate(String contactId, ResendVerifyActivateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.resendVerifyActivateWithOptions(contactId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Resolves a specified incident and marks it as resolved.</p>
     * 
     * <b>summary</b> : 
     * <p>Resolves an incident.</p>
     * 
     * @param request ResolveIncidentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResolveIncidentResponse
     */
    public ResolveIncidentResponse resolveIncidentWithOptions(String uuid, ResolveIncidentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.operatorContactId)) {
            body.put("operatorContactId", request.operatorContactId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operatorName)) {
            body.put("operatorName", request.operatorName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rootCauseCategory)) {
            body.put("rootCauseCategory", request.rootCauseCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solution)) {
            body.put("solution", request.solution);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResolveIncident"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/incident/pop/" + com.aliyun.openapiutil.Client.getEncodeParam(uuid) + "/resolve"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResolveIncidentResponse());
    }

    /**
     * <b>description</b> :
     * <p>Resolves a specified incident and marks it as resolved.</p>
     * 
     * <b>summary</b> : 
     * <p>Resolves an incident.</p>
     * 
     * @param request ResolveIncidentRequest
     * @return ResolveIncidentResponse
     */
    public ResolveIncidentResponse resolveIncident(String uuid, ResolveIncidentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.resolveIncidentWithOptions(uuid, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Searches the context.</p>
     * 
     * @param request SearchContextRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchContextResponse
     */
    public SearchContextResponse searchContextWithOptions(String workspace, String contextStoreName, SearchContextRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            body.put("filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.formatted)) {
            body.put("formatted", request.formatted);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            body.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.retrievalOption)) {
            body.put("retrievalOption", request.retrievalOption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            body.put("threshold", request.threshold);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchContext"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context/search"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchContextResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Searches the context.</p>
     * 
     * @param request SearchContextRequest
     * @return SearchContextResponse
     */
    public SearchContextResponse searchContext(String workspace, String contextStoreName, SearchContextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.searchContextWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example on how to configure the Settings for a threshold-based alert rule for the <code>cpu_total</code> metric of the <code>i-uf6j91r34rnwawoo****</code> instance in the <code>acs_ecs_dashboard</code> namespace of Elastic Computing Service (ECS) server. The alert contact group for the alert rule is <code>ECS_Group</code>, the alert rule name is <code>test123</code>, the alert rule ID is <code>a151cd6023eacee2f0978e03863cc1697c89508****</code>, the statistical method for the Critical level is <code>Average</code>, the comparison operator for the Critical level is <code>GreaterThanOrEqualToThreshold</code>, the threshold for the Critical level is <code>90</code>, and the number of alert retry attempts for the Critical level is <code>3</code>.</p>
     * <blockquote>
     * <p>On August 15, 2024, Statistics validation is increased. The statistical value can only be the Statistics corresponding to the metric. For more information about how to obtain the value of this parameter, see <a href="https://www.alibabacloud.com/help/en/cms/support/appendix-1-metrics">Alibaba Cloud service monitoring metrics</a>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Searches memories based on query conditions and filters.</p>
     * 
     * @param request SearchMemoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchMemoriesResponse
     */
    public SearchMemoriesResponse searchMemoriesWithOptions(String workspace, String memoryStoreName, SearchMemoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            body.put("agentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("appId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filters)) {
            body.put("filters", request.filters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rerank)) {
            body.put("rerank", request.rerank);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.retrievalOption)) {
            body.put("retrievalOption", request.retrievalOption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            body.put("runId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchType)) {
            body.put("searchType", request.searchType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            body.put("threshold", request.threshold);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topK)) {
            body.put("topK", request.topK);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("userId", request.userId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchMemories"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/search"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchMemoriesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This topic provides an example on how to configure the Settings for a threshold-based alert rule for the <code>cpu_total</code> metric of the <code>i-uf6j91r34rnwawoo****</code> instance in the <code>acs_ecs_dashboard</code> namespace of Elastic Computing Service (ECS) server. The alert contact group for the alert rule is <code>ECS_Group</code>, the alert rule name is <code>test123</code>, the alert rule ID is <code>a151cd6023eacee2f0978e03863cc1697c89508****</code>, the statistical method for the Critical level is <code>Average</code>, the comparison operator for the Critical level is <code>GreaterThanOrEqualToThreshold</code>, the threshold for the Critical level is <code>90</code>, and the number of alert retry attempts for the Critical level is <code>3</code>.</p>
     * <blockquote>
     * <p>On August 15, 2024, Statistics validation is increased. The statistical value can only be the Statistics corresponding to the metric. For more information about how to obtain the value of this parameter, see <a href="https://www.alibabacloud.com/help/en/cms/support/appendix-1-metrics">Alibaba Cloud service monitoring metrics</a>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Searches memories based on query conditions and filters.</p>
     * 
     * @param request SearchMemoriesRequest
     * @return SearchMemoriesResponse
     */
    public SearchMemoriesResponse searchMemories(String workspace, String memoryStoreName, SearchMemoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.searchMemoriesWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sends a text message verification code to the mobile phone number of an ITSM operator. The recipient can be identified by a contact ID, or a verified contact can be matched by mobile phone number in an H5 session.</p>
     * 
     * @param request SendItsmVerifyCodeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendItsmVerifyCodeResponse
     */
    public SendItsmVerifyCodeResponse sendItsmVerifyCodeWithOptions(SendItsmVerifyCodeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactId)) {
            query.put("contactId", request.contactId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            query.put("phone", request.phone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneCode)) {
            query.put("phoneCode", request.phoneCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.session)) {
            query.put("session", request.session);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendItsmVerifyCode"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/auth/sendVerifyCode"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendItsmVerifyCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sends a text message verification code to the mobile phone number of an ITSM operator. The recipient can be identified by a contact ID, or a verified contact can be matched by mobile phone number in an H5 session.</p>
     * 
     * @param request SendItsmVerifyCodeRequest
     * @return SendItsmVerifyCodeResponse
     */
    public SendItsmVerifyCodeResponse sendItsmVerifyCode(SendItsmVerifyCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.sendItsmVerifyCodeWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Synchronizes alert rules in batches by group. The system creates or updates the rules in the provided list and deletes existing rules in the group that are not included in the list.</p>
     * 
     * @param request SyncAlertRulesByGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SyncAlertRulesByGroupResponse
     */
    public SyncAlertRulesByGroupResponse syncAlertRulesByGroupWithOptions(SyncAlertRulesByGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizSource)) {
            body.put("bizSource", request.bizSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasource)) {
            body.put("datasource", request.datasource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            body.put("group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rules)) {
            body.put("rules", request.rules);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SyncAlertRulesByGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/syncAlertRulesByGroup"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SyncAlertRulesByGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Synchronizes alert rules in batches by group. The system creates or updates the rules in the provided list and deletes existing rules in the group that are not included in the list.</p>
     * 
     * @param request SyncAlertRulesByGroupRequest
     * @return SyncAlertRulesByGroupResponse
     */
    public SyncAlertRulesByGroupResponse syncAlertRulesByGroup(SyncAlertRulesByGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.syncAlertRulesByGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Manually synchronizes notification recipients from CMS, ARMS, and SLS to CloudMonitor 2.0 and returns the merged recipients and detected conflicts.</p>
     * 
     * @param request SyncNotifyTargetFromV1ManuallyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SyncNotifyTargetFromV1ManuallyResponse
     */
    public SyncNotifyTargetFromV1ManuallyResponse syncNotifyTargetFromV1ManuallyWithOptions(SyncNotifyTargetFromV1ManuallyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SyncNotifyTargetFromV1Manually"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/compare/mergeByUserWithConflictInfo"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SyncNotifyTargetFromV1ManuallyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Manually synchronizes notification recipients from CMS, ARMS, and SLS to CloudMonitor 2.0 and returns the merged recipients and detected conflicts.</p>
     * 
     * @param request SyncNotifyTargetFromV1ManuallyRequest
     * @return SyncNotifyTargetFromV1ManuallyResponse
     */
    public SyncNotifyTargetFromV1ManuallyResponse syncNotifyTargetFromV1Manually(SyncNotifyTargetFromV1ManuallyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.syncNotifyTargetFromV1ManuallyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Attaches tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            body.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            body.put("tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Attaches tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.tagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes tags.</p>
     * 
     * @param tmpReq UntagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UntagResourcesShrinkRequest request = new UntagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "resourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagKey)) {
            request.tagKeyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagKey, "tagKey", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("all", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("resourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKeyShrink)) {
            query.put("tagKey", request.tagKeyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tags"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes tags.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.untagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades an access component.</p>
     * 
     * @param request UpdateAddonReleaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAddonReleaseResponse
     */
    public UpdateAddonReleaseResponse updateAddonReleaseWithOptions(String releaseName, String policyId, UpdateAddonReleaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addonVersion)) {
            body.put("addonVersion", request.addonVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityRules)) {
            body.put("entityRules", request.entityRules);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.values)) {
            body.put("values", request.values);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAddonRelease"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + "/addon-releases/" + com.aliyun.openapiutil.Client.getEncodeParam(releaseName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAddonReleaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades an access component.</p>
     * 
     * @param request UpdateAddonReleaseRequest
     * @return UpdateAddonReleaseResponse
     */
    public UpdateAddonReleaseResponse updateAddonRelease(String releaseName, String policyId, UpdateAddonReleaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAddonReleaseWithOptions(releaseName, policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Applies an aggregation task group.</p>
     * 
     * @param request UpdateAggTaskGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAggTaskGroupResponse
     */
    public UpdateAggTaskGroupResponse updateAggTaskGroupWithOptions(String instanceId, String groupId, UpdateAggTaskGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupConfig)) {
            body.put("aggTaskGroupConfig", request.aggTaskGroupConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupConfigType)) {
            body.put("aggTaskGroupConfigType", request.aggTaskGroupConfigType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aggTaskGroupName)) {
            body.put("aggTaskGroupName", request.aggTaskGroupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cronExpr)) {
            body.put("cronExpr", request.cronExpr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.delay)) {
            body.put("delay", request.delay);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromTime)) {
            body.put("fromTime", request.fromTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxRetries)) {
            body.put("maxRetries", request.maxRetries);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxRunTimeInSeconds)) {
            body.put("maxRunTimeInSeconds", request.maxRunTimeInSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.precheckString)) {
            body.put("precheckString", request.precheckString);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleMode)) {
            body.put("scheduleMode", request.scheduleMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleTimeExpr)) {
            body.put("scheduleTimeExpr", request.scheduleTimeExpr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetPrometheusId)) {
            body.put("targetPrometheusId", request.targetPrometheusId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toTime)) {
            body.put("toTime", request.toTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAggTaskGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAggTaskGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Applies an aggregation task group.</p>
     * 
     * @param request UpdateAggTaskGroupRequest
     * @return UpdateAggTaskGroupResponse
     */
    public UpdateAggTaskGroupResponse updateAggTaskGroup(String instanceId, String groupId, UpdateAggTaskGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAggTaskGroupWithOptions(instanceId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status of an aggregation task group.</p>
     * 
     * @param request UpdateAggTaskGroupStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAggTaskGroupStatusResponse
     */
    public UpdateAggTaskGroupStatusResponse updateAggTaskGroupStatusWithOptions(String instanceId, String groupId, UpdateAggTaskGroupStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAggTaskGroupStatus"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/agg-task-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + "/status"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAggTaskGroupStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status of an aggregation task group.</p>
     * 
     * @param request UpdateAggTaskGroupStatusRequest
     * @return UpdateAggTaskGroupStatusResponse
     */
    public UpdateAggTaskGroupStatusResponse updateAggTaskGroupStatus(String instanceId, String groupId, UpdateAggTaskGroupStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAggTaskGroupStatusWithOptions(instanceId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an alert action integration.</p>
     * 
     * @param request UpdateAlertActionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertActionResponse
     */
    public UpdateAlertActionResponse updateAlertActionWithOptions(String alertActionId, UpdateAlertActionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertActionName)) {
            body.put("alertActionName", request.alertActionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ebParam)) {
            body.put("ebParam", request.ebParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.essParam)) {
            body.put("essParam", request.essParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fc3Param)) {
            body.put("fc3Param", request.fc3Param);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fcParam)) {
            body.put("fcParam", request.fcParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mnsParam)) {
            body.put("mnsParam", request.mnsParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pagerDutyParam)) {
            body.put("pagerDutyParam", request.pagerDutyParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slsParam)) {
            body.put("slsParam", request.slsParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webhookParam)) {
            body.put("webhookParam", request.webhookParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertAction"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertAction/" + com.aliyun.openapiutil.Client.getEncodeParam(alertActionId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertActionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an alert action integration.</p>
     * 
     * @param request UpdateAlertActionRequest
     * @return UpdateAlertActionResponse
     */
    public UpdateAlertActionResponse updateAlertAction(String alertActionId, UpdateAlertActionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertActionWithOptions(alertActionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the integration configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an integration.</p>
     * 
     * @param request UpdateAlertEventIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertEventIntegrationPolicyResponse
     */
    public UpdateAlertEventIntegrationPolicyResponse updateAlertEventIntegrationPolicyWithOptions(String alertEventIntegrationPolicyId, UpdateAlertEventIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertEventIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertEventIntegrationPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the integration configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an integration.</p>
     * 
     * @param request UpdateAlertEventIntegrationPolicyRequest
     * @return UpdateAlertEventIntegrationPolicyResponse
     */
    public UpdateAlertEventIntegrationPolicyResponse updateAlertEventIntegrationPolicy(String alertEventIntegrationPolicyId, UpdateAlertEventIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertEventIntegrationPolicyWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the integration key.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the integration key.</p>
     * 
     * @param request UpdateAlertEventIntegrationPolicyTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertEventIntegrationPolicyTokenResponse
     */
    public UpdateAlertEventIntegrationPolicyTokenResponse updateAlertEventIntegrationPolicyTokenWithOptions(String alertEventIntegrationPolicyId, UpdateAlertEventIntegrationPolicyTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertEventIntegrationPolicyToken"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertEventIntegrationPolicies/" + com.aliyun.openapiutil.Client.getEncodeParam(alertEventIntegrationPolicyId) + "/updateToken"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertEventIntegrationPolicyTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the integration key.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the integration key.</p>
     * 
     * @param request UpdateAlertEventIntegrationPolicyTokenRequest
     * @return UpdateAlertEventIntegrationPolicyTokenResponse
     */
    public UpdateAlertEventIntegrationPolicyTokenResponse updateAlertEventIntegrationPolicyToken(String alertEventIntegrationPolicyId, UpdateAlertEventIntegrationPolicyTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertEventIntegrationPolicyTokenWithOptions(alertEventIntegrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a notification template.</p>
     * 
     * @param request UpdateAlertNotifyTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertNotifyTemplateResponse
     */
    public UpdateAlertNotifyTemplateResponse updateAlertNotifyTemplateWithOptions(String alertNotifyTemplateId, UpdateAlertNotifyTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alertNotifyTemplateName)) {
            body.put("alertNotifyTemplateName", request.alertNotifyTemplateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templates)) {
            body.put("templates", request.templates);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertNotifyTemplate"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertNotifyTemplate/" + com.aliyun.openapiutil.Client.getEncodeParam(alertNotifyTemplateId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertNotifyTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a notification template.</p>
     * 
     * @param request UpdateAlertNotifyTemplateRequest
     * @return UpdateAlertNotifyTemplateResponse
     */
    public UpdateAlertNotifyTemplateResponse updateAlertNotifyTemplate(String alertNotifyTemplateId, UpdateAlertNotifyTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertNotifyTemplateWithOptions(alertNotifyTemplateId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a chatbot.</p>
     * 
     * @param request UpdateAlertRobotRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertRobotResponse
     */
    public UpdateAlertRobotResponse updateAlertRobotWithOptions(String robotId, UpdateAlertRobotRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.robotSignKey)) {
            body.put("robotSignKey", request.robotSignKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertRobot"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/robot/" + com.aliyun.openapiutil.Client.getEncodeParam(robotId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertRobotResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a chatbot.</p>
     * 
     * @param request UpdateAlertRobotRequest
     * @return UpdateAlertRobotResponse
     */
    public UpdateAlertRobotResponse updateAlertRobot(String robotId, UpdateAlertRobotRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertRobotWithOptions(robotId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Fully updates a CloudMonitor 2.0 alert rule. You must specify values for all updatable fields of the alert rule when you call this operation. Fields for which no values are provided are set to empty.</p>
     * 
     * @param request UpdateAlertRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertRuleResponse
     */
    public UpdateAlertRuleResponse updateAlertRuleWithOptions(String alertRuleId, UpdateAlertRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.partitionKey)) {
            query.put("partitionKey", request.partitionKey);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.annotations)) {
            body.put("annotations", request.annotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.condition)) {
            body.put("condition", request.condition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            body.put("interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.level)) {
            body.put("level", request.level);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            body.put("message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.send)) {
            body.put("send", request.send);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertRule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/alertRules/" + com.aliyun.openapiutil.Client.getEncodeParam(alertRuleId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Fully updates a CloudMonitor 2.0 alert rule. You must specify values for all updatable fields of the alert rule when you call this operation. Fields for which no values are provided are set to empty.</p>
     * 
     * @param request UpdateAlertRuleRequest
     * @return UpdateAlertRuleResponse
     */
    public UpdateAlertRuleResponse updateAlertRule(String alertRuleId, UpdateAlertRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertRuleWithOptions(alertRuleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a webhook.</p>
     * 
     * @param request UpdateAlertWebhookRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAlertWebhookResponse
     */
    public UpdateAlertWebhookResponse updateAlertWebhookWithOptions(String webhookId, UpdateAlertWebhookRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contentType)) {
            body.put("contentType", request.contentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.headers)) {
            body.put("headers", request.headers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.method)) {
            body.put("method", request.method);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            body.put("url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAlertWebhook"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/webhook/" + com.aliyun.openapiutil.Client.getEncodeParam(webhookId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAlertWebhookResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a webhook.</p>
     * 
     * @param request UpdateAlertWebhookRequest
     * @return UpdateAlertWebhookResponse
     */
    public UpdateAlertWebhookResponse updateAlertWebhook(String webhookId, UpdateAlertWebhookRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAlertWebhookWithOptions(webhookId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a business trace.</p>
     * 
     * @param request UpdateBizTraceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateBizTraceResponse
     */
    public UpdateBizTraceResponse updateBizTraceWithOptions(String bizTraceId, UpdateBizTraceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.advancedConfig)) {
            body.put("advancedConfig", request.advancedConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizTraceName)) {
            body.put("bizTraceName", request.bizTraceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleConfig)) {
            body.put("ruleConfig", request.ruleConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateBizTrace"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/bizTrace/" + com.aliyun.openapiutil.Client.getEncodeParam(bizTraceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateBizTraceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a business trace.</p>
     * 
     * @param request UpdateBizTraceRequest
     * @return UpdateBizTraceResponse
     */
    public UpdateBizTraceResponse updateBizTrace(String bizTraceId, UpdateBizTraceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateBizTraceWithOptions(bizTraceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a contact.</p>
     * 
     * @param request UpdateContactRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateContactResponse
     */
    public UpdateContactResponse updateContactWithOptions(String contactId, UpdateContactRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            body.put("email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imUserIds)) {
            body.put("imUserIds", request.imUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            body.put("phone", request.phone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneCode)) {
            body.put("phoneCode", request.phoneCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateContact"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contact/" + com.aliyun.openapiutil.Client.getEncodeParam(contactId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateContactResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a contact.</p>
     * 
     * @param request UpdateContactRequest
     * @return UpdateContactResponse
     */
    public UpdateContactResponse updateContact(String contactId, UpdateContactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateContactWithOptions(contactId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a contact group.</p>
     * 
     * @param request UpdateContactGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateContactGroupResponse
     */
    public UpdateContactGroupResponse updateContactGroupWithOptions(String contactGroupId, UpdateContactGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contacts)) {
            body.put("contacts", request.contacts);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateContactGroup"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/contactGroup/" + com.aliyun.openapiutil.Client.getEncodeParam(contactGroupId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateContactGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a contact group.</p>
     * 
     * @param request UpdateContactGroupRequest
     * @return UpdateContactGroupResponse
     */
    public UpdateContactGroupResponse updateContactGroup(String contactGroupId, UpdateContactGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateContactGroupWithOptions(contactGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the context.</p>
     * 
     * @param request UpdateContextRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateContextResponse
     */
    public UpdateContextResponse updateContextWithOptions(String workspace, String contextStoreName, String contextId, UpdateContextRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.experience)) {
            body.put("experience", request.experience);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metadata)) {
            body.put("metadata", request.metadata);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payload)) {
            body.put("payload", request.payload);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.triggerCondition)) {
            body.put("triggerCondition", request.triggerCondition);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateContext"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + "/context/" + com.aliyun.openapiutil.Client.getEncodeParam(contextId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateContextResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the context.</p>
     * 
     * @param request UpdateContextRequest
     * @return UpdateContextResponse
     */
    public UpdateContextResponse updateContext(String workspace, String contextStoreName, String contextId, UpdateContextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateContextWithOptions(workspace, contextStoreName, contextId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only Alibaba Cloud accounts that have activated Network Analysis and Monitoring can create one-time detection tasks.
     * This topic provides an example on how to create a one-time detection task. The task is named <code>task1</code>, the detection address is <code>http://www.aliyun.com</code>, the detection type is <code>HTTP</code>, and the number of detection points is <code>1</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the configuration of a context store.</p>
     * 
     * @param request UpdateContextStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateContextStoreResponse
     */
    public UpdateContextStoreResponse updateContextStoreWithOptions(String workspace, String contextStoreName, UpdateContextStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextType)) {
            body.put("contextType", request.contextType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataset)) {
            body.put("dataset", request.dataset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateContextStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/contextstore/" + com.aliyun.openapiutil.Client.getEncodeParam(contextStoreName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateContextStoreResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only Alibaba Cloud accounts that have activated Network Analysis and Monitoring can create one-time detection tasks.
     * This topic provides an example on how to create a one-time detection task. The task is named <code>task1</code>, the detection address is <code>http://www.aliyun.com</code>, the detection type is <code>HTTP</code>, and the number of detection points is <code>1</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the configuration of a context store.</p>
     * 
     * @param request UpdateContextStoreRequest
     * @return UpdateContextStoreResponse
     */
    public UpdateContextStoreResponse updateContextStore(String workspace, String contextStoreName, UpdateContextStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateContextStoreWithOptions(workspace, contextStoreName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the specified data pipeline by using a full candidate configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a data pipeline.</p>
     * 
     * @param request UpdateDataPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataPipelineResponse
     */
    public UpdateDataPipelineResponse updateDataPipelineWithOptions(String workspace, String pipelineName, UpdateDataPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("expectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            body.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputs)) {
            body.put("outputs", request.outputs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.processors)) {
            body.put("processors", request.processors);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinks)) {
            body.put("sinks", request.sinks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataPipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/datapipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataPipelineResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the specified data pipeline by using a full candidate configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a data pipeline.</p>
     * 
     * @param request UpdateDataPipelineRequest
     * @return UpdateDataPipelineResponse
     */
    public UpdateDataPipelineResponse updateDataPipeline(String workspace, String pipelineName, UpdateDataPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDataPipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a dataset.</p>
     * 
     * @param request UpdateDatasetRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDatasetWithOptions(String workspace, String datasetName, UpdateDatasetRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataset"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/dataset/" + com.aliyun.openapiutil.Client.getEncodeParam(datasetName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDatasetResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a dataset.</p>
     * 
     * @param request UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDataset(String workspace, String datasetName, UpdateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDatasetWithOptions(workspace, datasetName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a data delivery task.</p>
     * 
     * @param request UpdateDeliveryTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeliveryTaskResponse
     */
    public UpdateDeliveryTaskResponse updateDeliveryTaskWithOptions(String taskId, UpdateDeliveryTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceId)) {
            body.put("dataSourceId", request.dataSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.externalLabels)) {
            body.put("externalLabels", request.externalLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFilters)) {
            body.put("labelFilters", request.labelFilters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.labelFiltersType)) {
            body.put("labelFiltersType", request.labelFiltersType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sinkList)) {
            body.put("sinkList", request.sinkList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskDescription)) {
            body.put("taskDescription", request.taskDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskName)) {
            body.put("taskName", request.taskName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeliveryTask"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/delivery-task/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeliveryTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a data delivery task.</p>
     * 
     * @param request UpdateDeliveryTaskRequest
     * @return UpdateDeliveryTaskResponse
     */
    public UpdateDeliveryTaskResponse updateDeliveryTask(String taskId, UpdateDeliveryTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDeliveryTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill.</p>
     * 
     * @param request UpdateDigitalEmployeeSkillRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDigitalEmployeeSkillResponse
     */
    public UpdateDigitalEmployeeSkillResponse updateDigitalEmployeeSkillWithOptions(String name, String skillName, UpdateDigitalEmployeeSkillRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.files)) {
            body.put("files", request.files);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("remark", request.remark);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDigitalEmployeeSkill"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/skill/" + com.aliyun.openapiutil.Client.getEncodeParam(skillName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDigitalEmployeeSkillResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a skill.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill.</p>
     * 
     * @param request UpdateDigitalEmployeeSkillRequest
     * @return UpdateDigitalEmployeeSkillResponse
     */
    public UpdateDigitalEmployeeSkillResponse updateDigitalEmployeeSkill(String name, String skillName, UpdateDigitalEmployeeSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDigitalEmployeeSkillWithOptions(name, skillName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the specified policy.</p>
     * 
     * @param request UpdateIntegrationPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateIntegrationPolicyResponse
     */
    public UpdateIntegrationPolicyResponse updateIntegrationPolicyWithOptions(String integrationPolicyId, UpdateIntegrationPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feePackage)) {
            body.put("feePackage", request.feePackage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyName)) {
            body.put("policyName", request.policyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tags)) {
            body.put("tags", request.tags);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateIntegrationPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/integration-policies/" + com.aliyun.openapiutil.Client.getEncodeParam(integrationPolicyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateIntegrationPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the specified policy.</p>
     * 
     * @param request UpdateIntegrationPolicyRequest
     * @return UpdateIntegrationPolicyResponse
     */
    public UpdateIntegrationPolicyResponse updateIntegrationPolicy(String integrationPolicyId, UpdateIntegrationPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateIntegrationPolicyWithOptions(integrationPolicyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified silence policy. If maintainWindowName is empty, the original name is retained. The description, filterSetting, effective, effectTimeRange, startTime, and endTime fields are updated based on the values in the request body. If these fields are not provided, they are set to empty. Call GetMaintainWindow to obtain the current configuration before you submit modifications.
     * This operation does not modify the enabled status of the policy. To enable or pause the policy, call EnableMaintainWindow or DisableMaintainWindow. The time configuration validation is the same as that of CreateMaintainWindow. If the policy name is duplicated within the same workspace, InvalidParameterValue is returned. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a silence policy.</p>
     * 
     * @param request UpdateMaintainWindowRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMaintainWindowResponse
     */
    public UpdateMaintainWindowResponse updateMaintainWindowWithOptions(String maintainWindowId, UpdateMaintainWindowRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMaintainWindow"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/maintainWindows/" + com.aliyun.openapiutil.Client.getEncodeParam(maintainWindowId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMaintainWindowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified silence policy. If maintainWindowName is empty, the original name is retained. The description, filterSetting, effective, effectTimeRange, startTime, and endTime fields are updated based on the values in the request body. If these fields are not provided, they are set to empty. Call GetMaintainWindow to obtain the current configuration before you submit modifications.
     * This operation does not modify the enabled status of the policy. To enable or pause the policy, call EnableMaintainWindow or DisableMaintainWindow. The time configuration validation is the same as that of CreateMaintainWindow. If the policy name is duplicated within the same workspace, InvalidParameterValue is returned. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a silence policy.</p>
     * 
     * @param request UpdateMaintainWindowRequest
     * @return UpdateMaintainWindowResponse
     */
    public UpdateMaintainWindowResponse updateMaintainWindow(String maintainWindowId, UpdateMaintainWindowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMaintainWindowWithOptions(maintainWindowId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the native YAML, open-source version, OTLP receiving protocols, TLS credential references, or customer self-monitoring delivery configurations of a specified instance, or requests to restore the previous running configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the native YAML, open-source version, OTLP receiving protocols, TLS credential references, or customer self-monitoring delivery configurations of a specified instance, or requests to restore the previous running configuration.</p>
     * 
     * @param request UpdateManagedCollectorRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateManagedCollectorResponse
     */
    public UpdateManagedCollectorResponse updateManagedCollectorWithOptions(String workspace, String collectorId, UpdateManagedCollectorRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.collectorVersion)) {
            body.put("collectorVersion", request.collectorVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configYaml)) {
            body.put("configYaml", request.configYaml);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("expectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocols)) {
            body.put("protocols", request.protocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.restorePrevious)) {
            body.put("restorePrevious", request.restorePrevious);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.telemetry)) {
            body.put("telemetry", request.telemetry);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsSecretRef)) {
            body.put("tlsSecretRef", request.tlsSecretRef);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateManagedCollector"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/managedcollector/" + com.aliyun.openapiutil.Client.getEncodeParam(collectorId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateManagedCollectorResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the native YAML, open-source version, OTLP receiving protocols, TLS credential references, or customer self-monitoring delivery configurations of a specified instance, or requests to restore the previous running configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the native YAML, open-source version, OTLP receiving protocols, TLS credential references, or customer self-monitoring delivery configurations of a specified instance, or requests to restore the previous running configuration.</p>
     * 
     * @param request UpdateManagedCollectorRequest
     * @return UpdateManagedCollectorResponse
     */
    public UpdateManagedCollectorResponse updateManagedCollector(String workspace, String collectorId, UpdateManagedCollectorRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateManagedCollectorWithOptions(workspace, collectorId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a memory.</p>
     * 
     * @param request UpdateMemoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMemoryResponse
     */
    public UpdateMemoryResponse updateMemoryWithOptions(String workspace, String memoryStoreName, String memoryId, UpdateMemoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.metadata)) {
            body.put("metadata", request.metadata);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.text)) {
            body.put("text", request.text);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMemory"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + "/memory/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a memory.</p>
     * 
     * @param request UpdateMemoryRequest
     * @return UpdateMemoryResponse
     */
    public UpdateMemoryResponse updateMemory(String workspace, String memoryStoreName, String memoryId, UpdateMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMemoryWithOptions(workspace, memoryStoreName, memoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a memory store.</p>
     * 
     * @param request UpdateMemoryStoreRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMemoryStoreResponse
     */
    public UpdateMemoryStoreResponse updateMemoryStoreWithOptions(String workspace, String memoryStoreName, UpdateMemoryStoreRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customExtractionStrategies)) {
            body.put("customExtractionStrategies", request.customExtractionStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extractionStrategies)) {
            body.put("extractionStrategies", request.extractionStrategies);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shortTermTtl)) {
            body.put("shortTermTtl", request.shortTermTtl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMemoryStore"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/memorystore/" + com.aliyun.openapiutil.Client.getEncodeParam(memoryStoreName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMemoryStoreResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a memory store.</p>
     * 
     * @param request UpdateMemoryStoreRequest
     * @return UpdateMemoryStoreResponse
     */
    public UpdateMemoryStoreResponse updateMemoryStore(String workspace, String memoryStoreName, UpdateMemoryStoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMemoryStoreWithOptions(workspace, memoryStoreName, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>更新 Mission</p>
     * 
     * @param request UpdateMissionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMissionResponse
     */
    public UpdateMissionResponse updateMissionWithOptions(String name, UpdateMissionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.blueprint)) {
            body.put("blueprint", request.blueprint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configuration)) {
            body.put("configuration", request.configuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalEmployeeName)) {
            body.put("digitalEmployeeName", request.digitalEmployeeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notification)) {
            body.put("notification", request.notification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationPolicy)) {
            body.put("notificationPolicy", request.notificationPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.variables)) {
            body.put("variables", request.variables);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMission"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/mission/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMissionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>更新 Mission</p>
     * 
     * @param request UpdateMissionRequest
     * @return UpdateMissionResponse
     */
    public UpdateMissionResponse updateMission(String name, UpdateMissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMissionWithOptions(name, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a notification policy by using the workspace and the request body that includes the UUID and version. The version is an optimistic lock version number and must match the current record in the backend. Otherwise, an OptimisticLockFailed error is returned. After the update succeeds, the latest policy details are returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a notification policy.</p>
     * 
     * @param request UpdateNotifyPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateNotifyPolicyResponse
     */
    public UpdateNotifyPolicyResponse updateNotifyPolicyWithOptions(UpdateNotifyPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateNotifyPolicy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/api/eventbase/notify-policy/update"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateNotifyPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a notification policy by using the workspace and the request body that includes the UUID and version. The version is an optimistic lock version number and must match the current record in the backend. Otherwise, an OptimisticLockFailed error is returned. After the update succeeds, the latest policy details are returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a notification policy.</p>
     * 
     * @param request UpdateNotifyPolicyRequest
     * @return UpdateNotifyPolicyResponse
     */
    public UpdateNotifyPolicyResponse updateNotifyPolicy(UpdateNotifyPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateNotifyPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a notification policy.</p>
     * 
     * @param request UpdateNotifyStrategyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateNotifyStrategyResponse
     */
    public UpdateNotifyStrategyResponse updateNotifyStrategyWithOptions(String notifyStrategyId, UpdateNotifyStrategyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateNotifyStrategy"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/notifyStrategies/" + com.aliyun.openapiutil.Client.getEncodeParam(notifyStrategyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateNotifyStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a notification policy.</p>
     * 
     * @param request UpdateNotifyStrategyRequest
     * @return UpdateNotifyStrategyResponse
     */
    public UpdateNotifyStrategyResponse updateNotifyStrategy(String notifyStrategyId, UpdateNotifyStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateNotifyStrategyWithOptions(notifyStrategyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an on-call schedule.</p>
     * 
     * @param request UpdateOncallScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOncallScheduleResponse
     */
    public UpdateOncallScheduleResponse updateOncallScheduleWithOptions(String oncallScheduleId, UpdateOncallScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.oncallScheduleName)) {
            body.put("oncallScheduleName", request.oncallScheduleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rotations)) {
            body.put("rotations", request.rotations);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shiftRobotId)) {
            body.put("shiftRobotId", request.shiftRobotId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.substitudes)) {
            body.put("substitudes", request.substitudes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOncallSchedule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedule/" + com.aliyun.openapiutil.Client.getEncodeParam(oncallScheduleId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOncallScheduleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an on-call schedule.</p>
     * 
     * @param request UpdateOncallScheduleRequest
     * @return UpdateOncallScheduleResponse
     */
    public UpdateOncallScheduleResponse updateOncallSchedule(String oncallScheduleId, UpdateOncallScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOncallScheduleWithOptions(oncallScheduleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a pipeline.</p>
     * 
     * @param request UpdatePipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePipelineResponse
     */
    public UpdatePipelineResponse updatePipelineWithOptions(String workspace, String pipelineName, UpdatePipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executePolicy)) {
            body.put("executePolicy", request.executePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pipeline)) {
            body.put("pipeline", request.pipeline);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sink)) {
            body.put("sink", request.sink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePipeline"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/pipeline/" + com.aliyun.openapiutil.Client.getEncodeParam(pipelineName) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a pipeline.</p>
     * 
     * @param request UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    public UpdatePipelineResponse updatePipeline(String workspace, String pipelineName, UpdatePipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePipelineWithOptions(workspace, pipelineName, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a Prometheus instance.</p>
     * 
     * @param request UpdatePrometheusInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePrometheusInstanceResponse
     */
    public UpdatePrometheusInstanceResponse updatePrometheusInstanceWithOptions(String prometheusInstanceId, UpdatePrometheusInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.archiveDuration)) {
            body.put("archiveDuration", request.archiveDuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authFreeReadPolicy)) {
            body.put("authFreeReadPolicy", request.authFreeReadPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authFreeWritePolicy)) {
            body.put("authFreeWritePolicy", request.authFreeWritePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryrun)) {
            body.put("dryrun", request.dryrun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeRead)) {
            body.put("enableAuthFreeRead", request.enableAuthFreeRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeWrite)) {
            body.put("enableAuthFreeWrite", request.enableAuthFreeWrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthToken)) {
            body.put("enableAuthToken", request.enableAuthToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paymentType)) {
            body.put("paymentType", request.paymentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstanceName)) {
            body.put("prometheusInstanceName", request.prometheusInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageDuration)) {
            body.put("storageDuration", request.storageDuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storeConfig)) {
            body.put("storeConfig", request.storeConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePrometheusInstance"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-instances/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusInstanceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePrometheusInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a Prometheus instance.</p>
     * 
     * @param request UpdatePrometheusInstanceRequest
     * @return UpdatePrometheusInstanceResponse
     */
    public UpdatePrometheusInstanceResponse updatePrometheusInstance(String prometheusInstanceId, UpdatePrometheusInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePrometheusInstanceWithOptions(prometheusInstanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the user configuration for Prometheus. Note: Modifying settingKey=financeUsageRegion switches Prometheus usage data to Log Service in the specified region, and historical usage data will no longer be available in the Prometheus console.</p>
     * 
     * @param request UpdatePrometheusUserSettingRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePrometheusUserSettingResponse
     */
    public UpdatePrometheusUserSettingResponse updatePrometheusUserSettingWithOptions(String settingKey, UpdatePrometheusUserSettingRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.settingValue)) {
            query.put("settingValue", request.settingValue);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePrometheusUserSetting"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-user-setting/" + com.aliyun.openapiutil.Client.getEncodeParam(settingKey) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePrometheusUserSettingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the user configuration for Prometheus. Note: Modifying settingKey=financeUsageRegion switches Prometheus usage data to Log Service in the specified region, and historical usage data will no longer be available in the Prometheus console.</p>
     * 
     * @param request UpdatePrometheusUserSettingRequest
     * @return UpdatePrometheusUserSettingResponse
     */
    public UpdatePrometheusUserSettingResponse updatePrometheusUserSetting(String settingKey, UpdatePrometheusUserSettingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePrometheusUserSettingWithOptions(settingKey, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a Prometheus view instance.</p>
     * 
     * @param request UpdatePrometheusViewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePrometheusViewResponse
     */
    public UpdatePrometheusViewResponse updatePrometheusViewWithOptions(String prometheusViewId, UpdatePrometheusViewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authFreeReadPolicy)) {
            body.put("authFreeReadPolicy", request.authFreeReadPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthFreeRead)) {
            body.put("enableAuthFreeRead", request.enableAuthFreeRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuthToken)) {
            body.put("enableAuthToken", request.enableAuthToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusInstances)) {
            body.put("prometheusInstances", request.prometheusInstances);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prometheusViewName)) {
            body.put("prometheusViewName", request.prometheusViewName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            body.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePrometheusView"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/prometheus-views/" + com.aliyun.openapiutil.Client.getEncodeParam(prometheusViewId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePrometheusViewResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus view instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a Prometheus view instance.</p>
     * 
     * @param request UpdatePrometheusViewRequest
     * @return UpdatePrometheusViewResponse
     */
    public UpdatePrometheusViewResponse updatePrometheusView(String prometheusViewId, UpdatePrometheusViewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePrometheusViewWithOptions(prometheusViewId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the application observability service.</p>
     * 
     * @param request UpdateServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateServiceResponse
     */
    public UpdateServiceResponse updateServiceWithOptions(String workspace, String serviceId, UpdateServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceStatus)) {
            body.put("serviceStatus", request.serviceStatus);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateService"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the application observability service.</p>
     * 
     * @param request UpdateServiceRequest
     * @return UpdateServiceResponse
     */
    public UpdateServiceResponse updateService(String workspace, String serviceId, UpdateServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateServiceWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates an existing service association entry.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a service association entry.</p>
     * 
     * @param request UpdateServiceRecordRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateServiceRecordResponse
     */
    public UpdateServiceRecordResponse updateServiceRecordWithOptions(String workspace, String serviceId, UpdateServiceRecordRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recordContent)) {
            body.put("recordContent", request.recordContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recordType)) {
            body.put("recordType", request.recordType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateServiceRecord"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/service/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/record"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateServiceRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates an existing service association entry.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a service association entry.</p>
     * 
     * @param request UpdateServiceRecordRequest
     * @return UpdateServiceRecordResponse
     */
    public UpdateServiceRecordResponse updateServiceRecord(String workspace, String serviceId, UpdateServiceRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateServiceRecordWithOptions(workspace, serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a subscription.</p>
     * 
     * @param request UpdateSubscriptionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSubscriptionResponse
     */
    public UpdateSubscriptionResponse updateSubscriptionWithOptions(String subscriptionId, UpdateSubscriptionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSubscription"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/subscriptions/" + com.aliyun.openapiutil.Client.getEncodeParam(subscriptionId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSubscriptionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a subscription.</p>
     * 
     * @param request UpdateSubscriptionRequest
     * @return UpdateSubscriptionResponse
     */
    public UpdateSubscriptionResponse updateSubscription(String subscriptionId, UpdateSubscriptionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateSubscriptionWithOptions(subscriptionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateThreadRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateThreadResponse
     */
    public UpdateThreadResponse updateThreadWithOptions(String name, String threadId, UpdateThreadRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attributes)) {
            body.put("attributes", request.attributes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateThread"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/digitalEmployee/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/thread/" + com.aliyun.openapiutil.Client.getEncodeParam(threadId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateThreadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateThreadRequest
     * @return UpdateThreadResponse
     */
    public UpdateThreadResponse updateThread(String name, String threadId, UpdateThreadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateThreadWithOptions(name, threadId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an event processing flow.</p>
     * 
     * @param request UpdateTransformerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateTransformerResponse
     */
    public UpdateTransformerResponse updateTransformerWithOptions(String transformerId, UpdateTransformerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(request.body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateTransformer"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers/" + com.aliyun.openapiutil.Client.getEncodeParam(transformerId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateTransformerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an event processing flow.</p>
     * 
     * @param request UpdateTransformerRequest
     * @return UpdateTransformerResponse
     */
    public UpdateTransformerResponse updateTransformer(String transformerId, UpdateTransformerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateTransformerWithOptions(transformerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the execution order of an event processing flow.</p>
     * 
     * @param request UpdateTransformerSortIdRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateTransformerSortIdResponse
     */
    public UpdateTransformerSortIdResponse updateTransformerSortIdWithOptions(String transformerId, UpdateTransformerSortIdRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sortId)) {
            query.put("sortId", request.sortId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspace)) {
            query.put("workspace", request.workspace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateTransformerSortId"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/transformers/" + com.aliyun.openapiutil.Client.getEncodeParam(transformerId) + "/updateSortId"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateTransformerSortIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the execution order of an event processing flow.</p>
     * 
     * @param request UpdateTransformerSortIdRequest
     * @return UpdateTransformerSortIdResponse
     */
    public UpdateTransformerSortIdResponse updateTransformerSortId(String transformerId, UpdateTransformerSortIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateTransformerSortIdWithOptions(transformerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a Umodel.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a Umodel.</p>
     * 
     * @param request UpdateUmodelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateUmodelResponse
     */
    public UpdateUmodelResponse updateUmodelWithOptions(String workspace, UpdateUmodelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateUmodel"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateUmodelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a Umodel.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a Umodel.</p>
     * 
     * @param request UpdateUmodelRequest
     * @return UpdateUmodelResponse
     */
    public UpdateUmodelResponse updateUmodel(String workspace, UpdateUmodelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateUmodelWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the referenced public Umodel schema.</p>
     * 
     * @param request UpsertUmodelCommonSchemaRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpsertUmodelCommonSchemaRefResponse
     */
    public UpsertUmodelCommonSchemaRefResponse upsertUmodelCommonSchemaRefWithOptions(String workspace, UpsertUmodelCommonSchemaRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            query.put("group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpsertUmodelCommonSchemaRef"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/common-schema-ref"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpsertUmodelCommonSchemaRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the referenced public Umodel schema.</p>
     * 
     * @param request UpsertUmodelCommonSchemaRefRequest
     * @return UpsertUmodelCommonSchemaRefResponse
     */
    public UpsertUmodelCommonSchemaRefResponse upsertUmodelCommonSchemaRef(String workspace, UpsertUmodelCommonSchemaRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.upsertUmodelCommonSchemaRefWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Writes Umodel elements.</p>
     * 
     * @param request UpsertUmodelDataRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpsertUmodelDataResponse
     */
    public UpsertUmodelDataResponse upsertUmodelDataWithOptions(String workspace, UpsertUmodelDataRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.method)) {
            query.put("method", request.method);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.elements)) {
            body.put("elements", request.elements);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpsertUmodelData"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/workspace/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/umodel/data"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpsertUmodelDataResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Writes Umodel elements.</p>
     * 
     * @param request UpsertUmodelDataRequest
     * @return UpsertUmodelDataResponse
     */
    public UpsertUmodelDataResponse upsertUmodelData(String workspace, UpsertUmodelDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.upsertUmodelDataWithOptions(workspace, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the on-call calendar. Returns the on-call arrangements for a specified on-call schedule within the queried date range. The response is grouped by shift name, where each key is a shift name and the value is a list of on-call periods for that shift. Each period includes the on-call contact and the start and end times.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the on-call calendar of a specified on-call schedule within a given date range, and returns the contacts and start and end times of each on-call period grouped by shift name.</p>
     * 
     * @param request ViewOncallScheduleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ViewOncallScheduleResponse
     */
    public ViewOncallScheduleResponse viewOncallScheduleWithOptions(String oncallScheduleId, ViewOncallScheduleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("startDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ViewOncallSchedule"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/oncallSchedule/" + com.aliyun.openapiutil.Client.getEncodeParam(oncallScheduleId) + "/calendar"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ViewOncallScheduleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the on-call calendar. Returns the on-call arrangements for a specified on-call schedule within the queried date range. The response is grouped by shift name, where each key is a shift name and the value is a list of on-call periods for that shift. Each period includes the on-call contact and the start and end times.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the on-call calendar of a specified on-call schedule within a given date range, and returns the contacts and start and end times of each on-call period grouped by shift name.</p>
     * 
     * @param request ViewOncallScheduleRequest
     * @return ViewOncallScheduleResponse
     */
    public ViewOncallScheduleResponse viewOncallSchedule(String oncallScheduleId, ViewOncallScheduleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.viewOncallScheduleWithOptions(oncallScheduleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Writes inspection raw text or architecture documents to an entity profile. For architecture documents, fact extraction is completed before this call returns, and summary refresh starts immediately.</p>
     * 
     * <b>summary</b> : 
     * <p>Writes materials to an entity profile.</p>
     * 
     * @param request WriteEntityPortraitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return WriteEntityPortraitResponse
     */
    public WriteEntityPortraitResponse writeEntityPortraitWithOptions(String workspace, String entityType, String entityId, WriteEntityPortraitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dimension)) {
            body.put("dimension", request.dimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.docSlug)) {
            body.put("docSlug", request.docSlug);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kind)) {
            body.put("kind", request.kind);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.occurredAt)) {
            body.put("occurredAt", request.occurredAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.syncIngest)) {
            body.put("syncIngest", request.syncIngest);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "WriteEntityPortrait"),
            new TeaPair("version", "2024-03-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspace) + "/entities/" + com.aliyun.openapiutil.Client.getEncodeParam(entityType) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(entityId) + "/portrait"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new WriteEntityPortraitResponse());
    }

    /**
     * <b>description</b> :
     * <p>Writes inspection raw text or architecture documents to an entity profile. For architecture documents, fact extraction is completed before this call returns, and summary refresh starts immediately.</p>
     * 
     * <b>summary</b> : 
     * <p>Writes materials to an entity profile.</p>
     * 
     * @param request WriteEntityPortraitRequest
     * @return WriteEntityPortraitResponse
     */
    public WriteEntityPortraitResponse writeEntityPortrait(String workspace, String entityType, String entityId, WriteEntityPortraitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.writeEntityPortraitWithOptions(workspace, entityType, entityId, request, headers, runtime);
    }
}
