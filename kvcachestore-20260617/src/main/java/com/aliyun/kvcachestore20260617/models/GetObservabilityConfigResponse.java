// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class GetObservabilityConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetObservabilityConfigResponseBody body;

    public static GetObservabilityConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetObservabilityConfigResponse self = new GetObservabilityConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetObservabilityConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetObservabilityConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetObservabilityConfigResponse setBody(GetObservabilityConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetObservabilityConfigResponseBody getBody() {
        return this.body;
    }

}
