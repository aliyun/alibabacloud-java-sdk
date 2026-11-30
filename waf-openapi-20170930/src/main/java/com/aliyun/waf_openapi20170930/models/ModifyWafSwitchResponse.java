// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyWafSwitchResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyWafSwitchResponseBody body;

    public static ModifyWafSwitchResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyWafSwitchResponse self = new ModifyWafSwitchResponse();
        return TeaModel.build(map, self);
    }

    public ModifyWafSwitchResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyWafSwitchResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyWafSwitchResponse setBody(ModifyWafSwitchResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyWafSwitchResponseBody getBody() {
        return this.body;
    }

}
