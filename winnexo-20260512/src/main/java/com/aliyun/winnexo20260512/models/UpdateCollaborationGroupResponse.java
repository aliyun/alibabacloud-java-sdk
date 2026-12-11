// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateCollaborationGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateCollaborationGroupResponseBody body;

    public static UpdateCollaborationGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateCollaborationGroupResponse self = new UpdateCollaborationGroupResponse();
        return TeaModel.build(map, self);
    }

    public UpdateCollaborationGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateCollaborationGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateCollaborationGroupResponse setBody(UpdateCollaborationGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateCollaborationGroupResponseBody getBody() {
        return this.body;
    }

}
