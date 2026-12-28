// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDataPermissionGranularityRowsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDataPermissionGranularityRowsResponseBody body;

    public static DeleteDataPermissionGranularityRowsResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataPermissionGranularityRowsResponse self = new DeleteDataPermissionGranularityRowsResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDataPermissionGranularityRowsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDataPermissionGranularityRowsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDataPermissionGranularityRowsResponse setBody(DeleteDataPermissionGranularityRowsResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDataPermissionGranularityRowsResponseBody getBody() {
        return this.body;
    }

}
