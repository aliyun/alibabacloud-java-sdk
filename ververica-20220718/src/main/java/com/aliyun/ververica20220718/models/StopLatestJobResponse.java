// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class StopLatestJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StopLatestJobResponseBody body;

    public static StopLatestJobResponse build(java.util.Map<String, ?> map) throws Exception {
        StopLatestJobResponse self = new StopLatestJobResponse();
        return TeaModel.build(map, self);
    }

    public StopLatestJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StopLatestJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StopLatestJobResponse setBody(StopLatestJobResponseBody body) {
        this.body = body;
        return this;
    }
    public StopLatestJobResponseBody getBody() {
        return this.body;
    }

}
