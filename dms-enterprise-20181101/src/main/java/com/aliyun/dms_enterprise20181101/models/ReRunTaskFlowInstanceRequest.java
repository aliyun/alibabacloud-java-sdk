// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ReRunTaskFlowInstanceRequest extends TeaModel {
    /**
     * <p>The task flow ID. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/424565.html">ListTaskFlow</a> or <a href="https://help.aliyun.com/document_detail/426672.html">ListLhTaskFlowAndScenario</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7***</p>
     */
    @NameInMap("DagId")
    public Long dagId;

    /**
     * <p>The ID of the task flow execution record. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/424689.html">ListTaskFlowInstance</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>47****</p>
     */
    @NameInMap("DagInstanceId")
    public Long dagInstanceId;

    /**
     * <p>The task flow version number. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/465989.html">ListDAGVersions</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>2****</p>
     */
    @NameInMap("DagVersion")
    public String dagVersion;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can move the pointer over the profile picture in the upper-right corner and view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ReRunTaskFlowInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ReRunTaskFlowInstanceRequest self = new ReRunTaskFlowInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ReRunTaskFlowInstanceRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public ReRunTaskFlowInstanceRequest setDagInstanceId(Long dagInstanceId) {
        this.dagInstanceId = dagInstanceId;
        return this;
    }
    public Long getDagInstanceId() {
        return this.dagInstanceId;
    }

    public ReRunTaskFlowInstanceRequest setDagVersion(String dagVersion) {
        this.dagVersion = dagVersion;
        return this;
    }
    public String getDagVersion() {
        return this.dagVersion;
    }

    public ReRunTaskFlowInstanceRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
