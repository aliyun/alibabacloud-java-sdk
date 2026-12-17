// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetRdGlobalOnceTaskResultInfoRequest extends TeaModel {
    /**
     * <p>The task name. This is the task name passed when the global task is initiated and is used to match the most recent root task record. Valid values:</p>
     * <ul>
     * <li><strong>RefreshAssets</strong>: Synchronize assets.</li>
     * <li><strong>CreateOrUpdateAssetGroup</strong>: Create or update an asset group.</li>
     * <li><strong>DeleteGroup</strong>: Delete a group.</li>
     * <li><strong>ModifyAssetImportant</strong>: Modify asset importance.</li>
     * <li><strong>ModifyTagWithUuid</strong>: Modify asset tags.</li>
     * <li><strong>DeleteTagWithUuid</strong>: Delete asset tags.</li>
     * <li><strong>ModifyPushAllTask</strong>: Deliver a plug-in task.
     * Other names are passed through as one-time task names.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RefreshAssets</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The task type. Only <strong>RESOURCE_DIRECTORY_JOB</strong> (global task for a resource directory) is supported. Other values return an invalid parameter error.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RESOURCE_DIRECTORY_JOB</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static GetRdGlobalOnceTaskResultInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRdGlobalOnceTaskResultInfoRequest self = new GetRdGlobalOnceTaskResultInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetRdGlobalOnceTaskResultInfoRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public GetRdGlobalOnceTaskResultInfoRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
