// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CheckDcdSupportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckDcdSupportResponseBody body;

    public static CheckDcdSupportResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckDcdSupportResponse self = new CheckDcdSupportResponse();
        return TeaModel.build(map, self);
    }

    public CheckDcdSupportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckDcdSupportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckDcdSupportResponse setBody(CheckDcdSupportResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckDcdSupportResponseBody getBody() {
        return this.body;
    }

}
