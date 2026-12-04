// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateOutboundInternetAddressResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateOutboundInternetAddressResponseBody body;

    public static UpdateOutboundInternetAddressResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateOutboundInternetAddressResponse self = new UpdateOutboundInternetAddressResponse();
        return TeaModel.build(map, self);
    }

    public UpdateOutboundInternetAddressResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateOutboundInternetAddressResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateOutboundInternetAddressResponse setBody(UpdateOutboundInternetAddressResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateOutboundInternetAddressResponseBody getBody() {
        return this.body;
    }

}
