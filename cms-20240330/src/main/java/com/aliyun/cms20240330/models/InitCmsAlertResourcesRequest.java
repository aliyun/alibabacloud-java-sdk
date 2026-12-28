// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitCmsAlertResourcesRequest extends TeaModel {
    /**
     * <p>The name of the workspace for which to initialize alert resources. Only English letters, digits, periods (<code>.</code>), underscores (<code>_</code>), and hyphens (<code>-</code>) are supported. If this parameter is omitted, the service searches for an existing default workspace within the scope of the requested region.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-1</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static InitCmsAlertResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        InitCmsAlertResourcesRequest self = new InitCmsAlertResourcesRequest();
        return TeaModel.build(map, self);
    }

    public InitCmsAlertResourcesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
