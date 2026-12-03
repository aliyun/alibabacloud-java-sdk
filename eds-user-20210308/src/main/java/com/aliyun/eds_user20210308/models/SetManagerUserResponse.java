// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SetManagerUserResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetManagerUserResponseBody body;

    public static SetManagerUserResponse build(java.util.Map<String, ?> map) throws Exception {
        SetManagerUserResponse self = new SetManagerUserResponse();
        return TeaModel.build(map, self);
    }

    public SetManagerUserResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetManagerUserResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetManagerUserResponse setBody(SetManagerUserResponseBody body) {
        this.body = body;
        return this;
    }
    public SetManagerUserResponseBody getBody() {
        return this.body;
    }

}
