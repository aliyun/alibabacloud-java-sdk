// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitAiGenerationWithSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitAiGenerationWithSuperResolutionJobResponseBody body;

    public static SubmitAiGenerationWithSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitAiGenerationWithSuperResolutionJobResponse self = new SubmitAiGenerationWithSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitAiGenerationWithSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitAiGenerationWithSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitAiGenerationWithSuperResolutionJobResponse setBody(SubmitAiGenerationWithSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitAiGenerationWithSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
