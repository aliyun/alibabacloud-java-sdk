// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class StreamAgentEventsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StreamAgentEventsResponseBody body;

    public static StreamAgentEventsResponse build(java.util.Map<String, ?> map) throws Exception {
        StreamAgentEventsResponse self = new StreamAgentEventsResponse();
        return TeaModel.build(map, self);
    }

    public StreamAgentEventsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StreamAgentEventsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StreamAgentEventsResponse setBody(StreamAgentEventsResponseBody body) {
        this.body = body;
        return this;
    }
    public StreamAgentEventsResponseBody getBody() {
        return this.body;
    }

}
