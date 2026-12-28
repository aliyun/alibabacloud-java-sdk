// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class PutAlertStrategyRelationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PutAlertStrategyRelationResponseBody body;

    public static PutAlertStrategyRelationResponse build(java.util.Map<String, ?> map) throws Exception {
        PutAlertStrategyRelationResponse self = new PutAlertStrategyRelationResponse();
        return TeaModel.build(map, self);
    }

    public PutAlertStrategyRelationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PutAlertStrategyRelationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PutAlertStrategyRelationResponse setBody(PutAlertStrategyRelationResponseBody body) {
        this.body = body;
        return this;
    }
    public PutAlertStrategyRelationResponseBody getBody() {
        return this.body;
    }

}
