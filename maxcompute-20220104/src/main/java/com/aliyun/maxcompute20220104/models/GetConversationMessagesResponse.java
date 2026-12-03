// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetConversationMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetConversationMessagesResponseBody body;

    public static GetConversationMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        GetConversationMessagesResponse self = new GetConversationMessagesResponse();
        return TeaModel.build(map, self);
    }

    public GetConversationMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetConversationMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetConversationMessagesResponse setBody(GetConversationMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public GetConversationMessagesResponseBody getBody() {
        return this.body;
    }

}
