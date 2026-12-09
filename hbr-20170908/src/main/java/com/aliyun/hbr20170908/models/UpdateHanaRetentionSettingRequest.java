// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdateHanaRetentionSettingRequest extends TeaModel {
    /**
     * <p>The SAP HANA instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-00024vyjj******srrq</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the database.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEMDB</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>Specifies whether backups are permanently retained.</p>
     * <ul>
     * <li>true: Backups are permanently retained.</li>
     * <li>false: Backups are not permanently retained and are retained for the number of days specified by RetentionDays.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Disabled")
    public Boolean disabled;

    /**
     * <p>The number of days for which backups are retained. If Disabled is set to false, backups are retained for the number of days specified by this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>90</p>
     */
    @NameInMap("RetentionDays")
    public Long retentionDays;

    /**
     * <p>The policy for updating the retention period. Valid format: <code>I|{startTime}|{interval}</code>. This indicates that the retention period is updated at an interval of {interval} starting from {startTime}.</p>
     * <ul>
     * <li>startTime: the start time of the backup, which is a UNIX timestamp in seconds.</li>
     * <li>interval: the ISO 8601 time interval. For example, PT1H indicates an interval of one hour, and P1D indicates an interval of one day.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>I|0|P1D</p>
     */
    @NameInMap("Schedule")
    public String schedule;

    /**
     * <p>The ID of the backup vault.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>v-000fb0v2ly******k6</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static UpdateHanaRetentionSettingRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHanaRetentionSettingRequest self = new UpdateHanaRetentionSettingRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHanaRetentionSettingRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public UpdateHanaRetentionSettingRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public UpdateHanaRetentionSettingRequest setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return this;
    }
    public Boolean getDisabled() {
        return this.disabled;
    }

    public UpdateHanaRetentionSettingRequest setRetentionDays(Long retentionDays) {
        this.retentionDays = retentionDays;
        return this;
    }
    public Long getRetentionDays() {
        return this.retentionDays;
    }

    public UpdateHanaRetentionSettingRequest setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }
    public String getSchedule() {
        return this.schedule;
    }

    public UpdateHanaRetentionSettingRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
