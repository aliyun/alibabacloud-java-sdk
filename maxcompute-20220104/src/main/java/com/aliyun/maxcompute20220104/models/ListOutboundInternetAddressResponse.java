// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListOutboundInternetAddressResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListOutboundInternetAddressResponseBody body;

    public static ListOutboundInternetAddressResponse build(java.util.Map<String, ?> map) throws Exception {
        ListOutboundInternetAddressResponse self = new ListOutboundInternetAddressResponse();
        return TeaModel.build(map, self);
    }

    public ListOutboundInternetAddressResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListOutboundInternetAddressResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListOutboundInternetAddressResponse setBody(ListOutboundInternetAddressResponseBody body) {
        this.body = body;
        return this;
    }
    public ListOutboundInternetAddressResponseBody getBody() {
        return this.body;
    }

}
