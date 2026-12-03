// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetSessionRunEventStreamResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSessionRunEventStreamResponseBody body;

    public static GetSessionRunEventStreamResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSessionRunEventStreamResponse self = new GetSessionRunEventStreamResponse();
        return TeaModel.build(map, self);
    }

    public GetSessionRunEventStreamResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSessionRunEventStreamResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSessionRunEventStreamResponse setBody(GetSessionRunEventStreamResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSessionRunEventStreamResponseBody getBody() {
        return this.body;
    }

}
