// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class AttachUserLoginPolicyUserGroupsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AttachUserLoginPolicyUserGroupsResponseBody body;

    public static AttachUserLoginPolicyUserGroupsResponse build(java.util.Map<String, ?> map) throws Exception {
        AttachUserLoginPolicyUserGroupsResponse self = new AttachUserLoginPolicyUserGroupsResponse();
        return TeaModel.build(map, self);
    }

    public AttachUserLoginPolicyUserGroupsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AttachUserLoginPolicyUserGroupsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AttachUserLoginPolicyUserGroupsResponse setBody(AttachUserLoginPolicyUserGroupsResponseBody body) {
        this.body = body;
        return this;
    }
    public AttachUserLoginPolicyUserGroupsResponseBody getBody() {
        return this.body;
    }

}
