// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAssetCleanConfigRequest extends TeaModel {
    /**
     * <p>The list of asset cleanup configurations.</p>
     */
    @NameInMap("AssetCleanConfigs")
    public java.util.List<ModifyAssetCleanConfigRequestAssetCleanConfigs> assetCleanConfigs;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ModifyAssetCleanConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAssetCleanConfigRequest self = new ModifyAssetCleanConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAssetCleanConfigRequest setAssetCleanConfigs(java.util.List<ModifyAssetCleanConfigRequestAssetCleanConfigs> assetCleanConfigs) {
        this.assetCleanConfigs = assetCleanConfigs;
        return this;
    }
    public java.util.List<ModifyAssetCleanConfigRequestAssetCleanConfigs> getAssetCleanConfigs() {
        return this.assetCleanConfigs;
    }

    public ModifyAssetCleanConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class ModifyAssetCleanConfigRequestAssetCleanConfigs extends TeaModel {
        /**
         * <p>The number of offline days after which servers outside Alibaba Cloud are automatically cleaned up. Valid values: integers from 1 to 30.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("CleanDays")
        public Integer cleanDays;

        /**
         * <p>Specifies whether to enable automatic cleanup of offline servers outside Alibaba Cloud. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no</li>
         * <li><strong>1</strong>: yes</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The type of server to clean up. Valid values:</p>
         * <p>· <strong>1</strong>: servers outside Alibaba Cloud</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static ModifyAssetCleanConfigRequestAssetCleanConfigs build(java.util.Map<String, ?> map) throws Exception {
            ModifyAssetCleanConfigRequestAssetCleanConfigs self = new ModifyAssetCleanConfigRequestAssetCleanConfigs();
            return TeaModel.build(map, self);
        }

        public ModifyAssetCleanConfigRequestAssetCleanConfigs setCleanDays(Integer cleanDays) {
            this.cleanDays = cleanDays;
            return this;
        }
        public Integer getCleanDays() {
            return this.cleanDays;
        }

        public ModifyAssetCleanConfigRequestAssetCleanConfigs setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ModifyAssetCleanConfigRequestAssetCleanConfigs setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

}
