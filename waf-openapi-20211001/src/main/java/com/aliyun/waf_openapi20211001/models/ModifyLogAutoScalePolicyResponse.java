// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class ModifyLogAutoScalePolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyLogAutoScalePolicyResponseBody body;

    public static ModifyLogAutoScalePolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyLogAutoScalePolicyResponse self = new ModifyLogAutoScalePolicyResponse();
        return TeaModel.build(map, self);
    }

    public ModifyLogAutoScalePolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyLogAutoScalePolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyLogAutoScalePolicyResponse setBody(ModifyLogAutoScalePolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyLogAutoScalePolicyResponseBody getBody() {
        return this.body;
    }

}
