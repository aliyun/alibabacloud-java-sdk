// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class AutoUpgradeInOneGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AutoUpgradeInOneGroupResponseBody body;

    public static AutoUpgradeInOneGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        AutoUpgradeInOneGroupResponse self = new AutoUpgradeInOneGroupResponse();
        return TeaModel.build(map, self);
    }

    public AutoUpgradeInOneGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AutoUpgradeInOneGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AutoUpgradeInOneGroupResponse setBody(AutoUpgradeInOneGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public AutoUpgradeInOneGroupResponseBody getBody() {
        return this.body;
    }

}
