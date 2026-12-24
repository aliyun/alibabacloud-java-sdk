// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class SecurityGuardConfig extends TeaModel {
    @NameInMap("enable")
    public Boolean enable;

    public static SecurityGuardConfig build(java.util.Map<String, ?> map) throws Exception {
        SecurityGuardConfig self = new SecurityGuardConfig();
        return TeaModel.build(map, self);
    }

    public SecurityGuardConfig setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

}
