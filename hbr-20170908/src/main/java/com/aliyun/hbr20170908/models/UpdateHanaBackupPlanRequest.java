// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdateHanaBackupPlanRequest extends TeaModel {
    /**
     * <p>The backup prefix.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPLETE_DATA_BACKUP</p>
     */
    @NameInMap("BackupPrefix")
    public String backupPrefix;

    /**
     * <p>The SAP HANA instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-0005dhe******f38</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The ID of the backup plan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pl-000br3cm4dqvmtph7cul</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <p>The name of the backup plan.</p>
     * 
     * <strong>example:</strong>
     * <p>plan-20211109-162411</p>
     */
    @NameInMap("PlanName")
    public String planName;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmze36euddwjq</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The backup policy. Valid format: <code>I|{startTime}|{interval}</code>. This format specifies that a backup job is executed at an interval of {interval} starting from {startTime}. Missed backup jobs are not compensated. If the previous backup job is not completed, the next backup job is not triggered. For example, <code>I|1631685600|P1D</code> specifies that a backup is performed every day starting from 14:00:00 on September 15, 2021.</p>
     * <ul>
     * <li>startTime: the start time of the backup. The value is a UNIX timestamp in seconds.</li>
     * <li>interval: the ISO 8601 time interval. For example, PT1H specifies an interval of one hour, and P1D specifies an interval of one day.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>I|1602673264|P1D</p>
     */
    @NameInMap("Schedule")
    public String schedule;

    /**
     * <p>The ID of the backup vault.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>v-0000rcw******5c6</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static UpdateHanaBackupPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHanaBackupPlanRequest self = new UpdateHanaBackupPlanRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHanaBackupPlanRequest setBackupPrefix(String backupPrefix) {
        this.backupPrefix = backupPrefix;
        return this;
    }
    public String getBackupPrefix() {
        return this.backupPrefix;
    }

    public UpdateHanaBackupPlanRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public UpdateHanaBackupPlanRequest setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public UpdateHanaBackupPlanRequest setPlanName(String planName) {
        this.planName = planName;
        return this;
    }
    public String getPlanName() {
        return this.planName;
    }

    public UpdateHanaBackupPlanRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public UpdateHanaBackupPlanRequest setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }
    public String getSchedule() {
        return this.schedule;
    }

    public UpdateHanaBackupPlanRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
