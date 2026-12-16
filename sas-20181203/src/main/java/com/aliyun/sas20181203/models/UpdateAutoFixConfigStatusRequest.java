// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateAutoFixConfigStatusRequest extends TeaModel {
    /**
     * <p>The resource ID (UUID string) of the automatic fix configuration. You can obtain this ID from the return value after a successful call to AddOrUpdateAutoFixConfig. If the configuration does not exist, the configNotExist error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b3a1f8e2-6c4d-4e5f-9a8b-1c2d3e4f****</p>
     */
    @NameInMap("ConfigId")
    public String configId;

    /**
     * <p>Specifies whether to enable the automatic fix configuration. Valid values:</p>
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

    public static UpdateAutoFixConfigStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAutoFixConfigStatusRequest self = new UpdateAutoFixConfigStatusRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAutoFixConfigStatusRequest setConfigId(String configId) {
        this.configId = configId;
        return this;
    }
    public String getConfigId() {
        return this.configId;
    }

    public UpdateAutoFixConfigStatusRequest setEnable(Integer enable) {
        this.enable = enable;
        return this;
    }
    public Integer getEnable() {
        return this.enable;
    }

}
