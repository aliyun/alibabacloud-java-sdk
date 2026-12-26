// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class PreviewAiModelSourceModelEndpointsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PreviewAiModelSourceModelEndpointsResponseBody body;

    public static PreviewAiModelSourceModelEndpointsResponse build(java.util.Map<String, ?> map) throws Exception {
        PreviewAiModelSourceModelEndpointsResponse self = new PreviewAiModelSourceModelEndpointsResponse();
        return TeaModel.build(map, self);
    }

    public PreviewAiModelSourceModelEndpointsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PreviewAiModelSourceModelEndpointsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PreviewAiModelSourceModelEndpointsResponse setBody(PreviewAiModelSourceModelEndpointsResponseBody body) {
        this.body = body;
        return this;
    }
    public PreviewAiModelSourceModelEndpointsResponseBody getBody() {
        return this.body;
    }

}
