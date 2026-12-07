// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nlb20220430.models;

import com.aliyun.tea.*;

public class UpdateAddressIpVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAddressIpVersionResponseBody body;

    public static UpdateAddressIpVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAddressIpVersionResponse self = new UpdateAddressIpVersionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAddressIpVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAddressIpVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAddressIpVersionResponse setBody(UpdateAddressIpVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAddressIpVersionResponseBody getBody() {
        return this.body;
    }

}
