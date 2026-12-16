// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SaveAppProductAtomicResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SaveAppProductAtomicResponseBody body;

    public static SaveAppProductAtomicResponse build(java.util.Map<String, ?> map) throws Exception {
        SaveAppProductAtomicResponse self = new SaveAppProductAtomicResponse();
        return TeaModel.build(map, self);
    }

    public SaveAppProductAtomicResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SaveAppProductAtomicResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SaveAppProductAtomicResponse setBody(SaveAppProductAtomicResponseBody body) {
        this.body = body;
        return this;
    }
    public SaveAppProductAtomicResponseBody getBody() {
        return this.body;
    }

}
