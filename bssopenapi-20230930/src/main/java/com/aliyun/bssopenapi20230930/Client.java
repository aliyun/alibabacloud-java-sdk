// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930;

import com.aliyun.tea.*;
import com.aliyun.bssopenapi20230930.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "BssOpenApi";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-hangzhou", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai", "business.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-northeast-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-northeast-2", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-south-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("cn-beijing", "business.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "business.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "business.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "business.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "business.aliyuncs.com"),
            new TeaPair("cn-chengdu", "business.aliyuncs.com"),
            new TeaPair("cn-edge-1", "business.aliyuncs.com"),
            new TeaPair("cn-fujian", "business.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "business.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "business.aliyuncs.com"),
            new TeaPair("cn-hongkong", "business.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "business.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "business.aliyuncs.com"),
            new TeaPair("cn-huhehaote-nebula-1", "business.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "business.aliyuncs.com"),
            new TeaPair("cn-qingdao", "business.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "business.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "business.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "business.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "business.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "business.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "business.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "business.aliyuncs.com"),
            new TeaPair("cn-wuhan", "business.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "business.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "business.aliyuncs.com"),
            new TeaPair("cn-zhangbei", "business.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "business.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "business.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "business.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "business.aliyuncs.com"),
            new TeaPair("eu-central-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("eu-west-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("me-east-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("us-east-1", "business.ap-southeast-1.aliyuncs.com"),
            new TeaPair("us-west-1", "business.ap-southeast-1.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("bssopenapi", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>添加优惠券抵扣标签</p>
     * 
     * @param tmpReq AddCouponDeductTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddCouponDeductTagResponse
     */
    public AddCouponDeductTagResponse addCouponDeductTagWithOptions(AddCouponDeductTagRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        AddCouponDeductTagShrinkRequest request = new AddCouponDeductTagShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.couponId)) {
            query.put("CouponId", request.couponId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddCouponDeductTag"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddCouponDeductTagResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>添加优惠券抵扣标签</p>
     * 
     * @param request AddCouponDeductTagRequest
     * @return AddCouponDeductTagResponse
     */
    public AddCouponDeductTagResponse addCouponDeductTag(AddCouponDeductTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addCouponDeductTagWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>席位新增</p>
     * 
     * @param request AddCreditSeatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddCreditSeatsResponse
     */
    public AddCreditSeatsResponse addCreditSeatsWithOptions(AddCreditSeatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configs)) {
            query.put("Configs", request.configs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.seats)) {
            query.put("Seats", request.seats);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddCreditSeats"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddCreditSeatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>席位新增</p>
     * 
     * @param request AddCreditSeatsRequest
     * @return AddCreditSeatsResponse
     */
    public AddCreditSeatsResponse addCreditSeats(AddCreditSeatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addCreditSeatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Allocates resource instances (instance-based and attached-resource-based) from a source cost center to a destination cost center.</p>
     * 
     * @param tmpReq AllocateCostCenterResourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AllocateCostCenterResourceResponse
     */
    public AllocateCostCenterResourceResponse allocateCostCenterResourceWithOptions(AllocateCostCenterResourceRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        AllocateCostCenterResourceShrinkRequest request = new AllocateCostCenterResourceShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceInstanceList)) {
            request.resourceInstanceListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceInstanceList, "ResourceInstanceList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fromCostCenterId)) {
            body.put("FromCostCenterId", request.fromCostCenterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromOwnerAccountId)) {
            body.put("FromOwnerAccountId", request.fromOwnerAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceInstanceListShrink)) {
            body.put("ResourceInstanceList", request.resourceInstanceListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toCostCenterId)) {
            body.put("ToCostCenterId", request.toCostCenterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AllocateCostCenterResource"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AllocateCostCenterResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Allocates resource instances (instance-based and attached-resource-based) from a source cost center to a destination cost center.</p>
     * 
     * @param request AllocateCostCenterResourceRequest
     * @return AllocateCostCenterResourceResponse
     */
    public AllocateCostCenterResourceResponse allocateCostCenterResource(AllocateCostCenterResourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.allocateCostCenterResourceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Cancels the low balance alert for a fund account.</p>
     * 
     * <b>summary</b> : 
     * <p>Cancels the low balance alert for a fund account.</p>
     * 
     * @param request CancelFundAccountLowAvailableAmountAlarmRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelFundAccountLowAvailableAmountAlarmResponse
     */
    public CancelFundAccountLowAvailableAmountAlarmResponse cancelFundAccountLowAvailableAmountAlarmWithOptions(CancelFundAccountLowAvailableAmountAlarmRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelFundAccountLowAvailableAmountAlarm"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelFundAccountLowAvailableAmountAlarmResponse());
    }

    /**
     * <b>description</b> :
     * <p>Cancels the low balance alert for a fund account.</p>
     * 
     * <b>summary</b> : 
     * <p>Cancels the low balance alert for a fund account.</p>
     * 
     * @param request CancelFundAccountLowAvailableAmountAlarmRequest
     * @return CancelFundAccountLowAvailableAmountAlarmResponse
     */
    public CancelFundAccountLowAvailableAmountAlarmResponse cancelFundAccountLowAvailableAmountAlarm(CancelFundAccountLowAvailableAmountAlarmRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelFundAccountLowAvailableAmountAlarmWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>提货券账户检查是否存在</p>
     * 
     * @param request CheckAccountExistRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckAccountExistResponse
     */
    public CheckAccountExistResponse checkAccountExistWithOptions(CheckAccountExistRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.toUserType)) {
            body.put("ToUserType", request.toUserType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transferAccount)) {
            body.put("TransferAccount", request.transferAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckAccountExist"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckAccountExistResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>提货券账户检查是否存在</p>
     * 
     * @param request CheckAccountExistRequest
     * @return CheckAccountExistResponse
     */
    public CheckAccountExistResponse checkAccountExist(CheckAccountExistRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkAccountExistWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates one or more cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates cost centers.</p>
     * 
     * @param tmpReq CreateCostCenterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCostCenterResponse
     */
    public CreateCostCenterResponse createCostCenterWithOptions(CreateCostCenterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCostCenterShrinkRequest request = new CreateCostCenterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.costCenterEntityList)) {
            request.costCenterEntityListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.costCenterEntityList, "CostCenterEntityList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterEntityListShrink)) {
            query.put("CostCenterEntityList", request.costCenterEntityListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCostCenter"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCostCenterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates one or more cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates cost centers.</p>
     * 
     * @param request CreateCostCenterRequest
     * @return CreateCostCenterResponse
     */
    public CreateCostCenterResponse createCostCenter(CreateCostCenterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCostCenterWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an automatic allocation rule for a financial unit.</p>
     * 
     * @param tmpReq CreateCostCenterRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCostCenterRuleResponse
     */
    public CreateCostCenterRuleResponse createCostCenterRuleWithOptions(CreateCostCenterRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCostCenterRuleShrinkRequest request = new CreateCostCenterRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterExpression)) {
            request.filterExpressionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterExpression, "FilterExpression", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterExpressionShrink)) {
            query.put("FilterExpression", request.filterExpressionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            body.put("CostCenterId", request.costCenterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCostCenterRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCostCenterRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an automatic allocation rule for a financial unit.</p>
     * 
     * @param request CreateCostCenterRuleRequest
     * @return CreateCostCenterRuleResponse
     */
    public CreateCostCenterRuleResponse createCostCenterRule(CreateCostCenterRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCostCenterRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>创建坐席</p>
     * 
     * @param request CreateCreditSeatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCreditSeatResponse
     */
    public CreateCreditSeatResponse createCreditSeatWithOptions(CreateCreditSeatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoRenew)) {
            query.put("AutoRenew", request.autoRenew);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.period)) {
            query.put("Period", request.period);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodUnit)) {
            query.put("PeriodUnit", request.periodUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionConfigs)) {
            query.put("SubscriptionConfigs", request.subscriptionConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCreditSeat"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCreditSeatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>创建坐席</p>
     * 
     * @param request CreateCreditSeatRequest
     * @return CreateCreditSeatResponse
     */
    public CreateCreditSeatResponse createCreditSeat(CreateCreditSeatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCreditSeatWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates the payment relationship for a fund account.</p>
     * 
     * @param tmpReq CreateFundAccountPayRelationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFundAccountPayRelationResponse
     */
    public CreateFundAccountPayRelationResponse createFundAccountPayRelationWithOptions(CreateFundAccountPayRelationRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFundAccountPayRelationShrinkRequest request = new CreateFundAccountPayRelationShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFundAccountPayRelation"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFundAccountPayRelationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates the payment relationship for a fund account.</p>
     * 
     * @param request CreateFundAccountPayRelationRequest
     * @return CreateFundAccountPayRelationResponse
     */
    public CreateFundAccountPayRelationResponse createFundAccountPayRelation(CreateFundAccountPayRelationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFundAccountPayRelationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a fund allocation or revocation for an account.</p>
     * 
     * @param request CreateFundAccountTransferRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFundAccountTransferResponse
     */
    public CreateFundAccountTransferResponse createFundAccountTransferWithOptions(CreateFundAccountTransferRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.amount)) {
            body.put("Amount", request.amount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currency)) {
            body.put("Currency", request.currency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.financeType)) {
            body.put("FinanceType", request.financeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromFundAccountId)) {
            body.put("FromFundAccountId", request.fromFundAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.toFundAccountId)) {
            body.put("ToFundAccountId", request.toFundAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transferType)) {
            body.put("TransferType", request.transferType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFundAccountTransfer"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFundAccountTransferResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a fund allocation or revocation for an account.</p>
     * 
     * @param request CreateFundAccountTransferRequest
     * @return CreateFundAccountTransferResponse
     */
    public CreateFundAccountTransferResponse createFundAccountTransfer(CreateFundAccountTransferRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFundAccountTransferWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Applies for an invoice.</p>
     * 
     * @param tmpReq CreateInvoiceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateInvoiceResponse
     */
    public CreateInvoiceResponse createInvoiceWithOptions(CreateInvoiceRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateInvoiceShrinkRequest request = new CreateInvoiceShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.invoiceCandidateIds)) {
            request.invoiceCandidateIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.invoiceCandidateIds, "InvoiceCandidateIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.recipientEmails)) {
            request.recipientEmailsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.recipientEmails, "RecipientEmails", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.amount)) {
            query.put("Amount", request.amount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceCandidateIdsShrink)) {
            query.put("InvoiceCandidateIds", request.invoiceCandidateIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceMode)) {
            query.put("InvoiceMode", request.invoiceMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceRemark)) {
            query.put("InvoiceRemark", request.invoiceRemark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceTitleId)) {
            query.put("InvoiceTitleId", request.invoiceTitleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceType)) {
            query.put("InvoiceType", request.invoiceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recipientEmailsShrink)) {
            query.put("RecipientEmails", request.recipientEmailsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateInvoice"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateInvoiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Applies for an invoice.</p>
     * 
     * @param request CreateInvoiceRequest
     * @return CreateInvoiceResponse
     */
    public CreateInvoiceResponse createInvoice(CreateInvoiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createInvoiceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>You can subscribe to only one type of billing file at a time.</li>
     * <li>Except for monthly billing PDF files, starting from the day after the subscription is created, a billing file that contains all detailed data from the beginning of the current month to the current day is pushed every day. A full billing file for the entire previous billing cycle is pushed before the 4th day of each month.</li>
     * <li>Monthly billing PDF files for the previous month are pushed before the 4th day of each month.</li>
     * <li>Billing files generated on a daily basis may be delayed. Delayed billing files are pushed on the day after they are generated, and may also include billing files that were delayed and generated on the previous day. Pull the full files for the previous month at the beginning of each month.<blockquote>
     * <p>Apply for permissions by following the instructions in <a href="https://www.alibabacloud.com/help/en/user-center/user-guide/billing-subscription">Billing subscription</a>.</p>
     * </blockquote>
     * </li>
     * <li>This subscription and the billing subscription feature in Expenses and Costs are the same feature, and subscriptions are interoperable.</li>
     * <li>When you subscribe to a directory under a bucket, make sure that the directory naming conventions are met:<ul>
     * <li>Do not use emojis. Use valid UTF-8 characters.</li>
     * <li>Use forward slashes (/) to separate paths and quickly create subdirectories. Do not start a path with a forward slash (/) or a backslash (\), and do not use consecutive forward slashes.</li>
     * <li>Do not use subdirectories named <code>..</code>.</li>
     * <li>Limit the total length to 1 to 254 characters.</li>
     * </ul>
     * </li>
     * <li>File names:<ul>
     * <li><p>Example: <strong>consumeDetailBillV2</strong> (billing item details)</p>
     * <ul>
     * <li><p>Format of the file name pushed every day: <code>{Account UID}_{Site ID}_{Billing type}_{YYYYMM|YYYYMMDD}</code>. Example: <code>169**_2688801000001_consumeDetailBillV2_20190312</code>.</p>
     * </li>
     * <li><p>Format of the complete file name pushed at the beginning of the next month: <code>{Account UID}_{Site ID}_{Billing type}_{YYYYMM|YYYYMM}</code>. Example: <code>169**_2688801000001_consumeDetailBillV2_201903</code>.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li>Monthly billing PDF files are in the .pdf format, and other files are in the .csv format. When the data volume is large, the system automatically splits an exported bill into multiple files and compresses them into one or more ZIP files. The ZIP file names follow the same format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a billing report subscription.</p>
     * 
     * @param request CreateReportDefinitionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateReportDefinitionResponse
     */
    public CreateReportDefinitionResponse createReportDefinitionWithOptions(CreateReportDefinitionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginBillingCycle)) {
            query.put("BeginBillingCycle", request.beginBillingCycle);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeMembers)) {
            query.put("IncludeMembers", request.includeMembers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notSendOnNoData)) {
            query.put("NotSendOnNoData", request.notSendOnNoData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketOwnerAccountId)) {
            query.put("OssBucketOwnerAccountId", request.ossBucketOwnerAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketPath)) {
            query.put("OssBucketPath", request.ossBucketPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportType)) {
            query.put("ReportType", request.reportType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendWithAttach)) {
            query.put("SendWithAttach", request.sendWithAttach);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.splitFileOnUserId)) {
            query.put("SplitFileOnUserId", request.splitFileOnUserId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mcProject)) {
            body.put("McProject", request.mcProject);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcTableName)) {
            body.put("McTableName", request.mcTableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportSourceType)) {
            body.put("ReportSourceType", request.reportSourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateReportDefinition"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateReportDefinitionResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>You can subscribe to only one type of billing file at a time.</li>
     * <li>Except for monthly billing PDF files, starting from the day after the subscription is created, a billing file that contains all detailed data from the beginning of the current month to the current day is pushed every day. A full billing file for the entire previous billing cycle is pushed before the 4th day of each month.</li>
     * <li>Monthly billing PDF files for the previous month are pushed before the 4th day of each month.</li>
     * <li>Billing files generated on a daily basis may be delayed. Delayed billing files are pushed on the day after they are generated, and may also include billing files that were delayed and generated on the previous day. Pull the full files for the previous month at the beginning of each month.<blockquote>
     * <p>Apply for permissions by following the instructions in <a href="https://www.alibabacloud.com/help/en/user-center/user-guide/billing-subscription">Billing subscription</a>.</p>
     * </blockquote>
     * </li>
     * <li>This subscription and the billing subscription feature in Expenses and Costs are the same feature, and subscriptions are interoperable.</li>
     * <li>When you subscribe to a directory under a bucket, make sure that the directory naming conventions are met:<ul>
     * <li>Do not use emojis. Use valid UTF-8 characters.</li>
     * <li>Use forward slashes (/) to separate paths and quickly create subdirectories. Do not start a path with a forward slash (/) or a backslash (\), and do not use consecutive forward slashes.</li>
     * <li>Do not use subdirectories named <code>..</code>.</li>
     * <li>Limit the total length to 1 to 254 characters.</li>
     * </ul>
     * </li>
     * <li>File names:<ul>
     * <li><p>Example: <strong>consumeDetailBillV2</strong> (billing item details)</p>
     * <ul>
     * <li><p>Format of the file name pushed every day: <code>{Account UID}_{Site ID}_{Billing type}_{YYYYMM|YYYYMMDD}</code>. Example: <code>169**_2688801000001_consumeDetailBillV2_20190312</code>.</p>
     * </li>
     * <li><p>Format of the complete file name pushed at the beginning of the next month: <code>{Account UID}_{Site ID}_{Billing type}_{YYYYMM|YYYYMM}</code>. Example: <code>169**_2688801000001_consumeDetailBillV2_201903</code>.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li>Monthly billing PDF files are in the .pdf format, and other files are in the .csv format. When the data volume is large, the system automatically splits an exported bill into multiple files and compresses them into one or more ZIP files. The ZIP file names follow the same format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a billing report subscription.</p>
     * 
     * @param request CreateReportDefinitionRequest
     * @return CreateReportDefinitionResponse
     */
    public CreateReportDefinitionResponse createReportDefinition(CreateReportDefinitionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createReportDefinitionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation is in canary release and is available only to specific whitelisted users. Calling this operation too frequently may cause performance issues such as response timeouts.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a cost center.</p>
     * 
     * @param request DeleteCostCenterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCostCenterResponse
     */
    public DeleteCostCenterResponse deleteCostCenterWithOptions(DeleteCostCenterRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            query.put("CostCenterId", request.costCenterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            query.put("OwnerAccountId", request.ownerAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCostCenter"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCostCenterResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation is in canary release and is available only to specific whitelisted users. Calling this operation too frequently may cause performance issues such as response timeouts.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a cost center.</p>
     * 
     * @param request DeleteCostCenterRequest
     * @return DeleteCostCenterResponse
     */
    public DeleteCostCenterResponse deleteCostCenter(DeleteCostCenterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCostCenterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API is in canary release and is available only to specific whitelisted users. Calling this API too frequently may cause performance issues such as response timeouts.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an automatic allocation rule for a cost center.</p>
     * 
     * @param tmpReq DeleteCostCenterRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCostCenterRuleResponse
     */
    public DeleteCostCenterRuleResponse deleteCostCenterRuleWithOptions(DeleteCostCenterRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteCostCenterRuleShrinkRequest request = new DeleteCostCenterRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterExpression)) {
            request.filterExpressionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterExpression, "FilterExpression", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterExpressionShrink)) {
            query.put("FilterExpression", request.filterExpressionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            body.put("CostCenterId", request.costCenterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCostCenterRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCostCenterRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API is in canary release and is available only to specific whitelisted users. Calling this API too frequently may cause performance issues such as response timeouts.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an automatic allocation rule for a cost center.</p>
     * 
     * @param request DeleteCostCenterRuleRequest
     * @return DeleteCostCenterRuleResponse
     */
    public DeleteCostCenterRuleResponse deleteCostCenterRule(DeleteCostCenterRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCostCenterRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除优惠券的抵扣标签</p>
     * 
     * @param tmpReq DeleteCouponDeductTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCouponDeductTagResponse
     */
    public DeleteCouponDeductTagResponse deleteCouponDeductTagWithOptions(DeleteCouponDeductTagRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteCouponDeductTagShrinkRequest request = new DeleteCouponDeductTagShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagKeys)) {
            request.tagKeysShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagKeys, "TagKeys", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.couponId)) {
            query.put("CouponId", request.couponId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKeysShrink)) {
            query.put("TagKeys", request.tagKeysShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCouponDeductTag"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCouponDeductTagResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除优惠券的抵扣标签</p>
     * 
     * @param request DeleteCouponDeductTagRequest
     * @return DeleteCouponDeductTagResponse
     */
    public DeleteCouponDeductTagResponse deleteCouponDeductTag(DeleteCouponDeductTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCouponDeductTagWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a bill report export subscription.</p>
     * 
     * @param request DeleteReportDefinitionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteReportDefinitionResponse
     */
    public DeleteReportDefinitionResponse deleteReportDefinitionWithOptions(DeleteReportDefinitionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportTaskId)) {
            query.put("ReportTaskId", request.reportTaskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteReportDefinition"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteReportDefinitionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a bill report export subscription.</p>
     * 
     * @param request DeleteReportDefinitionRequest
     * @return DeleteReportDefinitionResponse
     */
    public DeleteReportDefinitionResponse deleteReportDefinition(DeleteReportDefinitionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteReportDefinitionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of coupons.</p>
     * 
     * @param tmpReq DescribeCouponRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCouponResponse
     */
    public DescribeCouponResponse describeCouponWithOptions(DescribeCouponRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeCouponShrinkRequest request = new DescribeCouponShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.couponTemplateIdList)) {
            request.couponTemplateIdListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.couponTemplateIdList, "CouponTemplateIdList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.couponId)) {
            query.put("CouponId", request.couponId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.couponNo)) {
            query.put("CouponNo", request.couponNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.couponTemplateIdListShrink)) {
            query.put("CouponTemplateIdList", request.couponTemplateIdListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.couponType)) {
            query.put("CouponType", request.couponType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.effectiveEndTime)) {
            query.put("EffectiveEndTime", request.effectiveEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.effectiveStartTime)) {
            query.put("EffectiveStartTime", request.effectiveStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireEndDate)) {
            query.put("ExpireEndDate", request.expireEndDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireStartDate)) {
            query.put("ExpireStartDate", request.expireStartDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeShare)) {
            query.put("IncludeShare", request.includeShare);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCoupon"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCouponResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of coupons.</p>
     * 
     * @param request DescribeCouponRequest
     * @return DescribeCouponResponse
     */
    public DescribeCouponResponse describeCoupon(DescribeCouponRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCouponWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the products available for a coupon.</p>
     * 
     * @param tmpReq DescribeCouponItemListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCouponItemListResponse
     */
    public DescribeCouponItemListResponse describeCouponItemListWithOptions(DescribeCouponItemListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeCouponItemListShrinkRequest request = new DescribeCouponItemListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.couponId)) {
            query.put("CouponId", request.couponId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCouponItemList"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCouponItemListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the products available for a coupon.</p>
     * 
     * @param request DescribeCouponItemListRequest
     * @return DescribeCouponItemListResponse
     */
    public DescribeCouponItemListResponse describeCouponItemList(DescribeCouponItemListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCouponItemListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the deduction records of resource plans.</p>
     * 
     * @param tmpReq DescribeDeductLogsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDeductLogsResponse
     */
    public DescribeDeductLogsResponse describeDeductLogsWithOptions(DescribeDeductLogsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeDeductLogsShrinkRequest request = new DescribeDeductLogsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.relationAccountIds)) {
            request.relationAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.relationAccountIds, "RelationAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billInstanceId)) {
            query.put("BillInstanceId", request.billInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingCommodityCode)) {
            body.put("BillingCommodityCode", request.billingCommodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.billingEndTime)) {
            body.put("BillingEndTime", request.billingEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.billingStartTime)) {
            body.put("BillingStartTime", request.billingStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            body.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            body.put("Group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            body.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            body.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relationAccountIdsShrink)) {
            body.put("RelationAccountIds", request.relationAccountIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDeductLogs"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDeductLogsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the deduction records of resource plans.</p>
     * 
     * @param request DescribeDeductLogsRequest
     * @return DescribeDeductLogsResponse
     */
    public DescribeDeductLogsResponse describeDeductLogs(DescribeDeductLogsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDeductLogsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries resource plan instances.</p>
     * 
     * @param tmpReq DescribeFrInstancesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeFrInstancesResponse
     */
    public DescribeFrInstancesResponse describeFrInstancesWithOptions(DescribeFrInstancesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeFrInstancesShrinkRequest request = new DescribeFrInstancesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceTag)) {
            query.put("InstanceTag", request.instanceTag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.capacityType)) {
            body.put("CapacityType", request.capacityType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commodityCode)) {
            body.put("CommodityCode", request.commodityCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cycleType)) {
            body.put("CycleType", request.cycleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            body.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.group)) {
            body.put("Group", request.group);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            body.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            body.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            body.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortField)) {
            body.put("SortField", request.sortField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortRule)) {
            body.put("SortRule", request.sortRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spec)) {
            body.put("Spec", request.spec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            body.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            body.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeFrInstances"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeFrInstancesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries resource plan instances.</p>
     * 
     * @param request DescribeFrInstancesRequest
     * @return DescribeFrInstancesResponse
     */
    public DescribeFrInstancesResponse describeFrInstances(DescribeFrInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeFrInstancesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取客户使用SPN的概述信息</p>
     * 
     * @param tmpReq DescribeUserSpnSummaryInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUserSpnSummaryInfoResponse
     */
    public DescribeUserSpnSummaryInfoResponse describeUserSpnSummaryInfoWithOptions(DescribeUserSpnSummaryInfoRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeUserSpnSummaryInfoShrinkRequest request = new DescribeUserSpnSummaryInfoShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUserSpnSummaryInfo"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUserSpnSummaryInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取客户使用SPN的概述信息</p>
     * 
     * @param request DescribeUserSpnSummaryInfoRequest
     * @return DescribeUserSpnSummaryInfoResponse
     */
    public DescribeUserSpnSummaryInfoResponse describeUserSpnSummaryInfo(DescribeUserSpnSummaryInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUserSpnSummaryInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query available balance of fund account</p>
     * 
     * @param request GetFundAccountAvailableAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountAvailableAmountResponse
     */
    public GetFundAccountAvailableAmountResponse getFundAccountAvailableAmountWithOptions(GetFundAccountAvailableAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountAvailableAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountAvailableAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query available balance of fund account</p>
     * 
     * @param request GetFundAccountAvailableAmountRequest
     * @return GetFundAccountAvailableAmountResponse
     */
    public GetFundAccountAvailableAmountResponse getFundAccountAvailableAmount(GetFundAccountAvailableAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountAvailableAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query allocatable credit limit of a fund account</p>
     * 
     * @param request GetFundAccountCanAllocateCreditAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountCanAllocateCreditAmountResponse
     */
    public GetFundAccountCanAllocateCreditAmountResponse getFundAccountCanAllocateCreditAmountWithOptions(GetFundAccountCanAllocateCreditAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountCanAllocateCreditAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountCanAllocateCreditAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query allocatable credit limit of a fund account</p>
     * 
     * @param request GetFundAccountCanAllocateCreditAmountRequest
     * @return GetFundAccountCanAllocateCreditAmountResponse
     */
    public GetFundAccountCanAllocateCreditAmountResponse getFundAccountCanAllocateCreditAmount(GetFundAccountCanAllocateCreditAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountCanAllocateCreditAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the reclaimable amount of a fund account.</p>
     * 
     * @param request GetFundAccountCanRecycleAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountCanRecycleAmountResponse
     */
    public GetFundAccountCanRecycleAmountResponse getFundAccountCanRecycleAmountWithOptions(GetFundAccountCanRecycleAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currency)) {
            body.put("Currency", request.currency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recycleFromFundAccountId)) {
            body.put("RecycleFromFundAccountId", request.recycleFromFundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountCanRecycleAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountCanRecycleAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the reclaimable amount of a fund account.</p>
     * 
     * @param request GetFundAccountCanRecycleAmountRequest
     * @return GetFundAccountCanRecycleAmountResponse
     */
    public GetFundAccountCanRecycleAmountResponse getFundAccountCanRecycleAmount(GetFundAccountCanRecycleAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountCanRecycleAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the transferable amount of a fund account.</p>
     * 
     * @param request GetFundAccountCanTransferAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountCanTransferAmountResponse
     */
    public GetFundAccountCanTransferAmountResponse getFundAccountCanTransferAmountWithOptions(GetFundAccountCanTransferAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currency)) {
            body.put("Currency", request.currency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountCanTransferAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountCanTransferAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the transferable amount of a fund account.</p>
     * 
     * @param request GetFundAccountCanTransferAmountRequest
     * @return GetFundAccountCanTransferAmountResponse
     */
    public GetFundAccountCanTransferAmountResponse getFundAccountCanTransferAmount(GetFundAccountCanTransferAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountCanTransferAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query Withdrawable Amount of Fund Account</p>
     * 
     * @param request GetFundAccountCanWithdrawAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountCanWithdrawAmountResponse
     */
    public GetFundAccountCanWithdrawAmountResponse getFundAccountCanWithdrawAmountWithOptions(GetFundAccountCanWithdrawAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountCanWithdrawAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountCanWithdrawAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query Withdrawable Amount of Fund Account</p>
     * 
     * @param request GetFundAccountCanWithdrawAmountRequest
     * @return GetFundAccountCanWithdrawAmountResponse
     */
    public GetFundAccountCanWithdrawAmountResponse getFundAccountCanWithdrawAmount(GetFundAccountCanWithdrawAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountCanWithdrawAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the low balance alert for a fund account.</p>
     * 
     * @param request GetFundAccountLowAvailableAmountAlarmRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountLowAvailableAmountAlarmResponse
     */
    public GetFundAccountLowAvailableAmountAlarmResponse getFundAccountLowAvailableAmountAlarmWithOptions(GetFundAccountLowAvailableAmountAlarmRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountLowAvailableAmountAlarm"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountLowAvailableAmountAlarmResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the low balance alert for a fund account.</p>
     * 
     * @param request GetFundAccountLowAvailableAmountAlarmRequest
     * @return GetFundAccountLowAvailableAmountAlarmResponse
     */
    public GetFundAccountLowAvailableAmountAlarmResponse getFundAccountLowAvailableAmountAlarm(GetFundAccountLowAvailableAmountAlarmRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountLowAvailableAmountAlarmWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the transaction details of a fund account.</p>
     * 
     * @param tmpReq GetFundAccountTransactionDetailsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFundAccountTransactionDetailsResponse
     */
    public GetFundAccountTransactionDetailsResponse getFundAccountTransactionDetailsWithOptions(GetFundAccountTransactionDetailsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetFundAccountTransactionDetailsShrinkRequest request = new GetFundAccountTransactionDetailsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.transactionChannelList)) {
            request.transactionChannelListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.transactionChannelList, "TransactionChannelList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.transactionTypeList)) {
            request.transactionTypeListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.transactionTypeList, "TransactionTypeList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billNumber)) {
            body.put("BillNumber", request.billNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.channelTransactionNumber)) {
            body.put("ChannelTransactionNumber", request.channelTransactionNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            body.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            body.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transactionChannelListShrink)) {
            body.put("TransactionChannelList", request.transactionChannelListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transactionDirection)) {
            body.put("TransactionDirection", request.transactionDirection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transactionNumber)) {
            body.put("TransactionNumber", request.transactionNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transactionType)) {
            body.put("TransactionType", request.transactionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transactionTypeListShrink)) {
            body.put("TransactionTypeList", request.transactionTypeListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFundAccountTransactionDetails"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFundAccountTransactionDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the transaction details of a fund account.</p>
     * 
     * @param request GetFundAccountTransactionDetailsRequest
     * @return GetFundAccountTransactionDetailsResponse
     */
    public GetFundAccountTransactionDetailsResponse getFundAccountTransactionDetails(GetFundAccountTransactionDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFundAccountTransactionDetailsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specific order for a user or a distribution customer.</p>
     * 
     * @param request GetOrderDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrderDetailResponse
     */
    public GetOrderDetailResponse getOrderDetailWithOptions(GetOrderDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.memberUid)) {
            query.put("MemberUid", request.memberUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrderDetail"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrderDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specific order for a user or a distribution customer.</p>
     * 
     * @param request GetOrderDetailRequest
     * @return GetOrderDetailResponse
     */
    public GetOrderDetailResponse getOrderDetail(GetOrderDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOrderDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the orders of users or reseller customers. By default, this operation queries orders created within the last hour. To query orders over a longer period, specify the CreateTimeStart and CreateTimeEnd parameters.</p>
     * 
     * @param request GetOrdersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrdersResponse
     */
    public GetOrdersResponse getOrdersWithOptions(GetOrdersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createTimeEnd)) {
            query.put("CreateTimeEnd", request.createTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createTimeStart)) {
            query.put("CreateTimeStart", request.createTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memberUid)) {
            query.put("MemberUid", request.memberUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderType)) {
            query.put("OrderType", request.orderType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paymentStatus)) {
            query.put("PaymentStatus", request.paymentStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrders"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrdersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the orders of users or reseller customers. By default, this operation queries orders created within the last hour. To query orders over a longer period, specify the CreateTimeStart and CreateTimeEnd parameters.</p>
     * 
     * @param request GetOrdersRequest
     * @return GetOrdersResponse
     */
    public GetOrdersResponse getOrders(GetOrdersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOrdersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划及可抵扣商品信息</p>
     * 
     * @param tmpReq GetSavingPlanDeductableCommodityRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSavingPlanDeductableCommodityResponse
     */
    public GetSavingPlanDeductableCommodityResponse getSavingPlanDeductableCommodityWithOptions(GetSavingPlanDeductableCommodityRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetSavingPlanDeductableCommodityShrinkRequest request = new GetSavingPlanDeductableCommodityShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSavingPlanDeductableCommodity"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSavingPlanDeductableCommodityResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划及可抵扣商品信息</p>
     * 
     * @param request GetSavingPlanDeductableCommodityRequest
     * @return GetSavingPlanDeductableCommodityResponse
     */
    public GetSavingPlanDeductableCommodityResponse getSavingPlanDeductableCommodity(GetSavingPlanDeductableCommodityRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSavingPlanDeductableCommodityWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划实例共享账号信息</p>
     * 
     * @param tmpReq GetSavingPlanShareAccountsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSavingPlanShareAccountsResponse
     */
    public GetSavingPlanShareAccountsResponse getSavingPlanShareAccountsWithOptions(GetSavingPlanShareAccountsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetSavingPlanShareAccountsShrinkRequest request = new GetSavingPlanShareAccountsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spnInstanceCode)) {
            query.put("SpnInstanceCode", request.spnInstanceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSavingPlanShareAccounts"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSavingPlanShareAccountsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划实例共享账号信息</p>
     * 
     * @param request GetSavingPlanShareAccountsRequest
     * @return GetSavingPlanShareAccountsResponse
     */
    public GetSavingPlanShareAccountsResponse getSavingPlanShareAccounts(GetSavingPlanShareAccountsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSavingPlanShareAccountsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划实例客户自定义规则</p>
     * 
     * @param tmpReq GetSavingPlanUserDeductRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSavingPlanUserDeductRuleResponse
     */
    public GetSavingPlanUserDeductRuleResponse getSavingPlanUserDeductRuleWithOptions(GetSavingPlanUserDeductRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetSavingPlanUserDeductRuleShrinkRequest request = new GetSavingPlanUserDeductRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spnInstanceCode)) {
            query.put("SpnInstanceCode", request.spnInstanceCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSavingPlanUserDeductRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSavingPlanUserDeductRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>获取节省计划实例客户自定义规则</p>
     * 
     * @param request GetSavingPlanUserDeductRuleRequest
     * @return GetSavingPlanUserDeductRuleResponse
     */
    public GetSavingPlanUserDeductRuleResponse getSavingPlanUserDeductRule(GetSavingPlanUserDeductRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSavingPlanUserDeductRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>The final billing details for the current month are generated at 12:00 on the 3rd day of the following month. Query results before this time are for reference only and must not be used as the basis for reconciliation. Minor scenarios may occur during the month, including but not limited to delayed billing, refunds, adjustments, and overdue payment write-offs.</li>
     * <li>Billing details are updated with a 24-hour delay compared to actual expense consumption. Information related to instance IDs, such as resource names, is updated with a 48-hour delay.</li>
     * <li>Billing data does not support providing the specific expenses for each attached resource, such as domain names, buckets, and EIPs, of cloud products that support split billing, such as CDN, OSS, and Internet Shared Bandwidth. To view statistics that include attached resource data, go to the split bill details.</li>
     * <li>Data for the last 18 months is supported.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the aggregation dimension, product billing methods, and billing data. A null value or an unreturned field does not indicate that the value is zero.</li>
     * <li>This operation uses the field glossary of the new billing version. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new billing version</a>. The English paths in the help documentation are OSS subscribe fields. The parameter names, field names, and return structures of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the consumption summary for a specified billing month or billing date, and supports viewing expenses by dimensions such as billing item, resource, product, and account.</p>
     * 
     * @param tmpReq ListConsumeDetailSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumeDetailSummaryResponse
     */
    public ListConsumeDetailSummaryResponse listConsumeDetailSummaryWithOptions(ListConsumeDetailSummaryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListConsumeDetailSummaryShrinkRequest request = new ListConsumeDetailSummaryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.commonFilters)) {
            request.commonFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.commonFilters, "CommonFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.period)) {
            request.periodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.period, "Period", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commonFiltersShrink)) {
            query.put("CommonFilters", request.commonFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dimensionType)) {
            query.put("DimensionType", request.dimensionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodShrink)) {
            query.put("Period", request.periodShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumeDetailSummary"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumeDetailSummaryResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>The final billing details for the current month are generated at 12:00 on the 3rd day of the following month. Query results before this time are for reference only and must not be used as the basis for reconciliation. Minor scenarios may occur during the month, including but not limited to delayed billing, refunds, adjustments, and overdue payment write-offs.</li>
     * <li>Billing details are updated with a 24-hour delay compared to actual expense consumption. Information related to instance IDs, such as resource names, is updated with a 48-hour delay.</li>
     * <li>Billing data does not support providing the specific expenses for each attached resource, such as domain names, buckets, and EIPs, of cloud products that support split billing, such as CDN, OSS, and Internet Shared Bandwidth. To view statistics that include attached resource data, go to the split bill details.</li>
     * <li>Data for the last 18 months is supported.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the aggregation dimension, product billing methods, and billing data. A null value or an unreturned field does not indicate that the value is zero.</li>
     * <li>This operation uses the field glossary of the new billing version. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new billing version</a>. The English paths in the help documentation are OSS subscribe fields. The parameter names, field names, and return structures of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the consumption summary for a specified billing month or billing date, and supports viewing expenses by dimensions such as billing item, resource, product, and account.</p>
     * 
     * @param request ListConsumeDetailSummaryRequest
     * @return ListConsumeDetailSummaryResponse
     */
    public ListConsumeDetailSummaryResponse listConsumeDetailSummary(ListConsumeDetailSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listConsumeDetailSummaryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>The final bill detail data for the current month is generated at 12:00 on the 3rd day of the next month. Query results before this time are for reference only and cannot be used as the basis for reconciliation. During the month, a few scenarios may occur, including but not limited to delayed billing, refunds, adjustments, and overdue payment write-offs.</li>
     * <li>Bill detail data is updated with a 24-hour delay compared to actual expense consumption. Information related to instance IDs (resource names) is updated with a 48-hour delay.</li>
     * <li>Bill data does not support providing specific expenses for each attached resource (such as domain name, bucket, and EIP) of cloud products that support split billing (such as CDN, OSS, and Internet Shared Bandwidth). To view statistics that include attached resource data, go to the split bill details.</li>
     * <li>Data for the last 18 months is supported.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the aggregation dimension, product Billable methods, and bill data. A null value or an unreturned field does not indicate that the value is zero.</li>
     * <li>This operation uses the field Glossary of the new version of bills. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The English path in the help documentation refers to OSS subscribe fields. For the parameter names, field names, and return structure of this operation, refer to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the consumption summary for a specified billing month or date. You can view expenses by dimensions such as billing item, resource, product, and account. We recommend that you use the ListConsumeDetailSummary operation because this operation is scheduled to be deprecated.</p>
     * 
     * @param tmpReq ListConsumeSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumeSummaryResponse
     */
    public ListConsumeSummaryResponse listConsumeSummaryWithOptions(ListConsumeSummaryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListConsumeSummaryShrinkRequest request = new ListConsumeSummaryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.commonFilters)) {
            request.commonFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.commonFilters, "CommonFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.period)) {
            request.periodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.period, "Period", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commonFiltersShrink)) {
            query.put("CommonFilters", request.commonFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dimensionType)) {
            query.put("DimensionType", request.dimensionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodShrink)) {
            query.put("Period", request.periodShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumeSummary"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumeSummaryResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>The final bill detail data for the current month is generated at 12:00 on the 3rd day of the next month. Query results before this time are for reference only and cannot be used as the basis for reconciliation. During the month, a few scenarios may occur, including but not limited to delayed billing, refunds, adjustments, and overdue payment write-offs.</li>
     * <li>Bill detail data is updated with a 24-hour delay compared to actual expense consumption. Information related to instance IDs (resource names) is updated with a 48-hour delay.</li>
     * <li>Bill data does not support providing specific expenses for each attached resource (such as domain name, bucket, and EIP) of cloud products that support split billing (such as CDN, OSS, and Internet Shared Bandwidth). To view statistics that include attached resource data, go to the split bill details.</li>
     * <li>Data for the last 18 months is supported.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the aggregation dimension, product Billable methods, and bill data. A null value or an unreturned field does not indicate that the value is zero.</li>
     * <li>This operation uses the field Glossary of the new version of bills. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The English path in the help documentation refers to OSS subscribe fields. For the parameter names, field names, and return structure of this operation, refer to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the consumption summary for a specified billing month or date. You can view expenses by dimensions such as billing item, resource, product, and account. We recommend that you use the ListConsumeDetailSummary operation because this operation is scheduled to be deprecated.</p>
     * 
     * @param request ListConsumeSummaryRequest
     * @return ListConsumeSummaryResponse
     */
    public ListConsumeSummaryResponse listConsumeSummary(ListConsumeSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listConsumeSummaryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询优惠券设置的抵扣标签</p>
     * 
     * @param tmpReq ListCouponDeductTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCouponDeductTagResponse
     */
    public ListCouponDeductTagResponse listCouponDeductTagWithOptions(ListCouponDeductTagRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListCouponDeductTagShrinkRequest request = new ListCouponDeductTagShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.couponId)) {
            query.put("CouponId", request.couponId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCouponDeductTag"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCouponDeductTagResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询优惠券设置的抵扣标签</p>
     * 
     * @param request ListCouponDeductTagRequest
     * @return ListCouponDeductTagResponse
     */
    public ListCouponDeductTagResponse listCouponDeductTag(ListCouponDeductTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listCouponDeductTagWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of fund accounts.</p>
     * 
     * @param request ListFundAccountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFundAccountResponse
     */
    public ListFundAccountResponse listFundAccountWithOptions(ListFundAccountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.queryOnlyInUse)) {
            body.put("QueryOnlyInUse", request.queryOnlyInUse);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryOnlyManage)) {
            body.put("QueryOnlyManage", request.queryOnlyManage);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFundAccount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFundAccountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of fund accounts.</p>
     * 
     * @param request ListFundAccountRequest
     * @return ListFundAccountResponse
     */
    public ListFundAccountResponse listFundAccount(ListFundAccountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listFundAccountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the payment relationships of an account.</p>
     * 
     * @param request ListFundAccountPayRelationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFundAccountPayRelationResponse
     */
    public ListFundAccountPayRelationResponse listFundAccountPayRelationWithOptions(ListFundAccountPayRelationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFundAccountPayRelation"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFundAccountPayRelationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the payment relationships of an account.</p>
     * 
     * @param request ListFundAccountPayRelationRequest
     * @return ListFundAccountPayRelationResponse
     */
    public ListFundAccountPayRelationResponse listFundAccountPayRelation(ListFundAccountPayRelationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listFundAccountPayRelationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries invoice object data that can be used for invoicing.</p>
     * 
     * @param tmpReq ListInvoiceCandidateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListInvoiceCandidateResponse
     */
    public ListInvoiceCandidateResponse listInvoiceCandidateWithOptions(ListInvoiceCandidateRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListInvoiceCandidateShrinkRequest request = new ListInvoiceCandidateShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.billingCycles)) {
            request.billingCyclesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.billingCycles, "BillingCycles", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.businessIds)) {
            request.businessIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.businessIds, "BusinessIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.invoiceIssuers)) {
            request.invoiceIssuersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.invoiceIssuers, "InvoiceIssuers", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.status)) {
            request.statusShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.status, "Status", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.types)) {
            request.typesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.types, "Types", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingCyclesShrink)) {
            query.put("BillingCycles", request.billingCyclesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessIdsShrink)) {
            query.put("BusinessIds", request.businessIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invoiceIssuersShrink)) {
            query.put("InvoiceIssuers", request.invoiceIssuersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusShrink)) {
            query.put("Status", request.statusShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.typesShrink)) {
            query.put("Types", request.typesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListInvoiceCandidate"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListInvoiceCandidateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries invoice object data that can be used for invoicing.</p>
     * 
     * @param request ListInvoiceCandidateRequest
     * @return ListInvoiceCandidateResponse
     */
    public ListInvoiceCandidateResponse listInvoiceCandidate(ListInvoiceCandidateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listInvoiceCandidateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available invoice titles.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListInvoiceTitleResponse
     */
    public ListInvoiceTitleResponse listInvoiceTitleWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListInvoiceTitle"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListInvoiceTitleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available invoice titles.</p>
     * @return ListInvoiceTitleResponse
     */
    public ListInvoiceTitleResponse listInvoiceTitle() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listInvoiceTitleWithOptions(runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of subscribed reports.</p>
     * 
     * @param request ListReportDefinitionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListReportDefinitionsResponse
     */
    public ListReportDefinitionsResponse listReportDefinitionsWithOptions(ListReportDefinitionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListReportDefinitions"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListReportDefinitionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of subscribed reports.</p>
     * 
     * @param request ListReportDefinitionsRequest
     * @return ListReportDefinitionsResponse
     */
    public ListReportDefinitionsResponse listReportDefinitions(ListReportDefinitionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listReportDefinitionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>This operation aggregates split bill records by day or by month, and can be used to view the cost attribution of split resources. For products that support automatic splitting, you can view costs by attached resource, such as OSS buckets, CDN domain names, and EIPs of Internet Shared Bandwidth. For the supported scope, refer to <a href="https://www.alibabacloud.com/help/en/user-center/splitting-bill">Split bill details</a>.</li>
     * <li>The final split bill data for the current month is generated at 12:00 on the 4th day of the following month. Query results before this time are for reference only and shall not be used as the final basis for reconciliation. The generation of attached resource costs is delayed. If the data is incomplete, query again after the data is updated.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the product billing method, splitting rules, and bill data. A null value or an unreturned field does not mean the value is zero. Information such as public IP, private IP, and resource names also depends on the resource information query capability of the product.</li>
     * <li>This operation uses the field terminology of the new version of bills. For related concepts, see <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The parameter names and response structure of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the split bill summary for a specified billing month or billing date, allowing you to view the costs of resources and split items and filter by product, account, financial unit, resource group, and tag.</p>
     * 
     * @param tmpReq ListSplitDetailSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSplitDetailSummaryResponse
     */
    public ListSplitDetailSummaryResponse listSplitDetailSummaryWithOptions(ListSplitDetailSummaryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListSplitDetailSummaryShrinkRequest request = new ListSplitDetailSummaryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.commonFilters)) {
            request.commonFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.commonFilters, "CommonFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.costCategoriesFilters)) {
            request.costCategoriesFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.costCategoriesFilters, "CostCategoriesFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.period)) {
            request.periodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.period, "Period", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagFilters)) {
            request.tagFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagFilters, "TagFilters", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commonFiltersShrink)) {
            query.put("CommonFilters", request.commonFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.costCategoriesFiltersShrink)) {
            query.put("CostCategoriesFilters", request.costCategoriesFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodShrink)) {
            query.put("Period", request.periodShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagFiltersShrink)) {
            query.put("TagFilters", request.tagFiltersShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSplitDetailSummary"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSplitDetailSummaryResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>This operation aggregates split bill records by day or by month, and can be used to view the cost attribution of split resources. For products that support automatic splitting, you can view costs by attached resource, such as OSS buckets, CDN domain names, and EIPs of Internet Shared Bandwidth. For the supported scope, refer to <a href="https://www.alibabacloud.com/help/en/user-center/splitting-bill">Split bill details</a>.</li>
     * <li>The final split bill data for the current month is generated at 12:00 on the 4th day of the following month. Query results before this time are for reference only and shall not be used as the final basis for reconciliation. The generation of attached resource costs is delayed. If the data is incomplete, query again after the data is updated.</li>
     * <li>Amounts, usage, and durations are returned as character strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the product billing method, splitting rules, and bill data. A null value or an unreturned field does not mean the value is zero. Information such as public IP, private IP, and resource names also depends on the resource information query capability of the product.</li>
     * <li>This operation uses the field terminology of the new version of bills. For related concepts, see <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The parameter names and response structure of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the split bill summary for a specified billing month or billing date, allowing you to view the costs of resources and split items and filter by product, account, financial unit, resource group, and tag.</p>
     * 
     * @param request ListSplitDetailSummaryRequest
     * @return ListSplitDetailSummaryResponse
     */
    public ListSplitDetailSummaryResponse listSplitDetailSummary(ListSplitDetailSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listSplitDetailSummaryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>This operation aggregates split bill records by day or by month, and can be actively used to view the cost attribution of split resources. For products that support automatic splitting, you can view costs by attached resource, such as OSS buckets, CDN domain names, and EIPs of Internet Shared Bandwidth. The supported scope is subject to the <a href="https://www.alibabacloud.com/help/en/user-center/splitting-bill">Split bill details</a> documentation.</li>
     * <li>The final split bill data for the current month is generated at 12:00 on the 4th day of the following month. Query results before this time are for reference only and shall not be used as the final basis for reconciliation. The generation of attached resource costs is delayed. If the data is incomplete, query again after the data is updated.</li>
     * <li>Amounts, usage, and durations are returned as strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the billing methods of the product, splitting rules, and bill data. Null values or unreturned fields do not indicate that the value is zero. Information such as public IP addresses, private IP addresses, and resource names also depends on the resource information query capability of the product.</li>
     * <li>This operation uses the field Glossary of the new version of bills. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The parameter names and response structure of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the split bill summary for a specified billing month or billing date. This operation allows you to view the costs of resources and split items, and filter the results by product, account, financial unit, resource group, and tag. We recommend that you use the ListSplitDetailSummary operation because the current operation is scheduled to be deprecated.</p>
     * 
     * @param tmpReq ListSplitSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSplitSummaryResponse
     */
    public ListSplitSummaryResponse listSplitSummaryWithOptions(ListSplitSummaryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListSplitSummaryShrinkRequest request = new ListSplitSummaryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.commonFilters)) {
            request.commonFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.commonFilters, "CommonFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.costCategoriesFilters)) {
            request.costCategoriesFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.costCategoriesFilters, "CostCategoriesFilters", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.period)) {
            request.periodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.period, "Period", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagFilters)) {
            request.tagFiltersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagFilters, "TagFilters", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commonFiltersShrink)) {
            query.put("CommonFilters", request.commonFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.costCategoriesFiltersShrink)) {
            query.put("CostCategoriesFilters", request.costCategoriesFiltersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodShrink)) {
            query.put("Period", request.periodShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagFiltersShrink)) {
            query.put("TagFilters", request.tagFiltersShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSplitSummary"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSplitSummaryResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>This operation aggregates split bill records by day or by month, and can be actively used to view the cost attribution of split resources. For products that support automatic splitting, you can view costs by attached resource, such as OSS buckets, CDN domain names, and EIPs of Internet Shared Bandwidth. The supported scope is subject to the <a href="https://www.alibabacloud.com/help/en/user-center/splitting-bill">Split bill details</a> documentation.</li>
     * <li>The final split bill data for the current month is generated at 12:00 on the 4th day of the following month. Query results before this time are for reference only and shall not be used as the final basis for reconciliation. The generation of attached resource costs is delayed. If the data is incomplete, query again after the data is updated.</li>
     * <li>Amounts, usage, and durations are returned as strings. Use decimal numeric types to process amounts to avoid precision loss caused by binary floating-point numbers.</li>
     * <li>Whether a field has a value depends on the billing methods of the product, splitting rules, and bill data. Null values or unreturned fields do not indicate that the value is zero. Information such as public IP addresses, private IP addresses, and resource names also depends on the resource information query capability of the product.</li>
     * <li>This operation uses the field Glossary of the new version of bills. For related concepts, refer to <a href="https://www.alibabacloud.com/help/en/user-center/v2-version-bill-field-description">Differences and field descriptions of the new version of bills</a>. The parameter names and response structure of this operation are subject to this topic.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the split bill summary for a specified billing month or billing date. This operation allows you to view the costs of resources and split items, and filter the results by product, account, financial unit, resource group, and tag. We recommend that you use the ListSplitDetailSummary operation because the current operation is scheduled to be deprecated.</p>
     * 
     * @param request ListSplitSummaryRequest
     * @return ListSplitSummaryResponse
     */
    public ListSplitSummaryResponse listSplitSummary(ListSplitSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listSplitSummaryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies one or more cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies one or more cost centers.</p>
     * 
     * @param tmpReq ModifyCostCenterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyCostCenterResponse
     */
    public ModifyCostCenterResponse modifyCostCenterWithOptions(ModifyCostCenterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ModifyCostCenterShrinkRequest request = new ModifyCostCenterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.costCenterEntityList)) {
            request.costCenterEntityListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.costCenterEntityList, "CostCenterEntityList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterEntityListShrink)) {
            query.put("CostCenterEntityList", request.costCenterEntityListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyCostCenter"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyCostCenterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies one or more cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies one or more cost centers.</p>
     * 
     * @param request ModifyCostCenterRequest
     * @return ModifyCostCenterResponse
     */
    public ModifyCostCenterResponse modifyCostCenter(ModifyCostCenterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyCostCenterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies one or more financial units.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the automatic allocation rule of a financial unit.</p>
     * 
     * @param tmpReq ModifyCostCenterRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyCostCenterRuleResponse
     */
    public ModifyCostCenterRuleResponse modifyCostCenterRuleWithOptions(ModifyCostCenterRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ModifyCostCenterRuleShrinkRequest request = new ModifyCostCenterRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterExpression)) {
            request.filterExpressionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterExpression, "FilterExpression", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterExpressionShrink)) {
            query.put("FilterExpression", request.filterExpressionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            body.put("CostCenterId", request.costCenterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            body.put("OwnerAccountId", request.ownerAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyCostCenterRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyCostCenterRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies one or more financial units.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the automatic allocation rule of a financial unit.</p>
     * 
     * @param request ModifyCostCenterRuleRequest
     * @return ModifyCostCenterRuleResponse
     */
    public ModifyCostCenterRuleResponse modifyCostCenterRule(ModifyCostCenterRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyCostCenterRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>对客订单支付接口</p>
     * 
     * @param request PayOrderRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PayOrderResponse
     */
    public PayOrderResponse payOrderWithOptions(PayOrderRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.buyerId)) {
            query.put("BuyerId", request.buyerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paySubmitUid)) {
            query.put("PaySubmitUid", request.paySubmitUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payerId)) {
            query.put("PayerId", request.payerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            query.put("Token", request.token);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PayOrder"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PayOrderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>对客订单支付接口</p>
     * 
     * @param request PayOrderRequest
     * @return PayOrderResponse
     */
    public PayOrderResponse payOrder(PayOrderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.payOrderWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the cost overview results of a financial unit for a specified billing cycle.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the cost overview of financial units.</p>
     * 
     * @param request QueryCostByCostCenterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCostByCostCenterResponse
     */
    public QueryCostByCostCenterResponse queryCostByCostCenterWithOptions(QueryCostByCostCenterRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingMonth)) {
            query.put("BillingMonth", request.billingMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayZeroAmountBills)) {
            query.put("DisplayZeroAmountBills", request.displayZeroAmountBills);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByCostCenterLevel)) {
            query.put("GroupByCostCenterLevel", request.groupByCostCenterLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metrics)) {
            query.put("Metrics", request.metrics);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            query.put("OwnerAccountId", request.ownerAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCostByCostCenter"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCostByCostCenterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the cost overview results of a financial unit for a specified billing cycle.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the cost overview of financial units.</p>
     * 
     * @param request QueryCostByCostCenterRequest
     * @return QueryCostByCostCenterResponse
     */
    public QueryCostByCostCenterResponse queryCostByCostCenter(QueryCostByCostCenterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCostByCostCenterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries parent cost centers and their child cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost centers.</p>
     * 
     * @param tmpReq QueryCostCenterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCostCenterResponse
     */
    public QueryCostCenterResponse queryCostCenterWithOptions(QueryCostCenterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryCostCenterShrinkRequest request = new QueryCostCenterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            query.put("OwnerAccountId", request.ownerAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentCostCenterId)) {
            query.put("ParentCostCenterId", request.parentCostCenterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCostCenter"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCostCenterResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries parent cost centers and their child cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost centers.</p>
     * 
     * @param request QueryCostCenterRequest
     * @return QueryCostCenterResponse
     */
    public QueryCostCenterResponse queryCostCenter(QueryCostCenterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCostCenterWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the resource instances associated with a financial unit. If CostCenterId is set to 0, the operation queries unassigned parent and child resource instances.</p>
     * 
     * @param request QueryCostCenterResourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCostCenterResourceResponse
     */
    public QueryCostCenterResourceResponse queryCostCenterResourceWithOptions(QueryCostCenterResourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            body.put("CostCenterId", request.costCenterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            body.put("OwnerAccountId", request.ownerAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCostCenterResource"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCostCenterResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the resource instances associated with a financial unit. If CostCenterId is set to 0, the operation queries unassigned parent and child resource instances.</p>
     * 
     * @param request QueryCostCenterResourceRequest
     * @return QueryCostCenterResourceResponse
     */
    public QueryCostCenterResourceResponse queryCostCenterResource(QueryCostCenterResourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCostCenterResourceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the parent cost center and its child cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost center rules.</p>
     * 
     * @param request QueryCostCenterRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCostCenterRuleResponse
     */
    public QueryCostCenterRuleResponse queryCostCenterRuleWithOptions(QueryCostCenterRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.costCenterId)) {
            body.put("CostCenterId", request.costCenterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCostCenterRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCostCenterRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the parent cost center and its child cost centers.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries cost center rules.</p>
     * 
     * @param request QueryCostCenterRuleRequest
     * @return QueryCostCenterRuleResponse
     */
    public QueryCostCenterRuleResponse queryCostCenterRule(QueryCostCenterRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCostCenterRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the cost allocation rules of a user\&quot;s financial units.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the cost allocation rules of financial units.</p>
     * 
     * @param request QueryCostCenterShareRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCostCenterShareRuleResponse
     */
    public QueryCostCenterShareRuleResponse queryCostCenterShareRuleWithOptions(QueryCostCenterShareRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            query.put("OwnerAccountId", request.ownerAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCostCenterShareRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCostCenterShareRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the cost allocation rules of a user\&quot;s financial units.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the cost allocation rules of financial units.</p>
     * 
     * @param request QueryCostCenterShareRuleRequest
     * @return QueryCostCenterShareRuleResponse
     */
    public QueryCostCenterShareRuleResponse queryCostCenterShareRule(QueryCostCenterShareRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCostCenterShareRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Provides the list of SLA compensation details for users, including only data from the last two months.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SLA compensation list for users.</p>
     * 
     * @param request QueryMonthlySlaListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryMonthlySlaListResponse
     */
    public QueryMonthlySlaListResponse queryMonthlySlaListWithOptions(QueryMonthlySlaListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            body.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.months)) {
            body.put("Months", request.months);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payStatuses)) {
            body.put("PayStatuses", request.payStatuses);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCodes)) {
            body.put("ProductCodes", request.productCodes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryMonthlySlaList"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryMonthlySlaListResponse());
    }

    /**
     * <b>description</b> :
     * <p>Provides the list of SLA compensation details for users, including only data from the last two months.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SLA compensation list for users.</p>
     * 
     * @param request QueryMonthlySlaListRequest
     * @return QueryMonthlySlaListResponse
     */
    public QueryMonthlySlaListResponse queryMonthlySlaList(QueryMonthlySlaListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryMonthlySlaListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>减席位</p>
     * 
     * @param request ReduceCreditSeatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReduceCreditSeatsResponse
     */
    public ReduceCreditSeatsResponse reduceCreditSeatsWithOptions(ReduceCreditSeatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReduceCreditSeats"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReduceCreditSeatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>减席位</p>
     * 
     * @param request ReduceCreditSeatsRequest
     * @return ReduceCreditSeatsResponse
     */
    public ReduceCreditSeatsResponse reduceCreditSeats(ReduceCreditSeatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.reduceCreditSeatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>整体续费席位</p>
     * 
     * @param request RenewCreditSeatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RenewCreditSeatResponse
     */
    public RenewCreditSeatResponse renewCreditSeatWithOptions(RenewCreditSeatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoRenew)) {
            query.put("AutoRenew", request.autoRenew);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.period)) {
            query.put("Period", request.period);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodUnit)) {
            query.put("PeriodUnit", request.periodUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RenewCreditSeat"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RenewCreditSeatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>整体续费席位</p>
     * 
     * @param request RenewCreditSeatRequest
     * @return RenewCreditSeatResponse
     */
    public RenewCreditSeatResponse renewCreditSeat(RenewCreditSeatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.renewCreditSeatWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies cost allocation rules for financial units, including creating, updating, and deleting allocation rules.</p>
     * 
     * @param tmpReq SaveCostCenterShareRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SaveCostCenterShareRuleResponse
     */
    public SaveCostCenterShareRuleResponse saveCostCenterShareRuleWithOptions(SaveCostCenterShareRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SaveCostCenterShareRuleShrinkRequest request = new SaveCostCenterShareRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.createShareRuleList)) {
            request.createShareRuleListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.createShareRuleList, "CreateShareRuleList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.modifyShareRuleList)) {
            request.modifyShareRuleListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.modifyShareRuleList, "ModifyShareRuleList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.removeShareRuleList)) {
            request.removeShareRuleListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.removeShareRuleList, "RemoveShareRuleList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createShareRuleListShrink)) {
            query.put("CreateShareRuleList", request.createShareRuleListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modifyShareRuleListShrink)) {
            query.put("ModifyShareRuleList", request.modifyShareRuleListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerAccountId)) {
            query.put("OwnerAccountId", request.ownerAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removeShareRuleListShrink)) {
            query.put("RemoveShareRuleList", request.removeShareRuleListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SaveCostCenterShareRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SaveCostCenterShareRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies cost allocation rules for financial units, including creating, updating, and deleting allocation rules.</p>
     * 
     * @param request SaveCostCenterShareRuleRequest
     * @return SaveCostCenterShareRuleResponse
     */
    public SaveCostCenterShareRuleResponse saveCostCenterShareRule(SaveCostCenterShareRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.saveCostCenterShareRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the credit limit for a fund account.</p>
     * 
     * @param request SetFundAccountCreditAmountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetFundAccountCreditAmountResponse
     */
    public SetFundAccountCreditAmountResponse setFundAccountCreditAmountWithOptions(SetFundAccountCreditAmountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cancelCredit)) {
            body.put("CancelCredit", request.cancelCredit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.creditAmount)) {
            body.put("CreditAmount", request.creditAmount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currency)) {
            body.put("Currency", request.currency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetFundAccountCreditAmount"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetFundAccountCreditAmountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the credit limit for a fund account.</p>
     * 
     * @param request SetFundAccountCreditAmountRequest
     * @return SetFundAccountCreditAmountResponse
     */
    public SetFundAccountCreditAmountResponse setFundAccountCreditAmount(SetFundAccountCreditAmountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setFundAccountCreditAmountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Set Fund Account Low Balance Alert</p>
     * 
     * @param request SetFundAccountLowAvailableAmountAlarmRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetFundAccountLowAvailableAmountAlarmResponse
     */
    public SetFundAccountLowAvailableAmountAlarmResponse setFundAccountLowAvailableAmountAlarmWithOptions(SetFundAccountLowAvailableAmountAlarmRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fundAccountId)) {
            body.put("FundAccountId", request.fundAccountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thresholdAmount)) {
            body.put("ThresholdAmount", request.thresholdAmount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetFundAccountLowAvailableAmountAlarm"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetFundAccountLowAvailableAmountAlarmResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Set Fund Account Low Balance Alert</p>
     * 
     * @param request SetFundAccountLowAvailableAmountAlarmRequest
     * @return SetFundAccountLowAvailableAmountAlarmResponse
     */
    public SetFundAccountLowAvailableAmountAlarmResponse setFundAccountLowAvailableAmountAlarm(SetFundAccountLowAvailableAmountAlarmRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setFundAccountLowAvailableAmountAlarmWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>设置节省计划用户级抵扣规则</p>
     * 
     * @param tmpReq SetSavingPlanUserDeductRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetSavingPlanUserDeductRuleResponse
     */
    public SetSavingPlanUserDeductRuleResponse setSavingPlanUserDeductRuleWithOptions(SetSavingPlanUserDeductRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SetSavingPlanUserDeductRuleShrinkRequest request = new SetSavingPlanUserDeductRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ecIdAccountIds)) {
            request.ecIdAccountIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ecIdAccountIds, "EcIdAccountIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.userDeductRules)) {
            request.userDeductRulesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.userDeductRules, "UserDeductRules", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIdsShrink)) {
            query.put("EcIdAccountIds", request.ecIdAccountIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.spnInstanceCode)) {
            body.put("SpnInstanceCode", request.spnInstanceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userDeductRulesShrink)) {
            body.put("UserDeductRules", request.userDeductRulesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetSavingPlanUserDeductRule"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetSavingPlanUserDeductRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>设置节省计划用户级抵扣规则</p>
     * 
     * @param request SetSavingPlanUserDeductRuleRequest
     * @return SetSavingPlanUserDeductRuleResponse
     */
    public SetSavingPlanUserDeductRuleResponse setSavingPlanUserDeductRule(SetSavingPlanUserDeductRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setSavingPlanUserDeductRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>Call QueryMonthlySlaList to obtain the claimable months and records.</li>
     * <li>Claim by month or by record.
     * Note: You can only claim compensation for the recent two months. Historical compensation has been automatically issued.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Claims SLA compensation coupons for the recent two months.</p>
     * 
     * @param request SubmitSlaCouponApplyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitSlaCouponApplyResponse
     */
    public SubmitSlaCouponApplyResponse submitSlaCouponApplyWithOptions(SubmitSlaCouponApplyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecIdAccountIds)) {
            query.put("EcIdAccountIds", request.ecIdAccountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nbid)) {
            query.put("Nbid", request.nbid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.damagedIds)) {
            body.put("DamagedIds", request.damagedIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.month)) {
            body.put("Month", request.month);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitSlaCouponApply"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitSlaCouponApplyResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>Call QueryMonthlySlaList to obtain the claimable months and records.</li>
     * <li>Claim by month or by record.
     * Note: You can only claim compensation for the recent two months. Historical compensation has been automatically issued.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Claims SLA compensation coupons for the recent two months.</p>
     * 
     * @param request SubmitSlaCouponApplyRequest
     * @return SubmitSlaCouponApplyResponse
     */
    public SubmitSlaCouponApplyResponse submitSlaCouponApply(SubmitSlaCouponApplyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitSlaCouponApplyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>升级席位</p>
     * 
     * @param request UpgradeCreditSeatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeCreditSeatResponse
     */
    public UpgradeCreditSeatResponse upgradeCreditSeatWithOptions(UpgradeCreditSeatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.configs)) {
            query.put("Configs", request.configs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productType)) {
            query.put("ProductType", request.productType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subscriptionType)) {
            query.put("SubscriptionType", request.subscriptionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeCreditSeat"),
            new TeaPair("version", "2023-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeCreditSeatResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>升级席位</p>
     * 
     * @param request UpgradeCreditSeatRequest
     * @return UpgradeCreditSeatResponse
     */
    public UpgradeCreditSeatResponse upgradeCreditSeat(UpgradeCreditSeatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upgradeCreditSeatWithOptions(request, runtime);
    }
}
