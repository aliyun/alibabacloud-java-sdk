// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateDisasterRecoveryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDisasterRecoveryResponseBody body;

    public static CreateDisasterRecoveryResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDisasterRecoveryResponse self = new CreateDisasterRecoveryResponse();
        return TeaModel.build(map, self);
    }

    public CreateDisasterRecoveryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDisasterRecoveryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDisasterRecoveryResponse setBody(CreateDisasterRecoveryResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDisasterRecoveryResponseBody getBody() {
        return this.body;
    }

}
