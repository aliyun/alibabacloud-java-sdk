// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatelliteExtensionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSatelliteExtensionsResponseBody body;

    public static ListSatelliteExtensionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSatelliteExtensionsResponse self = new ListSatelliteExtensionsResponse();
        return TeaModel.build(map, self);
    }

    public ListSatelliteExtensionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSatelliteExtensionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSatelliteExtensionsResponse setBody(ListSatelliteExtensionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSatelliteExtensionsResponseBody getBody() {
        return this.body;
    }

}
