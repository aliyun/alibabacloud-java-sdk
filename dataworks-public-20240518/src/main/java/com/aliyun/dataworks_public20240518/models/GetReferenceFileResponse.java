// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetReferenceFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetReferenceFileResponseBody body;

    public static GetReferenceFileResponse build(java.util.Map<String, ?> map) throws Exception {
        GetReferenceFileResponse self = new GetReferenceFileResponse();
        return TeaModel.build(map, self);
    }

    public GetReferenceFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetReferenceFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetReferenceFileResponse setBody(GetReferenceFileResponseBody body) {
        this.body = body;
        return this;
    }
    public GetReferenceFileResponseBody getBody() {
        return this.body;
    }

}
