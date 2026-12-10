// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class TestModelProviderConnectionRequest extends TeaModel {
    /**
     * <p>The ID of the configuration selected by the current tenant in the provider list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mpt-example</p>
     */
    @NameInMap("ProviderTemplateId")
    public String providerTemplateId;

    public static TestModelProviderConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        TestModelProviderConnectionRequest self = new TestModelProviderConnectionRequest();
        return TeaModel.build(map, self);
    }

    public TestModelProviderConnectionRequest setProviderTemplateId(String providerTemplateId) {
        this.providerTemplateId = providerTemplateId;
        return this;
    }
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

}
