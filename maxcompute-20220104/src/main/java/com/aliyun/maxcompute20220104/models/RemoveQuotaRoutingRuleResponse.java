// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveQuotaRoutingRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveQuotaRoutingRuleResponseBody body;

    public static RemoveQuotaRoutingRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveQuotaRoutingRuleResponse self = new RemoveQuotaRoutingRuleResponse();
        return TeaModel.build(map, self);
    }

    public RemoveQuotaRoutingRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveQuotaRoutingRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveQuotaRoutingRuleResponse setBody(RemoveQuotaRoutingRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveQuotaRoutingRuleResponseBody getBody() {
        return this.body;
    }

}
