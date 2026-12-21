// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SetSuccessTaskInstancesRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The list of task instance IDs to be marked as successful. You can specify up to 100 IDs at a time. You can obtain the IDs from the <code>PagingInfo.TaskInstances[].Id</code> field in the response to the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation.</p>
     */
    @NameInMap("Ids")
    public java.util.List<Long> ids;

    public static SetSuccessTaskInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        SetSuccessTaskInstancesRequest self = new SetSuccessTaskInstancesRequest();
        return TeaModel.build(map, self);
    }

    public SetSuccessTaskInstancesRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public SetSuccessTaskInstancesRequest setIds(java.util.List<Long> ids) {
        this.ids = ids;
        return this;
    }
    public java.util.List<Long> getIds() {
        return this.ids;
    }

}
