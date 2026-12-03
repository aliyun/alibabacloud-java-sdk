// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CancelAgentChatResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelAgentChatResponseBody body;

    public static CancelAgentChatResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentChatResponse self = new CancelAgentChatResponse();
        return TeaModel.build(map, self);
    }

    public CancelAgentChatResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelAgentChatResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelAgentChatResponse setBody(CancelAgentChatResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelAgentChatResponseBody getBody() {
        return this.body;
    }

}
