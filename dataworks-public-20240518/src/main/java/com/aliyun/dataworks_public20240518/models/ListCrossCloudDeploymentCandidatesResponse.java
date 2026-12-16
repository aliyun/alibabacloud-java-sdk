// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudDeploymentCandidatesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCrossCloudDeploymentCandidatesResponseBody body;

    public static ListCrossCloudDeploymentCandidatesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudDeploymentCandidatesResponse self = new ListCrossCloudDeploymentCandidatesResponse();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudDeploymentCandidatesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCrossCloudDeploymentCandidatesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCrossCloudDeploymentCandidatesResponse setBody(ListCrossCloudDeploymentCandidatesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCrossCloudDeploymentCandidatesResponseBody getBody() {
        return this.body;
    }

}
