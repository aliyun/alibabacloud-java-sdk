// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCopilotSessionMessagesResponseBody body;

    public static ListCopilotSessionMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionMessagesResponse self = new ListCopilotSessionMessagesResponse();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCopilotSessionMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCopilotSessionMessagesResponse setBody(ListCopilotSessionMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCopilotSessionMessagesResponseBody getBody() {
        return this.body;
    }

}
