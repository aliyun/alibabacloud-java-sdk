// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListWorkspaceFilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListWorkspaceFilesResponseBody body;

    public static ListWorkspaceFilesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceFilesResponse self = new ListWorkspaceFilesResponse();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceFilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListWorkspaceFilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListWorkspaceFilesResponse setBody(ListWorkspaceFilesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListWorkspaceFilesResponseBody getBody() {
        return this.body;
    }

}
