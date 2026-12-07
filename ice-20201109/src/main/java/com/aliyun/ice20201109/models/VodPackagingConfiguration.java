// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class VodPackagingConfiguration extends TeaModel {
    /**
     * <p>The name of the packaging configuration. The name must be unique per user, can be up to 128 characters in length, and must be in the <code>[A-Za-z0-9_-]+</code> format.</p>
     * 
     * <strong>example:</strong>
     * <p>example-config</p>
     */
    @NameInMap("ConfigurationName")
    public String configurationName;

    /**
     * <p>The time when the configuration was created. This value is returned by the service.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-11-21T06:46:00Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description of the packaging configuration, which specifies the protocol, segment, or business purpose.</p>
     * 
     * <strong>example:</strong>
     * <p>HLS 6-second segment course video configuration</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the packaging group to which the configuration belongs. It can be up to 128 characters in length and must be in the <code>[A-Za-z0-9_-]+</code> format.</p>
     * 
     * <strong>example:</strong>
     * <p>example-group</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    /**
     * <p>The specific packaging parameters of the <code>VodPackagingConfig</code> type.</p>
     */
    @NameInMap("PackageConfig")
    public VodPackagingConfig packageConfig;

    /**
     * <p>The packaging type. Valid values:</p>
     * <ul>
     * <li>HLS: HLS protocol playback format.</li>
     * <li>HLS_CMAF: CMAF playback format for the HLS protocol.</li>
     * <li>DASH: DASH protocol playback format.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>HLS</p>
     */
    @NameInMap("Protocol")
    public String protocol;

    public static VodPackagingConfiguration build(java.util.Map<String, ?> map) throws Exception {
        VodPackagingConfiguration self = new VodPackagingConfiguration();
        return TeaModel.build(map, self);
    }

    public VodPackagingConfiguration setConfigurationName(String configurationName) {
        this.configurationName = configurationName;
        return this;
    }
    public String getConfigurationName() {
        return this.configurationName;
    }

    public VodPackagingConfiguration setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public VodPackagingConfiguration setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public VodPackagingConfiguration setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public VodPackagingConfiguration setPackageConfig(VodPackagingConfig packageConfig) {
        this.packageConfig = packageConfig;
        return this;
    }
    public VodPackagingConfig getPackageConfig() {
        return this.packageConfig;
    }

    public VodPackagingConfiguration setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

}
