// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ResumeTaskInstancesShrinkRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The list of IDs of the task instances to resume. You can specify up to 100 IDs at a time. You can obtain the IDs from the <code>PagingInfo.TaskInstances[].Id</code> parameter in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

    public static ResumeTaskInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ResumeTaskInstancesShrinkRequest self = new ResumeTaskInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ResumeTaskInstancesShrinkRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public ResumeTaskInstancesShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

}
