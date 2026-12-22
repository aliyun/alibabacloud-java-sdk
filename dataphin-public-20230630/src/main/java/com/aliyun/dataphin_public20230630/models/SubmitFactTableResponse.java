// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitFactTableResponseBody body;

    public static SubmitFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitFactTableResponse self = new SubmitFactTableResponse();
        return TeaModel.build(map, self);
    }

    public SubmitFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitFactTableResponse setBody(SubmitFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitFactTableResponseBody getBody() {
        return this.body;
    }

}
