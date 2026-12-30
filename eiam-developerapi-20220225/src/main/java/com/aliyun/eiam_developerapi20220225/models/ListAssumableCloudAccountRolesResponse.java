// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ListAssumableCloudAccountRolesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAssumableCloudAccountRolesResponseBody body;

    public static ListAssumableCloudAccountRolesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAssumableCloudAccountRolesResponse self = new ListAssumableCloudAccountRolesResponse();
        return TeaModel.build(map, self);
    }

    public ListAssumableCloudAccountRolesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAssumableCloudAccountRolesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAssumableCloudAccountRolesResponse setBody(ListAssumableCloudAccountRolesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAssumableCloudAccountRolesResponseBody getBody() {
        return this.body;
    }

}
