// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddOrUpdateAutoFixConfigRequest extends TeaModel {
    /**
     * <p>Specifies whether the configuration applies to all assets. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: No. The configuration applies only to the assets specified by Uuids.</li>
     * <li><strong>1</strong>: Yes.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AllUuid")
    public Integer allUuid;

    /**
     * <p>The idempotency parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The ID of the automatic fix configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ConfigId")
    public String configId;

    /**
     * <p>Specifies whether the automatic fix configuration is enabled. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Enable")
    public Integer enable;

    /**
     * <p>The priority levels of the vulnerabilities to be fixed. Separate multiple levels with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>asap</strong>: High priority.</li>
     * <li><strong>later</strong>: Medium priority.</li>
     * <li><strong>nntf</strong>: Low priority.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asap,later,nntf</p>
     */
    @NameInMap("Necessity")
    public String necessity;

    /**
     * <p>Specifies whether to create a snapshot before the fix. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Do not create a snapshot.</li>
     * <li><strong>1</strong>: Create a snapshot.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NeedSnapshot")
    public Integer needSnapshot;

    /**
     * <p>The unit of the fix cycle. Valid values:</p>
     * <ul>
     * <li><strong>day</strong>: Day.</li>
     * <li><strong>week</strong>: Week. Default value: day.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>day</p>
     */
    @NameInMap("PeriodUnit")
    public String periodUnit;

    /**
     * <p>The list of vulnerability rules for automatic fixes. The value is a JSON string. Array elements include type (vulnerability type) and name (vulnerability name).</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;type&quot;:&quot;cve&quot;,&quot;name&quot;:&quot;anolisos:8.4:ANSA-2022:0001&quot;}]</p>
     */
    @NameInMap("Rules")
    public String rules;

    /**
     * <p>The name of the snapshot to be created when the fix operation is executed.</p>
     * 
     * <strong>example:</strong>
     * <p>sas_fix_2024-12-04</p>
     */
    @NameInMap("SnapshotName")
    public String snapshotName;

    /**
     * <p>The retention period of the snapshot created before the fix. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("SnapshotTime")
    public Integer snapshotTime;

    /**
     * <p>The start time of the automatic fix task. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The end hour of the daily execution window for the fix task. Valid values: 0 to 24. Default value: 24. Unit: hours.</p>
     * 
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("TargetEndTime")
    public Integer targetEndTime;

    /**
     * <p>The start hour of the daily execution window for the fix task. Valid values: 0 to 24. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TargetStartTime")
    public Integer targetStartTime;

    /**
     * <p>The type of the automatic fix task. Valid values:</p>
     * <ul>
     * <li><strong>cron</strong>: Periodic task.</li>
     * <li><strong>once</strong>: One-time task.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cron</p>
     */
    @NameInMap("Type")
    public String type;

    public static AddOrUpdateAutoFixConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        AddOrUpdateAutoFixConfigRequest self = new AddOrUpdateAutoFixConfigRequest();
        return TeaModel.build(map, self);
    }

    public AddOrUpdateAutoFixConfigRequest setAllUuid(Integer allUuid) {
        this.allUuid = allUuid;
        return this;
    }
    public Integer getAllUuid() {
        return this.allUuid;
    }

    public AddOrUpdateAutoFixConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public AddOrUpdateAutoFixConfigRequest setConfigId(String configId) {
        this.configId = configId;
        return this;
    }
    public String getConfigId() {
        return this.configId;
    }

    public AddOrUpdateAutoFixConfigRequest setEnable(Integer enable) {
        this.enable = enable;
        return this;
    }
    public Integer getEnable() {
        return this.enable;
    }

    public AddOrUpdateAutoFixConfigRequest setNecessity(String necessity) {
        this.necessity = necessity;
        return this;
    }
    public String getNecessity() {
        return this.necessity;
    }

    public AddOrUpdateAutoFixConfigRequest setNeedSnapshot(Integer needSnapshot) {
        this.needSnapshot = needSnapshot;
        return this;
    }
    public Integer getNeedSnapshot() {
        return this.needSnapshot;
    }

    public AddOrUpdateAutoFixConfigRequest setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
        return this;
    }
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    public AddOrUpdateAutoFixConfigRequest setRules(String rules) {
        this.rules = rules;
        return this;
    }
    public String getRules() {
        return this.rules;
    }

    public AddOrUpdateAutoFixConfigRequest setSnapshotName(String snapshotName) {
        this.snapshotName = snapshotName;
        return this;
    }
    public String getSnapshotName() {
        return this.snapshotName;
    }

    public AddOrUpdateAutoFixConfigRequest setSnapshotTime(Integer snapshotTime) {
        this.snapshotTime = snapshotTime;
        return this;
    }
    public Integer getSnapshotTime() {
        return this.snapshotTime;
    }

    public AddOrUpdateAutoFixConfigRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public AddOrUpdateAutoFixConfigRequest setTargetEndTime(Integer targetEndTime) {
        this.targetEndTime = targetEndTime;
        return this;
    }
    public Integer getTargetEndTime() {
        return this.targetEndTime;
    }

    public AddOrUpdateAutoFixConfigRequest setTargetStartTime(Integer targetStartTime) {
        this.targetStartTime = targetStartTime;
        return this;
    }
    public Integer getTargetStartTime() {
        return this.targetStartTime;
    }

    public AddOrUpdateAutoFixConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
