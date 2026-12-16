// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class SetUserCreditLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetUserCreditLimitResponseBody body;

    public static SetUserCreditLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        SetUserCreditLimitResponse self = new SetUserCreditLimitResponse();
        return TeaModel.build(map, self);
    }

    public SetUserCreditLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetUserCreditLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetUserCreditLimitResponse setBody(SetUserCreditLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public SetUserCreditLimitResponseBody getBody() {
        return this.body;
    }

}
