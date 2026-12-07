// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDisasterRecoveryTablesResponseBody body;

    public static ListDisasterRecoveryTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryTablesResponse self = new ListDisasterRecoveryTablesResponse();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDisasterRecoveryTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDisasterRecoveryTablesResponse setBody(ListDisasterRecoveryTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDisasterRecoveryTablesResponseBody getBody() {
        return this.body;
    }

}
