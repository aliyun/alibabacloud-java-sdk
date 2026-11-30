// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DisableSearchServerlessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableSearchServerlessResponseBody body;

    public static DisableSearchServerlessResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableSearchServerlessResponse self = new DisableSearchServerlessResponse();
        return TeaModel.build(map, self);
    }

    public DisableSearchServerlessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableSearchServerlessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableSearchServerlessResponse setBody(DisableSearchServerlessResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableSearchServerlessResponseBody getBody() {
        return this.body;
    }

}
