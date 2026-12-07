// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListIpGeolocationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIpGeolocationResponseBody body;

    public static ListIpGeolocationResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIpGeolocationResponse self = new ListIpGeolocationResponse();
        return TeaModel.build(map, self);
    }

    public ListIpGeolocationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIpGeolocationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIpGeolocationResponse setBody(ListIpGeolocationResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIpGeolocationResponseBody getBody() {
        return this.body;
    }

}
