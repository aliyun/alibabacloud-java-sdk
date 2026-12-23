// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAgentConnectionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAgentConnectionsResponseBody body;

    public static ListAgentConnectionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAgentConnectionsResponse self = new ListAgentConnectionsResponse();
        return TeaModel.build(map, self);
    }

    public ListAgentConnectionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAgentConnectionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAgentConnectionsResponse setBody(ListAgentConnectionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAgentConnectionsResponseBody getBody() {
        return this.body;
    }

}
