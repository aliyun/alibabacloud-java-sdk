// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudDeploymentEnvironmentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCrossCloudDeploymentEnvironmentsResponseBody body;

    public static ListCrossCloudDeploymentEnvironmentsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudDeploymentEnvironmentsResponse self = new ListCrossCloudDeploymentEnvironmentsResponse();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudDeploymentEnvironmentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCrossCloudDeploymentEnvironmentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCrossCloudDeploymentEnvironmentsResponse setBody(ListCrossCloudDeploymentEnvironmentsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCrossCloudDeploymentEnvironmentsResponseBody getBody() {
        return this.body;
    }

}
