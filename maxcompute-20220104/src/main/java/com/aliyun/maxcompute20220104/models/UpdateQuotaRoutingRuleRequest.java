// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateQuotaRoutingRuleRequest extends TeaModel {
    /**
     * <p>The updated JSON configuration for the routing rule. You can specify a new rule name, routing mode, and matching conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;example_route_rule&quot;,&quot;mode&quot;:&quot;EXCLUSIVE&quot;,&quot;projectList&quot;:[&quot;example_project&quot;],&quot;typeList&quot;:[&quot;SQL&quot;]}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The quota path type. Only nickname is supported. If this parameter is omitted, nickname is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>nickname</p>
     */
    @NameInMap("pathType")
    public String pathType;

    /**
     * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name separated by a number sign.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_quota#example_subquota</p>
     */
    @NameInMap("quotaPath")
    public String quotaPath;

    public static UpdateQuotaRoutingRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaRoutingRuleRequest self = new UpdateQuotaRoutingRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaRoutingRuleRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateQuotaRoutingRuleRequest setPathType(String pathType) {
        this.pathType = pathType;
        return this;
    }
    public String getPathType() {
        return this.pathType;
    }

    public UpdateQuotaRoutingRuleRequest setQuotaPath(String quotaPath) {
        this.quotaPath = quotaPath;
        return this;
    }
    public String getQuotaPath() {
        return this.quotaPath;
    }

}
