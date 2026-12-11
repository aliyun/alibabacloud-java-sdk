// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ListUploadInstanceCertificatesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUploadInstanceCertificatesResponseBody body;

    public static ListUploadInstanceCertificatesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUploadInstanceCertificatesResponse self = new ListUploadInstanceCertificatesResponse();
        return TeaModel.build(map, self);
    }

    public ListUploadInstanceCertificatesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUploadInstanceCertificatesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUploadInstanceCertificatesResponse setBody(ListUploadInstanceCertificatesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUploadInstanceCertificatesResponseBody getBody() {
        return this.body;
    }

}
