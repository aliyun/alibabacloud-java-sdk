// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionGranularityRowsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDataPermissionGranularityRowsResponseBody body;

    public static ListDataPermissionGranularityRowsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionGranularityRowsResponse self = new ListDataPermissionGranularityRowsResponse();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionGranularityRowsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDataPermissionGranularityRowsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDataPermissionGranularityRowsResponse setBody(ListDataPermissionGranularityRowsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDataPermissionGranularityRowsResponseBody getBody() {
        return this.body;
    }

}
