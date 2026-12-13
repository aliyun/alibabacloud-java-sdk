// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class CreateOpenSearchRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable auto-renewal. Default value: true. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes</li>
     * <li><strong>false</strong>: no</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The client token used to ensure the idempotence of the request. Keep the token unique for each creation request.</p>
     * 
     * <strong>example:</strong>
     * <p>FEA5DC20-6D8A-5979-97AA-FC57546ADC20</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The description of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>Test instance</p>
     */
    @NameInMap("DBInstanceDescription")
    public String DBInstanceDescription;

    /**
     * <p>The specification code of a single data node for PolarDBX Search. The specifications and the corresponding CPU and memory are as follows:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Specification code</th>
     * <th>CPU (cores)</th>
     * <th>Memory (GiB)</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>polarx.search.x4.xlarge</td>
     * <td>4</td>
     * <td>16</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x8.xlarge</td>
     * <td>4</td>
     * <td>32</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x2.2xlarge</td>
     * <td>8</td>
     * <td>16</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x4.4xlarge</td>
     * <td>8</td>
     * <td>32</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x8.2xlarge</td>
     * <td>8</td>
     * <td>64</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x2.8xlarge</td>
     * <td>16</td>
     * <td>32</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x4.8xlarge</td>
     * <td>16</td>
     * <td>64</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x8.4xlarge</td>
     * <td>16</td>
     * <td>128</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x2.16xlarge</td>
     * <td>32</td>
     * <td>64</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x4.16xlarge</td>
     * <td>32</td>
     * <td>128</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x8.8xlarge</td>
     * <td>32</td>
     * <td>256</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x2.32xlarge</td>
     * <td>64</td>
     * <td>128</td>
     * </tr>
     * <tr>
     * <td>polarx.search.x4.32xlarge</td>
     * <td>64</td>
     * <td>256</td>
     * </tr>
     * </tbody></table>
     * <p>Use the specifications available in the target region. The actual available specifications are subject to the sales configuration of the region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>polarx.search.x4.xlarge</p>
     */
    @NameInMap("DBNodeClass")
    public String DBNodeClass;

    /**
     * <p>The engine version. This is a compatibility parameter and can be left empty. By default, the latest 3.7 version is created.</p>
     * 
     * <strong>example:</strong>
     * <p>3.7</p>
     */
    @NameInMap("EngineVersion")
    public String engineVersion;

    /**
     * <p>The instance specification. This is a compatible parameter and currently does not take effect. Specify the node specifications for PolarDBX Search by using DBNodeClass.</p>
     * 
     * <strong>example:</strong>
     * <p>polarx.search.x4.xlarge</p>
     */
    @NameInMap("InstanceSpec")
    public String instanceSpec;

    /**
     * <p>The number of data nodes for PolarDBX Search. The value must be a positive integer and an integer multiple of the number of selected zones.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("NodeCount")
    public Integer nodeCount;

    /**
     * <p>The billing method of the instance. Valid values:</p>
     * <ul>
     * <li><strong>PREPAY</strong>: subscription</li>
     * <li><strong>POSTPAY</strong>: pay-as-you-go</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PREPAY</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The billing cycle. For subscription instances, valid values are Year and Month. For pay-as-you-go instances, the default value is Hour.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource group ID. This parameter can be left empty and is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-xxxxx</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The storage space per node, in GB. The value must be a positive integer.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("StorageSpace")
    public Integer storageSpace;

    /**
     * <p>The storage type. Default value: cloud_auto.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_auto</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The topology type. Valid values:</p>
     * <ul>
     * <li><strong>1azone</strong>: single active zone.</li>
     * <li><strong>3azones</strong>: Three-zone deployment.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3azones</p>
     */
    @NameInMap("TopologyType")
    public String topologyType;

    /**
     * <p>The subscription duration. This parameter is valid only for subscription instances. You can specify a duration in months or years.</p>
     * <blockquote>
     * <p>If Period is set to Year, valid values are 1, 2, and 3.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UsedTime")
    public Integer usedTime;

    /**
     * <p>The VPC ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-*****</p>
     */
    @NameInMap("VPCId")
    public String VPCId;

    /**
     * <p>The vSwitch ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-*********</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The secondary zone. This parameter is required when TopologyType is set to 3azones, and the value must be different from other zones.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i</p>
     */
    @NameInMap("Zone2")
    public String zone2;

    /**
     * <p>The third active zone. This parameter is required for a Three-zone deployment when TopologyType is set to 3azones, and the value must be different from other active zones.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-j</p>
     */
    @NameInMap("Zone3")
    public String zone3;

    /**
     * <p>The zone ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing-h</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateOpenSearchRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOpenSearchRequest self = new CreateOpenSearchRequest();
        return TeaModel.build(map, self);
    }

    public CreateOpenSearchRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateOpenSearchRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateOpenSearchRequest setDBInstanceDescription(String DBInstanceDescription) {
        this.DBInstanceDescription = DBInstanceDescription;
        return this;
    }
    public String getDBInstanceDescription() {
        return this.DBInstanceDescription;
    }

    public CreateOpenSearchRequest setDBNodeClass(String DBNodeClass) {
        this.DBNodeClass = DBNodeClass;
        return this;
    }
    public String getDBNodeClass() {
        return this.DBNodeClass;
    }

    public CreateOpenSearchRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }
    public String getEngineVersion() {
        return this.engineVersion;
    }

    public CreateOpenSearchRequest setInstanceSpec(String instanceSpec) {
        this.instanceSpec = instanceSpec;
        return this;
    }
    public String getInstanceSpec() {
        return this.instanceSpec;
    }

    public CreateOpenSearchRequest setNodeCount(Integer nodeCount) {
        this.nodeCount = nodeCount;
        return this;
    }
    public Integer getNodeCount() {
        return this.nodeCount;
    }

    public CreateOpenSearchRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateOpenSearchRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateOpenSearchRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateOpenSearchRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateOpenSearchRequest setStorageSpace(Integer storageSpace) {
        this.storageSpace = storageSpace;
        return this;
    }
    public Integer getStorageSpace() {
        return this.storageSpace;
    }

    public CreateOpenSearchRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public CreateOpenSearchRequest setTopologyType(String topologyType) {
        this.topologyType = topologyType;
        return this;
    }
    public String getTopologyType() {
        return this.topologyType;
    }

    public CreateOpenSearchRequest setUsedTime(Integer usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public Integer getUsedTime() {
        return this.usedTime;
    }

    public CreateOpenSearchRequest setVPCId(String VPCId) {
        this.VPCId = VPCId;
        return this;
    }
    public String getVPCId() {
        return this.VPCId;
    }

    public CreateOpenSearchRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateOpenSearchRequest setZone2(String zone2) {
        this.zone2 = zone2;
        return this;
    }
    public String getZone2() {
        return this.zone2;
    }

    public CreateOpenSearchRequest setZone3(String zone3) {
        this.zone3 = zone3;
        return this;
    }
    public String getZone3() {
        return this.zone3;
    }

    public CreateOpenSearchRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
