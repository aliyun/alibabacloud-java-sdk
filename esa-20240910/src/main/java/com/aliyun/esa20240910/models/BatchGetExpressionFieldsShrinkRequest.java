// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class BatchGetExpressionFieldsShrinkRequest extends TeaModel {
    /**
     * <p>The list of expressions.</p>
     * 
     * <strong>example:</strong>
     * <p>http_bot</p>
     */
    @NameInMap("Expressions")
    public String expressionsShrink;

    /**
     * <p>The instance ID of the plan.</p>
     * 
     * <strong>example:</strong>
     * <p>esa-site-bitkull7uubk</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The type of the expression.</p>
     * 
     * <strong>example:</strong>
     * <p>wireshark</p>
     */
    @NameInMap("Kind")
    public String kind;

    /**
     * <p>The WAF phase.</p>
     * 
     * <strong>example:</strong>
     * <p>http_bot</p>
     */
    @NameInMap("Phase")
    public String phase;

    /**
     * <p>The name of the plan in English.</p>
     * 
     * <strong>example:</strong>
     * <p>entranceplan</p>
     */
    @NameInMap("PlanNameEn")
    public String planNameEn;

    /**
     * <p>The site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static BatchGetExpressionFieldsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetExpressionFieldsShrinkRequest self = new BatchGetExpressionFieldsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetExpressionFieldsShrinkRequest setExpressionsShrink(String expressionsShrink) {
        this.expressionsShrink = expressionsShrink;
        return this;
    }
    public String getExpressionsShrink() {
        return this.expressionsShrink;
    }

    public BatchGetExpressionFieldsShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public BatchGetExpressionFieldsShrinkRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public BatchGetExpressionFieldsShrinkRequest setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public BatchGetExpressionFieldsShrinkRequest setPlanNameEn(String planNameEn) {
        this.planNameEn = planNameEn;
        return this;
    }
    public String getPlanNameEn() {
        return this.planNameEn;
    }

    public BatchGetExpressionFieldsShrinkRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
