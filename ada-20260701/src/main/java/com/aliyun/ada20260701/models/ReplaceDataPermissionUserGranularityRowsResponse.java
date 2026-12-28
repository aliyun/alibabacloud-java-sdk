// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ReplaceDataPermissionUserGranularityRowsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ReplaceDataPermissionUserGranularityRowsResponseBody body;

    public static ReplaceDataPermissionUserGranularityRowsResponse build(java.util.Map<String, ?> map) throws Exception {
        ReplaceDataPermissionUserGranularityRowsResponse self = new ReplaceDataPermissionUserGranularityRowsResponse();
        return TeaModel.build(map, self);
    }

    public ReplaceDataPermissionUserGranularityRowsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ReplaceDataPermissionUserGranularityRowsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ReplaceDataPermissionUserGranularityRowsResponse setBody(ReplaceDataPermissionUserGranularityRowsResponseBody body) {
        this.body = body;
        return this;
    }
    public ReplaceDataPermissionUserGranularityRowsResponseBody getBody() {
        return this.body;
    }

}
