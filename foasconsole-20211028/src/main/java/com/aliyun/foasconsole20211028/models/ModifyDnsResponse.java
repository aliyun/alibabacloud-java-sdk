// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyDnsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyDnsResponseBody body;

    public static ModifyDnsResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyDnsResponse self = new ModifyDnsResponse();
        return TeaModel.build(map, self);
    }

    public ModifyDnsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyDnsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyDnsResponse setBody(ModifyDnsResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyDnsResponseBody getBody() {
        return this.body;
    }

}
