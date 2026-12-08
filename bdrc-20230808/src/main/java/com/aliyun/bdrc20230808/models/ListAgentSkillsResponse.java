// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentSkillsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAgentSkillsResponseBody body;

    public static ListAgentSkillsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAgentSkillsResponse self = new ListAgentSkillsResponse();
        return TeaModel.build(map, self);
    }

    public ListAgentSkillsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAgentSkillsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAgentSkillsResponse setBody(ListAgentSkillsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAgentSkillsResponseBody getBody() {
        return this.body;
    }

}
