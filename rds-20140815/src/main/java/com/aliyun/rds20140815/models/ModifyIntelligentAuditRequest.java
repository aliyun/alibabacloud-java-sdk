// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyIntelligentAuditRequest extends TeaModel {
    /**
     * <p>The retention period of SQL analysis logs, in days. When you enable the feature through the API for the first time, the default value is 7 days. When you modify an existing configuration, omitting this parameter retains the original setting.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("AuditRetentionDays")
    public Integer auditRetentionDays;

    /**
     * <p>The SQL analysis switch. Valid values:</p>
     * <ul>
     * <li><strong>enable</strong>: enables SQL analysis.</li>
     * <li><strong>disable</strong>: disables SQL analysis.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>enable</p>
     */
    @NameInMap("AuditSwitch")
    public String auditSwitch;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf6wjk5xxxxxxx</p>
     */
    @NameInMap("DBInstanceName")
    public String DBInstanceName;

    /**
     * <p>Specifies whether to retain the legacy Simple Log Service (SLS) audit log delivery. If this parameter is omitted, the existing configuration is retained. Default value for first-time enabling: <strong>true</strong>. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: retains the legacy SLS audit log delivery.</li>
     * <li><strong>false</strong>: does not retain the legacy SLS audit log delivery.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("KeepOldAudit")
    public Boolean keepOldAudit;

    /**
     * <p>The region ID. You can call DescribeRegions to query the region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyIntelligentAuditRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyIntelligentAuditRequest self = new ModifyIntelligentAuditRequest();
        return TeaModel.build(map, self);
    }

    public ModifyIntelligentAuditRequest setAuditRetentionDays(Integer auditRetentionDays) {
        this.auditRetentionDays = auditRetentionDays;
        return this;
    }
    public Integer getAuditRetentionDays() {
        return this.auditRetentionDays;
    }

    public ModifyIntelligentAuditRequest setAuditSwitch(String auditSwitch) {
        this.auditSwitch = auditSwitch;
        return this;
    }
    public String getAuditSwitch() {
        return this.auditSwitch;
    }

    public ModifyIntelligentAuditRequest setDBInstanceName(String DBInstanceName) {
        this.DBInstanceName = DBInstanceName;
        return this;
    }
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    public ModifyIntelligentAuditRequest setKeepOldAudit(Boolean keepOldAudit) {
        this.keepOldAudit = keepOldAudit;
        return this;
    }
    public Boolean getKeepOldAudit() {
        return this.keepOldAudit;
    }

    public ModifyIntelligentAuditRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
