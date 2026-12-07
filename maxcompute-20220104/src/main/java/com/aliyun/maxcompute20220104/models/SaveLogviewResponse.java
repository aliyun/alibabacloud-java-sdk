// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SaveLogviewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SaveLogviewResponseBody body;

    public static SaveLogviewResponse build(java.util.Map<String, ?> map) throws Exception {
        SaveLogviewResponse self = new SaveLogviewResponse();
        return TeaModel.build(map, self);
    }

    public SaveLogviewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SaveLogviewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SaveLogviewResponse setBody(SaveLogviewResponseBody body) {
        this.body = body;
        return this;
    }
    public SaveLogviewResponseBody getBody() {
        return this.body;
    }

}
