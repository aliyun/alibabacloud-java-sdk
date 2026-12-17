// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public IntelligenceListResponseBody body;

    public static IntelligenceListResponse build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceListResponse self = new IntelligenceListResponse();
        return TeaModel.build(map, self);
    }

    public IntelligenceListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public IntelligenceListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public IntelligenceListResponse setBody(IntelligenceListResponseBody body) {
        this.body = body;
        return this;
    }
    public IntelligenceListResponseBody getBody() {
        return this.body;
    }

}
