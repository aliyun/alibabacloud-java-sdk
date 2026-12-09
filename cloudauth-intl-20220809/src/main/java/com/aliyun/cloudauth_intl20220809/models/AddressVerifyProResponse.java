// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class AddressVerifyProResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddressVerifyProResponseBody body;

    public static AddressVerifyProResponse build(java.util.Map<String, ?> map) throws Exception {
        AddressVerifyProResponse self = new AddressVerifyProResponse();
        return TeaModel.build(map, self);
    }

    public AddressVerifyProResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddressVerifyProResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddressVerifyProResponse setBody(AddressVerifyProResponseBody body) {
        this.body = body;
        return this;
    }
    public AddressVerifyProResponseBody getBody() {
        return this.body;
    }

}
