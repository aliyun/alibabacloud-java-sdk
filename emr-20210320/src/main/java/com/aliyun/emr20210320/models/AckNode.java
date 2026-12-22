// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class AckNode extends TeaModel {
    /**
     * <p>The node ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1cudc25w2bfwl5****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The ACK node selector.</p>
     */
    @NameInMap("NodeSelector")
    public AckNodeSelector nodeSelector;

    public static AckNode build(java.util.Map<String, ?> map) throws Exception {
        AckNode self = new AckNode();
        return TeaModel.build(map, self);
    }

    public AckNode setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public AckNode setNodeSelector(AckNodeSelector nodeSelector) {
        this.nodeSelector = nodeSelector;
        return this;
    }
    public AckNodeSelector getNodeSelector() {
        return this.nodeSelector;
    }

}
