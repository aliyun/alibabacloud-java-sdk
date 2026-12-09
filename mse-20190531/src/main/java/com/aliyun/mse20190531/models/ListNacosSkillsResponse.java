// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class ListNacosSkillsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListNacosSkillsResponseBody body;

    public static ListNacosSkillsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListNacosSkillsResponse self = new ListNacosSkillsResponse();
        return TeaModel.build(map, self);
    }

    public ListNacosSkillsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListNacosSkillsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListNacosSkillsResponse setBody(ListNacosSkillsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListNacosSkillsResponseBody getBody() {
        return this.body;
    }

}
