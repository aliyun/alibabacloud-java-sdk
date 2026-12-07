// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class RefreshAgentFileUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RefreshAgentFileUsageResponseBody body;

    public static RefreshAgentFileUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        RefreshAgentFileUsageResponse self = new RefreshAgentFileUsageResponse();
        return TeaModel.build(map, self);
    }

    public RefreshAgentFileUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RefreshAgentFileUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RefreshAgentFileUsageResponse setBody(RefreshAgentFileUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public RefreshAgentFileUsageResponseBody getBody() {
        return this.body;
    }

}
