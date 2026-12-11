// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public VisitListResponseBody body;

    public static VisitListResponse build(java.util.Map<String, ?> map) throws Exception {
        VisitListResponse self = new VisitListResponse();
        return TeaModel.build(map, self);
    }

    public VisitListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public VisitListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public VisitListResponse setBody(VisitListResponseBody body) {
        this.body = body;
        return this;
    }
    public VisitListResponseBody getBody() {
        return this.body;
    }

}
