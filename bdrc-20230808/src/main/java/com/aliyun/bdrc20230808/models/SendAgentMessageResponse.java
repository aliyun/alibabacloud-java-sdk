// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SendAgentMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SendAgentMessageResponseBody body;

    public static SendAgentMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        SendAgentMessageResponse self = new SendAgentMessageResponse();
        return TeaModel.build(map, self);
    }

    public SendAgentMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SendAgentMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SendAgentMessageResponse setBody(SendAgentMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public SendAgentMessageResponseBody getBody() {
        return this.body;
    }

}
