// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureTestingReferencesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFeatureTestingReferencesResponseBody body;

    public static ListFeatureTestingReferencesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureTestingReferencesResponse self = new ListFeatureTestingReferencesResponse();
        return TeaModel.build(map, self);
    }

    public ListFeatureTestingReferencesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFeatureTestingReferencesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFeatureTestingReferencesResponse setBody(ListFeatureTestingReferencesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFeatureTestingReferencesResponseBody getBody() {
        return this.body;
    }

}
