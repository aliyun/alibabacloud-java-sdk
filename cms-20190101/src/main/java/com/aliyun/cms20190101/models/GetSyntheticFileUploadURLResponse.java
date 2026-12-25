// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class GetSyntheticFileUploadURLResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSyntheticFileUploadURLResponseBody body;

    public static GetSyntheticFileUploadURLResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSyntheticFileUploadURLResponse self = new GetSyntheticFileUploadURLResponse();
        return TeaModel.build(map, self);
    }

    public GetSyntheticFileUploadURLResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSyntheticFileUploadURLResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSyntheticFileUploadURLResponse setBody(GetSyntheticFileUploadURLResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSyntheticFileUploadURLResponseBody getBody() {
        return this.body;
    }

}
