// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateDerivedAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDerivedAtomicIndexResponseBody body;

    public static CreateDerivedAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDerivedAtomicIndexResponse self = new CreateDerivedAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public CreateDerivedAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDerivedAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDerivedAtomicIndexResponse setBody(CreateDerivedAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDerivedAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
