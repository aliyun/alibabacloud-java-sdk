// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListSessionMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSessionMessagesResponseBody body;

    public static ListSessionMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSessionMessagesResponse self = new ListSessionMessagesResponse();
        return TeaModel.build(map, self);
    }

    public ListSessionMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSessionMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSessionMessagesResponse setBody(ListSessionMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSessionMessagesResponseBody getBody() {
        return this.body;
    }

}
