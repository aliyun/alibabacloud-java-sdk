// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListObjectsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListObjectsResponseBody body;

    public static SddpListObjectsResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListObjectsResponse self = new SddpListObjectsResponse();
        return TeaModel.build(map, self);
    }

    public SddpListObjectsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListObjectsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListObjectsResponse setBody(SddpListObjectsResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListObjectsResponseBody getBody() {
        return this.body;
    }

}
