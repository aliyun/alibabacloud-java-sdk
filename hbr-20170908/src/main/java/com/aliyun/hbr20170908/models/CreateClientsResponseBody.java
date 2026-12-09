// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CreateClientsResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    @NameInMap("InstanceStatuses")
    public CreateClientsResponseBodyInstanceStatuses instanceStatuses;

    /**
     * <p>The returned message. A value of successful indicates success, and an error message is returned if an error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4A8A9AE4-F798-5E6D-853E-10F9F5A1BD4E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the asynchronous task. You can call the DescribeTask operation to obtain the task result.</p>
     * 
     * <strong>example:</strong>
     * <p>t-000h9x5t02vhyksf1x7k</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static CreateClientsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateClientsResponseBody self = new CreateClientsResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateClientsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateClientsResponseBody setInstanceStatuses(CreateClientsResponseBodyInstanceStatuses instanceStatuses) {
        this.instanceStatuses = instanceStatuses;
        return this;
    }
    public CreateClientsResponseBodyInstanceStatuses getInstanceStatuses() {
        return this.instanceStatuses;
    }

    public CreateClientsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateClientsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateClientsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public CreateClientsResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public static class CreateClientsResponseBodyInstanceStatusesInstanceStatus extends TeaModel {
        @NameInMap("InstanceId")
        public String instanceId;

        @NameInMap("ValidInstance")
        public Boolean validInstance;

        public static CreateClientsResponseBodyInstanceStatusesInstanceStatus build(java.util.Map<String, ?> map) throws Exception {
            CreateClientsResponseBodyInstanceStatusesInstanceStatus self = new CreateClientsResponseBodyInstanceStatusesInstanceStatus();
            return TeaModel.build(map, self);
        }

        public CreateClientsResponseBodyInstanceStatusesInstanceStatus setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateClientsResponseBodyInstanceStatusesInstanceStatus setValidInstance(Boolean validInstance) {
            this.validInstance = validInstance;
            return this;
        }
        public Boolean getValidInstance() {
            return this.validInstance;
        }

    }

    public static class CreateClientsResponseBodyInstanceStatuses extends TeaModel {
        @NameInMap("InstanceStatus")
        public java.util.List<CreateClientsResponseBodyInstanceStatusesInstanceStatus> instanceStatus;

        public static CreateClientsResponseBodyInstanceStatuses build(java.util.Map<String, ?> map) throws Exception {
            CreateClientsResponseBodyInstanceStatuses self = new CreateClientsResponseBodyInstanceStatuses();
            return TeaModel.build(map, self);
        }

        public CreateClientsResponseBodyInstanceStatuses setInstanceStatus(java.util.List<CreateClientsResponseBodyInstanceStatusesInstanceStatus> instanceStatus) {
            this.instanceStatus = instanceStatus;
            return this;
        }
        public java.util.List<CreateClientsResponseBodyInstanceStatusesInstanceStatus> getInstanceStatus() {
            return this.instanceStatus;
        }

    }

}
