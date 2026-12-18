// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class DeleteHttpApiRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure idempotence. If you use the same client token and request parameters to repeatedly call this operation on the same HTTP API, the system returns the result of the first successful call.</p>
     * 
     * <strong>example:</strong>
     * <p>delete-http-api-client-token-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform only a dry run. If you set this parameter to true, the system performs all synchronous checks that are identical to those in an actual deletion, including deletion admission checks such as preventing the deletion of published APIs. However, the system does not delete the API, clean up any associated configurations, or produce side effects. If this parameter is left empty or set to false, the behavior is the same as that of the existing version.</p>
     */
    @NameInMap("dryRun")
    public Boolean dryRun;

    public static DeleteHttpApiRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteHttpApiRequest self = new DeleteHttpApiRequest();
        return TeaModel.build(map, self);
    }

    public DeleteHttpApiRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DeleteHttpApiRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

}
