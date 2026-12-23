// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddSasModuleTrialRequest extends TeaModel {
    /**
     * <p>The language of the request and response. Valid values:</p>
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
     * <li><strong>cloudSiem</strong>: Threat analysis and response.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>vulFix</p>
     */
    @NameInMap("ModuleCode")
    public String moduleCode;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud accounts) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static AddSasModuleTrialRequest build(java.util.Map<String, ?> map) throws Exception {
        AddSasModuleTrialRequest self = new AddSasModuleTrialRequest();
        return TeaModel.build(map, self);
    }

    public AddSasModuleTrialRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public AddSasModuleTrialRequest setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
        return this;
    }
    public String getModuleCode() {
        return this.moduleCode;
    }

    public AddSasModuleTrialRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
