// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSessionScanMessagesResponseBody body;

    public static ListSessionScanMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanMessagesResponse self = new ListSessionScanMessagesResponse();
        return TeaModel.build(map, self);
    }

    public ListSessionScanMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSessionScanMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSessionScanMessagesResponse setBody(ListSessionScanMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSessionScanMessagesResponseBody getBody() {
        return this.body;
    }

}
