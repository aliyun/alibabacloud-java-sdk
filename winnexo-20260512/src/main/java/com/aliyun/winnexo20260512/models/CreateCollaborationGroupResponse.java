// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateCollaborationGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateCollaborationGroupResponseBody body;

    public static CreateCollaborationGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateCollaborationGroupResponse self = new CreateCollaborationGroupResponse();
        return TeaModel.build(map, self);
    }

    public CreateCollaborationGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateCollaborationGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateCollaborationGroupResponse setBody(CreateCollaborationGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateCollaborationGroupResponseBody getBody() {
        return this.body;
    }

}
