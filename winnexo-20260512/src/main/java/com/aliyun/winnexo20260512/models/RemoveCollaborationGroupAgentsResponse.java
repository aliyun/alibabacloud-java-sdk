// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RemoveCollaborationGroupAgentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveCollaborationGroupAgentsResponseBody body;

    public static RemoveCollaborationGroupAgentsResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveCollaborationGroupAgentsResponse self = new RemoveCollaborationGroupAgentsResponse();
        return TeaModel.build(map, self);
    }

    public RemoveCollaborationGroupAgentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveCollaborationGroupAgentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveCollaborationGroupAgentsResponse setBody(RemoveCollaborationGroupAgentsResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveCollaborationGroupAgentsResponseBody getBody() {
        return this.body;
    }

}
