// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateCollaborationGroupAgentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateCollaborationGroupAgentsResponseBody body;

    public static UpdateCollaborationGroupAgentsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateCollaborationGroupAgentsResponse self = new UpdateCollaborationGroupAgentsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateCollaborationGroupAgentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateCollaborationGroupAgentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateCollaborationGroupAgentsResponse setBody(UpdateCollaborationGroupAgentsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateCollaborationGroupAgentsResponseBody getBody() {
        return this.body;
    }

}
