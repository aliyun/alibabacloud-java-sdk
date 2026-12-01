// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class VodPackagingGroup extends TeaModel {
    /**
     * <p>The approximate number of packaged assets in the packaging group. This value cannot be used as a strict real-time count.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ApproximateAssetCount")
    public Long approximateAssetCount;

    /**
     * <p>The number of packaging configurations in the packaging group.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ConfigurationCount")
    public Long configurationCount;

    /**
     * <p>The creation time of the packaging group. This value is returned by the service.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-11-21T06:45:32Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description of the packaging group.</p>
     * 
     * <strong>example:</strong>
     * <p>Course video VOD packaging group</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The playback domain name of the packaging group. All VOD packaged assets in the same packaging group share the same domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>vod.example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The name of the packaging group. It is unique per user, up to 128 characters in length, and matches the format [A-Za-z0-9_-]+.</p>
     * 
     * <strong>example:</strong>
     * <p>example-group</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    public static VodPackagingGroup build(java.util.Map<String, ?> map) throws Exception {
        VodPackagingGroup self = new VodPackagingGroup();
        return TeaModel.build(map, self);
    }

    public VodPackagingGroup setApproximateAssetCount(Long approximateAssetCount) {
        this.approximateAssetCount = approximateAssetCount;
        return this;
    }
    public Long getApproximateAssetCount() {
        return this.approximateAssetCount;
    }

    public VodPackagingGroup setConfigurationCount(Long configurationCount) {
        this.configurationCount = configurationCount;
        return this;
    }
    public Long getConfigurationCount() {
        return this.configurationCount;
    }

    public VodPackagingGroup setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public VodPackagingGroup setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public VodPackagingGroup setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public VodPackagingGroup setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

}
