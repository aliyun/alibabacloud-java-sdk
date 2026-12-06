// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AddAppLoginMethodResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddAppLoginMethodResponseBody body;

    public static AddAppLoginMethodResponse build(java.util.Map<String, ?> map) throws Exception {
        AddAppLoginMethodResponse self = new AddAppLoginMethodResponse();
        return TeaModel.build(map, self);
    }

    public AddAppLoginMethodResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddAppLoginMethodResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddAppLoginMethodResponse setBody(AddAppLoginMethodResponseBody body) {
        this.body = body;
        return this;
    }
    public AddAppLoginMethodResponseBody getBody() {
        return this.body;
    }

}
