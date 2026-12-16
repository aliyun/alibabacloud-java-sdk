// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alikafka20190916.models;

import com.aliyun.tea.*;

public class StartInstanceRequest extends TeaModel {
    /**
     * <p>The initial configuration of the ApsaraMQ for Kafka MSMQ instance for the deployment. The configuration information must be a valid JSON character string. If you do not specify this parameter, it is left empty by default.</p>
     * <blockquote>
     * <ul>
     * <li>Confluent instances do not support specifying the Config parameter during deployment.</li>
     * <li>The enable.acl configuration is not supported for instance versions earlier than 2.2.0. Only Professional Edition and Serverless instances support enabling access control lists (ACLs).</li>
     * </ul>
     * </blockquote>
     * <p>The <strong>Config</strong> parameter currently supports the following parameter settings for reserved instances:</p>
     * <ul>
     * <li><strong>enable.vpc_sasl_ssl</strong></li>
     * <li><strong>enable.acl</strong></li>
     * <li><strong>kafka.log.retention.hours</strong></li>
     * <li><strong>kafka.message.max.bytes</strong></li>
     * <li><strong>kafka.offsets.retention.minutes</strong></li>
     * </ul>
     * <p>The <strong>Config</strong> parameter currently supports the following parameter settings for serverless instances:</p>
     * <ul>
     * <li><strong>enable.vpc_sasl_ssl</strong></li>
     * <li><strong>enable.acl</strong></li>
     * <li><strong>log.retention.hours</strong></li>
     * <li><strong>offsets.retention.minutes</strong></li>
     * <li><strong>message.max.bytes</strong></li>
     * <li><strong>auto.create.topics.enable</strong></li>
     * <li><strong>num.partitions</strong></li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/apsaramq-for-kafka/cloud-message-queue-for-kafka/developer-reference/api-alikafka-2019-09-16-updateinstanceconfig">For the metric description, see</a></p>
     * <p>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/apsaramq-for-kafka/cloud-message-queue-for-kafka/developer-reference/api-alikafka-2019-09-16-updateinstanceconfig?spm=a2c63.p38356.0.i1">For the metric description, see</a></p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;kafka.log.retention.hours&quot;:&quot;33&quot;}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>Specifies whether to deploy the instance across active zones. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: Deployment across active zones is required.</p>
     * </li>
     * <li><p><strong>false</strong>: Deployment across active zones is not required.</p>
     * </li>
     * </ul>
     * <p>Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CrossZone")
    public Boolean crossZone;

    /**
     * <p>The deployment mode. This parameter is required for reserved instances and optional for serverless instances and Confluent instances. Valid values:</p>
     * <ul>
     * <li><p><strong>vpc</strong>: VPC-connected instance</p>
     * </li>
     * <li><p><strong>eip</strong>: Internet- and VPC-connected instance</p>
     * </li>
     * </ul>
     * <p>The deployment mode of the instance must match its type. For a VPC-connected instance, set this parameter to <strong>vpc</strong>. For an Internet- and VPC-connected instance, set this parameter to <strong>eip</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc</p>
     */
    @NameInMap("DeployModule")
    public String deployModule;

    /**
     * <p>The ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alikafka_post-cn-v0h1fgs2****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether the instance supports elastic IP addresses (EIPs). Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The instance is an Internet- and VPC-connected instance.</p>
     * </li>
     * <li><p><strong>false</strong>: The instance is a VPC-connected instance.</p>
     * </li>
     * </ul>
     * <p>The value of this parameter must match the instance type. For example, if the instance is a VPC-connected instance, you must set this parameter to <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsEipInner")
    public Boolean isEipInner;

    /**
     * <p>Specifies whether to forcibly deploy the instance in the selected zones.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsForceSelectedZones")
    public Boolean isForceSelectedZones;

    /**
     * <p>Specifies whether to set a new username and password. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: Sets a new username and password.</p>
     * </li>
     * <li><p><strong>false</strong>: Does not set a new username and password.</p>
     * </li>
     * </ul>
     * <p>This parameter is supported only for Internet- and VPC-connected instances.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsSetUserAndPassword")
    public Boolean isSetUserAndPassword;

    /**
     * <p>The ID of the key used for cloud disk encryption in the same region. You can view the key ID in the <a href="https://kms.console.aliyun.com/?spm=a2c4g.11186623.2.5.336745b8hfiU21">Key Management Service (KMS) console</a> or create a new key. For more information, see <a href="https://help.aliyun.com/document_detail/181610.html">Manage keys</a>.</p>
     * <p>Specifying this parameter enables instance encryption, which cannot be shutdown after it is enabled. When you invoke this operation, the system checks whether the service-linked associate role AliyunServiceRoleForAlikafkaInstanceEncryption is created. If not, the system performs automatic creation of the service-linked associate role. For more information, see <a href="https://help.aliyun.com/document_detail/190460.html">Service-linked roles</a>.</p>
     * <blockquote>
     * <ul>
     * <li>Serverless instances do not support specifying the KMSKeyId parameter during deployment.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0d24xxxx-da7b-4786-b981-9a164dxxxxxx</p>
     */
    @NameInMap("KMSKeyId")
    public String KMSKeyId;

    /**
     * <p>The name of the instance.</p>
     * <p>This parameter is not supported for serverless instances and Confluent instances.</p>
     * <blockquote>
     * <p>If you specify this parameter, make sure that the name is unique within the region.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>newInstanceName</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The alert contact.</p>
     * 
     * <strong>example:</strong>
     * <p>Mr. Wang</p>
     */
    @NameInMap("Notifier")
    public String notifier;

    /**
     * <p>The password.</p>
     * <ul>
     * <li><p>For reserved instances and serverless instances, this parameter is supported only for Internet- and VPC-connected instances.</p>
     * </li>
     * <li><p>For Confluent instances, this parameter is required. The password must be 8 to 32 characters in length and contain at least three of the following character types: uppercase letters, lowercase letters, digits, and special characters. The supported special characters are !@#$%^&amp;*()_+-=.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>password</p>
     */
    @NameInMap("Password")
    public String password;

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
     * <p>The security group of the instance.</p>
     * <p>If you do not specify this parameter, the ApsaraMQ for Kafka message queue (MSMQ) automatically configures a security group for your instance. If you want to specify this parameter, you must first create a security group for the instance. For more information, see <a href="https://help.aliyun.com/document_detail/25468.html">Create a security group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp13wfx7kz9pko****</p>
     */
    @NameInMap("SecurityGroup")
    public String securityGroup;

    /**
     * <p>The two-dimensional array of candidate primary zones and secondary zones for deployment. Custom codes (<code>zone{zone}</code>) and standard codes (<code>cn-RegionID-{zone}</code>) are supported.</p>
     * <ul>
     * <li><p>If you want cross-zone deployment (isCrossZone=true) and the candidate primary zones are active zone H or active zone F, and the candidate secondary zone is active zone K, you can pass <code>[[\&quot;zoneh\&quot;,\&quot;zonef\&quot;],[\&quot;zonek\&quot;]]</code> as the parameter by using custom codes in the Settings.</p>
     * <blockquote>
     * <p>If you specify multiple active zones for the primary or secondary zone, the system randomly selects one zone from the specified zones without priority. For example, if you pass <code>[[\&quot;zoneh\&quot;,\&quot;zonef\&quot;],[\&quot;zonek\&quot;]]</code>, the final primary zone is active zone H or active zone F, and the secondary zone is active zone K.</p>
     * </blockquote>
     * </li>
     * <li><p>If you do not want cross-zone deployment (isCrossZone=false) and want to deploy the instance in active zone K, you can pass <code>[[\&quot;zonek\&quot;],[]]</code> as the parameter by using custom codes. Note that you must still pass two arrays, and the second array for the candidate secondary zones is left empty as <code>[]</code>.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Relationship between the SelectedZones and VSwitchIds parameters for reserved instances</p>
     * <ul>
     * <li>If you only configure Settings for VSwitchIds and do not specify SelectedZones, the system preferentially selects the zones corresponding to the vSwitches specified by VSwitchIds.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[[&quot;zonel&quot;],[&quot;zonek&quot;]]</p>
     */
    @NameInMap("SelectedZones")
    public String selectedZones;

    /**
     * <p>The version of the ApsaraMQ for Kafka MSMQ message service to be deployed.</p>
     * <ul>
     * <li><p>For reserved instances, valid values are 2.2.0 and 2.6.2.</p>
     * </li>
     * <li><p>For serverless instances, the valid value is 3.3.1.</p>
     * </li>
     * <li><p>For Confluent instances, the valid value is 7.4.0.</p>
     * </li>
     * </ul>
     * <p>Default value:</p>
     * <ul>
     * <li><p>Reserved instance edition: 2.2.0</p>
     * </li>
     * <li><p>Serverless instance edition: 3.3.1</p>
     * </li>
     * <li><p>Confluent instance edition: 7.4.0</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Reserved Instance Series: 2.2.0
     * Serverless Instance Series: 3.3.1
     * Confluent Series: 7.4.0</p>
     */
    @NameInMap("ServiceVersion")
    public String serviceVersion;

    /**
     * <p>The mobile phone number of the alert contact.</p>
     * 
     * <strong>example:</strong>
     * <p>1581234****</p>
     */
    @NameInMap("UserPhoneNum")
    public String userPhoneNum;

    /**
     * <p>The username.</p>
     * <ul>
     * <li><p>For reserved instances and serverless instances, this parameter is supported only for Internet- and VPC-connected instances.</p>
     * </li>
     * <li><p>For Confluent instances, you can only specify root or leave this parameter empty.</p>
     * </li>
     * </ul>
     * <p>Default value: username for reserved instances and serverless instances, and root for Confluent instances.</p>
     * 
     * <strong>example:</strong>
     * <p>username</p>
     */
    @NameInMap("Username")
    public String username;

    /**
     * <p>The ID of the vSwitch in which the instance is deployed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1j3sg5979fstnpl****</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The list of vSwitch IDs for the instance deployment. This parameter is required for reserved instances and serverless instances. Confluent instances support this parameter. You must specify at least one of VSwitchIds and VSwitchId. If both are specified, VSwitchIds takes precedence.</p>
     */
    @NameInMap("VSwitchIds")
    public java.util.List<String> vSwitchIds;

    /**
     * <p>The ID of the VPC in which the instance is deployed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1r4eg3yrxmygv****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The ID of the zone in which the instance is deployed.</p>
     * <ul>
     * <li><p>The value must be the zone ID of the vSwitch.</p>
     * </li>
     * <li><p>The format can be zoneX or RegionId-X. For example, you can set this parameter to zonea or cn-hangzhou-k.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If the specified zone does not have sufficient resources, the instance may be deployed in another zone.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-k</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static StartInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        StartInstanceRequest self = new StartInstanceRequest();
        return TeaModel.build(map, self);
    }

    public StartInstanceRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public StartInstanceRequest setCrossZone(Boolean crossZone) {
        this.crossZone = crossZone;
        return this;
    }
    public Boolean getCrossZone() {
        return this.crossZone;
    }

    public StartInstanceRequest setDeployModule(String deployModule) {
        this.deployModule = deployModule;
        return this;
    }
    public String getDeployModule() {
        return this.deployModule;
    }

    public StartInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public StartInstanceRequest setIsEipInner(Boolean isEipInner) {
        this.isEipInner = isEipInner;
        return this;
    }
    public Boolean getIsEipInner() {
        return this.isEipInner;
    }

    public StartInstanceRequest setIsForceSelectedZones(Boolean isForceSelectedZones) {
        this.isForceSelectedZones = isForceSelectedZones;
        return this;
    }
    public Boolean getIsForceSelectedZones() {
        return this.isForceSelectedZones;
    }

    public StartInstanceRequest setIsSetUserAndPassword(Boolean isSetUserAndPassword) {
        this.isSetUserAndPassword = isSetUserAndPassword;
        return this;
    }
    public Boolean getIsSetUserAndPassword() {
        return this.isSetUserAndPassword;
    }

    public StartInstanceRequest setKMSKeyId(String KMSKeyId) {
        this.KMSKeyId = KMSKeyId;
        return this;
    }
    public String getKMSKeyId() {
        return this.KMSKeyId;
    }

    public StartInstanceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public StartInstanceRequest setNotifier(String notifier) {
        this.notifier = notifier;
        return this;
    }
    public String getNotifier() {
        return this.notifier;
    }

    public StartInstanceRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public StartInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public StartInstanceRequest setSecurityGroup(String securityGroup) {
        this.securityGroup = securityGroup;
        return this;
    }
    public String getSecurityGroup() {
        return this.securityGroup;
    }

    public StartInstanceRequest setSelectedZones(String selectedZones) {
        this.selectedZones = selectedZones;
        return this;
    }
    public String getSelectedZones() {
        return this.selectedZones;
    }

    public StartInstanceRequest setServiceVersion(String serviceVersion) {
        this.serviceVersion = serviceVersion;
        return this;
    }
    public String getServiceVersion() {
        return this.serviceVersion;
    }

    public StartInstanceRequest setUserPhoneNum(String userPhoneNum) {
        this.userPhoneNum = userPhoneNum;
        return this;
    }
    public String getUserPhoneNum() {
        return this.userPhoneNum;
    }

    public StartInstanceRequest setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

    public StartInstanceRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public StartInstanceRequest setVSwitchIds(java.util.List<String> vSwitchIds) {
        this.vSwitchIds = vSwitchIds;
        return this;
    }
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    public StartInstanceRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public StartInstanceRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
