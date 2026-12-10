// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureDesignCasesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFeatureDesignCasesResponseBody body;

    public static ListFeatureDesignCasesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureDesignCasesResponse self = new ListFeatureDesignCasesResponse();
        return TeaModel.build(map, self);
    }

    public ListFeatureDesignCasesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFeatureDesignCasesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFeatureDesignCasesResponse setBody(ListFeatureDesignCasesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFeatureDesignCasesResponseBody getBody() {
        return this.body;
    }

}
