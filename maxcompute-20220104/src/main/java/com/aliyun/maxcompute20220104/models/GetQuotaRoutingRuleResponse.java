// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetQuotaRoutingRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetQuotaRoutingRuleResponseBody body;

    public static GetQuotaRoutingRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaRoutingRuleResponse self = new GetQuotaRoutingRuleResponse();
        return TeaModel.build(map, self);
    }

    public GetQuotaRoutingRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetQuotaRoutingRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetQuotaRoutingRuleResponse setBody(GetQuotaRoutingRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public GetQuotaRoutingRuleResponseBody getBody() {
        return this.body;
    }

}
