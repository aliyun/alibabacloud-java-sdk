// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListAgentFileEntriesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAgentFileEntriesResponseBody body;

    public static ListAgentFileEntriesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAgentFileEntriesResponse self = new ListAgentFileEntriesResponse();
        return TeaModel.build(map, self);
    }

    public ListAgentFileEntriesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAgentFileEntriesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAgentFileEntriesResponse setBody(ListAgentFileEntriesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAgentFileEntriesResponseBody getBody() {
        return this.body;
    }

}
