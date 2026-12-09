// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UploadNacosSkillViaOssResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UploadNacosSkillViaOssResponseBody body;

    public static UploadNacosSkillViaOssResponse build(java.util.Map<String, ?> map) throws Exception {
        UploadNacosSkillViaOssResponse self = new UploadNacosSkillViaOssResponse();
        return TeaModel.build(map, self);
    }

    public UploadNacosSkillViaOssResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UploadNacosSkillViaOssResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UploadNacosSkillViaOssResponse setBody(UploadNacosSkillViaOssResponseBody body) {
        this.body = body;
        return this;
    }
    public UploadNacosSkillViaOssResponseBody getBody() {
        return this.body;
    }

}
