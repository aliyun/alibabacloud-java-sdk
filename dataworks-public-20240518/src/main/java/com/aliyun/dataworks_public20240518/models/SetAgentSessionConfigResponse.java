// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SetAgentSessionConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetAgentSessionConfigResponseBody body;

    public static SetAgentSessionConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        SetAgentSessionConfigResponse self = new SetAgentSessionConfigResponse();
        return TeaModel.build(map, self);
    }

    public SetAgentSessionConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetAgentSessionConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetAgentSessionConfigResponse setBody(SetAgentSessionConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public SetAgentSessionConfigResponseBody getBody() {
        return this.body;
    }

}
