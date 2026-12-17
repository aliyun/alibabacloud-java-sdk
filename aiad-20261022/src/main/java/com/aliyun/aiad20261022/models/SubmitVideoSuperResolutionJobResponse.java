// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitVideoSuperResolutionJobResponseBody body;

    public static SubmitVideoSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoSuperResolutionJobResponse self = new SubmitVideoSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitVideoSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitVideoSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitVideoSuperResolutionJobResponse setBody(SubmitVideoSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitVideoSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
