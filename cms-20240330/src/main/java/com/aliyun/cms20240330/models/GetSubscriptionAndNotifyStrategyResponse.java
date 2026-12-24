// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSubscriptionAndNotifyStrategyResponseBody body;

    public static GetSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSubscriptionAndNotifyStrategyResponse self = new GetSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public GetSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSubscriptionAndNotifyStrategyResponse setBody(GetSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
