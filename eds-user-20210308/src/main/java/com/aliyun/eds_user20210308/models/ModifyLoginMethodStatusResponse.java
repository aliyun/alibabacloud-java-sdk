// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyLoginMethodStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyLoginMethodStatusResponseBody body;

    public static ModifyLoginMethodStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyLoginMethodStatusResponse self = new ModifyLoginMethodStatusResponse();
        return TeaModel.build(map, self);
    }

    public ModifyLoginMethodStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyLoginMethodStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyLoginMethodStatusResponse setBody(ModifyLoginMethodStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyLoginMethodStatusResponseBody getBody() {
        return this.body;
    }

}
