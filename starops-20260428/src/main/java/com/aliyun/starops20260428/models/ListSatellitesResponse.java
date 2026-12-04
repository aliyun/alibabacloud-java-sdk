// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatellitesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSatellitesResponseBody body;

    public static ListSatellitesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSatellitesResponse self = new ListSatellitesResponse();
        return TeaModel.build(map, self);
    }

    public ListSatellitesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSatellitesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSatellitesResponse setBody(ListSatellitesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSatellitesResponseBody getBody() {
        return this.body;
    }

}
