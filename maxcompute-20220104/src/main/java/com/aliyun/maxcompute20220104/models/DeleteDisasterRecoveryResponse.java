// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteDisasterRecoveryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDisasterRecoveryResponseBody body;

    public static DeleteDisasterRecoveryResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDisasterRecoveryResponse self = new DeleteDisasterRecoveryResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDisasterRecoveryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDisasterRecoveryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDisasterRecoveryResponse setBody(DeleteDisasterRecoveryResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDisasterRecoveryResponseBody getBody() {
        return this.body;
    }

}
