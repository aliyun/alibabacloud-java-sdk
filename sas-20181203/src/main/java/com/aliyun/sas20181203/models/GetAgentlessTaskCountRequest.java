// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAgentlessTaskCountRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>s-m5edddcwq7d57d******</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>The detection target. Valid values:</p>
     * <ul>
     * <li><strong>3</strong>: User snapshot detection.</li>
     * <li><strong>4</strong>: Custom image detection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("TargetType")
    public Integer targetType;

    public static GetAgentlessTaskCountRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentlessTaskCountRequest self = new GetAgentlessTaskCountRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentlessTaskCountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetAgentlessTaskCountRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public GetAgentlessTaskCountRequest setTargetType(Integer targetType) {
        this.targetType = targetType;
        return this;
    }
    public Integer getTargetType() {
        return this.targetType;
    }

}
