// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillBizTagsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateNacosSkillBizTagsResponseBody body;

    public static UpdateNacosSkillBizTagsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillBizTagsResponse self = new UpdateNacosSkillBizTagsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillBizTagsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateNacosSkillBizTagsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateNacosSkillBizTagsResponse setBody(UpdateNacosSkillBizTagsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateNacosSkillBizTagsResponseBody getBody() {
        return this.body;
    }

}
