// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RerunTaskInstancesShrinkRequest extends TeaModel {
    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The list of IDs of the task instances to rerun. You can specify up to 100 IDs at a time. You can obtain the IDs from the PagingInfo.TaskInstances[].Id field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

    /**
     * <p>Specifies whether to refresh the task configuration before rerunning the instance. A value of true indicates that the latest configuration of the task is used. Default value: false, which indicates that the current configuration of the instance is used.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseLatestConfig")
    public Boolean useLatestConfig;

    public static RerunTaskInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RerunTaskInstancesShrinkRequest self = new RerunTaskInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RerunTaskInstancesShrinkRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public RerunTaskInstancesShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

    public RerunTaskInstancesShrinkRequest setUseLatestConfig(Boolean useLatestConfig) {
        this.useLatestConfig = useLatestConfig;
        return this;
    }
    public Boolean getUseLatestConfig() {
        return this.useLatestConfig;
    }

}
