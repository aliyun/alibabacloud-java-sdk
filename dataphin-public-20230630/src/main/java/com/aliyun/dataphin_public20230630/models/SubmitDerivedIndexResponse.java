// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitDerivedIndexResponseBody body;

    public static SubmitDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitDerivedIndexResponse self = new SubmitDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public SubmitDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitDerivedIndexResponse setBody(SubmitDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
