// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListGatewayQuotaRuleSubjectPackageOperationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody body;

    public static ListGatewayQuotaRuleSubjectPackageOperationsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGatewayQuotaRuleSubjectPackageOperationsResponse self = new ListGatewayQuotaRuleSubjectPackageOperationsResponse();
        return TeaModel.build(map, self);
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponse setBody(ListGatewayQuotaRuleSubjectPackageOperationsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody getBody() {
        return this.body;
    }

}
