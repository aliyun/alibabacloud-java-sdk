// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class RemoveAppLoginMethodResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveAppLoginMethodResponseBody body;

    public static RemoveAppLoginMethodResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveAppLoginMethodResponse self = new RemoveAppLoginMethodResponse();
        return TeaModel.build(map, self);
    }

    public RemoveAppLoginMethodResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveAppLoginMethodResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveAppLoginMethodResponse setBody(RemoveAppLoginMethodResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveAppLoginMethodResponseBody getBody() {
        return this.body;
    }

}
