// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class QueryUserCreditUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryUserCreditUsageResponseBody body;

    public static QueryUserCreditUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryUserCreditUsageResponse self = new QueryUserCreditUsageResponse();
        return TeaModel.build(map, self);
    }

    public QueryUserCreditUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryUserCreditUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryUserCreditUsageResponse setBody(QueryUserCreditUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryUserCreditUsageResponseBody getBody() {
        return this.body;
    }

}
