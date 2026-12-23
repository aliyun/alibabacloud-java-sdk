// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteAttackPathSensitiveAssetConfigRequest extends TeaModel {
    /**
     * <p>The ID of the attack path sensitive asset setting.</p>
     * <blockquote>
     * <p>You can call the <a href="~~GetAttackPathSensitiveAssetConfig~~">GetAttackPathSensitiveAssetConfig</a> operation with ConfigType set to asset_instance to query configured sensitive asset settings and obtain this ID.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>apsac-123</p>
     */
    @NameInMap("AttackPathSensitiveAssetConfigId")
    public String attackPathSensitiveAssetConfigId;

    /**
     * <p>The ID of the member accounts in the resource directory (folder) (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteAttackPathSensitiveAssetConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAttackPathSensitiveAssetConfigRequest self = new DeleteAttackPathSensitiveAssetConfigRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAttackPathSensitiveAssetConfigRequest setAttackPathSensitiveAssetConfigId(String attackPathSensitiveAssetConfigId) {
        this.attackPathSensitiveAssetConfigId = attackPathSensitiveAssetConfigId;
        return this;
    }
    public String getAttackPathSensitiveAssetConfigId() {
        return this.attackPathSensitiveAssetConfigId;
    }

    public DeleteAttackPathSensitiveAssetConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
