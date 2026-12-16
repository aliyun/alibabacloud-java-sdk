// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RerunTaskInstancesRequest extends TeaModel {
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
    public java.util.List<Long> ids;

    /**
     * <p>Specifies whether to refresh the task configuration before rerunning the instance. A value of true indicates that the latest configuration of the task is used. Default value: false, which indicates that the current configuration of the instance is used.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseLatestConfig")
    public Boolean useLatestConfig;

    public static RerunTaskInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        RerunTaskInstancesRequest self = new RerunTaskInstancesRequest();
        return TeaModel.build(map, self);
    }

    public RerunTaskInstancesRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public RerunTaskInstancesRequest setIds(java.util.List<Long> ids) {
        this.ids = ids;
        return this;
    }
    public java.util.List<Long> getIds() {
        return this.ids;
    }

    public RerunTaskInstancesRequest setUseLatestConfig(Boolean useLatestConfig) {
        this.useLatestConfig = useLatestConfig;
        return this;
    }
    public Boolean getUseLatestConfig() {
        return this.useLatestConfig;
    }

}
