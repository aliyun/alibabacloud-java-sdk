// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpsertDataPermissionGranularityRowsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpsertDataPermissionGranularityRowsResponseBody body;

    public static UpsertDataPermissionGranularityRowsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpsertDataPermissionGranularityRowsResponse self = new UpsertDataPermissionGranularityRowsResponse();
        return TeaModel.build(map, self);
    }

    public UpsertDataPermissionGranularityRowsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpsertDataPermissionGranularityRowsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpsertDataPermissionGranularityRowsResponse setBody(UpsertDataPermissionGranularityRowsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpsertDataPermissionGranularityRowsResponseBody getBody() {
        return this.body;
    }

}
