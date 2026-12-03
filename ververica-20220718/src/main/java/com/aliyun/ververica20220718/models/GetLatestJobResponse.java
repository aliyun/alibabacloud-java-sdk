// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetLatestJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLatestJobResponseBody body;

    public static GetLatestJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLatestJobResponse self = new GetLatestJobResponse();
        return TeaModel.build(map, self);
    }

    public GetLatestJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLatestJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLatestJobResponse setBody(GetLatestJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLatestJobResponseBody getBody() {
        return this.body;
    }

}
