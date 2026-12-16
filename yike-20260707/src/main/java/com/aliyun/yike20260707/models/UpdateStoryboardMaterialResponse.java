// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardMaterialResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateStoryboardMaterialResponseBody body;

    public static UpdateStoryboardMaterialResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardMaterialResponse self = new UpdateStoryboardMaterialResponse();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardMaterialResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateStoryboardMaterialResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateStoryboardMaterialResponse setBody(UpdateStoryboardMaterialResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateStoryboardMaterialResponseBody getBody() {
        return this.body;
    }

}
