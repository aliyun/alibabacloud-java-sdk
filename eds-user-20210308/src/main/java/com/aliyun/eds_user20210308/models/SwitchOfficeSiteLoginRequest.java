// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SwitchOfficeSiteLoginRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>Specifies whether to enable the workspace logon feature.</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    public static SwitchOfficeSiteLoginRequest build(java.util.Map<String, ?> map) throws Exception {
        SwitchOfficeSiteLoginRequest self = new SwitchOfficeSiteLoginRequest();
        return TeaModel.build(map, self);
    }

    public SwitchOfficeSiteLoginRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public SwitchOfficeSiteLoginRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

}
