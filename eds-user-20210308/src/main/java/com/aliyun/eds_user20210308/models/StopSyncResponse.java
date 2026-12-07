// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class StopSyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StopSyncResponseBody body;

    public static StopSyncResponse build(java.util.Map<String, ?> map) throws Exception {
        StopSyncResponse self = new StopSyncResponse();
        return TeaModel.build(map, self);
    }

    public StopSyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StopSyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StopSyncResponse setBody(StopSyncResponseBody body) {
        this.body = body;
        return this;
    }
    public StopSyncResponseBody getBody() {
        return this.body;
    }

}
