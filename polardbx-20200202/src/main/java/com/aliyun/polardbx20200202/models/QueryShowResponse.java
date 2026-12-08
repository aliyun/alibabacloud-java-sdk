// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class QueryShowResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryShowResponseBody body;

    public static QueryShowResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryShowResponse self = new QueryShowResponse();
        return TeaModel.build(map, self);
    }

    public QueryShowResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryShowResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryShowResponse setBody(QueryShowResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryShowResponseBody getBody() {
        return this.body;
    }

}
