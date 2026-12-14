// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListWorkspaceAddonReleasesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListWorkspaceAddonReleasesResponseBody body;

    public static ListWorkspaceAddonReleasesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceAddonReleasesResponse self = new ListWorkspaceAddonReleasesResponse();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceAddonReleasesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListWorkspaceAddonReleasesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListWorkspaceAddonReleasesResponse setBody(ListWorkspaceAddonReleasesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListWorkspaceAddonReleasesResponseBody getBody() {
        return this.body;
    }

}
