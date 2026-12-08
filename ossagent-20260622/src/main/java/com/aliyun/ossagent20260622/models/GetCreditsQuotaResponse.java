// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class GetCreditsQuotaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCreditsQuotaResponseBody body;

    public static GetCreditsQuotaResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCreditsQuotaResponse self = new GetCreditsQuotaResponse();
        return TeaModel.build(map, self);
    }

    public GetCreditsQuotaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCreditsQuotaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCreditsQuotaResponse setBody(GetCreditsQuotaResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCreditsQuotaResponseBody getBody() {
        return this.body;
    }

}
