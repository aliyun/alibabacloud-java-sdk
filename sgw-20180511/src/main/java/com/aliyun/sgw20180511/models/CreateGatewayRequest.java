// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayRequest extends TeaModel {
    /**
     * <p>The category of the gateway. Default value: <code>Aliyun</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p>The description of the gateway. The description must be 0 to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>For testing</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The specifications of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
     * &lt;props=&quot;intl&quot;&gt;The specifications of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.</p>
     * <p>If your gateway is deployed in an on-premises data center, you can ignore this parameter.</p>
     * <p>If your gateway is deployed on Alibaba Cloud, valid values are:</p>
     * <ul>
     * <li><p>Basic: Basic</p>
     * </li>
     * <li><p>Standard: Standard</p>
     * </li>
     * <li><p>Enhanced: Enhanced</p>
     * </li>
     * <li><p>Advanced: Advanced</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Basic</p>
     */
    @NameInMap("GatewayClass")
    public String gatewayClass;

    /**
     * <p>The location of the gateway. Valid values:</p>
     * <ul>
     * <li><p>Cloud: cloud gateway.</p>
     * </li>
     * <li><p>On_Premise: on-premises gateway.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud</p>
     */
    @NameInMap("Location")
    public String location;

    /**
     * <p>The name of the gateway. The name must be 1 to 60 characters in length, start with a letter or a Chinese character, and can contain letters, Chinese characters, digits, underscores (_), hyphens (-), and periods (.).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex***</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The billing method of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
     * &lt;props=&quot;intl&quot;&gt;The billing method of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.
     * Valid values:</p>
     * <ul>
     * <li><p>true: pay-as-you-go.</p>
     * </li>
     * <li><p>false: subscription.</p>
     * </li>
     * </ul>
     * <p>Default value: false (subscription).</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PostPaid")
    public Boolean postPaid;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The Internet bandwidth for data transmission. Unit: Mbit/s. Valid values: 5 to 200. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
     * &lt;props=&quot;intl&quot;&gt;The Internet bandwidth for data transmission. Unit: Mbit/s. Valid values: 5 to 200. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is supported only by cloud gateways. Ignore this parameter for on-premises gateways.</li>
     * <li>Configure this parameter only when you need to mount OSS buckets across regions.</li>
     * <li>If you set this parameter to 0 or leave it empty, the default value 5 is used.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PublicNetworkBandwidth")
    public Integer publicNetworkBandwidth;

    /**
     * <p>Specifies whether to release the gateway upon expiration when the billing method is upfront. Valid values:</p>
     * <ul>
     * <li><p>true: The gateway undergoes automatic release and is directly accepted back upon expiration.</p>
     * </li>
     * <li><p>false: The billing method of the gateway is automatically changed to the pay-as-you-go pattern after the upfront billing expires.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReleaseAfterExpiration")
    public Boolean releaseAfterExpiration;

    /**
     * <p>The ID of the resource region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("ResourceRegionId")
    public String resourceRegionId;

    /**
     * <p>The ID of the vSwitch for the secondary node of the high-availability gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1krhkglx3nahcx9s***</p>
     */
    @NameInMap("SecondaryVSwitchId")
    public String secondaryVSwitchId;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the gateway cluster. This parameter is required if you do not specify the ResourceRegionId parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>sb-0001b2otnkdxrigeq***</p>
     */
    @NameInMap("StorageBundleId")
    public String storageBundleId;

    /**
     * <p>The type of the gateway. Valid values:</p>
     * <ul>
     * <li><p>File: file gateway.</p>
     * </li>
     * <li><p>Iscsi: block gateway.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>File</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;Instance ID of the untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">CloudBox</a>) instance.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;Instance ID of the untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">CloudBox</a>) instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cb-2vcdsa32432***</p>
     */
    @NameInMap("UntrustedEnvId")
    public String untrustedEnvId;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The actual specifications of the gateway in an untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">CloudBox</a>) scenario.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;The actual specifications of the gateway in an untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">CloudBox</a>) scenario.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.g6.large</p>
     */
    @NameInMap("UntrustedEnvInstanceType")
    public String untrustedEnvInstanceType;

    /**
     * <p>The ID of the vSwitch. If your gateway is deployed in an on-premises data center, you can ignore this parameter.</p>
     * <ul>
     * <li><p>The vSwitch must be in the same VPC as the Elastic Computing Service server that you want to mount.</p>
     * </li>
     * <li><p>If no gateway resources can be allocated in the active zone where the current vSwitch is deployed, create a vSwitch in another zone.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1krhkglx3nahkb9s***</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    public static CreateGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayRequest self = new CreateGatewayRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public CreateGatewayRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateGatewayRequest setGatewayClass(String gatewayClass) {
        this.gatewayClass = gatewayClass;
        return this;
    }
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    public CreateGatewayRequest setLocation(String location) {
        this.location = location;
        return this;
    }
    public String getLocation() {
        return this.location;
    }

    public CreateGatewayRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateGatewayRequest setPostPaid(Boolean postPaid) {
        this.postPaid = postPaid;
        return this;
    }
    public Boolean getPostPaid() {
        return this.postPaid;
    }

    public CreateGatewayRequest setPublicNetworkBandwidth(Integer publicNetworkBandwidth) {
        this.publicNetworkBandwidth = publicNetworkBandwidth;
        return this;
    }
    public Integer getPublicNetworkBandwidth() {
        return this.publicNetworkBandwidth;
    }

    public CreateGatewayRequest setReleaseAfterExpiration(Boolean releaseAfterExpiration) {
        this.releaseAfterExpiration = releaseAfterExpiration;
        return this;
    }
    public Boolean getReleaseAfterExpiration() {
        return this.releaseAfterExpiration;
    }

    public CreateGatewayRequest setResourceRegionId(String resourceRegionId) {
        this.resourceRegionId = resourceRegionId;
        return this;
    }
    public String getResourceRegionId() {
        return this.resourceRegionId;
    }

    public CreateGatewayRequest setSecondaryVSwitchId(String secondaryVSwitchId) {
        this.secondaryVSwitchId = secondaryVSwitchId;
        return this;
    }
    public String getSecondaryVSwitchId() {
        return this.secondaryVSwitchId;
    }

    public CreateGatewayRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateGatewayRequest setStorageBundleId(String storageBundleId) {
        this.storageBundleId = storageBundleId;
        return this;
    }
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    public CreateGatewayRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateGatewayRequest setUntrustedEnvId(String untrustedEnvId) {
        this.untrustedEnvId = untrustedEnvId;
        return this;
    }
    public String getUntrustedEnvId() {
        return this.untrustedEnvId;
    }

    public CreateGatewayRequest setUntrustedEnvInstanceType(String untrustedEnvInstanceType) {
        this.untrustedEnvInstanceType = untrustedEnvInstanceType;
        return this;
    }
    public String getUntrustedEnvInstanceType() {
        return this.untrustedEnvInstanceType;
    }

    public CreateGatewayRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

}
