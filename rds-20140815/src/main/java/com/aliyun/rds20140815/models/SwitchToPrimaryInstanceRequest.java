// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class SwitchToPrimaryInstanceRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rd-7xv8f2zcia0e4****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The effective period. Valid values:</p>
     * <ul>
     * <li><strong>Immediate</strong>: Execute immediately.</li>
     * <li><strong>MaintainTime</strong>: Execute within the maintenance window.</li>
     * </ul>
     * <p>Default value: <strong>Immediate</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>Immediate</p>
     */
    @NameInMap("EffectiveTime")
    public String effectiveTime;

    /**
     * <p>The switchover method. Valid values:</p>
     * <p><strong>true</strong>: forcible switchover.</p>
     * <p><strong>false</strong>: normal switchover.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ForceSwitch")
    public Boolean forceSwitch;

    public static SwitchToPrimaryInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        SwitchToPrimaryInstanceRequest self = new SwitchToPrimaryInstanceRequest();
        return TeaModel.build(map, self);
    }

    public SwitchToPrimaryInstanceRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public SwitchToPrimaryInstanceRequest setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    public SwitchToPrimaryInstanceRequest setForceSwitch(Boolean forceSwitch) {
        this.forceSwitch = forceSwitch;
        return this;
    }
    public Boolean getForceSwitch() {
        return this.forceSwitch;
    }

}
