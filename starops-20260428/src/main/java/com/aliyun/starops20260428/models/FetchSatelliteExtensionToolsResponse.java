// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class FetchSatelliteExtensionToolsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FetchSatelliteExtensionToolsResponseBody body;

    public static FetchSatelliteExtensionToolsResponse build(java.util.Map<String, ?> map) throws Exception {
        FetchSatelliteExtensionToolsResponse self = new FetchSatelliteExtensionToolsResponse();
        return TeaModel.build(map, self);
    }

    public FetchSatelliteExtensionToolsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FetchSatelliteExtensionToolsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FetchSatelliteExtensionToolsResponse setBody(FetchSatelliteExtensionToolsResponseBody body) {
        this.body = body;
        return this;
    }
    public FetchSatelliteExtensionToolsResponseBody getBody() {
        return this.body;
    }

}
