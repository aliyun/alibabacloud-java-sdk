// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheAllKeysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEventMetaCacheAllKeysResponseBody body;

    public static ListEventMetaCacheAllKeysResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheAllKeysResponse self = new ListEventMetaCacheAllKeysResponse();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheAllKeysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEventMetaCacheAllKeysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEventMetaCacheAllKeysResponse setBody(ListEventMetaCacheAllKeysResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEventMetaCacheAllKeysResponseBody getBody() {
        return this.body;
    }

}
