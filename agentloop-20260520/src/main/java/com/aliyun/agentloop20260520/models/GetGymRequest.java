// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetGymRequest extends TeaModel {
    /**
     * <p>Specifies whether to read the OSS snapshot and return gym.assets. Default value: false, which indicates that only metadata is read.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("includeAssets")
    public Boolean includeAssets;

    public static GetGymRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGymRequest self = new GetGymRequest();
        return TeaModel.build(map, self);
    }

    public GetGymRequest setIncludeAssets(Boolean includeAssets) {
        this.includeAssets = includeAssets;
        return this;
    }
    public Boolean getIncludeAssets() {
        return this.includeAssets;
    }

}
