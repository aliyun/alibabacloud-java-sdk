// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class AddProviderTemplateToModelTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the target model group. If the configuration has already been added, repeated calls return a success response.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mt-example</p>
     */
    @NameInMap("ModelTemplateId")
    public String modelTemplateId;

    /**
     * <p>The ID of the third-party provider configuration selected by the current tenant, which is obtained from ListModelProviderTemplates.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mpt-example</p>
     */
    @NameInMap("ProviderTemplateId")
    public String providerTemplateId;

    public static AddProviderTemplateToModelTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        AddProviderTemplateToModelTemplateRequest self = new AddProviderTemplateToModelTemplateRequest();
        return TeaModel.build(map, self);
    }

    public AddProviderTemplateToModelTemplateRequest setModelTemplateId(String modelTemplateId) {
        this.modelTemplateId = modelTemplateId;
        return this;
    }
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

    public AddProviderTemplateToModelTemplateRequest setProviderTemplateId(String providerTemplateId) {
        this.providerTemplateId = providerTemplateId;
        return this;
    }
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

}
