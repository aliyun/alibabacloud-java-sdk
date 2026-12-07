// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class OperateThirdAppSecretsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OperateThirdAppSecretsResponseBody body;

    public static OperateThirdAppSecretsResponse build(java.util.Map<String, ?> map) throws Exception {
        OperateThirdAppSecretsResponse self = new OperateThirdAppSecretsResponse();
        return TeaModel.build(map, self);
    }

    public OperateThirdAppSecretsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OperateThirdAppSecretsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OperateThirdAppSecretsResponse setBody(OperateThirdAppSecretsResponseBody body) {
        this.body = body;
        return this;
    }
    public OperateThirdAppSecretsResponseBody getBody() {
        return this.body;
    }

}
