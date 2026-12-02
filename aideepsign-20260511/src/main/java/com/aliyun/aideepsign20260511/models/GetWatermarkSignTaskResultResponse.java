// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class GetWatermarkSignTaskResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetWatermarkSignTaskResultResponseBody body;

    public static GetWatermarkSignTaskResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetWatermarkSignTaskResultResponse self = new GetWatermarkSignTaskResultResponse();
        return TeaModel.build(map, self);
    }

    public GetWatermarkSignTaskResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetWatermarkSignTaskResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetWatermarkSignTaskResultResponse setBody(GetWatermarkSignTaskResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetWatermarkSignTaskResultResponseBody getBody() {
        return this.body;
    }

}
