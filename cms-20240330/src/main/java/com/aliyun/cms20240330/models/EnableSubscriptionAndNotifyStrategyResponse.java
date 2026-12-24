// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableSubscriptionAndNotifyStrategyResponseBody body;

    public static EnableSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableSubscriptionAndNotifyStrategyResponse self = new EnableSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public EnableSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableSubscriptionAndNotifyStrategyResponse setBody(EnableSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
