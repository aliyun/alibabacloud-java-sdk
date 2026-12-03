// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CancelSessionRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelSessionRunResponseBody body;

    public static CancelSessionRunResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelSessionRunResponse self = new CancelSessionRunResponse();
        return TeaModel.build(map, self);
    }

    public CancelSessionRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelSessionRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelSessionRunResponse setBody(CancelSessionRunResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelSessionRunResponseBody getBody() {
        return this.body;
    }

}
