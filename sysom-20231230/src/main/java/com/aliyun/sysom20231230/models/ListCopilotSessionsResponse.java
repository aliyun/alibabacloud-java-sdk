// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCopilotSessionsResponseBody body;

    public static ListCopilotSessionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionsResponse self = new ListCopilotSessionsResponse();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCopilotSessionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCopilotSessionsResponse setBody(ListCopilotSessionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCopilotSessionsResponseBody getBody() {
        return this.body;
    }

}
