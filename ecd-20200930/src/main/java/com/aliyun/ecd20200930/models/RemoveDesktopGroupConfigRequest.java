// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class RemoveDesktopGroupConfigRequest extends TeaModel {
    /**
     * <p>The name of the cloud desktop group configuration to remove.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-config</p>
     */
    @NameInMap("ConfigName")
    public String configName;

    /**
     * <p>The ID of the cloud desktop group.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-2i8qxpv6t1a03****</p>
     */
    @NameInMap("DesktopGroupId")
    public String desktopGroupId;

    public static RemoveDesktopGroupConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveDesktopGroupConfigRequest self = new RemoveDesktopGroupConfigRequest();
        return TeaModel.build(map, self);
    }

    public RemoveDesktopGroupConfigRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public RemoveDesktopGroupConfigRequest setDesktopGroupId(String desktopGroupId) {
        this.desktopGroupId = desktopGroupId;
        return this;
    }
    public String getDesktopGroupId() {
        return this.desktopGroupId;
    }

}
