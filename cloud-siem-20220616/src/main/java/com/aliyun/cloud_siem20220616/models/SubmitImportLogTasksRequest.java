// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class SubmitImportLogTasksRequest extends TeaModel {
    /**
     * <p>The list of accounts to be onboarded, in JSON array format. Valid values:</p>
     * <ul>
     * <li>AccountId: the ID of the account to be onboarded.</li>
     * <li>Imported: specifies whether to onboard or disconnect the account. Valid values:<ul>
     * <li>0: Disconnect the account.</li>
     * <li>1: Onboard the account.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;AccountId&quot;:&quot;123123&quot;,&quot;Imported&quot;:1}]</p>
     */
    @NameInMap("Accounts")
    public String accounts;

    /**
     * <p>Specifies whether to automatically onboard accounts that are configured with the log. Valid values:</p>
     * <ul>
     * <li>1: Automatically onboard. </li>
     * <li>0: Do not automatically onboard.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoImported")
    public Integer autoImported;

    /**
     * <p>The multi-cloud code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hcloud</p>
     */
    @NameInMap("CloudCode")
    public String cloudCode;

    /**
     * <p>The list of logs to be onboarded, in JSON array format.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cloud_siem_qcloud_cfw_alert_log&quot;]</p>
     */
    @NameInMap("LogCodes")
    public String logCodes;

    /**
     * <p>The product code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qcloud_waf</p>
     */
    @NameInMap("ProdCode")
    public String prodCode;

    /**
     * <p>The region of the data management center for Threat Analysis. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: Assets are located outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li>0: Current Alibaba Cloud account view.</li>
     * <li>1: View of all accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    public static SubmitImportLogTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitImportLogTasksRequest self = new SubmitImportLogTasksRequest();
        return TeaModel.build(map, self);
    }

    public SubmitImportLogTasksRequest setAccounts(String accounts) {
        this.accounts = accounts;
        return this;
    }
    public String getAccounts() {
        return this.accounts;
    }

    public SubmitImportLogTasksRequest setAutoImported(Integer autoImported) {
        this.autoImported = autoImported;
        return this;
    }
    public Integer getAutoImported() {
        return this.autoImported;
    }

    public SubmitImportLogTasksRequest setCloudCode(String cloudCode) {
        this.cloudCode = cloudCode;
        return this;
    }
    public String getCloudCode() {
        return this.cloudCode;
    }

    public SubmitImportLogTasksRequest setLogCodes(String logCodes) {
        this.logCodes = logCodes;
        return this;
    }
    public String getLogCodes() {
        return this.logCodes;
    }

    public SubmitImportLogTasksRequest setProdCode(String prodCode) {
        this.prodCode = prodCode;
        return this;
    }
    public String getProdCode() {
        return this.prodCode;
    }

    public SubmitImportLogTasksRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public SubmitImportLogTasksRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public SubmitImportLogTasksRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

}
