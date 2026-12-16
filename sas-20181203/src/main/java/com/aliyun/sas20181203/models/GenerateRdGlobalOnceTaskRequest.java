// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateRdGlobalOnceTaskRequest extends TeaModel {
    /**
     * <p>The task parameters. This parameter is required. Specify a JSON string that is passed through as the context. The keys vary based on the TaskName parameter. If TaskName is set to <strong>RefreshAssets</strong>, the key is AssetType, which specifies the asset type. Valid values of AssetType: ecs, cloud_product, container_image, and cloud_k8s. Default value: ecs. If TaskName is set to <strong>CreateOrUpdateAssetGroup</strong>, the keys are GroupName and Uuids. If TaskName is set to <strong>DeleteGroup</strong>, the key is GroupName. If TaskName is set to <strong>ModifyAssetImportant</strong>, the keys are UuidList and ImportantCode. If TaskName is set to <strong>ModifyTagWithUuid</strong>, the keys are TagList, TagId, Target, UuidList, and MachineTypes. If TaskName is set to <strong>DeleteTagWithUuid</strong>, the keys are TagName and UuidList. If TaskName is set to <strong>ModifyPushAllTask</strong>, the keys are Tasks and Uuids. If TaskName is set to other values, the keys are taskType, taskName, source, and param. If taskType is empty, the parameter is discarded. The semantics of each key are the same as those of the parameters with the same names in public API operations.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;AssetType&quot;:&quot;ecs&quot;}</p>
     */
    @NameInMap("Param")
    public String param;

    /**
     * <p>The node name. This parameter is required. The node is dispatched to member accounts and executed based on this name. Valid values: <strong>RefreshAssets</strong> (asset synchronization), <strong>CreateOrUpdateAssetGroup</strong> (creates or updates an asset group), <strong>DeleteGroup</strong> (deletes a group), <strong>ModifyAssetImportant</strong> (modifies the importance level of an asset), <strong>ModifyTagWithUuid</strong> (modifies an asset label), <strong>DeleteTagWithUuid</strong> (deletes an asset label), and <strong>ModifyPushAllTask</strong> (dispatches a plugin node). If you specify other values, the pass-through branch is used. In this case, the Param parameter must be a JSON string that contains taskType, taskName, source, and param. The request is then forwarded as a one-time node to the member accounts.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RefreshAssets</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The task type. This parameter is required. Only <strong>RESOURCE_DIRECTORY_JOB</strong> is supported, which specifies a global task for a resource directory. If you specify other values, the IllegalParam error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RESOURCE_DIRECTORY_JOB</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static GenerateRdGlobalOnceTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateRdGlobalOnceTaskRequest self = new GenerateRdGlobalOnceTaskRequest();
        return TeaModel.build(map, self);
    }

    public GenerateRdGlobalOnceTaskRequest setParam(String param) {
        this.param = param;
        return this;
    }
    public String getParam() {
        return this.param;
    }

    public GenerateRdGlobalOnceTaskRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public GenerateRdGlobalOnceTaskRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
