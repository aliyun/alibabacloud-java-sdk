// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hcs_mgw20240626.models;

import com.aliyun.tea.*;

public class AddressDetail extends TeaModel {
    /**
     * <p>The AccessKey ID of the storage space.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_access_id</p>
     */
    @NameInMap("AccessId")
    public String accessId;

    /**
     * <p>The AccessKey secret of the storage space.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_secret_key</p>
     */
    @NameInMap("AccessSecret")
    public String accessSecret;

    /**
     * <p>The data address type. Valid values:</p>
     * <ul>
     * <li>Object storage: oss, s3, qiniu, cos, bos, obs, ks3, ucloud, upyun, azure, gcp, and tos</li>
     * <li>File storage: local, obsfs, and ftp</li>
     * <li>Inventory: inv</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("AddressType")
    public String addressType;

    /**
     * <p>The associated agent. To access data through Express Connect circuits or VPNs, you must associate an agent.</p>
     * 
     * <strong>example:</strong>
     * <p>agent1,agent2</p>
     */
    @NameInMap("AgentList")
    public String agentList;

    /**
     * <p>The storage space.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_bucket</p>
     */
    @NameInMap("Bucket")
    public String bucket;

    /**
     * <p>The data type used for general inventory. When AddressType is set to inv, DataType specifies the actual storage type. Valid values: oss, s3, and obs.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("DataType")
    public String dataType;

    /**
     * <p>The domain name of the storage space.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_domain</p>
     */
    @NameInMap("Domain")
    public String domain;

    @NameInMap("HdfsAuthConfig")
    public HdfsAuthConfig hdfsAuthConfig;

    /**
     * <p>The AccessKey ID of the inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_inv_access_id</p>
     */
    @NameInMap("InvAccessId")
    public String invAccessId;

    /**
     * <p>The AccessKey secret of the inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_inv_secret_key</p>
     */
    @NameInMap("InvAccessSecret")
    public String invAccessSecret;

    /**
     * <p>The inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_inv_bucket</p>
     */
    @NameInMap("InvBucket")
    public String invBucket;

    /**
     * <p>The domain name of the inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_inv_domain</p>
     */
    @NameInMap("InvDomain")
    public String invDomain;

    /**
     * <p>The type of the inventory storage space. Valid values: oss and s3.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("InvLocation")
    public String invLocation;

    /**
     * <p>The inventory manifest file. Specifies the inventory list and format.</p>
     * 
     * <strong>example:</strong>
     * <p>manifest.json</p>
     */
    @NameInMap("InvPath")
    public String invPath;

    /**
     * <p>The region of the inventory storage space. If the inventory storage space is OSS, you must specify the region of the inventory storage space by using the OSS-specific region ID format, and you do not need to specify the domain name of the inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou</p>
     */
    @NameInMap("InvRegionId")
    public String invRegionId;

    /**
     * <p>The authorized role of the inventory storage space. If the inventory storage space is OSS, you can specify an authorized role instead of specifying the AccessKey pair of the inventory storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_inv_role</p>
     */
    @NameInMap("InvRole")
    public String invRole;

    /**
     * <p>The prefix of the storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_prefix</p>
     */
    @NameInMap("Prefix")
    public String prefix;

    /**
     * <p>The MSMQ configuration. The source data address for creating a synchronization node must have this configuration.</p>
     */
    @NameInMap("QueueConfig")
    public QueueConfig queueConfig;

    /**
     * <p>The region of the storage space. If the storage space is OSS, you must specify the region of the storage space by using the OSS-specific region ID format, and you do not need to specify the domain name of the storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The authorized role. If the storage space is OSS, you can specify an authorized role instead of specifying the AccessKey pair of the storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>test_role</p>
     */
    @NameInMap("Role")
    public String role;

    public static AddressDetail build(java.util.Map<String, ?> map) throws Exception {
        AddressDetail self = new AddressDetail();
        return TeaModel.build(map, self);
    }

    public AddressDetail setAccessId(String accessId) {
        this.accessId = accessId;
        return this;
    }
    public String getAccessId() {
        return this.accessId;
    }

    public AddressDetail setAccessSecret(String accessSecret) {
        this.accessSecret = accessSecret;
        return this;
    }
    public String getAccessSecret() {
        return this.accessSecret;
    }

    public AddressDetail setAddressType(String addressType) {
        this.addressType = addressType;
        return this;
    }
    public String getAddressType() {
        return this.addressType;
    }

    public AddressDetail setAgentList(String agentList) {
        this.agentList = agentList;
        return this;
    }
    public String getAgentList() {
        return this.agentList;
    }

    public AddressDetail setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }
    public String getBucket() {
        return this.bucket;
    }

    public AddressDetail setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public AddressDetail setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public AddressDetail setHdfsAuthConfig(HdfsAuthConfig hdfsAuthConfig) {
        this.hdfsAuthConfig = hdfsAuthConfig;
        return this;
    }
    public HdfsAuthConfig getHdfsAuthConfig() {
        return this.hdfsAuthConfig;
    }

    public AddressDetail setInvAccessId(String invAccessId) {
        this.invAccessId = invAccessId;
        return this;
    }
    public String getInvAccessId() {
        return this.invAccessId;
    }

    public AddressDetail setInvAccessSecret(String invAccessSecret) {
        this.invAccessSecret = invAccessSecret;
        return this;
    }
    public String getInvAccessSecret() {
        return this.invAccessSecret;
    }

    public AddressDetail setInvBucket(String invBucket) {
        this.invBucket = invBucket;
        return this;
    }
    public String getInvBucket() {
        return this.invBucket;
    }

    public AddressDetail setInvDomain(String invDomain) {
        this.invDomain = invDomain;
        return this;
    }
    public String getInvDomain() {
        return this.invDomain;
    }

    public AddressDetail setInvLocation(String invLocation) {
        this.invLocation = invLocation;
        return this;
    }
    public String getInvLocation() {
        return this.invLocation;
    }

    public AddressDetail setInvPath(String invPath) {
        this.invPath = invPath;
        return this;
    }
    public String getInvPath() {
        return this.invPath;
    }

    public AddressDetail setInvRegionId(String invRegionId) {
        this.invRegionId = invRegionId;
        return this;
    }
    public String getInvRegionId() {
        return this.invRegionId;
    }

    public AddressDetail setInvRole(String invRole) {
        this.invRole = invRole;
        return this;
    }
    public String getInvRole() {
        return this.invRole;
    }

    public AddressDetail setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public AddressDetail setQueueConfig(QueueConfig queueConfig) {
        this.queueConfig = queueConfig;
        return this;
    }
    public QueueConfig getQueueConfig() {
        return this.queueConfig;
    }

    public AddressDetail setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AddressDetail setRole(String role) {
        this.role = role;
        return this;
    }
    public String getRole() {
        return this.role;
    }

}
