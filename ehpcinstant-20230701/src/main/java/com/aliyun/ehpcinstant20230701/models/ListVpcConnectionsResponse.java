// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListVpcConnectionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListVpcConnectionsResponseBody body;

    public static ListVpcConnectionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListVpcConnectionsResponse self = new ListVpcConnectionsResponse();
        return TeaModel.build(map, self);
    }

    public ListVpcConnectionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListVpcConnectionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListVpcConnectionsResponse setBody(ListVpcConnectionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListVpcConnectionsResponseBody getBody() {
        return this.body;
    }

}
