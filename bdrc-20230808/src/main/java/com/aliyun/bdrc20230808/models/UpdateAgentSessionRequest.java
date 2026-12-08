// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class UpdateAgentSessionRequest extends TeaModel {
    /**
     * <p>Ensures the idempotence of the request. Generate a parameter value on your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and can be up to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>7e9c1f2a-***-5a6b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The session title. The maximum length is 128 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS backup***Hangzhou</p>
     */
    @NameInMap("Title")
    public String title;

    public static UpdateAgentSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentSessionRequest self = new UpdateAgentSessionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAgentSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateAgentSessionRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
