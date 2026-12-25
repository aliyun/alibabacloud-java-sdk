// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListCategoryMountedTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCategoryMountedTablesResponseBody body;

    public static ListCategoryMountedTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCategoryMountedTablesResponse self = new ListCategoryMountedTablesResponse();
        return TeaModel.build(map, self);
    }

    public ListCategoryMountedTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCategoryMountedTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCategoryMountedTablesResponse setBody(ListCategoryMountedTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCategoryMountedTablesResponseBody getBody() {
        return this.body;
    }

}
