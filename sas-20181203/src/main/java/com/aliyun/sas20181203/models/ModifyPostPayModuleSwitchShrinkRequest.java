// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyPostPayModuleSwitchShrinkRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. Valid values: true: Only prechecks the request without performing the actual operation. false: Performs the actual operation.</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The switch configuration for the EDR module.</p>
     */
    @NameInMap("EdrModuleSwitch")
    public String edrModuleSwitchShrink;

    /**
     * <p>Specifies whether to use the free trial. Default value: false. This parameter cannot be modified.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("FreeTrial")
    public Boolean freeTrial;

    /**
     * <p>Specifies whether to automatically bind new assets to host and container protection. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PostPaidHostAutoBind")
    public Integer postPaidHostAutoBind;

    /**
     * <p>The edition to which new assets are automatically bound for host and container protection. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Free Edition </li>
     * <li><strong>3</strong>: Enterprise Edition</li>
     * <li><strong>5</strong>: Premium Edition</li>
     * <li><strong>6</strong>: Anti-virus Edition    </li>
     * <li><strong>7</strong>: Ultimate Edition</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("PostPaidHostAutoBindVersion")
    public Integer postPaidHostAutoBindVersion;

    /**
     * <p>The pay-as-you-go instance ID. This parameter is required.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeVersionConfig~~">DescribeVersionConfig</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>postpay-sas-**</p>
     */
    @NameInMap("PostPayInstanceId")
    public String postPayInstanceId;

    /**
     * <p>The switch status of pay-as-you-go modules. The value is a JSON string. Valid values:</p>
     * <ul>
     * <li>Key:<ul>
     * <li><strong>VUL</strong>: Vulnerability fixing module</li>
     * <li><strong>CSPM</strong>: Cloud Security Posture Management (CSPM) module</li>
     * <li><strong>AGENTLESS</strong>: Agentless detection module</li>
     * <li><strong>SERVERLESS</strong>: Serverless security module</li>
     * <li><strong>CTDR</strong>: Cloud Threat Detection and Response (CTDR) module</li>
     * <li><strong>POST_HOST</strong>: Host and container security module</li>
     * <li><strong>SDK</strong>: Malicious file detection SDK module</li>
     * <li><strong>RASP</strong>: Application protection module</li>
     * <li><strong>CTDR_STORAGE</strong>: Log management module</li>
     * <li><strong>ANTI_RANSOMWARE</strong>: Anti-ransomware management</li>
     * </ul>
     * </li>
     * <li>Value: 0: Disabled. 1: Enabled.</li>
     * </ul>
     * <blockquote>
     * <p>The values of modules that are not specified remain unchanged.</p>
     * </blockquote>
     * <p><notice>This parameter has the same meaning as PostPayModuleSwitchObj. If both parameters are specified, the value of PostPayModuleSwitch takes precedence.</notice></p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;VUL&quot;:1,&quot;CSPM&quot;:0}</p>
     */
    @NameInMap("PostPayModuleSwitch")
    public String postPayModuleSwitch;

    /**
     * <p>The switches of pay-as-you-go modules.</p>
     * <blockquote>
     * <p>Notice: This parameter has the same meaning as PostPayModuleSwitch. If both parameters are specified, the value of PostPayModuleSwitch takes precedence.</notice></p>
     * </blockquote>
     */
    @NameInMap("PostPayModuleSwitchObj")
    public String postPayModuleSwitchObjShrink;

    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ModifyPostPayModuleSwitchShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyPostPayModuleSwitchShrinkRequest self = new ModifyPostPayModuleSwitchShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifyPostPayModuleSwitchShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setEdrModuleSwitchShrink(String edrModuleSwitchShrink) {
        this.edrModuleSwitchShrink = edrModuleSwitchShrink;
        return this;
    }
    public String getEdrModuleSwitchShrink() {
        return this.edrModuleSwitchShrink;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setFreeTrial(Boolean freeTrial) {
        this.freeTrial = freeTrial;
        return this;
    }
    public Boolean getFreeTrial() {
        return this.freeTrial;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setPostPaidHostAutoBind(Integer postPaidHostAutoBind) {
        this.postPaidHostAutoBind = postPaidHostAutoBind;
        return this;
    }
    public Integer getPostPaidHostAutoBind() {
        return this.postPaidHostAutoBind;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setPostPaidHostAutoBindVersion(Integer postPaidHostAutoBindVersion) {
        this.postPaidHostAutoBindVersion = postPaidHostAutoBindVersion;
        return this;
    }
    public Integer getPostPaidHostAutoBindVersion() {
        return this.postPaidHostAutoBindVersion;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setPostPayInstanceId(String postPayInstanceId) {
        this.postPayInstanceId = postPayInstanceId;
        return this;
    }
    public String getPostPayInstanceId() {
        return this.postPayInstanceId;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setPostPayModuleSwitch(String postPayModuleSwitch) {
        this.postPayModuleSwitch = postPayModuleSwitch;
        return this;
    }
    public String getPostPayModuleSwitch() {
        return this.postPayModuleSwitch;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setPostPayModuleSwitchObjShrink(String postPayModuleSwitchObjShrink) {
        this.postPayModuleSwitchObjShrink = postPayModuleSwitchObjShrink;
        return this;
    }
    public String getPostPayModuleSwitchObjShrink() {
        return this.postPayModuleSwitchObjShrink;
    }

    public ModifyPostPayModuleSwitchShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
