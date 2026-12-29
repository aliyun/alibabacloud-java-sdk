// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyVulConfigRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to enable or disable vulnerability detection. Valid values:</p>
     * <ul>
     * <li><strong>on</strong>: Enables vulnerability detection.</li>
     * <li><strong>off</strong>: Disables vulnerability detection.</li>
     * </ul>
     * <blockquote>
     * <p>If the type is real risk, valid values:</p>
     * <ul>
     * <li><strong>real</strong>: Real-risk vulnerabilities.</li>
     * <li><strong>all</strong>: All vulnerabilities.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>Specifies whether to perform only a dry run. Valid values:</p>
     * <ul>
     * <li>true: Performs only a dry run and does not perform the actual operation.</li>
     * <li>false: Performs the actual operation.</li>
     * </ul>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    /**
     * <p>The type of vulnerability to modify. Valid values:</p>
     * <ul>
     * <li><strong>cve</strong>: Linux vulnerability.</li>
     * <li><strong>sys</strong>: Windows vulnerability.</li>
     * <li><strong>cms</strong>: Web-CMS vulnerability.</li>
     * <li><strong>emg</strong>: Emergency vulnerability.</li>
     * <li><strong>app</strong>: Application vulnerability.</li>
     * <li><strong>yum</strong>: YUM/APT source configuration.</li>
     * <li><strong>scanMode</strong>: Real risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cve</p>
     */
    @NameInMap("Type")
    public String type;

    public static ModifyVulConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyVulConfigRequest self = new ModifyVulConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyVulConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyVulConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public ModifyVulConfigRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyVulConfigRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyVulConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
