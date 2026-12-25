// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAvailableHoneypotRequest extends TeaModel {
    /**
     * <p>The ID of the honeypot management node.</p>
     * 
     * <strong>example:</strong>
     * <p>4341018b-8e01-43f6-b1d2-af29a2a4****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListAvailableHoneypotRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableHoneypotRequest self = new ListAvailableHoneypotRequest();
        return TeaModel.build(map, self);
    }

    public ListAvailableHoneypotRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public ListAvailableHoneypotRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
