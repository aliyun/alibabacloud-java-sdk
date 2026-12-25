// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateTaskFlowCooperatorsShrinkRequest extends TeaModel {
    /**
     * <p>The list of user IDs of the collaborators to update.</p>
     */
    @NameInMap("CooperatorIds")
    public String cooperatorIdsShrink;

    /**
     * <p>The task flow ID. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/424565.html">ListTaskFlow</a> or <a href="https://help.aliyun.com/document_detail/426672.html">ListLhTaskFlowAndScenario</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>11****</p>
     */
    @NameInMap("DagId")
    public Long dagId;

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

    public static UpdateTaskFlowCooperatorsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTaskFlowCooperatorsShrinkRequest self = new UpdateTaskFlowCooperatorsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTaskFlowCooperatorsShrinkRequest setCooperatorIdsShrink(String cooperatorIdsShrink) {
        this.cooperatorIdsShrink = cooperatorIdsShrink;
        return this;
    }
    public String getCooperatorIdsShrink() {
        return this.cooperatorIdsShrink;
    }

    public UpdateTaskFlowCooperatorsShrinkRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public UpdateTaskFlowCooperatorsShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
