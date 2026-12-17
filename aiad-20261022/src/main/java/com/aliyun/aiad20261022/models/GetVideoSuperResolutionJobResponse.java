// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVideoSuperResolutionJobResponseBody body;

    public static GetVideoSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVideoSuperResolutionJobResponse self = new GetVideoSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public GetVideoSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVideoSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVideoSuperResolutionJobResponse setBody(GetVideoSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVideoSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
