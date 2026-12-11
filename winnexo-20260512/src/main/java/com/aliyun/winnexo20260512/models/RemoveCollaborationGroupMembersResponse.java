// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RemoveCollaborationGroupMembersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveCollaborationGroupMembersResponseBody body;

    public static RemoveCollaborationGroupMembersResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveCollaborationGroupMembersResponse self = new RemoveCollaborationGroupMembersResponse();
        return TeaModel.build(map, self);
    }

    public RemoveCollaborationGroupMembersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveCollaborationGroupMembersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveCollaborationGroupMembersResponse setBody(RemoveCollaborationGroupMembersResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveCollaborationGroupMembersResponseBody getBody() {
        return this.body;
    }

}
