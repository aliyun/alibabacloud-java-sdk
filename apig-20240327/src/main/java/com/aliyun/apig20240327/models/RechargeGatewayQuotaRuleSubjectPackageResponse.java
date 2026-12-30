// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class RechargeGatewayQuotaRuleSubjectPackageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RechargeGatewayQuotaRuleSubjectPackageResponseBody body;

    public static RechargeGatewayQuotaRuleSubjectPackageResponse build(java.util.Map<String, ?> map) throws Exception {
        RechargeGatewayQuotaRuleSubjectPackageResponse self = new RechargeGatewayQuotaRuleSubjectPackageResponse();
        return TeaModel.build(map, self);
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponse setBody(RechargeGatewayQuotaRuleSubjectPackageResponseBody body) {
        this.body = body;
        return this;
    }
    public RechargeGatewayQuotaRuleSubjectPackageResponseBody getBody() {
        return this.body;
    }

}
