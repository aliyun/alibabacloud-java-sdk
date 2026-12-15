// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20181012;

import com.aliyun.tea.*;
import com.aliyun.workorder20181012.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Workorder";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "central";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-northeast-1", "workorder.ap-northeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "workorder.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-northeast-2", "pai-dlc.ap-northeast-2.aliyuncs.com"),
            new TeaPair("ap-southeast-6", "r-kvstore.ap-southeast-6.aliyuncs.com"),
            new TeaPair("ap-southeast-7", "clickhouse.aliyuncs.com"),
            new TeaPair("ap-southeast-8", "mongodb.ap-southeast-8.aliyuncs.com"),
            new TeaPair("cn-fuzhou", "cs.cn-fuzhou.aliyuncs.com"),
            new TeaPair("cn-guangzhou", "imm.cn-guangzhou.aliyuncs.com"),
            new TeaPair("cn-heyuan", "vpc.cn-heyuan.aliyuncs.com"),
            new TeaPair("cn-nanjing", "nlb.cn-nanjing.aliyuncs.com"),
            new TeaPair("cn-wuhan-lr", "dts.cn-wuhan-lr.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "paillmtrace.cn-wulanchabu.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-jva", "mse.cn-zhengzhou-jva.aliyuncs.com"),
            new TeaPair("cn-zhongwei", "eflo-controller.cn-zhongwei.aliyuncs.com"),
            new TeaPair("mq-internet-access", "ons-share.aliyuncs.com"),
            new TeaPair("us-southeast-1", "oos.us-southeast-1.aliyuncs.com"),
            new TeaPair("sa-east-1", "acc.sa-east-1.aliyuncs.com"),
            new TeaPair("na-south-1", "mongodb.na-south-1.aliyuncs.com"),
            new TeaPair("eu-west-3", "kms.eu-west-3.aliyuncs.com"),
            new TeaPair("eu-west-2", "nas.eu-west-2.aliyuncs.com"),
            new TeaPair("public", "acm.public.aliyuncs.com"),
            new TeaPair("me-central-1", "mse.me-central-1.aliyuncs.com"),
            new TeaPair("cn-wulanchabu-gic-1", "cs.cn-wulanchabu-gic-1.aliyuncs.com"),
            new TeaPair("cn-heyuan-acdr-1", "ros.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("workorder", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * @param request GetAttachTempURLRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAttachTempURLResponse
     */
    public GetAttachTempURLResponse getAttachTempURLWithOptions(GetAttachTempURLRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachId)) {
            query.put("AttachId", request.attachId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAttachTempURL"),
            new TeaPair("version", "2018-10-12"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAttachTempURLResponse());
    }

    /**
     * @param request GetAttachTempURLRequest
     * @return GetAttachTempURLResponse
     */
    public GetAttachTempURLResponse getAttachTempURL(GetAttachTempURLRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAttachTempURLWithOptions(request, runtime);
    }
}
