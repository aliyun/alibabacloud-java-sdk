// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateWorkFlowNodeRequest extends TeaModel {
    /**
     * <p>The description of the approval node.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>For test use</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The node ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NodeId")
    public Long nodeId;

    /**
     * <p>The name of the approval node.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestNode</p>
     */
    @NameInMap("NodeName")
    public String nodeName;

    /**
     * <p>The list of DMS user IDs. Separate multiple user IDs with commas (,). You can call ListUsers to obtain user IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("UserIdList")
    public String userIdList;

    public static UpdateWorkFlowNodeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkFlowNodeRequest self = new UpdateWorkFlowNodeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateWorkFlowNodeRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public UpdateWorkFlowNodeRequest setNodeId(Long nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public Long getNodeId() {
        return this.nodeId;
    }

    public UpdateWorkFlowNodeRequest setNodeName(String nodeName) {
        this.nodeName = nodeName;
        return this;
    }
    public String getNodeName() {
        return this.nodeName;
    }

    public UpdateWorkFlowNodeRequest setUserIdList(String userIdList) {
        this.userIdList = userIdList;
        return this;
    }
    public String getUserIdList() {
        return this.userIdList;
    }

}
