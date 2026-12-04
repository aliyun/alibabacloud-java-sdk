// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetCrossRegionReplicationTrendsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCrossRegionReplicationTrendsResponseBody body;

    public static GetCrossRegionReplicationTrendsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCrossRegionReplicationTrendsResponse self = new GetCrossRegionReplicationTrendsResponse();
        return TeaModel.build(map, self);
    }

    public GetCrossRegionReplicationTrendsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCrossRegionReplicationTrendsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCrossRegionReplicationTrendsResponse setBody(GetCrossRegionReplicationTrendsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCrossRegionReplicationTrendsResponseBody getBody() {
        return this.body;
    }

}
