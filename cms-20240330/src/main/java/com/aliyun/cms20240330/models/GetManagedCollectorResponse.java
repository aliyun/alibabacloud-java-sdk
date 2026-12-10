// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetManagedCollectorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetManagedCollectorResponseBody body;

    public static GetManagedCollectorResponse build(java.util.Map<String, ?> map) throws Exception {
        GetManagedCollectorResponse self = new GetManagedCollectorResponse();
        return TeaModel.build(map, self);
    }

    public GetManagedCollectorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetManagedCollectorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetManagedCollectorResponse setBody(GetManagedCollectorResponseBody body) {
        this.body = body;
        return this;
    }
    public GetManagedCollectorResponseBody getBody() {
        return this.body;
    }

}
