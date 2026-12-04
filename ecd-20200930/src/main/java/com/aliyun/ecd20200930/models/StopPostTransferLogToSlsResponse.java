// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class StopPostTransferLogToSlsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StopPostTransferLogToSlsResponseBody body;

    public static StopPostTransferLogToSlsResponse build(java.util.Map<String, ?> map) throws Exception {
        StopPostTransferLogToSlsResponse self = new StopPostTransferLogToSlsResponse();
        return TeaModel.build(map, self);
    }

    public StopPostTransferLogToSlsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StopPostTransferLogToSlsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StopPostTransferLogToSlsResponse setBody(StopPostTransferLogToSlsResponseBody body) {
        this.body = body;
        return this;
    }
    public StopPostTransferLogToSlsResponseBody getBody() {
        return this.body;
    }

}
