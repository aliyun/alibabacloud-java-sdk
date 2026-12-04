// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ExistLxResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExistLxResourcesResponseBody body;

    public static ExistLxResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        ExistLxResourcesResponse self = new ExistLxResourcesResponse();
        return TeaModel.build(map, self);
    }

    public ExistLxResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExistLxResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExistLxResourcesResponse setBody(ExistLxResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public ExistLxResourcesResponseBody getBody() {
        return this.body;
    }

}
