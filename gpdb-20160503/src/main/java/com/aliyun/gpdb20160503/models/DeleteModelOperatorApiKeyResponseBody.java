// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorApiKeyResponseBody extends TeaModel {
    /**
     * <p>The ID of the API key whose deletion is accepted. The return of this field does not indicate that the underlying cleanup is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ApiKeyId")
    public Integer apiKeyId;

    /**
     * <p>The request ID. You can use this ID to locate and troubleshoot the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteModelOperatorApiKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorApiKeyResponseBody self = new DeleteModelOperatorApiKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorApiKeyResponseBody setApiKeyId(Integer apiKeyId) {
        this.apiKeyId = apiKeyId;
        return this;
    }
    public Integer getApiKeyId() {
        return this.apiKeyId;
    }

    public DeleteModelOperatorApiKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
