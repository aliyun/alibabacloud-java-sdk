// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public VisitDetailResponseBody body;

    public static VisitDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        VisitDetailResponse self = new VisitDetailResponse();
        return TeaModel.build(map, self);
    }

    public VisitDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public VisitDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public VisitDetailResponse setBody(VisitDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public VisitDetailResponseBody getBody() {
        return this.body;
    }

}
