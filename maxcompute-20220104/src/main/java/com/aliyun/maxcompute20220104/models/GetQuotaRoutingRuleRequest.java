// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetQuotaRoutingRuleRequest extends TeaModel {
    /**
     * <p>The quota path type. Only nickname is supported. If omitted, the default value nickname is used.</p>
     * 
     * <strong>example:</strong>
     * <p>nickname</p>
     */
    @NameInMap("pathType")
    public String pathType;

    /**
     * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name joined by a number sign.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_quota#example_subquota</p>
     */
    @NameInMap("quotaPath")
    public String quotaPath;

    public static GetQuotaRoutingRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaRoutingRuleRequest self = new GetQuotaRoutingRuleRequest();
        return TeaModel.build(map, self);
    }

    public GetQuotaRoutingRuleRequest setPathType(String pathType) {
        this.pathType = pathType;
        return this;
    }
    public String getPathType() {
        return this.pathType;
    }

    public GetQuotaRoutingRuleRequest setQuotaPath(String quotaPath) {
        this.quotaPath = quotaPath;
        return this;
    }
    public String getQuotaPath() {
        return this.quotaPath;
    }

}
