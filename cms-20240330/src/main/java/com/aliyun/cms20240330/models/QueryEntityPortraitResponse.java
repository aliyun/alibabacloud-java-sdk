// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class QueryEntityPortraitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryEntityPortraitResponseBody body;

    public static QueryEntityPortraitResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryEntityPortraitResponse self = new QueryEntityPortraitResponse();
        return TeaModel.build(map, self);
    }

    public QueryEntityPortraitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryEntityPortraitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryEntityPortraitResponse setBody(QueryEntityPortraitResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryEntityPortraitResponseBody getBody() {
        return this.body;
    }

}
