// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class RemoveProtectionEntitiesFromGroupResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful, or a numeric string representing the error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. This ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. If the value is false, the gateway maps the response to an API error based on the Code and Message parameters.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the asynchronous task created by this operation. Removing protected instances is an asynchronous process. You can call the DescribeDrTasks operation to query the task execution progress.</p>
     * 
     * <strong>example:</strong>
     * <p>t-000kyewg2qg82ywwy28g</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The task type. The value is consistent with the asynchronous task created by this operation. Examples: BatchRemoveInstancesFromEbsGroupTask (asynchronous cloud disk replication) and BatchRemoveInstancesFromCdrGroupTask (continuous replication).</p>
     * 
     * <strong>example:</strong>
     * <p>BatchRemoveInstancesFromEbsGroupTask</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static RemoveProtectionEntitiesFromGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveProtectionEntitiesFromGroupResponseBody self = new RemoveProtectionEntitiesFromGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public RemoveProtectionEntitiesFromGroupResponseBody setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
