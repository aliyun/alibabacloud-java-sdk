// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class AddCollaborationGroupAgentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddCollaborationGroupAgentsResponseBody body;

    public static AddCollaborationGroupAgentsResponse build(java.util.Map<String, ?> map) throws Exception {
        AddCollaborationGroupAgentsResponse self = new AddCollaborationGroupAgentsResponse();
        return TeaModel.build(map, self);
    }

    public AddCollaborationGroupAgentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddCollaborationGroupAgentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddCollaborationGroupAgentsResponse setBody(AddCollaborationGroupAgentsResponseBody body) {
        this.body = body;
        return this;
    }
    public AddCollaborationGroupAgentsResponseBody getBody() {
        return this.body;
    }

}
