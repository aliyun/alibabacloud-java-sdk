// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ModifySearchServerlessConfResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifySearchServerlessConfResponseBody body;

    public static ModifySearchServerlessConfResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifySearchServerlessConfResponse self = new ModifySearchServerlessConfResponse();
        return TeaModel.build(map, self);
    }

    public ModifySearchServerlessConfResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifySearchServerlessConfResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifySearchServerlessConfResponse setBody(ModifySearchServerlessConfResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifySearchServerlessConfResponseBody getBody() {
        return this.body;
    }

}
