// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitAtomicIndexResponseBody body;

    public static SubmitAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitAtomicIndexResponse self = new SubmitAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public SubmitAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitAtomicIndexResponse setBody(SubmitAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
