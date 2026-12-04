// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateComputePayAsYouGoQuotaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateComputePayAsYouGoQuotaResponseBody body;

    public static UpdateComputePayAsYouGoQuotaResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateComputePayAsYouGoQuotaResponse self = new UpdateComputePayAsYouGoQuotaResponse();
        return TeaModel.build(map, self);
    }

    public UpdateComputePayAsYouGoQuotaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateComputePayAsYouGoQuotaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateComputePayAsYouGoQuotaResponse setBody(UpdateComputePayAsYouGoQuotaResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateComputePayAsYouGoQuotaResponseBody getBody() {
        return this.body;
    }

}
