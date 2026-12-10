// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifySQLCatalogProfileResponseBody extends TeaModel {
    /**
     * <p>The current version of the profile and user edits. When you modify the profile, set ExpectedProfileVersion to the most recently read version.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ProfileVersion")
    public Long profileVersion;

    /**
     * <p>The request ID, used for troubleshooting. This is not an asynchronous task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the current object. For a profile task, READY indicates that the task is complete, whereas PENDING or PROCESSING indicates that the task is accepted or being executed. For the data watermark status, you must check it together with CompleteThrough.</p>
     * 
     * <strong>example:</strong>
     * <p>READY</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The asynchronous task identifier. Use DescribeTaskInfo to query switch tasks. For profile tasks, read the result back by using ProfileStatus and ProfileTaskId in the template details.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. You can obtain this identifier from the template list of the current instance.</p>
     * 
     * <strong>example:</strong>
     * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static ModifySQLCatalogProfileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifySQLCatalogProfileResponseBody self = new ModifySQLCatalogProfileResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifySQLCatalogProfileResponseBody setProfileVersion(Long profileVersion) {
        this.profileVersion = profileVersion;
        return this;
    }
    public Long getProfileVersion() {
        return this.profileVersion;
    }

    public ModifySQLCatalogProfileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ModifySQLCatalogProfileResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ModifySQLCatalogProfileResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ModifySQLCatalogProfileResponseBody setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
