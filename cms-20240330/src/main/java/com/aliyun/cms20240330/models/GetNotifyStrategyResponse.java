// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetNotifyStrategyResponseBody body;

    public static GetNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetNotifyStrategyResponse self = new GetNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public GetNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetNotifyStrategyResponse setBody(GetNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
