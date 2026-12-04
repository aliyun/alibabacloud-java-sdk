// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListVswZonesByRegionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListVswZonesByRegionResponseBody body;

    public static ListVswZonesByRegionResponse build(java.util.Map<String, ?> map) throws Exception {
        ListVswZonesByRegionResponse self = new ListVswZonesByRegionResponse();
        return TeaModel.build(map, self);
    }

    public ListVswZonesByRegionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListVswZonesByRegionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListVswZonesByRegionResponse setBody(ListVswZonesByRegionResponseBody body) {
        this.body = body;
        return this;
    }
    public ListVswZonesByRegionResponseBody getBody() {
        return this.body;
    }

}
