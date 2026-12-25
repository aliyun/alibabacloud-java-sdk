// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateWorkFlowNodeRequest extends TeaModel {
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
     * <p>The name of the approval node.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestNode</p>
     */
    @NameInMap("NodeName")
    public String nodeName;

    /**
     * <p>The list of DMS user IDs. Separate multiple user IDs with commas (,). You can call the ListUsers operation to obtain the user IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("UserIdList")
    public String userIdList;

    public static CreateWorkFlowNodeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkFlowNodeRequest self = new CreateWorkFlowNodeRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkFlowNodeRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public CreateWorkFlowNodeRequest setNodeName(String nodeName) {
        this.nodeName = nodeName;
        return this;
    }
    public String getNodeName() {
        return this.nodeName;
    }

    public CreateWorkFlowNodeRequest setUserIdList(String userIdList) {
        this.userIdList = userIdList;
        return this;
    }
    public String getUserIdList() {
        return this.userIdList;
    }

}
