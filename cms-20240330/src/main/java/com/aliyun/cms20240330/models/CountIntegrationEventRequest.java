// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountIntegrationEventRequest extends TeaModel {
    /**
     * <p>The name of the workspace where the integration access policy resides.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-0000000000000000-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CountIntegrationEventRequest build(java.util.Map<String, ?> map) throws Exception {
        CountIntegrationEventRequest self = new CountIntegrationEventRequest();
        return TeaModel.build(map, self);
    }

    public CountIntegrationEventRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
