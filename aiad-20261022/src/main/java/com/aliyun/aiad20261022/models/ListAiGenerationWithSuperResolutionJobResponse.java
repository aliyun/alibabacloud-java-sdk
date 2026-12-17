// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListAiGenerationWithSuperResolutionJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAiGenerationWithSuperResolutionJobResponseBody body;

    public static ListAiGenerationWithSuperResolutionJobResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAiGenerationWithSuperResolutionJobResponse self = new ListAiGenerationWithSuperResolutionJobResponse();
        return TeaModel.build(map, self);
    }

    public ListAiGenerationWithSuperResolutionJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAiGenerationWithSuperResolutionJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAiGenerationWithSuperResolutionJobResponse setBody(ListAiGenerationWithSuperResolutionJobResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAiGenerationWithSuperResolutionJobResponseBody getBody() {
        return this.body;
    }

}
