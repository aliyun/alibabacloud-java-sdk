// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ListingImagesGenerationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListingImagesGenerationResponseBody body;

    public static ListingImagesGenerationResponse build(java.util.Map<String, ?> map) throws Exception {
        ListingImagesGenerationResponse self = new ListingImagesGenerationResponse();
        return TeaModel.build(map, self);
    }

    public ListingImagesGenerationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListingImagesGenerationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListingImagesGenerationResponse setBody(ListingImagesGenerationResponseBody body) {
        this.body = body;
        return this;
    }
    public ListingImagesGenerationResponseBody getBody() {
        return this.body;
    }

}
