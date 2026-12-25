// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetModuleTrialAuthInfoRequest extends TeaModel {
    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The module code. Valid values:</p>
     * <ul>
     * <li><strong>vulFix</strong>: Vulnerability fixing.</li>
     * <li><strong>cloudSiem</strong>: Threat detection and response.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>vulFix</p>
     */
    @NameInMap("ModuleCode")
    public String moduleCode;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetModuleTrialAuthInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetModuleTrialAuthInfoRequest self = new GetModuleTrialAuthInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetModuleTrialAuthInfoRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetModuleTrialAuthInfoRequest setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
        return this;
    }
    public String getModuleCode() {
        return this.moduleCode;
    }

    public GetModuleTrialAuthInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
