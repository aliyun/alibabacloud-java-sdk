// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateAutoFixConfigStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAutoFixConfigStatusResponseBody body;

    public static UpdateAutoFixConfigStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAutoFixConfigStatusResponse self = new UpdateAutoFixConfigStatusResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAutoFixConfigStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAutoFixConfigStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAutoFixConfigStatusResponse setBody(UpdateAutoFixConfigStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAutoFixConfigStatusResponseBody getBody() {
        return this.body;
    }

}
