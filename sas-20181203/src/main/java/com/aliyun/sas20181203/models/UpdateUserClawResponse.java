// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateUserClawResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateUserClawResponseBody body;

    public static UpdateUserClawResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateUserClawResponse self = new UpdateUserClawResponse();
        return TeaModel.build(map, self);
    }

    public UpdateUserClawResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateUserClawResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateUserClawResponse setBody(UpdateUserClawResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateUserClawResponseBody getBody() {
        return this.body;
    }

}
