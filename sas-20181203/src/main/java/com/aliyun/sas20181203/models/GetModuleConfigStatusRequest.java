// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetModuleConfigStatusRequest extends TeaModel {
    /**
     * <p>The list of product modules to query.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ModuleNames")
    public java.util.List<String> moduleNames;

    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetModuleConfigStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        GetModuleConfigStatusRequest self = new GetModuleConfigStatusRequest();
        return TeaModel.build(map, self);
    }

    public GetModuleConfigStatusRequest setModuleNames(java.util.List<String> moduleNames) {
        this.moduleNames = moduleNames;
        return this;
    }
    public java.util.List<String> getModuleNames() {
        return this.moduleNames;
    }

    public GetModuleConfigStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
