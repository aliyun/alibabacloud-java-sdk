// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ReportNodeStatusRequest extends TeaModel {
    /**
     * <p>The detailed description of the issue.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GPU 0 reporting XID 79 (fallen off bus)</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The diagnosis type. Currently, only COMPREHENSIVE (comprehensive diagnosis) is supported. Specifying QUICK returns a 400 error (Only COMPREHENSIVE diagnosis type is supported). The actual supported values are subject to the server.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPREHENSIVE</p>
     */
    @NameInMap("DiagnosisType")
    public String diagnosisType;

    /**
     * <p>The node ID. You can report multiple nodes at a time by separating node IDs with commas, such as e01-eowpxmsldd,e01-eowpxmslxx. A maximum of 20 nodes can be reported at a time. If only one ID is specified, a single node is reported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e01-eowpxmsldd,e01-eowpxmslxx</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    public static ReportNodeStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ReportNodeStatusRequest self = new ReportNodeStatusRequest();
        return TeaModel.build(map, self);
    }

    public ReportNodeStatusRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ReportNodeStatusRequest setDiagnosisType(String diagnosisType) {
        this.diagnosisType = diagnosisType;
        return this;
    }
    public String getDiagnosisType() {
        return this.diagnosisType;
    }

    public ReportNodeStatusRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

}
