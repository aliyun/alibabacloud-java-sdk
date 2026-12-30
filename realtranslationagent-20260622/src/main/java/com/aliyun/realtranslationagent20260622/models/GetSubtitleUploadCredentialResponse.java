// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetSubtitleUploadCredentialResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSubtitleUploadCredentialResponseBody body;

    public static GetSubtitleUploadCredentialResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSubtitleUploadCredentialResponse self = new GetSubtitleUploadCredentialResponse();
        return TeaModel.build(map, self);
    }

    public GetSubtitleUploadCredentialResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSubtitleUploadCredentialResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSubtitleUploadCredentialResponse setBody(GetSubtitleUploadCredentialResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSubtitleUploadCredentialResponseBody getBody() {
        return this.body;
    }

}
