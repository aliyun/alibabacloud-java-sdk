// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyBackupPolicyStatusRequest extends TeaModel {
    /**
     * <p>The ID of the protection policy to start or shutdown.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30490</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The version of the policy to enable or disable. Set the value to <strong>2.0.0</strong>, which indicates that the version of the policy to enable or disable is 2.0.0.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0.0</p>
     */
    @NameInMap("PolicyVersion")
    @Deprecated
    public String policyVersion;

    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Specifies whether to enable or disable the protection policy. Valid values:</p>
     * <ul>
     * <li><strong>enabled</strong>: enables the protection policy. After the policy is enabled, the anti-ransomware feature protects your server data by backing up data on specified servers based on the protection policy.</li>
     * <li><strong>disabled</strong>: disables the protection policy. After the policy is disabled, running backup nodes are stopped.</li>
     * </ul>
     * <blockquote>
     * <p>Backup nodes consume network bandwidth when you execute them. We recommend that you enable the policy and execute data backup nodes during off-peak hours.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("Status")
    public String status;

    public static ModifyBackupPolicyStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyBackupPolicyStatusRequest self = new ModifyBackupPolicyStatusRequest();
        return TeaModel.build(map, self);
    }

    public ModifyBackupPolicyStatusRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    @Deprecated
    public ModifyBackupPolicyStatusRequest setPolicyVersion(String policyVersion) {
        this.policyVersion = policyVersion;
        return this;
    }
    public String getPolicyVersion() {
        return this.policyVersion;
    }

    public ModifyBackupPolicyStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyBackupPolicyStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
