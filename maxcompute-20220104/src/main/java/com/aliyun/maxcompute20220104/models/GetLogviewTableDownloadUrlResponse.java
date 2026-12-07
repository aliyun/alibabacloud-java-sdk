// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLogviewTableDownloadUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLogviewTableDownloadUrlResponseBody body;

    public static GetLogviewTableDownloadUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLogviewTableDownloadUrlResponse self = new GetLogviewTableDownloadUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetLogviewTableDownloadUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLogviewTableDownloadUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLogviewTableDownloadUrlResponse setBody(GetLogviewTableDownloadUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLogviewTableDownloadUrlResponseBody getBody() {
        return this.body;
    }

}
