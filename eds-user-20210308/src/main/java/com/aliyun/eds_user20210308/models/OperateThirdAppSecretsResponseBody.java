// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class OperateThirdAppSecretsResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The third-party application key returned by this operation.</p>
     * 
     * <strong>example:</strong>
     * <p>a1B2************************z9Y8</p>
     */
    @NameInMap("Secret")
    public String secret;

    public static OperateThirdAppSecretsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OperateThirdAppSecretsResponseBody self = new OperateThirdAppSecretsResponseBody();
        return TeaModel.build(map, self);
    }

    public OperateThirdAppSecretsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public OperateThirdAppSecretsResponseBody setSecret(String secret) {
        this.secret = secret;
        return this;
    }
    public String getSecret() {
        return this.secret;
    }

}
