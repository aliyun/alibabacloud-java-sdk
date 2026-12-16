// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardMaterialGenerateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitStoryboardMaterialGenerateResponseBody body;

    public static SubmitStoryboardMaterialGenerateResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardMaterialGenerateResponse self = new SubmitStoryboardMaterialGenerateResponse();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardMaterialGenerateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitStoryboardMaterialGenerateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitStoryboardMaterialGenerateResponse setBody(SubmitStoryboardMaterialGenerateResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitStoryboardMaterialGenerateResponseBody getBody() {
        return this.body;
    }

}
