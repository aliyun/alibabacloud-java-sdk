// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class SetCreditsQuotaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetCreditsQuotaResponseBody body;

    public static SetCreditsQuotaResponse build(java.util.Map<String, ?> map) throws Exception {
        SetCreditsQuotaResponse self = new SetCreditsQuotaResponse();
        return TeaModel.build(map, self);
    }

    public SetCreditsQuotaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetCreditsQuotaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetCreditsQuotaResponse setBody(SetCreditsQuotaResponseBody body) {
        this.body = body;
        return this;
    }
    public SetCreditsQuotaResponseBody getBody() {
        return this.body;
    }

}
