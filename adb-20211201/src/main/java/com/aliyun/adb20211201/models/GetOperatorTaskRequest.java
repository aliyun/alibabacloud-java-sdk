// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetOperatorTaskRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>am-bp19aaaaaa****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeData")
    public Boolean includeData;

    /**
     * <strong>example:</strong>
     * <p>[&quot;item_0&quot;,&quot;item_b&quot;]</p>
     */
    @NameInMap("ItemIds")
    public String itemIds;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetOperatorTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOperatorTaskRequest self = new GetOperatorTaskRequest();
        return TeaModel.build(map, self);
    }

    public GetOperatorTaskRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public GetOperatorTaskRequest setIncludeData(Boolean includeData) {
        this.includeData = includeData;
        return this;
    }
    public Boolean getIncludeData() {
        return this.includeData;
    }

    public GetOperatorTaskRequest setItemIds(String itemIds) {
        this.itemIds = itemIds;
        return this;
    }
    public String getItemIds() {
        return this.itemIds;
    }

    public GetOperatorTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
