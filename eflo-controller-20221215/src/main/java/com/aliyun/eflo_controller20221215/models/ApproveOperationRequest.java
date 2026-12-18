// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ApproveOperationRequest extends TeaModel {
    /**
     * <p>The node ID.</p>
     * 
     * <strong>example:</strong>
     * <p>e01-cn-zvp2tgykr08</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The O&amp;M type. Different O&amp;M operations are performed based on the O&amp;M type. Valid values:</p>
     * <ul>
     * <li>RepairMachine: Performs node self-healing through offline maintenance.<ul>
     * <li>Called when the CMS event category is a node hardware fault.</li>
     * </ul>
     * </li>
     * <li>RebootMachine: Performs node self-healing through restart and repair.<ul>
     * <li>Called when the CMS event category is a fault that requires a node restart.</li>
     * </ul>
     * </li>
     * <li>UpgradeMachine: Performs node O&amp;M through shutdown maintenance.<ul>
     * <li>Called when the CMS event category is node system O&amp;M.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RepairMachine</p>
     */
    @NameInMap("OperationType")
    public String operationType;

    public static ApproveOperationRequest build(java.util.Map<String, ?> map) throws Exception {
        ApproveOperationRequest self = new ApproveOperationRequest();
        return TeaModel.build(map, self);
    }

    public ApproveOperationRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public ApproveOperationRequest setOperationType(String operationType) {
        this.operationType = operationType;
        return this;
    }
    public String getOperationType() {
        return this.operationType;
    }

}
