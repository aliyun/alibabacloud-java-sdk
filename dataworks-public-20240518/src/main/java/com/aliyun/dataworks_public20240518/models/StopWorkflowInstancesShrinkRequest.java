// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class StopWorkflowInstancesShrinkRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The IDs of the workflow instances to stop. You can obtain them from the <code>PagingInfo.WorkflowInstances[].Id</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListWorkflowInstances">ListWorkflowInstances</a> operation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

    public static StopWorkflowInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        StopWorkflowInstancesShrinkRequest self = new StopWorkflowInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public StopWorkflowInstancesShrinkRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public StopWorkflowInstancesShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

}
