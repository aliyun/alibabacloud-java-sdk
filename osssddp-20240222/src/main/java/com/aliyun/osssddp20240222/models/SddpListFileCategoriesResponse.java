// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListFileCategoriesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListFileCategoriesResponseBody body;

    public static SddpListFileCategoriesResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListFileCategoriesResponse self = new SddpListFileCategoriesResponse();
        return TeaModel.build(map, self);
    }

    public SddpListFileCategoriesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListFileCategoriesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListFileCategoriesResponse setBody(SddpListFileCategoriesResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListFileCategoriesResponseBody getBody() {
        return this.body;
    }

}
