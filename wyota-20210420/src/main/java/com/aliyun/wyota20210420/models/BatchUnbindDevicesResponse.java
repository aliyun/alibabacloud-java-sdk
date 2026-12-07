// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class BatchUnbindDevicesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchUnbindDevicesResponseBody body;

    public static BatchUnbindDevicesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchUnbindDevicesResponse self = new BatchUnbindDevicesResponse();
        return TeaModel.build(map, self);
    }

    public BatchUnbindDevicesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchUnbindDevicesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchUnbindDevicesResponse setBody(BatchUnbindDevicesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchUnbindDevicesResponseBody getBody() {
        return this.body;
    }

}
