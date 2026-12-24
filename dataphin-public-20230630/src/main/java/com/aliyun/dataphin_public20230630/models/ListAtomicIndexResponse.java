// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAtomicIndexResponseBody body;

    public static ListAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAtomicIndexResponse self = new ListAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public ListAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAtomicIndexResponse setBody(ListAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
