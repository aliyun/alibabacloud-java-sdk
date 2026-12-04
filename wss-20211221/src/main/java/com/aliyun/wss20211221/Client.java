// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221;

import com.aliyun.tea.*;
import com.aliyun.wss20211221.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "wss";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("wss", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.
     * &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/zh/product/cloud-desktop?#J_8623712560">pricing</a> of Wuying Workspace.
     * If automatic payment is not specified, this operation does not process the payment. You must use the order ID returned by this operation to construct a payment URL and complete the payment. The order takes effect and resources are provisioned only after the payment is completed.</p>
     * 
     * <b>summary</b> : 
     * <p>Places, renews, or modifies orders for specific products such as the monthly duration package of Wuying Workspace Enterprise Edition.</p>
     * 
     * @param tmpReq CreateMultiOrderRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMultiOrderResponse
     */
    public CreateMultiOrderResponse createMultiOrderWithOptions(CreateMultiOrderRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateMultiOrderShrinkRequest request = new CreateMultiOrderShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.properties)) {
            request.propertiesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.properties, "Properties", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channelCookie)) {
            query.put("ChannelCookie", request.channelCookie);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderItems)) {
            query.put("OrderItems", request.orderItems);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderType)) {
            query.put("OrderType", request.orderType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertiesShrink)) {
            query.put("Properties", request.propertiesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resellerOwnerUid)) {
            query.put("ResellerOwnerUid", request.resellerOwnerUid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMultiOrder"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMultiOrderResponse());
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.
     * &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/zh/product/cloud-desktop?#J_8623712560">pricing</a> of Wuying Workspace.
     * If automatic payment is not specified, this operation does not process the payment. You must use the order ID returned by this operation to construct a payment URL and complete the payment. The order takes effect and resources are provisioned only after the payment is completed.</p>
     * 
     * <b>summary</b> : 
     * <p>Places, renews, or modifies orders for specific products such as the monthly duration package of Wuying Workspace Enterprise Edition.</p>
     * 
     * @param request CreateMultiOrderRequest
     * @return CreateMultiOrderResponse
     */
    public CreateMultiOrderResponse createMultiOrder(CreateMultiOrderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createMultiOrderWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation performs a paging query for AI model invocation details of a specified business edition, region, and time range under the current Alibaba Cloud account.</li>
     * <li>You can filter the results by model invocation request ID, requested model, and user ID.</li>
     * <li>Paging query results are returned in descending order of invocation time.</li>
     * <li>By default, the operation queries data from 00:00:00 of the current day in UTC+8 to the current time. The query time range cannot exceed 30 days and cannot be earlier than three calendar months before the current time.</li>
     * <li>The caller can only query data of the primary account to which the current caller identity belongs. You cannot specify other accounts.</li>
     * <li>The product of <code>PageNumber</code> and <code>PageSize</code> cannot exceed 1,000,000.</li>
     * <li>If <code>BizType</code> is not specified, the default value is Enterprise Edition.</li>
     * <li>If <code>GatewayRegion</code> is not specified, the default value is Shanghai for the China site and Singapore for the international site.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for AI model invocation records that meet specified conditions.</p>
     * 
     * @param request DescribeAICallDetailsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeAICallDetailsResponse
     */
    public DescribeAICallDetailsResponse describeAICallDetailsWithOptions(DescribeAICallDetailsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayRegion)) {
            query.put("GatewayRegion", request.gatewayRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelId)) {
            query.put("ModelId", request.modelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchRequestId)) {
            query.put("SearchRequestId", request.searchRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wyIds)) {
            query.put("WyIds", request.wyIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeAICallDetails"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeAICallDetailsResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation performs a paging query for AI model invocation details of a specified business edition, region, and time range under the current Alibaba Cloud account.</li>
     * <li>You can filter the results by model invocation request ID, requested model, and user ID.</li>
     * <li>Paging query results are returned in descending order of invocation time.</li>
     * <li>By default, the operation queries data from 00:00:00 of the current day in UTC+8 to the current time. The query time range cannot exceed 30 days and cannot be earlier than three calendar months before the current time.</li>
     * <li>The caller can only query data of the primary account to which the current caller identity belongs. You cannot specify other accounts.</li>
     * <li>The product of <code>PageNumber</code> and <code>PageSize</code> cannot exceed 1,000,000.</li>
     * <li>If <code>BizType</code> is not specified, the default value is Enterprise Edition.</li>
     * <li>If <code>GatewayRegion</code> is not specified, the default value is Shanghai for the China site and Singapore for the international site.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for AI model invocation records that meet specified conditions.</p>
     * 
     * @param request DescribeAICallDetailsRequest
     * @return DescribeAICallDetailsResponse
     */
    public DescribeAICallDetailsResponse describeAICallDetails(DescribeAICallDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeAICallDetailsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Paging support</strong>: Paging is implemented by using the <code>NextToken</code> and <code>MaxResults</code> parameters. For the first request, set <code>NextToken</code> to an empty string.</li>
     * <li><strong>Filter conditions</strong>: You can use the <code>AgentType</code> and <code>AgentIds</code> parameters to filter the returned list of agents.</li>
     * <li><strong>Status filtering</strong>: You can use the <code>Status</code> parameter to filter agents by status. Valid values: 0 (deleted) and 1 (active).</li>
     * <li><strong>Sorting</strong>: By default, the results are sorted in ascending order by <code>id</code>.</li>
     * <li><strong>Additional parameters for the anonymous version</strong>: The <code>FillInstance</code> parameter is used to automatically populate the bound JVS_COPILOT AgentId for the current logged-on user.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of agents and usage summary information for the current user.</p>
     * 
     * @param request DescribeCreditPackageAgentsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCreditPackageAgentsResponse
     */
    public DescribeCreditPackageAgentsResponse describeCreditPackageAgentsWithOptions(DescribeCreditPackageAgentsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentIds)) {
            query.put("AgentIds", request.agentIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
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
            new TeaPair("action", "DescribeCreditPackageAgents"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCreditPackageAgentsResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Paging support</strong>: Paging is implemented by using the <code>NextToken</code> and <code>MaxResults</code> parameters. For the first request, set <code>NextToken</code> to an empty string.</li>
     * <li><strong>Filter conditions</strong>: You can use the <code>AgentType</code> and <code>AgentIds</code> parameters to filter the returned list of agents.</li>
     * <li><strong>Status filtering</strong>: You can use the <code>Status</code> parameter to filter agents by status. Valid values: 0 (deleted) and 1 (active).</li>
     * <li><strong>Sorting</strong>: By default, the results are sorted in ascending order by <code>id</code>.</li>
     * <li><strong>Additional parameters for the anonymous version</strong>: The <code>FillInstance</code> parameter is used to automatically populate the bound JVS_COPILOT AgentId for the current logged-on user.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of agents and usage summary information for the current user.</p>
     * 
     * @param request DescribeCreditPackageAgentsRequest
     * @return DescribeCreditPackageAgentsResponse
     */
    public DescribeCreditPackageAgentsResponse describeCreditPackageAgents(DescribeCreditPackageAgentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCreditPackageAgentsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries credit usage details based on the dimension specified by <code>UsageType</code> (User, CreditPackage, Agent, or EndUser). The response includes the total amount, remaining amount, and used amount of the current credit package, hourly consumption samples, alert thresholds, and periodic quotas.</p>
     * <ul>
     * <li><strong>User</strong>: The user dimension. Returns the total used amount and remaining amount of all active credit packages for the current user.</li>
     * <li><strong>CreditPackage</strong>: The credit package dimension. Returns the total amount, remaining amount, and consumption samples of the specified credit package instance.</li>
     * <li><strong>Agent</strong>: The agent dimension. Returns the cumulative used amount, current period used amount, quota, and alerts for the specified agent.</li>
     * <li><strong>EndUser</strong>: The Wuying user dimension. Returns the shared credit usage, pay-as-you-go credit usage, and total credit usage for the current period of the Wuying user.
     * <strong>Note</strong>:</li>
     * <li>The <code>InstanceIds</code> parameter can be omitted when <code>UsageType=User</code>. Pass the credit package instance ID when <code>UsageType=CreditPackage</code>, the <code>AgentId</code> when <code>UsageType=Agent</code>, and the <code>WyId</code> when <code>UsageType=EndUser</code>.</li>
     * <li>Anonymous requests support the <code>FillInstance</code> parameter. If <code>InstanceIds</code> is not explicitly passed and <code>FillInstance=true</code>, the server automatically fills in the bound <code>JVS_COPILOT</code> AgentId based on the currently logged-in <code>wyId</code>.</li>
     * <li>Time window constants: The statistical window for <code>dayUsedCredit</code> is <code>now - ONE_DAY_MILLIS</code>, and the statistical window for <code>weekUsedCredit</code> is <code>now - ONE_WEEK_MILLIS</code>.</li>
     * <li>The consumption samples in <code>currentCreditConsumeList</code> are aggregated by hour and may have an asynchronous synchronization delay of up to 5 minutes.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the credit usage of users, credit packages, or agents by specified dimension.</p>
     * 
     * @param request DescribeCreditUsageInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCreditUsageInfoResponse
     */
    public DescribeCreditUsageInfoResponse describeCreditUsageInfoWithOptions(DescribeCreditUsageInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneType)) {
            query.put("SceneType", request.sceneType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usageType)) {
            query.put("UsageType", request.usageType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCreditUsageInfo"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCreditUsageInfoResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries credit usage details based on the dimension specified by <code>UsageType</code> (User, CreditPackage, Agent, or EndUser). The response includes the total amount, remaining amount, and used amount of the current credit package, hourly consumption samples, alert thresholds, and periodic quotas.</p>
     * <ul>
     * <li><strong>User</strong>: The user dimension. Returns the total used amount and remaining amount of all active credit packages for the current user.</li>
     * <li><strong>CreditPackage</strong>: The credit package dimension. Returns the total amount, remaining amount, and consumption samples of the specified credit package instance.</li>
     * <li><strong>Agent</strong>: The agent dimension. Returns the cumulative used amount, current period used amount, quota, and alerts for the specified agent.</li>
     * <li><strong>EndUser</strong>: The Wuying user dimension. Returns the shared credit usage, pay-as-you-go credit usage, and total credit usage for the current period of the Wuying user.
     * <strong>Note</strong>:</li>
     * <li>The <code>InstanceIds</code> parameter can be omitted when <code>UsageType=User</code>. Pass the credit package instance ID when <code>UsageType=CreditPackage</code>, the <code>AgentId</code> when <code>UsageType=Agent</code>, and the <code>WyId</code> when <code>UsageType=EndUser</code>.</li>
     * <li>Anonymous requests support the <code>FillInstance</code> parameter. If <code>InstanceIds</code> is not explicitly passed and <code>FillInstance=true</code>, the server automatically fills in the bound <code>JVS_COPILOT</code> AgentId based on the currently logged-in <code>wyId</code>.</li>
     * <li>Time window constants: The statistical window for <code>dayUsedCredit</code> is <code>now - ONE_DAY_MILLIS</code>, and the statistical window for <code>weekUsedCredit</code> is <code>now - ONE_WEEK_MILLIS</code>.</li>
     * <li>The consumption samples in <code>currentCreditConsumeList</code> are aggregated by hour and may have an asynchronous synchronization delay of up to 5 minutes.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the credit usage of users, credit packages, or agents by specified dimension.</p>
     * 
     * @param request DescribeCreditUsageInfoRequest
     * @return DescribeCreditUsageInfoResponse
     */
    public DescribeCreditUsageInfoResponse describeCreditUsageInfo(DescribeCreditUsageInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCreditUsageInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The periods parameter is in JSON array format. Each element is a PeriodParam object that contains the periodUnit and baseTime fields.</li>
     * <li>The resourceTypes parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The startTime and endTime parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include nextToken, maxResults, pageNo, and pageSize, which are used to control the number of returned results and pagination.</li>
     * <li>If the resourceTypes parameter contains invalid values or the JSON parsing of the periods parameter fails, a SalesClientException is thrown.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves statistics on resource deductions and usage under specified conditions.</p>
     * 
     * @param request DescribeDeductionStatisticRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDeductionStatisticResponse
     */
    public DescribeDeductionStatisticResponse describeDeductionStatisticWithOptions(DescribeDeductionStatisticRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periods)) {
            query.put("Periods", request.periods);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypes)) {
            query.put("ResourceTypes", request.resourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDeductionStatistic"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDeductionStatisticResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The periods parameter is in JSON array format. Each element is a PeriodParam object that contains the periodUnit and baseTime fields.</li>
     * <li>The resourceTypes parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The startTime and endTime parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include nextToken, maxResults, pageNo, and pageSize, which are used to control the number of returned results and pagination.</li>
     * <li>If the resourceTypes parameter contains invalid values or the JSON parsing of the periods parameter fails, a SalesClientException is thrown.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves statistics on resource deductions and usage under specified conditions.</p>
     * 
     * @param request DescribeDeductionStatisticRequest
     * @return DescribeDeductionStatisticResponse
     */
    public DescribeDeductionStatisticResponse describeDeductionStatistic(DescribeDeductionStatisticRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDeductionStatisticWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries logistics address information.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDeliveryAddressResponse
     */
    public DescribeDeliveryAddressResponse describeDeliveryAddressWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDeliveryAddress"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDeliveryAddressResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries logistics address information.</p>
     * @return DescribeDeliveryAddressResponse
     */
    public DescribeDeliveryAddressResponse describeDeliveryAddress() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDeliveryAddressWithOptions(runtime);
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about deduction groups.</p>
     * 
     * @param request DescribeGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGroupsResponse
     */
    public DescribeGroupsResponse describeGroupsWithOptions(DescribeGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupResourceTypes)) {
            query.put("GroupResourceTypes", request.groupResourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupType)) {
            query.put("GroupType", request.groupType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIds)) {
            query.put("ResourceIds", request.resourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.states)) {
            query.put("States", request.states);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timeUsingPeriod)) {
            query.put("TimeUsingPeriod", request.timeUsingPeriod);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGroups"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGroupsResponse());
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about deduction groups.</p>
     * 
     * @param request DescribeGroupsRequest
     * @return DescribeGroupsResponse
     */
    public DescribeGroupsResponse describeGroups(DescribeGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGroupsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Filters instances by resource type, instance, and region, and performs a paging query for the auto-renewal status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the renewal methods.</p>
     * 
     * @param request DescribeInstanceAutoRenewalAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeInstanceAutoRenewalAttributeResponse
     */
    public DescribeInstanceAutoRenewalAttributeResponse describeInstanceAutoRenewalAttributeWithOptions(DescribeInstanceAutoRenewalAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoRenewal)) {
            query.put("AutoRenewal", request.autoRenewal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdList)) {
            query.put("InstanceIdList", request.instanceIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypeList)) {
            query.put("ResourceTypeList", request.resourceTypeList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchRegionId)) {
            query.put("SearchRegionId", request.searchRegionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeInstanceAutoRenewalAttribute"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeInstanceAutoRenewalAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Filters instances by resource type, instance, and region, and performs a paging query for the auto-renewal status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the renewal methods.</p>
     * 
     * @param request DescribeInstanceAutoRenewalAttributeRequest
     * @return DescribeInstanceAutoRenewalAttributeResponse
     */
    public DescribeInstanceAutoRenewalAttributeResponse describeInstanceAutoRenewalAttribute(DescribeInstanceAutoRenewalAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeInstanceAutoRenewalAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries sold instances and their quotas and property by page based on the resource type, instance ID, business resource ID, and status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries sold instances and their quotas and property by page based on the resource type, instance ID, business resource ID, and status.</p>
     * 
     * @param request DescribeInstancesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeInstancesResponse
     */
    public DescribeInstancesResponse describeInstancesWithOptions(DescribeInstancesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.noResourceId)) {
            query.put("NoResourceId", request.noResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyKeyList)) {
            query.put("PropertyKeyList", request.propertyKeyList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIds)) {
            query.put("ResourceIds", request.resourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.stateList)) {
            query.put("StateList", request.stateList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeInstances"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeInstancesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries sold instances and their quotas and property by page based on the resource type, instance ID, business resource ID, and status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries sold instances and their quotas and property by page based on the resource type, instance ID, business resource ID, and status.</p>
     * 
     * @param request DescribeInstancesRequest
     * @return DescribeInstancesResponse
     */
    public DescribeInstancesResponse describeInstances(DescribeInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeInstancesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the prices of Wuying Workspace products for order types such as new purchases, renewals, configuration changes, and unsubscriptions.</p>
     * 
     * @param request DescribeMultiPriceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeMultiPriceResponse
     */
    public DescribeMultiPriceResponse describeMultiPriceWithOptions(DescribeMultiPriceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.orderItems)) {
            query.put("OrderItems", request.orderItems);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderType)) {
            query.put("OrderType", request.orderType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageCode)) {
            query.put("PackageCode", request.packageCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resellerOwnerUid)) {
            query.put("ResellerOwnerUid", request.resellerOwnerUid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeMultiPrice"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeMultiPriceResponse());
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the prices of Wuying Workspace products for order types such as new purchases, renewals, configuration changes, and unsubscriptions.</p>
     * 
     * @param request DescribeMultiPriceRequest
     * @return DescribeMultiPriceResponse
     */
    public DescribeMultiPriceResponse describeMultiPrice(DescribeMultiPriceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeMultiPriceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the deduction details of core-hour packages.</p>
     * 
     * @param request DescribePackageDeductionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribePackageDeductionsResponse
     */
    public DescribePackageDeductionsResponse describePackageDeductionsWithOptions(DescribePackageDeductionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentTypes)) {
            query.put("AgentTypes", request.agentTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumeWyId)) {
            query.put("ConsumeWyId", request.consumeWyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumeWyIds)) {
            query.put("ConsumeWyIds", request.consumeWyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deductionRequestId)) {
            query.put("DeductionRequestId", request.deductionRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deductionTypes)) {
            query.put("DeductionTypes", request.deductionTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupResourceTypes)) {
            query.put("GroupResourceTypes", request.groupResourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdType)) {
            query.put("InstanceIdType", request.instanceIdType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageIds)) {
            query.put("PackageIds", request.packageIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypes)) {
            query.put("ResourceTypes", request.resourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            query.put("RunId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runIdList)) {
            query.put("RunIdList", request.runIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wyId)) {
            query.put("WyId", request.wyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribePackageDeductions"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribePackageDeductionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the deduction details of core-hour packages.</p>
     * 
     * @param request DescribePackageDeductionsRequest
     * @return DescribePackageDeductionsResponse
     */
    public DescribePackageDeductionsResponse describePackageDeductions(DescribePackageDeductionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describePackageDeductionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The <code>periods</code> parameter is in JSON array format. Each element is a <code>PeriodParam</code> object that contains the <code>periodUnit</code> and <code>baseTime</code> fields.</li>
     * <li>The <code>resourceTypes</code> parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The <code>startTime</code> and <code>endTime</code> parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include <code>nextToken</code>, <code>maxResults</code>, <code>pageNo</code>, and <code>pageSize</code>, which are used to control the number of returned results and pagination.</li>
     * <li>If the <code>resourceTypes</code> parameter contains invalid values or the JSON parsing of the <code>periods</code> parameter fails, a <code>SalesClientException</code> is thrown.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries AI credit deductions.</p>
     * 
     * @param request DescribeRunIdDeductionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRunIdDeductionsResponse
     */
    public DescribeRunIdDeductionsResponse describeRunIdDeductionsWithOptions(DescribeRunIdDeductionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentTypes)) {
            query.put("AgentTypes", request.agentTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aliUid)) {
            query.put("AliUid", request.aliUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumeWyId)) {
            query.put("ConsumeWyId", request.consumeWyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumeWyIds)) {
            query.put("ConsumeWyIds", request.consumeWyIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deductionRequestId)) {
            query.put("DeductionRequestId", request.deductionRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deductionTypes)) {
            query.put("DeductionTypes", request.deductionTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByFields)) {
            query.put("GroupByFields", request.groupByFields);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupResourceTypes)) {
            query.put("GroupResourceTypes", request.groupResourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupSeparator)) {
            query.put("GroupSeparator", request.groupSeparator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdType)) {
            query.put("InstanceIdType", request.instanceIdType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageIds)) {
            query.put("PackageIds", request.packageIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypes)) {
            query.put("ResourceTypes", request.resourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            query.put("RunId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runIdList)) {
            query.put("RunIdList", request.runIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wyId)) {
            query.put("WyId", request.wyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRunIdDeductions"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRunIdDeductionsResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The <code>periods</code> parameter is in JSON array format. Each element is a <code>PeriodParam</code> object that contains the <code>periodUnit</code> and <code>baseTime</code> fields.</li>
     * <li>The <code>resourceTypes</code> parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The <code>startTime</code> and <code>endTime</code> parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include <code>nextToken</code>, <code>maxResults</code>, <code>pageNo</code>, and <code>pageSize</code>, which are used to control the number of returned results and pagination.</li>
     * <li>If the <code>resourceTypes</code> parameter contains invalid values or the JSON parsing of the <code>periods</code> parameter fails, a <code>SalesClientException</code> is thrown.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries AI credit deductions.</p>
     * 
     * @param request DescribeRunIdDeductionsRequest
     * @return DescribeRunIdDeductionsResponse
     */
    public DescribeRunIdDeductionsResponse describeRunIdDeductions(DescribeRunIdDeductionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRunIdDeductionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the attributes of an instance.</p>
     * 
     * @param request ModifyInstancePropertiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyInstancePropertiesResponse
     */
    public ModifyInstancePropertiesResponse modifyInstancePropertiesWithOptions(ModifyInstancePropertiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            query.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("Key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            query.put("Value", request.value);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyInstanceProperties"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyInstancePropertiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the attributes of an instance.</p>
     * 
     * @param request ModifyInstancePropertiesRequest
     * @return ModifyInstancePropertiesResponse
     */
    public ModifyInstancePropertiesResponse modifyInstanceProperties(ModifyInstancePropertiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyInstancePropertiesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>You can use this API to set the credit quota for agents of a specific type. Batch configuration for multiple agents is supported.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The AgentType parameter specifies the type of agent for which you want to set the quota, such as JVSClaw or OpenClaw.</li>
     * <li>The AgentIds parameter is an array that can contain up to 100 agent IDs.</li>
     * <li>The CreditQuota parameter specifies the credit quota for each agent.</li>
     * </ul>
     * <h3>Examples</h3>
     * 
     * <b>summary</b> : 
     * <p>Sets the credit quota for specified agents.</p>
     * 
     * @param request SetAgentCreditQuotaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetAgentCreditQuotaResponse
     */
    public SetAgentCreditQuotaResponse setAgentCreditQuotaWithOptions(SetAgentCreditQuotaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentIds)) {
            query.put("AgentIds", request.agentIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.creditQuota)) {
            query.put("CreditQuota", request.creditQuota);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneType)) {
            query.put("SceneType", request.sceneType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetAgentCreditQuota"),
            new TeaPair("version", "2021-12-21"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetAgentCreditQuotaResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>You can use this API to set the credit quota for agents of a specific type. Batch configuration for multiple agents is supported.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The AgentType parameter specifies the type of agent for which you want to set the quota, such as JVSClaw or OpenClaw.</li>
     * <li>The AgentIds parameter is an array that can contain up to 100 agent IDs.</li>
     * <li>The CreditQuota parameter specifies the credit quota for each agent.</li>
     * </ul>
     * <h3>Examples</h3>
     * 
     * <b>summary</b> : 
     * <p>Sets the credit quota for specified agents.</p>
     * 
     * @param request SetAgentCreditQuotaRequest
     * @return SetAgentCreditQuotaResponse
     */
    public SetAgentCreditQuotaResponse setAgentCreditQuota(SetAgentCreditQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setAgentCreditQuotaWithOptions(request, runtime);
    }
}
