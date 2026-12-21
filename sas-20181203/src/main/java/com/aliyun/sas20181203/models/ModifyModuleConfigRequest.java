// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyModuleConfigRequest extends TeaModel {
    /**
     * <p>The configuration item name. This is a legacy parameter of Server Guard. The current implementation does not distinguish configuration items by this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>timescan</p>
     */
    @NameInMap("ConfigName")
    public String configName;

    /**
     * <p>The module name. This is a legacy parameter of Server Guard. The current implementation does not distinguish modules by this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alihids</p>
     */
    @NameInMap("ModuleName")
    public String moduleName;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The list of server UUIDs for which you want to enable the configuration. The value is a string in the JSON array format. The scheduled Webshell scan switch is enabled for the assets in the list and disabled for the remaining assets under the account. If the format is invalid, the list_102 (server list error) error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;a47e3713-ed22-4015-93a3-d88ebe6****&quot;]</p>
     */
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
