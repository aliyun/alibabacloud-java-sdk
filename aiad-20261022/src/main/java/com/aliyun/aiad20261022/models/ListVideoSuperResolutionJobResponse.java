// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListVideoSuperResolutionJobResponseBody body;

    public static ListVideoSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        ListVideoSuperResolutionJobResponse self = new ListVideoSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public ListVideoSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListVideoSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListVideoSuperResolutionJobResponse setBody(ListVideoSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public ListVideoSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
