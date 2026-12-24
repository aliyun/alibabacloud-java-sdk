// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteNotifyStrategyResponseBody body;

    public static DeleteNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteNotifyStrategyResponse self = new DeleteNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteNotifyStrategyResponse setBody(DeleteNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
