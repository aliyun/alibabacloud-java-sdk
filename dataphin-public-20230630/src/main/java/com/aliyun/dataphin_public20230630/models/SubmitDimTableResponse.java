// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitDimTableResponseBody body;

    public static SubmitDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitDimTableResponse self = new SubmitDimTableResponse();
        return TeaModel.build(map, self);
    }

    public SubmitDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitDimTableResponse setBody(SubmitDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitDimTableResponseBody getBody() {
        return this.body;
    }

}
