// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMmsNetworkBandwidthResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMmsNetworkBandwidthResponseBody body;

    public static GetMmsNetworkBandwidthResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMmsNetworkBandwidthResponse self = new GetMmsNetworkBandwidthResponse();
        return TeaModel.build(map, self);
    }

    public GetMmsNetworkBandwidthResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMmsNetworkBandwidthResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMmsNetworkBandwidthResponse setBody(GetMmsNetworkBandwidthResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMmsNetworkBandwidthResponseBody getBody() {
        return this.body;
    }

}
