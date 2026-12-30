// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class GetPromotionClickDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPromotionClickDetailResponseBody body;

    public static GetPromotionClickDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPromotionClickDetailResponse self = new GetPromotionClickDetailResponse();
        return TeaModel.build(map, self);
    }

    public GetPromotionClickDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPromotionClickDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPromotionClickDetailResponse setBody(GetPromotionClickDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPromotionClickDetailResponseBody getBody() {
        return this.body;
    }

}
