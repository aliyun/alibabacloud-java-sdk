// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardShotResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateStoryboardShotResponseBody body;

    public static UpdateStoryboardShotResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardShotResponse self = new UpdateStoryboardShotResponse();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardShotResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateStoryboardShotResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateStoryboardShotResponse setBody(UpdateStoryboardShotResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateStoryboardShotResponseBody getBody() {
        return this.body;
    }

}
