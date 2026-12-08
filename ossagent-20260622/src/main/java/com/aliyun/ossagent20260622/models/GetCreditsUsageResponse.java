// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class GetCreditsUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCreditsUsageResponseBody body;

    public static GetCreditsUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCreditsUsageResponse self = new GetCreditsUsageResponse();
        return TeaModel.build(map, self);
    }

    public GetCreditsUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCreditsUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCreditsUsageResponse setBody(GetCreditsUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCreditsUsageResponseBody getBody() {
        return this.body;
    }

}
