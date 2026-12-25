// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class MountTableToCategoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MountTableToCategoryResponseBody body;

    public static MountTableToCategoryResponse build(java.util.Map<String, ?> map) throws Exception {
        MountTableToCategoryResponse self = new MountTableToCategoryResponse();
        return TeaModel.build(map, self);
    }

    public MountTableToCategoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MountTableToCategoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MountTableToCategoryResponse setBody(MountTableToCategoryResponseBody body) {
        this.body = body;
        return this;
    }
    public MountTableToCategoryResponseBody getBody() {
        return this.body;
    }

}
