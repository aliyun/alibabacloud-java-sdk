// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAtomicIndexResponseBody body;

    public static DeleteAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAtomicIndexResponse self = new DeleteAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAtomicIndexResponse setBody(DeleteAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
