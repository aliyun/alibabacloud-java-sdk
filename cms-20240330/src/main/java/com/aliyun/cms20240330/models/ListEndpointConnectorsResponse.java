// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEndpointConnectorsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEndpointConnectorsResponseBody body;

    public static ListEndpointConnectorsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEndpointConnectorsResponse self = new ListEndpointConnectorsResponse();
        return TeaModel.build(map, self);
    }

    public ListEndpointConnectorsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEndpointConnectorsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEndpointConnectorsResponse setBody(ListEndpointConnectorsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEndpointConnectorsResponseBody getBody() {
        return this.body;
    }

}
