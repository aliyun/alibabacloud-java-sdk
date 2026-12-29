// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyDeleteVulWhitelistRequest extends TeaModel {
    /**
     * <p>The vulnerability whitelist entries to remove. The value of this parameter is in JSON format.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;[{&quot;Type&quot;:&quot;sys&quot;,&quot;TargetInfo&quot;:&quot;{&quot;type&quot;:&quot;GroupId&quot;,&quot;uuids&quot;:[],&quot;groupIds&quot;:[9273980]}&quot;,&quot;AliasName&quot;:&quot;2021-09 Servicing Stack Update for Windows Server 2016 for x64-based Systems (KB5005698)&quot;,&quot;Id&quot;:2351979,&quot;Reason&quot;:&quot;c&quot;,&quot;Name&quot;:&quot;5005698&quot;,&quot;id&quot;:2}]&quot;</p>
     */
    @NameInMap("Whitelist")
    public String whitelist;

    public static ModifyDeleteVulWhitelistRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDeleteVulWhitelistRequest self = new ModifyDeleteVulWhitelistRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDeleteVulWhitelistRequest setWhitelist(String whitelist) {
        this.whitelist = whitelist;
        return this;
    }
    public String getWhitelist() {
        return this.whitelist;
    }

}
