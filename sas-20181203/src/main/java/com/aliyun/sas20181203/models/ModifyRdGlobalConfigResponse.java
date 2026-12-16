// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyRdGlobalConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyRdGlobalConfigResponseBody body;

    public static ModifyRdGlobalConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyRdGlobalConfigResponse self = new ModifyRdGlobalConfigResponse();
        return TeaModel.build(map, self);
    }

    public ModifyRdGlobalConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyRdGlobalConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyRdGlobalConfigResponse setBody(ModifyRdGlobalConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyRdGlobalConfigResponseBody getBody() {
        return this.body;
    }

}
