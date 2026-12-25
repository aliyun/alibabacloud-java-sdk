// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ClearCategoryMountedTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ClearCategoryMountedTablesResponseBody body;

    public static ClearCategoryMountedTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ClearCategoryMountedTablesResponse self = new ClearCategoryMountedTablesResponse();
        return TeaModel.build(map, self);
    }

    public ClearCategoryMountedTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ClearCategoryMountedTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ClearCategoryMountedTablesResponse setBody(ClearCategoryMountedTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ClearCategoryMountedTablesResponseBody getBody() {
        return this.body;
    }

}
