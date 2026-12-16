// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyModuleConfigRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("ConfigName")
    public String configName;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("ModuleName")
    public String moduleName;

    @NameInMap("SourceIp")
    public String sourceIp;

    @NameInMap("UuidList")
    public String uuidList;

    public static ModifyModuleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyModuleConfigRequest self = new ModifyModuleConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyModuleConfigRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public ModifyModuleConfigRequest setModuleName(String moduleName) {
        this.moduleName = moduleName;
        return this;
    }
    public String getModuleName() {
        return this.moduleName;
    }

    public ModifyModuleConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifyModuleConfigRequest setUuidList(String uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public String getUuidList() {
        return this.uuidList;
    }

}
