// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListCustomRawEventTopNResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCustomRawEventTopNResponseBody body;

    public static ListCustomRawEventTopNResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCustomRawEventTopNResponse self = new ListCustomRawEventTopNResponse();
        return TeaModel.build(map, self);
    }

    public ListCustomRawEventTopNResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCustomRawEventTopNResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCustomRawEventTopNResponse setBody(ListCustomRawEventTopNResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCustomRawEventTopNResponseBody getBody() {
        return this.body;
    }

}
