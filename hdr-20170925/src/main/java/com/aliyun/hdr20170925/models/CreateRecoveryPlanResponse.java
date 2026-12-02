// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateRecoveryPlanResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateRecoveryPlanResponseBody body;

    public static CreateRecoveryPlanResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateRecoveryPlanResponse self = new CreateRecoveryPlanResponse();
        return TeaModel.build(map, self);
    }

    public CreateRecoveryPlanResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateRecoveryPlanResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateRecoveryPlanResponse setBody(CreateRecoveryPlanResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateRecoveryPlanResponseBody getBody() {
        return this.body;
    }

}
