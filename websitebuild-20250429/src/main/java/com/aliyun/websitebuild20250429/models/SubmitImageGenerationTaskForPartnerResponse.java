// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SubmitImageGenerationTaskForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitImageGenerationTaskForPartnerResponseBody body;

    public static SubmitImageGenerationTaskForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitImageGenerationTaskForPartnerResponse self = new SubmitImageGenerationTaskForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public SubmitImageGenerationTaskForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitImageGenerationTaskForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitImageGenerationTaskForPartnerResponse setBody(SubmitImageGenerationTaskForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitImageGenerationTaskForPartnerResponseBody getBody() {
        return this.body;
    }

}
