// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class AutoUpgradeInOneGroupRequest extends TeaModel {
    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The ID of the group.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    /**
     * <p>Specifies whether to wake up terminals by using the Wuying gateway.</p>
     */
    @NameInMap("WakeUpByAgw")
    public Boolean wakeUpByAgw;

    public static AutoUpgradeInOneGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        AutoUpgradeInOneGroupRequest self = new AutoUpgradeInOneGroupRequest();
        return TeaModel.build(map, self);
    }

    public AutoUpgradeInOneGroupRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public AutoUpgradeInOneGroupRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    public AutoUpgradeInOneGroupRequest setWakeUpByAgw(Boolean wakeUpByAgw) {
        this.wakeUpByAgw = wakeUpByAgw;
        return this;
    }
    public Boolean getWakeUpByAgw() {
        return this.wakeUpByAgw;
    }

}
