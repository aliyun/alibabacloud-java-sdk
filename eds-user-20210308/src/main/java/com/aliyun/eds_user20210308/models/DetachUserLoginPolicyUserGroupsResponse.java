// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DetachUserLoginPolicyUserGroupsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DetachUserLoginPolicyUserGroupsResponseBody body;

    public static DetachUserLoginPolicyUserGroupsResponse build(java.util.Map<String, ?> map) throws Exception {
        DetachUserLoginPolicyUserGroupsResponse self = new DetachUserLoginPolicyUserGroupsResponse();
        return TeaModel.build(map, self);
    }

    public DetachUserLoginPolicyUserGroupsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DetachUserLoginPolicyUserGroupsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DetachUserLoginPolicyUserGroupsResponse setBody(DetachUserLoginPolicyUserGroupsResponseBody body) {
        this.body = body;
        return this;
    }
    public DetachUserLoginPolicyUserGroupsResponseBody getBody() {
        return this.body;
    }

}
