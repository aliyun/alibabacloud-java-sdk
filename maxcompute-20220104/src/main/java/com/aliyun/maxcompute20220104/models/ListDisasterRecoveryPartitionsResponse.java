// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryPartitionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDisasterRecoveryPartitionsResponseBody body;

    public static ListDisasterRecoveryPartitionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryPartitionsResponse self = new ListDisasterRecoveryPartitionsResponse();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryPartitionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDisasterRecoveryPartitionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDisasterRecoveryPartitionsResponse setBody(ListDisasterRecoveryPartitionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDisasterRecoveryPartitionsResponseBody getBody() {
        return this.body;
    }

}
