// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetManagedCollectorRequest extends TeaModel {
    /**
     * <p>Specifies whether to return the effective native YAML configuration. If set to true, the collector.configYaml field is returned. Default value: false, which indicates that the configuration body is not returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeConfig")
    public Boolean includeConfig;

    public static GetManagedCollectorRequest build(java.util.Map<String, ?> map) throws Exception {
        GetManagedCollectorRequest self = new GetManagedCollectorRequest();
        return TeaModel.build(map, self);
    }

    public GetManagedCollectorRequest setIncludeConfig(Boolean includeConfig) {
        this.includeConfig = includeConfig;
        return this;
    }
    public Boolean getIncludeConfig() {
        return this.includeConfig;
    }

}
