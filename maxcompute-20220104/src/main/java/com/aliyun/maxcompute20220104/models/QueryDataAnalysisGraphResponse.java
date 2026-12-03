// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryDataAnalysisGraphResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryDataAnalysisGraphResponseBody body;

    public static QueryDataAnalysisGraphResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryDataAnalysisGraphResponse self = new QueryDataAnalysisGraphResponse();
        return TeaModel.build(map, self);
    }

    public QueryDataAnalysisGraphResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryDataAnalysisGraphResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryDataAnalysisGraphResponse setBody(QueryDataAnalysisGraphResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryDataAnalysisGraphResponseBody getBody() {
        return this.body;
    }

}
