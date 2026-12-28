// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RestartJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RestartJobResponseBody body;

    public static RestartJobResponse build(java.util.Map<String, ?> map) throws Exception {
        RestartJobResponse self = new RestartJobResponse();
        return TeaModel.build(map, self);
    }

    public RestartJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RestartJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RestartJobResponse setBody(RestartJobResponseBody body) {
        this.body = body;
        return this;
    }
    public RestartJobResponseBody getBody() {
        return this.body;
    }

}
