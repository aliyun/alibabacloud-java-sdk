// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class QueryPayAsYouGoQuotaRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryPayAsYouGoQuotaRuleResponseBody body;

    public static QueryPayAsYouGoQuotaRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryPayAsYouGoQuotaRuleResponse self = new QueryPayAsYouGoQuotaRuleResponse();
        return TeaModel.build(map, self);
    }

    public QueryPayAsYouGoQuotaRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryPayAsYouGoQuotaRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryPayAsYouGoQuotaRuleResponse setBody(QueryPayAsYouGoQuotaRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryPayAsYouGoQuotaRuleResponseBody getBody() {
        return this.body;
    }

}
