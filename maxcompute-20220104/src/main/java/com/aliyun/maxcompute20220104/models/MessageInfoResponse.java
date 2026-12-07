// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class MessageInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MessageInfoResponseBody body;

    public static MessageInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        MessageInfoResponse self = new MessageInfoResponse();
        return TeaModel.build(map, self);
    }

    public MessageInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MessageInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MessageInfoResponse setBody(MessageInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public MessageInfoResponseBody getBody() {
        return this.body;
    }

}
