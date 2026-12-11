// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class AddCollaborationGroupMembersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddCollaborationGroupMembersResponseBody body;

    public static AddCollaborationGroupMembersResponse build(java.util.Map<String, ?> map) throws Exception {
        AddCollaborationGroupMembersResponse self = new AddCollaborationGroupMembersResponse();
        return TeaModel.build(map, self);
    }

    public AddCollaborationGroupMembersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddCollaborationGroupMembersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddCollaborationGroupMembersResponse setBody(AddCollaborationGroupMembersResponseBody body) {
        this.body = body;
        return this;
    }
    public AddCollaborationGroupMembersResponseBody getBody() {
        return this.body;
    }

}
