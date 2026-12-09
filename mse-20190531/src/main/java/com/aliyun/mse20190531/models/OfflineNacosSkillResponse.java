// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class OfflineNacosSkillResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineNacosSkillResponseBody body;

    public static OfflineNacosSkillResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineNacosSkillResponse self = new OfflineNacosSkillResponse();
        return TeaModel.build(map, self);
    }

    public OfflineNacosSkillResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineNacosSkillResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineNacosSkillResponse setBody(OfflineNacosSkillResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineNacosSkillResponseBody getBody() {
        return this.body;
    }

}
