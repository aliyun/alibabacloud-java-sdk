// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableNotifyStrategyResponseBody body;

    public static EnableNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableNotifyStrategyResponse self = new EnableNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public EnableNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableNotifyStrategyResponse setBody(EnableNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
