// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetImageGenerationTaskForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetImageGenerationTaskForPartnerResponseBody body;

    public static GetImageGenerationTaskForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetImageGenerationTaskForPartnerResponse self = new GetImageGenerationTaskForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public GetImageGenerationTaskForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetImageGenerationTaskForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetImageGenerationTaskForPartnerResponse setBody(GetImageGenerationTaskForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetImageGenerationTaskForPartnerResponseBody getBody() {
        return this.body;
    }

}
