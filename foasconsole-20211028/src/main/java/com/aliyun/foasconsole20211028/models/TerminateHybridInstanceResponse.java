// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class TerminateHybridInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TerminateHybridInstanceResponseBody body;

    public static TerminateHybridInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        TerminateHybridInstanceResponse self = new TerminateHybridInstanceResponse();
        return TeaModel.build(map, self);
    }

    public TerminateHybridInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TerminateHybridInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TerminateHybridInstanceResponse setBody(TerminateHybridInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public TerminateHybridInstanceResponseBody getBody() {
        return this.body;
    }

}
