// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class StopTaskInstancesShrinkRequest extends TeaModel {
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
    public String idsShrink;

    public static StopTaskInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        StopTaskInstancesShrinkRequest self = new StopTaskInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public StopTaskInstancesShrinkRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public StopTaskInstancesShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

}
