// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentSessionConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentSessionConfigResponseBody body;

    public static GetAgentSessionConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionConfigResponse self = new GetAgentSessionConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentSessionConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentSessionConfigResponse setBody(GetAgentSessionConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentSessionConfigResponseBody getBody() {
        return this.body;
    }

}
