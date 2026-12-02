// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSAssetDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryRCSAssetDetailResponseBody body;

    public static QueryRCSAssetDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSAssetDetailResponse self = new QueryRCSAssetDetailResponse();
        return TeaModel.build(map, self);
    }

    public QueryRCSAssetDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryRCSAssetDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryRCSAssetDetailResponse setBody(QueryRCSAssetDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryRCSAssetDetailResponseBody getBody() {
        return this.body;
    }

}
