// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ExecBackupClientTaskRequest extends TeaModel {
    /**
     * <p>The execution type. Valid values:</p>
     * <ul>
     * <li><strong>ExecuteBackupPlan</strong>: Executes a backup.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ExecuteBackupPlan</p>
     */
    @NameInMap("ExecType")
    public String execType;

    /**
     * <p>The ID of the policy for which you want to execute the task.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeBackupPolicies~~">DescribeBackupPolicies</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("PolicyId")
    public Long policyId;

    /**
     * <p>The list of UUIDs of the servers on which you want to execute the task.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static ExecBackupClientTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecBackupClientTaskRequest self = new ExecBackupClientTaskRequest();
        return TeaModel.build(map, self);
    }

    public ExecBackupClientTaskRequest setExecType(String execType) {
        this.execType = execType;
        return this;
    }
    public String getExecType() {
        return this.execType;
    }

    public ExecBackupClientTaskRequest setPolicyId(Long policyId) {
        this.policyId = policyId;
        return this;
    }
    public Long getPolicyId() {
        return this.policyId;
    }

    public ExecBackupClientTaskRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

}
