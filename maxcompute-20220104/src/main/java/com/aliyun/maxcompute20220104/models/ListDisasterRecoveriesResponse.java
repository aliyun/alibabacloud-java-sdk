// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveriesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDisasterRecoveriesResponseBody body;

    public static ListDisasterRecoveriesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveriesResponse self = new ListDisasterRecoveriesResponse();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveriesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDisasterRecoveriesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDisasterRecoveriesResponse setBody(ListDisasterRecoveriesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDisasterRecoveriesResponseBody getBody() {
        return this.body;
    }

}
