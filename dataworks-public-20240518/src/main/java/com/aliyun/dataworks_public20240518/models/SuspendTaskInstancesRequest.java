// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SuspendTaskInstancesRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The IDs of the task instances to pause. You can specify up to 100 IDs per request. To obtain the IDs, call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation and use the values of <code>PagingInfo.TaskInstances[].Id</code> in the response.</p>
     */
    @NameInMap("Ids")
    public java.util.List<Long> ids;

    public static SuspendTaskInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        SuspendTaskInstancesRequest self = new SuspendTaskInstancesRequest();
        return TeaModel.build(map, self);
    }

    public SuspendTaskInstancesRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public SuspendTaskInstancesRequest setIds(java.util.List<Long> ids) {
        this.ids = ids;
        return this;
    }
    public java.util.List<Long> getIds() {
        return this.ids;
    }

}
