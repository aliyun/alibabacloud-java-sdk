// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteAlertStrategyRelationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAlertStrategyRelationResponseBody body;

    public static DeleteAlertStrategyRelationResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertStrategyRelationResponse self = new DeleteAlertStrategyRelationResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAlertStrategyRelationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAlertStrategyRelationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAlertStrategyRelationResponse setBody(DeleteAlertStrategyRelationResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAlertStrategyRelationResponseBody getBody() {
        return this.body;
    }

}
