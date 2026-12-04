// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateQuotaRoutingRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateQuotaRoutingRuleResponseBody body;

    public static CreateQuotaRoutingRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateQuotaRoutingRuleResponse self = new CreateQuotaRoutingRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateQuotaRoutingRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateQuotaRoutingRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateQuotaRoutingRuleResponse setBody(CreateQuotaRoutingRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateQuotaRoutingRuleResponseBody getBody() {
        return this.body;
    }

}
