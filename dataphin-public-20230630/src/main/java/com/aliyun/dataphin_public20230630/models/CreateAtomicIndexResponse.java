// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAtomicIndexResponseBody body;

    public static CreateAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAtomicIndexResponse self = new CreateAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public CreateAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAtomicIndexResponse setBody(CreateAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
