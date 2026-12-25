// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackPathSensitiveAssetConfigRequest extends TeaModel {
    /**
     * <p>The ID of the sensitive asset configuration for the attack path.</p>
     * 
     * <strong>example:</strong>
     * <p>apsac-123</p>
     */
    @NameInMap("AttackPathSensitiveAssetConfigId")
    public String attackPathSensitiveAssetConfigId;

    /**
     * <p>The configuration type. Valid values:</p>
     * <ul>
     * <li>asset_instance: asset.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>asset_instance</p>
     */
    @NameInMap("ConfigType")
    public String configType;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetAttackPathSensitiveAssetConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttackPathSensitiveAssetConfigRequest self = new GetAttackPathSensitiveAssetConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetAttackPathSensitiveAssetConfigRequest setAttackPathSensitiveAssetConfigId(String attackPathSensitiveAssetConfigId) {
        this.attackPathSensitiveAssetConfigId = attackPathSensitiveAssetConfigId;
        return this;
    }
    public String getAttackPathSensitiveAssetConfigId() {
        return this.attackPathSensitiveAssetConfigId;
    }

    public GetAttackPathSensitiveAssetConfigRequest setConfigType(String configType) {
        this.configType = configType;
        return this;
    }
    public String getConfigType() {
        return this.configType;
    }

    public GetAttackPathSensitiveAssetConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
