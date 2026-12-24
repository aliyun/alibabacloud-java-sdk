// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpModifyTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpModifyTaskResponseBody body;

    public static SddpModifyTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpModifyTaskResponse self = new SddpModifyTaskResponse();
        return TeaModel.build(map, self);
    }

    public SddpModifyTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpModifyTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpModifyTaskResponse setBody(SddpModifyTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpModifyTaskResponseBody getBody() {
        return this.body;
    }

}
