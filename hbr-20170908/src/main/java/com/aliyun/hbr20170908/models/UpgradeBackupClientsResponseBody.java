// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpgradeBackupClientsResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>Instance status of the ECS instances. If instance status of an ECS instance does not meet the requirements for installing the client and the request contains more than one InstanceId, this field returns the error message.</p>
     */
    @NameInMap("InstanceStatuses")
    public java.util.List<UpgradeBackupClientsResponseBodyInstanceStatuses> instanceStatuses;

    /**
     * <p>The return message. successful is returned for success, and the corresponding error message is returned if an error occurs.</p>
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
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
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
     * <p>The ID of the asynchronous task. You can call DescribeTask to obtain the task result.</p>
     * 
     * <strong>example:</strong>
     * <p>t-*********************</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static UpgradeBackupClientsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpgradeBackupClientsResponseBody self = new UpgradeBackupClientsResponseBody();
        return TeaModel.build(map, self);
    }

    public UpgradeBackupClientsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpgradeBackupClientsResponseBody setInstanceStatuses(java.util.List<UpgradeBackupClientsResponseBodyInstanceStatuses> instanceStatuses) {
        this.instanceStatuses = instanceStatuses;
        return this;
    }
    public java.util.List<UpgradeBackupClientsResponseBodyInstanceStatuses> getInstanceStatuses() {
        return this.instanceStatuses;
    }

    public UpgradeBackupClientsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpgradeBackupClientsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpgradeBackupClientsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public UpgradeBackupClientsResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public static class UpgradeBackupClientsResponseBodyInstanceStatuses extends TeaModel {
        /**
         * <p>The returned error code. Valid values:</p>
         * <ul>
         * <li>Empty: Indicates success.</li>
         * <li><strong>InstanceNotExists</strong>: Indicates that the ECS instance does not exist.</li>
         * <li><strong>InstanceNotRunning</strong>: Indicates that the ECS instance is not in the Running state.</li>
         * <li><strong>CloudAssistNotRunningOnInstance</strong>: Indicates that Cloud Assistant is unavailable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>InstanceNotExists</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The ECS instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0xi5w***v3j3bh2gj5</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>Indicates whether the backup client can be installed on the ECS instance. Valid values:</p>
         * <ul>
         * <li>true: The backup client can be installed.</li>
         * <li>false: The backup client cannot be installed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ValidInstance")
        public Boolean validInstance;

        public static UpgradeBackupClientsResponseBodyInstanceStatuses build(java.util.Map<String, ?> map) throws Exception {
            UpgradeBackupClientsResponseBodyInstanceStatuses self = new UpgradeBackupClientsResponseBodyInstanceStatuses();
            return TeaModel.build(map, self);
        }

        public UpgradeBackupClientsResponseBodyInstanceStatuses setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public UpgradeBackupClientsResponseBodyInstanceStatuses setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public UpgradeBackupClientsResponseBodyInstanceStatuses setValidInstance(Boolean validInstance) {
            this.validInstance = validInstance;
            return this;
        }
        public Boolean getValidInstance() {
            return this.validInstance;
        }

    }

}
