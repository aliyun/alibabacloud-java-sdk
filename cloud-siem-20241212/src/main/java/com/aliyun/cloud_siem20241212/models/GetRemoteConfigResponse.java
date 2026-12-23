// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetRemoteConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetRemoteConfigResponseBody body;

    public static GetRemoteConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetRemoteConfigResponse self = new GetRemoteConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetRemoteConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetRemoteConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetRemoteConfigResponse setBody(GetRemoteConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetRemoteConfigResponseBody getBody() {
        return this.body;
    }

}
