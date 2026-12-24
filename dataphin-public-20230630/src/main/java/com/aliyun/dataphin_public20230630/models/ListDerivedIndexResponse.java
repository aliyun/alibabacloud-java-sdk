// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDerivedIndexResponseBody body;

    public static ListDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDerivedIndexResponse self = new ListDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public ListDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDerivedIndexResponse setBody(ListDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
