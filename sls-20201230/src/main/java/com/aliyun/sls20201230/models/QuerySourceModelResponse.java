// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QuerySourceModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QuerySourceModelResponseBody body;

    public static QuerySourceModelResponse build(java.util.Map<String, ?> map) throws Exception {
        QuerySourceModelResponse self = new QuerySourceModelResponse();
        return TeaModel.build(map, self);
    }

    public QuerySourceModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QuerySourceModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QuerySourceModelResponse setBody(QuerySourceModelResponseBody body) {
        this.body = body;
        return this;
    }
    public QuerySourceModelResponseBody getBody() {
        return this.body;
    }

}
