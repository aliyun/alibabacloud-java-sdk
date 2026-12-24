// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableSubscriptionAndNotifyStrategyResponseBody body;

    public static DisableSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableSubscriptionAndNotifyStrategyResponse self = new DisableSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public DisableSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableSubscriptionAndNotifyStrategyResponse setBody(DisableSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
