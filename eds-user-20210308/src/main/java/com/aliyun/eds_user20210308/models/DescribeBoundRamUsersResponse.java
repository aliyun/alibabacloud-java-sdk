// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeBoundRamUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeBoundRamUsersResponseBody body;

    public static DescribeBoundRamUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeBoundRamUsersResponse self = new DescribeBoundRamUsersResponse();
        return TeaModel.build(map, self);
    }

    public DescribeBoundRamUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeBoundRamUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeBoundRamUsersResponse setBody(DescribeBoundRamUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeBoundRamUsersResponseBody getBody() {
        return this.body;
    }

}
