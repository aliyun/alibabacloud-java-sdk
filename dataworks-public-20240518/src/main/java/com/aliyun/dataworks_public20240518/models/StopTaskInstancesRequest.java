// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class StopTaskInstancesRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The IDs of the task instances to stop. You can specify up to 100 IDs per request. You can obtain the IDs from the <code>PagingInfo.TaskInstances[].Id</code> field in the response to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a>.</p>
     */
    @NameInMap("Ids")
    public java.util.List<Long> ids;

    public static StopTaskInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        StopTaskInstancesRequest self = new StopTaskInstancesRequest();
        return TeaModel.build(map, self);
    }

    public StopTaskInstancesRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public StopTaskInstancesRequest setIds(java.util.List<Long> ids) {
        this.ids = ids;
        return this;
    }
    public java.util.List<Long> getIds() {
        return this.ids;
    }

}
