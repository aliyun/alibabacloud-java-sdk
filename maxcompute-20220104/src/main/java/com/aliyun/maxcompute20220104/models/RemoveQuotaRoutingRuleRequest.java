// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveQuotaRoutingRuleRequest extends TeaModel {
    /**
     * <p>The quota path type. Only nickname is supported. If omitted, the default value is nickname.</p>
     * 
     * <strong>example:</strong>
     * <p>nickname</p>
     */
    @NameInMap("pathType")
    public String pathType;

    /**
     * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name connected by a number sign.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_quota#example_subquota</p>
     */
    @NameInMap("quotaPath")
    public String quotaPath;

    public static RemoveQuotaRoutingRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveQuotaRoutingRuleRequest self = new RemoveQuotaRoutingRuleRequest();
        return TeaModel.build(map, self);
    }

    public RemoveQuotaRoutingRuleRequest setPathType(String pathType) {
        this.pathType = pathType;
        return this;
    }
    public String getPathType() {
        return this.pathType;
    }

    public RemoveQuotaRoutingRuleRequest setQuotaPath(String quotaPath) {
        this.quotaPath = quotaPath;
        return this;
    }
    public String getQuotaPath() {
        return this.quotaPath;
    }

}
