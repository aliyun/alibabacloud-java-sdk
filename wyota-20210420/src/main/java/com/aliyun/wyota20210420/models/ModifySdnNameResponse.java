// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ModifySdnNameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifySdnNameResponseBody body;

    public static ModifySdnNameResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifySdnNameResponse self = new ModifySdnNameResponse();
        return TeaModel.build(map, self);
    }

    public ModifySdnNameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifySdnNameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifySdnNameResponse setBody(ModifySdnNameResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifySdnNameResponseBody getBody() {
        return this.body;
    }

}
