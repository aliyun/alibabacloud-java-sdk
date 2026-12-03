// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserLoginPolicyOrderResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyUserLoginPolicyOrderResponseBody body;

    public static ModifyUserLoginPolicyOrderResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserLoginPolicyOrderResponse self = new ModifyUserLoginPolicyOrderResponse();
        return TeaModel.build(map, self);
    }

    public ModifyUserLoginPolicyOrderResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyUserLoginPolicyOrderResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyUserLoginPolicyOrderResponse setBody(ModifyUserLoginPolicyOrderResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyUserLoginPolicyOrderResponseBody getBody() {
        return this.body;
    }

}
