// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyIntelligentAuditResponseBody extends TeaModel {
    /**
     * <p>The number of days for which audit details are retained.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("AuditRetentionDays")
    public Integer auditRetentionDays;

    /**
     * <p>The status of the SQL analysis task. After the current API operation delivers an asynchronous task, PENDING is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("AuditStatus")
    public String auditStatus;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf6wjk5xxxxxxx</p>
     */
    @NameInMap("DBInstanceName")
    public String DBInstanceName;

    /**
     * <p>Indicates whether the legacy Simple Log Service (SLS) audit log delivery is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("KeepOldAudit")
    public Boolean keepOldAudit;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4C467B38-3910-447D-87BC-AC049166F216</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>99999</p>
     */
    @NameInMap("TaskId")
    public Long taskId;

    public static ModifyIntelligentAuditResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyIntelligentAuditResponseBody self = new ModifyIntelligentAuditResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyIntelligentAuditResponseBody setAuditRetentionDays(Integer auditRetentionDays) {
        this.auditRetentionDays = auditRetentionDays;
        return this;
    }
    public Integer getAuditRetentionDays() {
        return this.auditRetentionDays;
    }

    public ModifyIntelligentAuditResponseBody setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
        return this;
    }
    public String getAuditStatus() {
        return this.auditStatus;
    }

    public ModifyIntelligentAuditResponseBody setDBInstanceName(String DBInstanceName) {
        this.DBInstanceName = DBInstanceName;
        return this;
    }
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    public ModifyIntelligentAuditResponseBody setKeepOldAudit(Boolean keepOldAudit) {
        this.keepOldAudit = keepOldAudit;
        return this;
    }
    public Boolean getKeepOldAudit() {
        return this.keepOldAudit;
    }

    public ModifyIntelligentAuditResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ModifyIntelligentAuditResponseBody setTaskId(Long taskId) {
        this.taskId = taskId;
        return this;
    }
    public Long getTaskId() {
        return this.taskId;
    }

}
