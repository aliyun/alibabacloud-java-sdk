// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListTunnelRoutesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTunnelRoutesResponseBody body;

    public static ListTunnelRoutesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTunnelRoutesResponse self = new ListTunnelRoutesResponse();
        return TeaModel.build(map, self);
    }

    public ListTunnelRoutesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTunnelRoutesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTunnelRoutesResponse setBody(ListTunnelRoutesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTunnelRoutesResponseBody getBody() {
        return this.body;
    }

}
