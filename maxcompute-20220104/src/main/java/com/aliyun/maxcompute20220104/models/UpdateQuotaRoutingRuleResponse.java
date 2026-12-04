// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateQuotaRoutingRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateQuotaRoutingRuleResponseBody body;

    public static UpdateQuotaRoutingRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaRoutingRuleResponse self = new UpdateQuotaRoutingRuleResponse();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaRoutingRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateQuotaRoutingRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateQuotaRoutingRuleResponse setBody(UpdateQuotaRoutingRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateQuotaRoutingRuleResponseBody getBody() {
        return this.body;
    }

}
