// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMcpReferencesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMcpReferencesResponseBody body;

    public static ListMcpReferencesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMcpReferencesResponse self = new ListMcpReferencesResponse();
        return TeaModel.build(map, self);
    }

    public ListMcpReferencesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMcpReferencesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMcpReferencesResponse setBody(ListMcpReferencesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMcpReferencesResponseBody getBody() {
        return this.body;
    }

}
