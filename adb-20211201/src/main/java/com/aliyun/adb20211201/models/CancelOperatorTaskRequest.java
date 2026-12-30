// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CancelOperatorTaskRequest extends TeaModel {
    /**
     * <p>The ID of the database cluster, which is the AnalyticDB for MySQL Data Lakehouse Edition instance to which the online operator service belongs. It must be the same as the one used when the task was submitted.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>am-bp19aaaaaa****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The JSON string of the array of item IDs to cancel. A maximum of 50 items are supported, and each ID must match the regular expression ^[a-zA-Z0-9_-]{1,64}$. If this parameter is omitted, all items of the task are canceled. If the array contains unknown IDs that do not belong to the task, the business error INVALID_ARGUMENT is returned and no cancellation is performed. Duplicate IDs are automatically deduplicated.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;item_0&quot;,&quot;item_b&quot;]</p>
     */
    @NameInMap("ItemIds")
    public String itemIds;

    /**
     * <p>The ID of the task. It must be 1 to 64 characters in length and is obtained from the Data.TaskId returned by InvokeOperator, in the format of op_ followed by a 32-character hexadecimal string. If the task does not exist, an HTTP 200 business error TASK_NOT_FOUND is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static CancelOperatorTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelOperatorTaskRequest self = new CancelOperatorTaskRequest();
        return TeaModel.build(map, self);
    }

    public CancelOperatorTaskRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CancelOperatorTaskRequest setItemIds(String itemIds) {
        this.itemIds = itemIds;
        return this;
    }
    public String getItemIds() {
        return this.itemIds;
    }

    public CancelOperatorTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
