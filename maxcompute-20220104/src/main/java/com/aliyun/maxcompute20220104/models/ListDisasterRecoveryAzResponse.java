// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryAzResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDisasterRecoveryAzResponseBody body;

    public static ListDisasterRecoveryAzResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryAzResponse self = new ListDisasterRecoveryAzResponse();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryAzResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDisasterRecoveryAzResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDisasterRecoveryAzResponse setBody(ListDisasterRecoveryAzResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDisasterRecoveryAzResponseBody getBody() {
        return this.body;
    }

}
