// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListTasksResponseBody body;

    public static SddpListTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListTasksResponse self = new SddpListTasksResponse();
        return TeaModel.build(map, self);
    }

    public SddpListTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListTasksResponse setBody(SddpListTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListTasksResponseBody getBody() {
        return this.body;
    }

}
