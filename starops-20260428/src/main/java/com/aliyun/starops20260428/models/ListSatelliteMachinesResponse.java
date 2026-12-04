// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatelliteMachinesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSatelliteMachinesResponseBody body;

    public static ListSatelliteMachinesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSatelliteMachinesResponse self = new ListSatelliteMachinesResponse();
        return TeaModel.build(map, self);
    }

    public ListSatelliteMachinesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSatelliteMachinesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSatelliteMachinesResponse setBody(ListSatelliteMachinesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSatelliteMachinesResponseBody getBody() {
        return this.body;
    }

}
