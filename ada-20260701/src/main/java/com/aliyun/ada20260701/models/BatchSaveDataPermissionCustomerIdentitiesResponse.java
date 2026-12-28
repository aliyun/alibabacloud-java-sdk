// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class BatchSaveDataPermissionCustomerIdentitiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchSaveDataPermissionCustomerIdentitiesResponseBody body;

    public static BatchSaveDataPermissionCustomerIdentitiesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchSaveDataPermissionCustomerIdentitiesResponse self = new BatchSaveDataPermissionCustomerIdentitiesResponse();
        return TeaModel.build(map, self);
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponse setBody(BatchSaveDataPermissionCustomerIdentitiesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchSaveDataPermissionCustomerIdentitiesResponseBody getBody() {
        return this.body;
    }

}
