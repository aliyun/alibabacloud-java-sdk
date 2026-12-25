// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateTaskFlowCooperatorsRequest extends TeaModel {
    /**
     * <p>The list of user IDs of the collaborators to update.</p>
     */
    @NameInMap("CooperatorIds")
    public java.util.List<String> cooperatorIds;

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

    public static UpdateTaskFlowCooperatorsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTaskFlowCooperatorsRequest self = new UpdateTaskFlowCooperatorsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTaskFlowCooperatorsRequest setCooperatorIds(java.util.List<String> cooperatorIds) {
        this.cooperatorIds = cooperatorIds;
        return this;
    }
    public java.util.List<String> getCooperatorIds() {
        return this.cooperatorIds;
    }

    public UpdateTaskFlowCooperatorsRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public UpdateTaskFlowCooperatorsRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
