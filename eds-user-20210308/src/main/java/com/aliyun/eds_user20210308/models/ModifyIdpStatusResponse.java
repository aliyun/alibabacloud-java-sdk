// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyIdpStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyIdpStatusResponseBody body;

    public static ModifyIdpStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyIdpStatusResponse self = new ModifyIdpStatusResponse();
        return TeaModel.build(map, self);
    }

    public ModifyIdpStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyIdpStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyIdpStatusResponse setBody(ModifyIdpStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyIdpStatusResponseBody getBody() {
        return this.body;
    }

}
