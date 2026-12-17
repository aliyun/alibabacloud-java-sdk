// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public IntelligenceDetailResponseBody body;

    public static IntelligenceDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceDetailResponse self = new IntelligenceDetailResponse();
        return TeaModel.build(map, self);
    }

    public IntelligenceDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public IntelligenceDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public IntelligenceDetailResponse setBody(IntelligenceDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public IntelligenceDetailResponseBody getBody() {
        return this.body;
    }

}
