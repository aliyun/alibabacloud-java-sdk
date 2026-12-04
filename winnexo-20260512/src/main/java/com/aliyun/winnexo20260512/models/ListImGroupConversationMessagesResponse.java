// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListImGroupConversationMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListImGroupConversationMessagesResponseBody body;

    public static ListImGroupConversationMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListImGroupConversationMessagesResponse self = new ListImGroupConversationMessagesResponse();
        return TeaModel.build(map, self);
    }

    public ListImGroupConversationMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListImGroupConversationMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListImGroupConversationMessagesResponse setBody(ListImGroupConversationMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListImGroupConversationMessagesResponseBody getBody() {
        return this.body;
    }

}
