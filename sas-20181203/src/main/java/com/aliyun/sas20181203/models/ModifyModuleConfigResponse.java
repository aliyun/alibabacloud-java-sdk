// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyModuleConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyModuleConfigResponseBody body;

    public static ModifyModuleConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyModuleConfigResponse self = new ModifyModuleConfigResponse();
        return TeaModel.build(map, self);
    }

    public ModifyModuleConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyModuleConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyModuleConfigResponse setBody(ModifyModuleConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyModuleConfigResponseBody getBody() {
        return this.body;
    }

}
