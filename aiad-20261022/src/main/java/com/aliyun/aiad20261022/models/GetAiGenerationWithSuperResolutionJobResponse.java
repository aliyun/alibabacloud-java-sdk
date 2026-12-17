// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetAiGenerationWithSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAiGenerationWithSuperResolutionJobResponseBody body;

    public static GetAiGenerationWithSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAiGenerationWithSuperResolutionJobResponse self = new GetAiGenerationWithSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public GetAiGenerationWithSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAiGenerationWithSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAiGenerationWithSuperResolutionJobResponse setBody(GetAiGenerationWithSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAiGenerationWithSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
