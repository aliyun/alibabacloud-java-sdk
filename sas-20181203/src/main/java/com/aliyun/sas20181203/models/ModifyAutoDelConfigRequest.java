// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAutoDelConfigRequest extends TeaModel {
    /**
     * <p>Sets the automatic deletion time for invalid vulnerabilities. Valid values:</p>
     * <ul>
     * <li>7 days</li>
     * <li>30 days</li>
     * <li>90 days</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("Days")
    public Integer days;

    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    public static ModifyAutoDelConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAutoDelConfigRequest self = new ModifyAutoDelConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAutoDelConfigRequest setDays(Integer days) {
        this.days = days;
        return this;
    }
    public Integer getDays() {
        return this.days;
    }

    public ModifyAutoDelConfigRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
