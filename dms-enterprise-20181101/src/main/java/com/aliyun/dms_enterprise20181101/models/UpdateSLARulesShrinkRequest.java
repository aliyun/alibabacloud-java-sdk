// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateSLARulesShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the task flow. You can call the <a href="https://help.aliyun.com/document_detail/424565.html">ListTaskFlow</a> or <a href="https://help.aliyun.com/document_detail/426672.html">ListLhTaskFlowAndScenario</a> operation to obtain this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>11****</p>
     */
    @NameInMap("DagId")
    public Long dagId;

    /**
     * <p>The list of SLA rules.</p>
     */
    @NameInMap("SlaRuleList")
    public String slaRuleListShrink;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can view the tenant ID by hovering over the profile icon in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static UpdateSLARulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSLARulesShrinkRequest self = new UpdateSLARulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSLARulesShrinkRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public UpdateSLARulesShrinkRequest setSlaRuleListShrink(String slaRuleListShrink) {
        this.slaRuleListShrink = slaRuleListShrink;
        return this;
    }
    public String getSlaRuleListShrink() {
        return this.slaRuleListShrink;
    }

    public UpdateSLARulesShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
