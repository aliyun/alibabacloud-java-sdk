// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class AddProtectionEntitiesIntoGroupResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful, or a numeric string corresponding to the error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>Instance IDs of the created protected instances. Separate multiple IDs with commas. The order of instance IDs is the same as that of the InstanceIds request parameter. The protected instances are in the preparing state. You can call the DescribeProtectionEntities operation to query the status convergence.</p>
     * 
     * <strong>example:</strong>
     * <p>pi-0000000000000000001,pi-0000000000000000002</p>
     */
    @NameInMap("EntityIds")
    public String entityIds;

    /**
     * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the error to an API error based on the Code and Message parameters.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the asynchronous task created by this operation. Adding protected instances is an asynchronous process. You can call the DescribeDrTasks operation to query the task progress.</p>
     * 
     * <strong>example:</strong>
     * <p>t-000kyewg2qg82ywwy28g</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The task type, which is consistent with the asynchronous task created by this operation. Examples: BatchAddInstancesIntoEbsGroupTask (asynchronous replication for cloud disks) and BatchAddInstancesIntoCdrGroupTask (continuous replication).</p>
     * 
     * <strong>example:</strong>
     * <p>BatchAddInstancesIntoEbsGroupTask</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static AddProtectionEntitiesIntoGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddProtectionEntitiesIntoGroupResponseBody self = new AddProtectionEntitiesIntoGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public AddProtectionEntitiesIntoGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setEntityIds(String entityIds) {
        this.entityIds = entityIds;
        return this;
    }
    public String getEntityIds() {
        return this.entityIds;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public AddProtectionEntitiesIntoGroupResponseBody setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
