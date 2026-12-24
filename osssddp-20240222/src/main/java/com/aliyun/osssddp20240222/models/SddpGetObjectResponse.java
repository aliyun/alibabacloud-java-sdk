// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetObjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetObjectResponseBody body;

    public static SddpGetObjectResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetObjectResponse self = new SddpGetObjectResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetObjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetObjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetObjectResponse setBody(SddpGetObjectResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetObjectResponseBody getBody() {
        return this.body;
    }

}
