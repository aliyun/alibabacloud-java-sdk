// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class CreateNetworkPathRequest extends TeaModel {
    /**
     * <p>The description of the network path.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyze ECS-to-ECS path</p>
     */
    @NameInMap("NetworkPathDescription")
    public String networkPathDescription;

    /**
     * <p>The name of the path.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs2PublicIp</p>
     */
    @NameInMap("NetworkPathName")
    public String networkPathName;

    /**
     * <p>The protocol type. Valid values:</p>
     * <ul>
     * <li><strong>tcp</strong>: Transmission Control Protocol (TCP).</li>
     * <li><strong>udp</strong>: User Datagram Protocol (UDP).</li>
     * <li><strong>icmp</strong>: Internet Control Message Protocol (ICMP).</li>
     * </ul>
     * <blockquote>
     * <p>You must specify the Protocol parameter when you call this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>tcp</p>
     */
    @NameInMap("Protocol")
    public String protocol;

    /**
     * <p>The ID of the region where the network analysis path is created.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource group to which the path belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm27qsxjj****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The UID of the Alibaba Cloud account to which the source resource belongs. This parameter takes effect only when the multi-account mode is enabled. If you do not specify this parameter, the UID of the caller&quot;s Alibaba Cloud account is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("SourceAliUid")
    public Long sourceAliUid;

    /**
     * <p>The ID of the source resource.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>i-2zef4ngqfarepyun****</p>
     */
    @NameInMap("SourceId")
    public String sourceId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>172.17.0.10</p>
     */
    @NameInMap("SourceIpAddress")
    public String sourceIpAddress;

    /**
     * <p>The source port.</p>
     * 
     * <strong>example:</strong>
     * <p>443</p>
     */
    @NameInMap("SourcePort")
    public Integer sourcePort;

    /**
     * <p>The type of the source resource. Valid values:</p>
     * <ul>
     * <li><strong>ecs</strong>: Elastic Compute Service (ECS) instance.</li>
     * <li><strong>internetIp</strong>: public IP address.</li>
     * <li><strong>vsw</strong>: vSwitch.</li>
     * <li><strong>vpn</strong>: VPN gateway.</li>
     * <li><strong>vbr</strong>: Virtual Border Router (VBR).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The list of tags.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Key&quot;:&quot;role&quot;,&quot;Value&quot;:&quot;ops&quot;}]</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateNetworkPathRequestTag> tag;

    /**
     * <p>The UID of the Alibaba Cloud account to which the destination resource belongs. This parameter takes effect only when the multi-account mode is enabled. If you do not specify this parameter, the UID of the caller&quot;s Alibaba Cloud account is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123457</p>
     */
    @NameInMap("TargetAliUid")
    public Long targetAliUid;

    /**
     * <p>The ID of the destination resource.</p>
     * <blockquote>
     * <p>You must specify the TargetId parameter when you call this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>i-bp13d0e064gubm****</p>
     */
    @NameInMap("TargetId")
    public String targetId;

    /**
     * <p>The destination IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.0.20</p>
     */
    @NameInMap("TargetIpAddress")
    public String targetIpAddress;

    /**
     * <p>The destination port.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("TargetPort")
    public Integer targetPort;

    /**
     * <p>The type of the destination resource. Valid values:</p>
     * <ul>
     * <li><strong>ecs</strong>: Elastic Compute Service (ECS) instance. </li>
     * <li><strong>internetIp</strong>: public IP address.</li>
     * <li><strong>vsw</strong>: vSwitch.</li>
     * <li><strong>vpn</strong>: VPN gateway.</li>
     * <li><strong>vbr</strong>: Virtual Border Router (VBR).</li>
     * <li><strong>clb</strong>: Classic Load Balancer (CLB) instance.</li>
     * </ul>
     * <blockquote>
     * <p>You must specify the TargetType parameter when you call this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("TargetType")
    public String targetType;

    /**
     * <p>Specifies whether to use the multi-account mode. If you set this parameter to true, the management account of the resource directory or the delegated administrator of Network Intelligence Service (NIS) can specify the source and destination accounts within its management scope. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UseMultiAccount")
    public Boolean useMultiAccount;

    public static CreateNetworkPathRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkPathRequest self = new CreateNetworkPathRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkPathRequest setNetworkPathDescription(String networkPathDescription) {
        this.networkPathDescription = networkPathDescription;
        return this;
    }
    public String getNetworkPathDescription() {
        return this.networkPathDescription;
    }

    public CreateNetworkPathRequest setNetworkPathName(String networkPathName) {
        this.networkPathName = networkPathName;
        return this;
    }
    public String getNetworkPathName() {
        return this.networkPathName;
    }

    public CreateNetworkPathRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

    public CreateNetworkPathRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateNetworkPathRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateNetworkPathRequest setSourceAliUid(Long sourceAliUid) {
        this.sourceAliUid = sourceAliUid;
        return this;
    }
    public Long getSourceAliUid() {
        return this.sourceAliUid;
    }

    public CreateNetworkPathRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public CreateNetworkPathRequest setSourceIpAddress(String sourceIpAddress) {
        this.sourceIpAddress = sourceIpAddress;
        return this;
    }
    public String getSourceIpAddress() {
        return this.sourceIpAddress;
    }

    public CreateNetworkPathRequest setSourcePort(Integer sourcePort) {
        this.sourcePort = sourcePort;
        return this;
    }
    public Integer getSourcePort() {
        return this.sourcePort;
    }

    public CreateNetworkPathRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateNetworkPathRequest setTag(java.util.List<CreateNetworkPathRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateNetworkPathRequestTag> getTag() {
        return this.tag;
    }

    public CreateNetworkPathRequest setTargetAliUid(Long targetAliUid) {
        this.targetAliUid = targetAliUid;
        return this;
    }
    public Long getTargetAliUid() {
        return this.targetAliUid;
    }

    public CreateNetworkPathRequest setTargetId(String targetId) {
        this.targetId = targetId;
        return this;
    }
    public String getTargetId() {
        return this.targetId;
    }

    public CreateNetworkPathRequest setTargetIpAddress(String targetIpAddress) {
        this.targetIpAddress = targetIpAddress;
        return this;
    }
    public String getTargetIpAddress() {
        return this.targetIpAddress;
    }

    public CreateNetworkPathRequest setTargetPort(Integer targetPort) {
        this.targetPort = targetPort;
        return this;
    }
    public Integer getTargetPort() {
        return this.targetPort;
    }

    public CreateNetworkPathRequest setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public CreateNetworkPathRequest setUseMultiAccount(Boolean useMultiAccount) {
        this.useMultiAccount = useMultiAccount;
        return this;
    }
    public Boolean getUseMultiAccount() {
        return this.useMultiAccount;
    }

    public static class CreateNetworkPathRequestTag extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * <p>You can add up to 20 tags in a single call.</p>
         * 
         * <strong>example:</strong>
         * <p>role</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. You can specify up to 20 tag values. The value can be an empty string.</p>
         * <p>The value can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>ops</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateNetworkPathRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateNetworkPathRequestTag self = new CreateNetworkPathRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateNetworkPathRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateNetworkPathRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
