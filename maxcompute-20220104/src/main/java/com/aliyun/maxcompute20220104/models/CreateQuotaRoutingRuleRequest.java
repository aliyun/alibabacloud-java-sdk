// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateQuotaRoutingRuleRequest extends TeaModel {
    /**
     * <p>The JSON configuration of the routing rule. It includes the rule name and routing mode, and allows you to specify matching items or job types.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;example_route_rule&quot;,&quot;mode&quot;:&quot;EXCLUSIVE&quot;,&quot;projectList&quot;:[&quot;example_project&quot;],&quot;typeList&quot;:[&quot;SQL&quot;]}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The quota path type. Only nickname is supported. If omitted, the default value is nickname.</p>
     * 
     * <strong>example:</strong>
     * <p>nickname</p>
     */
    @NameInMap("pathType")
    public String pathType;

    /**
     * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name joined by a hash.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_quota#example_subquota</p>
     */
    @NameInMap("quotaPath")
    public String quotaPath;

    public static CreateQuotaRoutingRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateQuotaRoutingRuleRequest self = new CreateQuotaRoutingRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateQuotaRoutingRuleRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public CreateQuotaRoutingRuleRequest setPathType(String pathType) {
        this.pathType = pathType;
        return this;
    }
    public String getPathType() {
        return this.pathType;
    }

    public CreateQuotaRoutingRuleRequest setQuotaPath(String quotaPath) {
        this.quotaPath = quotaPath;
        return this;
    }
    public String getQuotaPath() {
        return this.quotaPath;
    }

}
