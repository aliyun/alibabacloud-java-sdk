// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class RemoveProviderTemplateFromModelTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the target model group. If both resources are valid and already dissociated, repeated calls return a success response. The provider configuration and models are retained after the removal.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mt-example</p>
     */
    @NameInMap("ModelTemplateId")
    public String modelTemplateId;

    /**
     * <p>The ID of the third-party provider configuration selected by the current tenant. You can obtain this ID by calling the ListModelProviderTemplates operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mpt-example</p>
     */
    @NameInMap("ProviderTemplateId")
    public String providerTemplateId;

    public static RemoveProviderTemplateFromModelTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveProviderTemplateFromModelTemplateRequest self = new RemoveProviderTemplateFromModelTemplateRequest();
        return TeaModel.build(map, self);
    }

    public RemoveProviderTemplateFromModelTemplateRequest setModelTemplateId(String modelTemplateId) {
        this.modelTemplateId = modelTemplateId;
        return this;
    }
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

    public RemoveProviderTemplateFromModelTemplateRequest setProviderTemplateId(String providerTemplateId) {
        this.providerTemplateId = providerTemplateId;
        return this;
    }
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

}
