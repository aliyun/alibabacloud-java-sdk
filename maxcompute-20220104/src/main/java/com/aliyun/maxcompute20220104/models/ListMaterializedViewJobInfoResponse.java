// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMaterializedViewJobInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMaterializedViewJobInfoResponseBody body;

    public static ListMaterializedViewJobInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMaterializedViewJobInfoResponse self = new ListMaterializedViewJobInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListMaterializedViewJobInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMaterializedViewJobInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMaterializedViewJobInfoResponse setBody(ListMaterializedViewJobInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMaterializedViewJobInfoResponseBody getBody() {
        return this.body;
    }

}
