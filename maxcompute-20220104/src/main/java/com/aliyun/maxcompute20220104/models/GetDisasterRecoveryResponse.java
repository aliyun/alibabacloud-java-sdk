// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDisasterRecoveryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDisasterRecoveryResponseBody body;

    public static GetDisasterRecoveryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDisasterRecoveryResponse self = new GetDisasterRecoveryResponse();
        return TeaModel.build(map, self);
    }

    public GetDisasterRecoveryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDisasterRecoveryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDisasterRecoveryResponse setBody(GetDisasterRecoveryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDisasterRecoveryResponseBody getBody() {
        return this.body;
    }

}
