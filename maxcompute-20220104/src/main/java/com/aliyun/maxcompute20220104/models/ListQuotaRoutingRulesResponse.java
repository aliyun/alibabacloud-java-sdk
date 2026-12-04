// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListQuotaRoutingRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListQuotaRoutingRulesResponseBody body;

    public static ListQuotaRoutingRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListQuotaRoutingRulesResponse self = new ListQuotaRoutingRulesResponse();
        return TeaModel.build(map, self);
    }

    public ListQuotaRoutingRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListQuotaRoutingRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListQuotaRoutingRulesResponse setBody(ListQuotaRoutingRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListQuotaRoutingRulesResponseBody getBody() {
        return this.body;
    }

}
