// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserPasswordExpireDaysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyUserPasswordExpireDaysResponseBody body;

    public static ModifyUserPasswordExpireDaysResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserPasswordExpireDaysResponse self = new ModifyUserPasswordExpireDaysResponse();
        return TeaModel.build(map, self);
    }

    public ModifyUserPasswordExpireDaysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyUserPasswordExpireDaysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyUserPasswordExpireDaysResponse setBody(ModifyUserPasswordExpireDaysResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyUserPasswordExpireDaysResponseBody getBody() {
        return this.body;
    }

}
