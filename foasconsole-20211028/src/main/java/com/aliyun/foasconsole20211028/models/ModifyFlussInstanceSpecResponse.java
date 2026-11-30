// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyFlussInstanceSpecResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyFlussInstanceSpecResponseBody body;

    public static ModifyFlussInstanceSpecResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyFlussInstanceSpecResponse self = new ModifyFlussInstanceSpecResponse();
        return TeaModel.build(map, self);
    }

    public ModifyFlussInstanceSpecResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyFlussInstanceSpecResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyFlussInstanceSpecResponse setBody(ModifyFlussInstanceSpecResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyFlussInstanceSpecResponseBody getBody() {
        return this.body;
    }

}
