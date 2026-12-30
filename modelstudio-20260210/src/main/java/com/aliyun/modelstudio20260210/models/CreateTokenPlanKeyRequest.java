// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class CreateTokenPlanKeyRequest extends TeaModel {
    /**
     * <p>The account ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acc_123456789</p>
     */
    @NameInMap("AccountId")
    public String accountId;

    /**
     * <p>The description of the key.</p>
     * 
     * <strong>example:</strong>
     * <p>API key description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the API key. If this parameter is omitted or left blank, the default API key is used.</p>
     * 
     * <strong>example:</strong>
     * <p>Default API key</p>
     */
    @NameInMap("Name")
    public String name;

    public static CreateTokenPlanKeyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTokenPlanKeyRequest self = new CreateTokenPlanKeyRequest();
        return TeaModel.build(map, self);
    }

    public CreateTokenPlanKeyRequest setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }
    public String getAccountId() {
        return this.accountId;
    }

    public CreateTokenPlanKeyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateTokenPlanKeyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
