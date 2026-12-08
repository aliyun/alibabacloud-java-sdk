// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorApiKeyRequest extends TeaModel {
    /**
     * <p>The ID of the API key to delete. The value must be an integer greater than 0. You can obtain the ID by calling ListModelOperatorApiKeys.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ApiKeyId")
    public Integer apiKeyId;

    public static DeleteModelOperatorApiKeyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorApiKeyRequest self = new DeleteModelOperatorApiKeyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorApiKeyRequest setApiKeyId(Integer apiKeyId) {
        this.apiKeyId = apiKeyId;
        return this;
    }
    public Integer getApiKeyId() {
        return this.apiKeyId;
    }

}
