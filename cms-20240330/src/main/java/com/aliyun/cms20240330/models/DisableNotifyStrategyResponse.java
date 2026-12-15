// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableNotifyStrategyResponseBody body;

    public static DisableNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableNotifyStrategyResponse self = new DisableNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public DisableNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableNotifyStrategyResponse setBody(DisableNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
