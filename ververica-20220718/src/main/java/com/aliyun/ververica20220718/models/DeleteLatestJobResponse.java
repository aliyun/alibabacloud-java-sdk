// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class DeleteLatestJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteLatestJobResponseBody body;

    public static DeleteLatestJobResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteLatestJobResponse self = new DeleteLatestJobResponse();
        return TeaModel.build(map, self);
    }

    public DeleteLatestJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteLatestJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteLatestJobResponse setBody(DeleteLatestJobResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteLatestJobResponseBody getBody() {
        return this.body;
    }

}
