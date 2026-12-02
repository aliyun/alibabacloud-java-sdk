// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeDrSitePairsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeDrSitePairsResponseBody body;

    public static DescribeDrSitePairsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeDrSitePairsResponse self = new DescribeDrSitePairsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeDrSitePairsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeDrSitePairsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeDrSitePairsResponse setBody(DescribeDrSitePairsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeDrSitePairsResponseBody getBody() {
        return this.body;
    }

}
