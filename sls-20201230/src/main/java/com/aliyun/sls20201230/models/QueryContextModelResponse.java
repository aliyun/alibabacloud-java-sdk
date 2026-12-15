// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QueryContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryContextModelResponseBody body;

    public static QueryContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryContextModelResponse self = new QueryContextModelResponse();
        return TeaModel.build(map, self);
    }

    public QueryContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryContextModelResponse setBody(QueryContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryContextModelResponseBody getBody() {
        return this.body;
    }

}
